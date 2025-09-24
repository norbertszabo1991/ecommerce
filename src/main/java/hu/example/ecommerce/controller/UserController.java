package hu.example.ecommerce.controller;

import hu.example.ecommerce.dto.UserDTO;
import hu.example.ecommerce.service.UserService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;
import org.openapitools.client.model.UserRequest;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserController {

    @Inject
    private UserService userService;

    @POST
    public Response registerUser(UserRequest userRequest) {
        UserDTO registeredUser = userService.register(userRequest);
        return Response.status(Response.Status.CREATED).entity(registeredUser).build();
    }

    @GET
    @Path("/{id}")
    public Response getUser(@PathParam("id") Long id, @Context SecurityContext sc) {
        UserDTO user = userService.findById(id);
        return Response.ok(user).build();
    }
}
