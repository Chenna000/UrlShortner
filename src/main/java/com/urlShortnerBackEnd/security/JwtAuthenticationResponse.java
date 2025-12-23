package com.urlShortnerBackEnd.security;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
// This class is used to send the JWT token to the client after successful authentication
// We will send the token in the response body
// The client will store the token and send it in the Authorization header of subsequent requests
// We will use this token to authorize the user to access the requested resource
// We will use the token to identify the user in subsequent requests
// This class will have only one field: token
// We will use Lombok to generate the getter and setter methods
// We will also use Lombok to generate the constructor
// We will also use Lombok to generate the toString method
// We will also use Lombok to generate the equals and hashCode methods
public class JwtAuthenticationResponse {

    private String token;

}
