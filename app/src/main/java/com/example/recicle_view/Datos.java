package com.example.recicle_view;

import java.util.ArrayList;

public class Datos {
    ArrayList<UserModel> datos = new ArrayList<>();

    public Datos() {
        int defaultIcon = R.mipmap.ic_launcher;

        // AHORA PASA defaultIcon como tercer parámetro a cada UserModel
        datos.add(new UserModel("PEPE", "ORTIZ", defaultIcon));
        datos.add(new UserModel("JUAN", "PEREZ", defaultIcon));
        datos.add(new UserModel("ANTONIO", "APELLIDO", defaultIcon));
        datos.add(new UserModel("ELENA", "OTROAPELLIDO", defaultIcon));
        // ... (Aplica el cambio a todas las llamadas al constructor)
        datos.add(new UserModel("SILVIA", "APELLIDO4", defaultIcon));
        datos.add(new UserModel("PEDRO", "APELLIDO5", defaultIcon));

    }

    public ArrayList<UserModel> getDatos() {
        return datos;
    }
}




