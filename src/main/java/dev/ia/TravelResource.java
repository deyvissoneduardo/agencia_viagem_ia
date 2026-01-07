package dev.ia;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/travel")
public class TravelResource {

    @Inject
    PackageExpert assistant;

    @POST
    @Consumes(MediaType.TEXT_PLAIN)
    @Produces(MediaType.TEXT_PLAIN)
    public String ask(String question, @HeaderParam("username") String username) {
        if (username != null && !username.isEmpty()) {
            try {
                SecurityContext.setCurrentUser(username);
                return assistant.chat(username, question);
            } finally {
                SecurityContext.clear();
            }

        } else {
            return "User not logged";
        }
    }
}
