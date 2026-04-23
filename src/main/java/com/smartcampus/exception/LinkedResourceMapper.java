/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Kavindya Nethmi
 */
package com.smartcampus.exception;

import com.smartcampus.model.ApiResponse;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class LinkedResourceMapper implements ExceptionMapper<LinkedResourceNotFoundException> {
    @Override
    public Response toResponse(LinkedResourceNotFoundException ex) {
        ApiResponse body = new ApiResponse("error",
            "Unprocessable entity: " + ex.getMessage(), null);
        return Response.status(422)
                .entity(body).type(MediaType.APPLICATION_JSON).build();
    }
}
