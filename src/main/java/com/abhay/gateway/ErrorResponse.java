package com.abhay.gateway;
import java.time.Instant;


public record ErrorResponse(Instant timestamp,int status,String error,String messages) {

}
