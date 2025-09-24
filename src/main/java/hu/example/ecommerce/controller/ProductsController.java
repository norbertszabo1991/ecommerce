package hu.example.ecommerce.controller;

import hu.example.ecommerce.dto.ProductDTO;
import hu.example.ecommerce.service.ProductService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.openapitools.client.model.ProductRequest;

import java.util.List;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductsController {

    @Inject
    private ProductService productService;

    @POST
    public Response createProduct(ProductRequest productRequest) {
        ProductDTO productDTO = productService.addProduct(productRequest);
        return Response.status(Response.Status.CREATED)
                .entity(productDTO)
                .build();
    }

    @GET
    public Response getAllProducts() {
        List<ProductDTO> allProducts = productService.getAllProducts();
        return Response.ok(allProducts).build();
    }


    @GET
    @Path("/{id}")
    public Response getProductById(@PathParam("id") long id) {
        ProductDTO productById = productService.getProductById(id);
        return Response.ok(productById).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateProduct(@PathParam("id") long id, ProductRequest productRequest) {
        ProductDTO updatedProduct = productService.updateProduct(productRequest);
        return Response.ok(updatedProduct).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteProduct(@PathParam("id") long id) {
        productService.deleteProduct(id);
        return Response.noContent().build();
    }
}
