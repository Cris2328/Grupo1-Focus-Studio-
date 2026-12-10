package com.focusstudio.controller;

import com.focusstudio.repository.ReservacionRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

@Controller
@RequestMapping("/mi-cuenta")
public class CuentaController {
    private final ReservacionRepository reservas;

    public CuentaController(ReservacionRepository reservas) {
        this.reservas = reservas;
    }

    @GetMapping("/reservaciones")
    public String misReservaciones(Authentication auth, Model model) {
        model.addAttribute("reservaciones",
                reservas.findByClienteCorreoIgnoreCaseOrderByFechaDescHoraInicioDesc(auth.getName()));
        return "mi-cuenta-reservaciones";
    }

    @PostMapping("/reservaciones/{id}/cancelar")
    @Transactional
    public String cancelar(@PathVariable Long id, Authentication auth,
                           RedirectAttributes flash) {
        var reserva = reservas.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        if (reserva.getClienteCorreo() == null
                || !reserva.getClienteCorreo().equalsIgnoreCase(auth.getName())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        if ("COMPLETADA".equalsIgnoreCase(reserva.getEstado())
                || "CANCELADA".equalsIgnoreCase(reserva.getEstado())) {
            flash.addFlashAttribute("error", "Esta reservación no se puede cancelar.");
        } else {
            reserva.setEstado("CANCELADA");
            flash.addFlashAttribute("ok", "La reservación fue cancelada.");
        }
        return "redirect:/mi-cuenta/reservaciones";
    }
}
