package com.example.recicle_view;
import java.util.ArrayList;
import java.util.List;

public class UserModel {
    private String nombre, apellidos;
    private int fotoId;


    public UserModel(String nombre, String apellidos, int fotoId) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.fotoId = fotoId;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public int getPhotoId() {
        return fotoId;
    }

    public String toString() {
        return nombre+" "+apellidos;
    }
}




