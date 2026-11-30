package com.gcu.loadtracker;

import java.util.List;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class LoadController {

    private static final List<String> STATUSES =
            List.of("Scheduled", "In Transit", "Delivered");

    private final LoadService loadService;

    public LoadController(LoadService loadService) {
        this.loadService = loadService;
    }

    @GetMapping({"/", "/loads"})
    public String showLoads(Model model) {
        model.addAttribute("loads", loadService.findAll());
        return "loads";
    }

    @GetMapping("/loads/new")
    public String showAddForm() {
        return "add-load";
    }

    @PostMapping("/loads")
    public String saveLoad(@RequestParam String loadNumber,
                           @RequestParam String origin,
                           @RequestParam String destination,
                           Model model) {
        loadNumber = loadNumber.strip();
        origin = origin.strip();
        destination = destination.strip();

        model.addAttribute("loadNumber", loadNumber);
        model.addAttribute("origin", origin);
        model.addAttribute("destination", destination);

        if (loadNumber.isEmpty() || origin.isEmpty() || destination.isEmpty()) {
            model.addAttribute("error", "Please fill in all three fields.");
            return "add-load";
        }

        if (loadNumber.length() > 30 || origin.length() > 100
                || destination.length() > 100) {
            model.addAttribute("error",
                    "Use up to 30 characters for the load number and 100 for each location.");
            return "add-load";
        }

        try {
            loadService.create(loadNumber, origin, destination);
        } catch (DuplicateKeyException ex) {
            model.addAttribute("error", "That load number already exists.");
            return "add-load";
        }

        return "redirect:/loads";
    }

    @GetMapping("/loads/{id}")
    public String showDetails(@PathVariable long id, Model model) {
        Load load = loadService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Load not found"));

        model.addAttribute("load", load);
        model.addAttribute("statuses", STATUSES);
        return "load-details";
    }

    @PostMapping("/loads/{id}/status")
    public String updateStatus(@PathVariable long id, @RequestParam String status) {
        if (!STATUSES.contains(status)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid load status");
        }

        loadService.updateStatus(id, status);
        return "redirect:/loads/" + id;
    }

    @PostMapping("/loads/{id}/delete")
    public String deleteLoad(@PathVariable long id) {
        loadService.delete(id);
        return "redirect:/loads";
    }
}