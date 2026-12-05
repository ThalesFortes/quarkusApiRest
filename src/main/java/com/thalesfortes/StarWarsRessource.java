package com.thalesfortes;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RestClient;


@Path("starwars")
@Produces(MediaType.APPLICATION_JSON)
public class StarWarsRessource {

    @RestClient
    StarWarsService starWarsService;

    @GET
    @Path("starships")
    public String getStarsShips(){
        return starWarsService.getStarsShips();
    }
}
