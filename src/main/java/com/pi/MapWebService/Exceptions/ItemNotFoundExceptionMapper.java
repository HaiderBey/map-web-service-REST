package com.pi.MapWebService.Exceptions;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import org.springframework.stereotype.Component;

@Provider
@Component
public class ItemNotFoundExceptionMapper implements ExceptionMapper<ItemNotFoundException> {
    public ItemNotFoundExceptionMapper() {
        System.out.println("✅ ItemNotFoundExceptionMapper registered!");
    }

    @Override
    public Response toResponse(ItemNotFoundException exception) {
        ErrorResponse error = new ErrorResponse(exception.getMessage());
        return Response.status(Response.Status.NOT_FOUND)
                .entity(error)
                .build();
    }
}
