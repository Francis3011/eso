package com.example.recicle_view;
import java.util.ArrayList;
import java.util.List;

public class UserModel {
    private String nombre, apellidos;


    public UserModel(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }


    public String toString() {
        return nombre+" "+apellidos;
    }
}




