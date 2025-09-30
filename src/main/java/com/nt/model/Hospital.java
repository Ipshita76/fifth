package com.nt.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data 
@AllArgsConstructor
@RequiredArgsConstructor
public class Hospital {
	
	
	private String name;
	
	@NonNull
	private String city;
	@NonNull
	private String issue;
	@NonNull
	private Double price;
	
	
}
