package com.miempresa.demo_maven;

import com.google.gson.Gson;

public class Pruebagson {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Gson gson = new Gson();
		String json = gson.toJson("Hola mundo");
		System.out.println(json);

	}

}
