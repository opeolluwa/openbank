package com.opeolluwa.openbank.customers.adapters;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@Data
@RequiredArgsConstructor
public class SignupRequest {
    public String firstName;

//    @NotEmpty("")
    public String middleName;
    public String lastName;
    public String email;
    public String password;
}
