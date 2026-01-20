package com.gelmaa.redactiva.gvoley.controllers;

import com.gelmaa.redactiva.gvoley.entities.Team;
import com.gelmaa.redactiva.gvoley.services.exceptions.ServiceException;
import com.gelmaa.redactiva.gvoley.services.interfaces.ServiceRTeam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Slf4j
@Controller
@RequestMapping("/admin/team2")
public class RTeamController {

    @Autowired
    ServiceRTeam service;

    @GetMapping
    public String showFormCreateTeam(){
        log.info("[showFormCreateTeam]");

        return "t_r_team";
    }

    @PostMapping
    public String formCreateTeam(Team team, RedirectAttributes redirectAttributes) throws ServiceException {
        log.info("[formCreateTeam]");
        log.debug("[team:{}]",team.toString());

        service.createTeam(team);

        //TODO enviar mensaje a la template de equipo registrado

        return "t_r_team";
    }
}
