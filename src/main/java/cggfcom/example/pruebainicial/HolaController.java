package cggfcom.example.pruebainicial;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HolaController {
    public HolaController() {
    }

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("mensaje", "Proyecto listo en VS Code");
        return "index"; // busca src/main/resources/templates/index.html
    }
}
