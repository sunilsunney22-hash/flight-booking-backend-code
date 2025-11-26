package com.itc.bookingservice.config;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.context.annotation.Bean;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class GsonConfig {
	 @Bean
	 public Gson gson() {
	        return new GsonBuilder()
	                .registerTypeAdapter(OffsetDateTime.class,
	                        (com.google.gson.JsonSerializer<OffsetDateTime>) 
	                                (src, typeOfSrc, context) -> 
	                                        new com.google.gson.JsonPrimitive(src.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)))
	                .registerTypeAdapter(OffsetDateTime.class,
	                        (com.google.gson.JsonDeserializer<OffsetDateTime>) 
	                                (json, typeOfT, context) -> 
	                                        OffsetDateTime.parse(json.getAsString(), DateTimeFormatter.ISO_OFFSET_DATE_TIME))
	                .create();
	    }	

}
