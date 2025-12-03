package com.example.rejestruj_konto;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText email, haslo, powtorzone_haslo;
    TextView walidacja;
    Button zatwierdz, zapisz;

    String PREFS_NAME = "plik";
    String EMAIL_KEY = "email";
    String HASLO_KEY = "haslo";

    String email_tekst, haslo_tekst, powtorzone_haslo_tekst;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        email = findViewById(R.id.email);
        haslo = findViewById(R.id.haslo);
        powtorzone_haslo = findViewById(R.id.powtorzone_haslo);
        walidacja = findViewById(R.id.walidacja);
        zatwierdz = findViewById(R.id.zatwierdz);
        zapisz = findViewById(R.id.zapisz);



        zatwierdz.setOnClickListener(v->{
            email_tekst = email.getText().toString();
            haslo_tekst = haslo.getText().toString();
            powtorzone_haslo_tekst = powtorzone_haslo.getText().toString();

            if(!email_tekst.contains("@")) {
                walidacja.setText("Nieprawidłowy adres e-mail");
            }
            else if(!haslo_tekst.equals(powtorzone_haslo_tekst)) {
                walidacja.setText("Hasła się różnią");
            }
            else {
                walidacja.setText("Witaj " + email_tekst);
                Intent intent = new Intent(this, NewActivity.class);
                startActivity(intent);
            }


        });
    }
    public void zapisywanie(View view) {
        email_tekst = email.getText().toString();
        haslo_tekst = haslo.getText().toString();
        powtorzone_haslo_tekst = powtorzone_haslo.getText().toString();



        SharedPreferences settings = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = settings.edit();
        editor.putString(EMAIL_KEY, email_tekst);
        editor.putString(HASLO_KEY, haslo_tekst);
        editor.apply();

        Toast.makeText(this, "Dane zostały zapisane!", Toast.LENGTH_SHORT).show();


    }
}