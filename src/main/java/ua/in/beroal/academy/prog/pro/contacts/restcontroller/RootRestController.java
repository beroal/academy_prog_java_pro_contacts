package ua.in.beroal.academy.prog.pro.contacts.restcontroller;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.in.beroal.academy.prog.pro.contacts.service.RootService;

@RestController
public class RootRestController {

    private final RootService rootService;

    public RootRestController(RootService rootService) {
        this.rootService = rootService;
    }

    @PutMapping("clear")
    public void deleteAll() {
        rootService.deleteAll();
    }
}
