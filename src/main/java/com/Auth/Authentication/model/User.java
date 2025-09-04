package com.Auth.Authentication.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class User {

    private String userId;
    

    private String name;

    private String email;

    public static Object builder() {
        
        throw new UnsupportedOperationException("Unimplemented method 'builder'");
    }


}
