package com.thalesfortes;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.time.LocalDateTime;

@Path("/unipds")
@Produces(MediaType.TEXT_PLAIN)
@Consumes(MediaType.TEXT_PLAIN)
public class UniPDSRessource {

    private int i= 0;

    @GET
    public int getI(){
        return i;
    }

    @GET
    @Path("getIDiferentao")
    public int gitIDiferentao(){
        return LocalDateTime.now().getNano();
    }

    @POST
    public void setI(){
        i++;
    }

    @DELETE
    public void removeI(){
        i--;
    }

    @PUT
    public void setI(int i){
        this.i = 1;
    }
}
