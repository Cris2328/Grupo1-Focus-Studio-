package com.focusstudio.controller;

import com.focusstudio.domain.Servicio;
import com.focusstudio.repository.ServicioRepository;
import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.util.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/carrito")
public class CarritoController {
    private final ServicioRepository servicios;
    public CarritoController(ServicioRepository servicios) { this.servicios = servicios; }
    @SuppressWarnings("unchecked")
    private Set<Long> ids(HttpSession session) {
        if (session.getAttribute("carritoIds") == null) session.setAttribute("carritoIds", new LinkedHashSet<Long>());
        return (Set<Long>) session.getAttribute("carritoIds");
    }
    @GetMapping
    public String ver(HttpSession session, Model model) {
        List<Servicio> items = servicios.findAllById(ids(session)).stream().filter(Servicio::isActivo).toList();
        model.addAttribute("items", items);
        model.addAttribute("total", items.stream().map(Servicio::getPrecio).reduce(BigDecimal.ZERO, BigDecimal::add));
        model.addAttribute("minutos", items.stream().mapToInt(Servicio::getDuracionMinutos).sum());
        return "carrito";
    }
    @PostMapping("/agregar")
    public String agregar(@RequestParam Long id, HttpSession session) {
        servicios.findById(id).filter(Servicio::isActivo).ifPresent(s -> ids(session).add(s.getId()));
        return "redirect:/carrito";
    }
    @PostMapping("/eliminar")
    public String eliminar(@RequestParam Long id, HttpSession session) {
        ids(session).remove(id); return "redirect:/carrito";
    }
    @PostMapping("/vaciar")
    public String vaciar(HttpSession session) { ids(session).clear(); return "redirect:/carrito"; }
}
