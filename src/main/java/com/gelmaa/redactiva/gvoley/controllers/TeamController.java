package com.gelmaa.redactiva.gvoley.controllers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
@RequestMapping("/admin/team")
public class TeamController {

    @GetMapping
    public String showAdminTeam(){
        log.info("[showAdminTeam]");
        return "admin/team/t_team";
    }


    @GetMapping("/players")
    public String showAdminPlayer(){
        log.info("[showAdminPlayers]");
        return "admin/team/t_player";
    }
}
