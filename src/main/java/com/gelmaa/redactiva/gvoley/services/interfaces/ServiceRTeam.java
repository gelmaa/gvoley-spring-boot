package com.gelmaa.redactiva.gvoley.services.interfaces;

import com.gelmaa.redactiva.gvoley.entities.Team;
import com.gelmaa.redactiva.gvoley.services.exceptions.ServiceException;

public interface ServiceRTeam {

    void createTeam(Team team) throws ServiceException;

}
