package com.gelmaa.redactiva.gvoley.services;

import com.gelmaa.redactiva.gvoley.entities.Team;
import com.gelmaa.redactiva.gvoley.repositories.TeamRepository;
import com.gelmaa.redactiva.gvoley.services.exceptions.CodesExceptions;
import com.gelmaa.redactiva.gvoley.services.exceptions.ServiceException;
import com.gelmaa.redactiva.gvoley.services.exceptions.TypeException;
import com.gelmaa.redactiva.gvoley.services.interfaces.ServiceRTeam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ServiceRTeamImpl implements ServiceRTeam {

    @Autowired
    TeamRepository repository;

    @Override
    public void createTeam(Team team) throws ServiceException {
        log.info("[createTeam]");

        try {
            repository.save(team);
        } catch (Exception e) {
            log.error(e.getMessage(),e);
            throw new ServiceException(e.getMessage(), CodesExceptions.GENERAL_ERROR, TypeException.GENERAL);
        }


    }
}
