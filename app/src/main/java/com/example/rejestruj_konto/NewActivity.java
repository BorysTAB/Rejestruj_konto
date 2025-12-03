package com.example.rejestruj_konto;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.rejestruj_konto.MainActivity;

import java.util.ArrayList;

public class NewActivity extends AppCompatActivity {

    String PREFS_NAME = "plik";
    String EMAIL_KEY = "email";
    String HASLO_KEY = "haslo";
    String zapisanyEmail, zapisaneHaslo;

    ListView dane;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new);

        dane = findViewById(R.id.dane);

        SharedPreferences settings = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        zapisanyEmail = settings.getString(EMAIL_KEY, "email");
        zapisaneHaslo = settings.getString(HASLO_KEY, "haslo");

        ArrayList<String> listaElementow = new ArrayList<>();
        listaElementow.add("E-mail: " + zapisanyEmail);
        listaElementow.add("Haslo: " + zapisaneHaslo);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                listaElementow
        );

        dane.setAdapter(adapter);
    }
    public void powrot(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}