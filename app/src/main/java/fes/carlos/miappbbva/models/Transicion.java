package fes.carlos.miappbbva.models;

import android.content.Context;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class Transicion {
    public static void cambiarActividad(Context origen, Class<?> destino){
        Intent intent = new Intent(origen, destino);
        origen.startActivity(intent);
    }
}
