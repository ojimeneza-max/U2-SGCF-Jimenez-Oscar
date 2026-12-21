package sucursales.demo.controller;

import sucursales.demo.service.SucursalService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SucursalWebController {

    private final SucursalService sucursalService;

    public SucursalWebController(SucursalService sucursalService) {
        this.sucursalService = sucursalService;
    }

    @GetMapping("/sucursales")
    public String listarSucursales(Model model) {
        model.addAttribute("sucursales", sucursalService.listarTodas());
        return "sucursales";
    }
}
