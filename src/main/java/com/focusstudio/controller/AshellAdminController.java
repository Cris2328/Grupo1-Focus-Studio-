package com.focusstudio.controller;

import com.focusstudio.domain.*;
import com.focusstudio.dto.*;
import com.focusstudio.repository.*;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.Locale;

/**
 * HU-16, HU-17, HU-18, HU-19 y HU-20. Todas las operaciones administrativas requieren ROLE_ADMIN.
 */
@Controller
@RequestMapping("/admin")
public class AshellAdminController {
    private final ServicioRepository servicios;
    private final HorarioDisponibleRepository disponibilidades;
    private final FotografiaRepository fotos;
    private final CategoriaRepository categorias;
    private final ReservacionRepository reservas;

    public AshellAdminController(
            ServicioRepository servicios,
            HorarioDisponibleRepository disponibilidades,
            FotografiaRepository fotos,
            CategoriaRepository categorias,
            ReservacionRepository reservas) {
        this.servicios = servicios;
        this.disponibilidades = disponibilidades;
        this.fotos = fotos;
        this.categorias = categorias;
        this.reservas = reservas;
    }

    // HU-16
    @GetMapping("/servicios")
    public String servicios(Model modelo) {
        modelo.addAttribute("items", servicios.findAll());
        return "admin/servicios";
    }

    @GetMapping("/servicios/nuevo")
    public String nuevoServicio(Model modelo) {
        modelo.addAttribute("form", new ServicioFotograficoForm());
        return "admin/servicio-form";
    }

    @GetMapping("/servicios/{id}/editar")
    public String editarServicio(@PathVariable Long id, Model modelo) {
        var servicio =
                servicios
                        .findById(id)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        var formulario = new ServicioFotograficoForm();
        formulario.setNombre(servicio.getNombre());
        formulario.setDescripcion(servicio.getDescripcion());
        formulario.setPrecio(servicio.getPrecio());
        formulario.setDuracionMinutos(servicio.getDuracionMinutos());
        modelo.addAttribute("form", formulario);
        modelo.addAttribute("id", id);
        return "admin/servicio-form";
    }

    @PostMapping("/servicios/guardar")
    public String guardarServicio(
            @RequestParam(required = false) Long id,
            @Valid @ModelAttribute("form") ServicioFotograficoForm formulario,
            BindingResult errores,
            Model modelo) {
        if (errores.hasErrors()) {
            modelo.addAttribute("id", id);
            return "admin/servicio-form";
        }
        var servicio =
                id == null
                        ? new Servicio()
                        : servicios
                                .findById(id)
                                .orElseThrow(
                                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        servicio.setNombre(formulario.getNombre().trim());
        servicio.setDescripcion(formulario.getDescripcion().trim());
        servicio.setPrecio(formulario.getPrecio());
        servicio.setDuracionMinutos(formulario.getDuracionMinutos());
        servicios.save(servicio);
        return "redirect:/admin/servicios";
    }

    @PostMapping("/servicios/{id}/eliminar")
    public String eliminarServicio(@PathVariable Long id) {
        if (reservas.existsByServicio_Id(id)) {
            var servicio =
                    servicios
                            .findById(id)
                            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
            servicio.setActivo(false);
            servicios.save(servicio);
        } else {
            servicios.deleteById(id);
        }
        return "redirect:/admin/servicios";
    }

    // HU-17
    @GetMapping("/disponibilidad")
    public String disponibilidad(Model modelo) {
        modelo.addAttribute(
                "items",
                disponibilidades.findAll().stream()
                        .sorted(
                                Comparator.comparing(HorarioDisponible::getFecha)
                                        .thenComparing(HorarioDisponible::getHoraInicio))
                        .toList());
        return "admin/disponibilidad";
    }

    @GetMapping("/disponibilidad/nueva")
    public String nuevaDisponibilidad(Model modelo) {
        modelo.addAttribute("form", new DisponibilidadForm());
        return "admin/disponibilidad-form";
    }

    @GetMapping("/disponibilidad/{id}/editar")
    public String editarDisponibilidad(@PathVariable Long id, Model modelo) {
        var horario =
                disponibilidades
                        .findById(id)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        var formulario = new DisponibilidadForm();
        formulario.setInicio(LocalDateTime.of(horario.getFecha(), horario.getHoraInicio()));
        formulario.setFin(LocalDateTime.of(horario.getFecha(), horario.getHoraFin()));
        formulario.setObservacion(horario.getObservacion());
        modelo.addAttribute("form", formulario);
        modelo.addAttribute("id", id);
        return "admin/disponibilidad-form";
    }

    @PostMapping("/disponibilidad/guardar")
    public String guardarDisponibilidad(
            @RequestParam(required = false) Long id,
            @Valid @ModelAttribute("form") DisponibilidadForm formulario,
            BindingResult errores,
            Model modelo) {
        if (formulario.getInicio() != null
                && formulario.getFin() != null
                && (!formulario.getFin().isAfter(formulario.getInicio())
                        || !formulario
                                .getFin()
                                .toLocalDate()
                                .equals(formulario.getInicio().toLocalDate())))
            errores.rejectValue(
                    "fin",
                    "invalido",
                    "La hora final debe ser posterior al inicio y del mismo día");
        if (!errores.hasErrors()
                && disponibilidades.findAll().stream()
                        .anyMatch(
                                horario ->
                                        !horario.getId().equals(id)
                                                && horario.getFecha()
                                                        .equals(
                                                                formulario
                                                                        .getInicio()
                                                                        .toLocalDate())
                                                && formulario
                                                        .getInicio()
                                                        .toLocalTime()
                                                        .isBefore(horario.getHoraFin())
                                                && formulario
                                                        .getFin()
                                                        .toLocalTime()
                                                        .isAfter(horario.getHoraInicio())))
            errores.reject("solapamiento", "El horario se superpone con otro espacio registrado");
        if (errores.hasErrors()) {
            modelo.addAttribute("id", id);
            return "admin/disponibilidad-form";
        }
        var horario =
                id == null
                        ? new HorarioDisponible()
                        : disponibilidades
                                .findById(id)
                                .orElseThrow(
                                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        horario.setFecha(formulario.getInicio().toLocalDate());
        horario.setHoraInicio(formulario.getInicio().toLocalTime());
        horario.setHoraFin(formulario.getFin().toLocalTime());
        horario.setObservacion(formulario.getObservacion());
        disponibilidades.save(horario);
        return "redirect:/admin/disponibilidad";
    }

    @PostMapping("/disponibilidad/{id}/bloquear")
    public String bloquear(@PathVariable Long id) {
        var horario =
                disponibilidades
                        .findById(id)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        horario.setActivo(!horario.isActivo());
        disponibilidades.save(horario);
        return "redirect:/admin/disponibilidad";
    }

    @PostMapping("/disponibilidad/{id}/eliminar")
    public String eliminarDisponibilidad(@PathVariable Long id) {
        disponibilidades.deleteById(id);
        return "redirect:/admin/disponibilidad";
    }

    // HU-18: consulta de reservas existentes; no crea ni altera su estado.
    @GetMapping("/reservaciones")
    public String reservaciones(@RequestParam(required = false) String buscar, Model modelo) {
        var items =
                reservas.findAll().stream()
                        .filter(
                                reserva ->
                                        buscar == null
                                                || buscar.isBlank()
                                                || reserva.getCodigo()
                                                        .toLowerCase(Locale.ROOT)
                                                        .contains(
                                                                buscar.strip()
                                                                        .toLowerCase(Locale.ROOT)))
                        .sorted(
                                Comparator.comparing(Reservacion::getFecha)
                                        .thenComparing(Reservacion::getHoraInicio))
                        .toList();
        modelo.addAttribute("items", items);
        modelo.addAttribute("buscar", buscar);
        return "admin/reservaciones-consulta";
    }

    // HU-20: consulta del estado; no duplica HU-11 (cambio de estado).
    @GetMapping("/estados-reservaciones")
    public String estados(@RequestParam(required = false) String estado, Model modelo) {
        var items =
                reservas.findAll().stream()
                        .filter(
                                reserva ->
                                        estado == null
                                                || estado.isBlank()
                                                || reserva.getEstado().equalsIgnoreCase(estado))
                        .toList();
        modelo.addAttribute("items", items);
        modelo.addAttribute("estado", estado);
        return "admin/estados-reservaciones";
    }

    // HU-19
    @GetMapping("/portafolio")
    public String portafolio(Model modelo) {
        modelo.addAttribute("items", fotos.findAll());
        return "admin/portafolio";
    }

    @GetMapping("/portafolio/nueva")
    public String nuevaFoto(Model modelo) {
        modelo.addAttribute("form", new FotoPortafolioForm());
        modelo.addAttribute("categorias", categorias.findAll());
        return "admin/portafolio-form";
    }

    @GetMapping("/portafolio/{id}/editar")
    public String editarFoto(@PathVariable Long id, Model modelo) {
        var foto =
                fotos.findById(id)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        var formulario = new FotoPortafolioForm();
        formulario.setTitulo(foto.getTitulo());
        formulario.setImagenUrl(foto.getUrlImagen());
        formulario.setDescripcion(foto.getDescripcion());
        if (foto.getCategoria() != null) formulario.setCategoriaId(foto.getCategoria().getId());
        modelo.addAttribute("form", formulario);
        modelo.addAttribute("id", id);
        modelo.addAttribute("categorias", categorias.findAll());
        return "admin/portafolio-form";
    }

    @PostMapping("/portafolio/guardar")
    public String guardarFoto(
            @RequestParam(required = false) Long id,
            @Valid @ModelAttribute("form") FotoPortafolioForm formulario,
            BindingResult errores,
            Model modelo) {
        if (!errores.hasErrors() && !formulario.getImagenUrl().matches("(?i)^https?://.+"))
            errores.rejectValue("imagenUrl", "invalida", "Utilice una URL http o https");
        var categoria =
                formulario.getCategoriaId() == null
                        ? null
                        : categorias.findById(formulario.getCategoriaId()).orElse(null);
        if (formulario.getCategoriaId() != null && categoria == null)
            errores.rejectValue("categoriaId", "invalida", "Seleccione una categoría existente");
        if (errores.hasErrors()) {
            modelo.addAttribute("id", id);
            modelo.addAttribute("categorias", categorias.findAll());
            return "admin/portafolio-form";
        }
        var foto =
                id == null
                        ? new Fotografia()
                        : fotos.findById(id)
                                .orElseThrow(
                                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        foto.setTitulo(formulario.getTitulo().trim());
        foto.setUrlImagen(formulario.getImagenUrl().trim());
        foto.setDescripcion(formulario.getDescripcion());
        foto.setCategoria(categoria);
        fotos.save(foto);
        return "redirect:/admin/portafolio";
    }

    @PostMapping("/portafolio/{id}/eliminar")
    public String eliminarFoto(@PathVariable Long id) {
        fotos.deleteById(id);
        return "redirect:/admin/portafolio";
    }
}
