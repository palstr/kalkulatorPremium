package com.example.prekalkupkator;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText editTextLiczba;

    private RadioButton radioSilnia;
    private RadioButton radioSumaCyfr;
    private RadioButton radioDzielniki;
    private RadioButton radioCzynniki;
    private RadioButton radioCzyPierwsza;
    private RadioButton radioSito;

    private Button buttonOblicz;

    private TextView textViewWynik;

    private ArrayList<Integer> czynnikiPierwsze;
    private ArrayList<Boolean> czyLiczbaPierwsza;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextLiczba = findViewById(R.id.editTextNumber);

        radioSumaCyfr = findViewById(R.id.radioButton);
        radioSilnia = findViewById(R.id.radioButton2);
        radioDzielniki = findViewById(R.id.radioButton3);
        radioCzynniki = findViewById(R.id.radioButton4);
        radioCzyPierwsza = findViewById(R.id.radioButton5);
        radioSito = findViewById(R.id.radioButton6);

        buttonOblicz = findViewById(R.id.button);

        textViewWynik = findViewById(R.id.textView);

        czynnikiPierwsze = new ArrayList<>();
        czyLiczbaPierwsza = new ArrayList<>();

        buttonOblicz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // String liczbaTekst = editTextLiczba.getText().toString();
                int liczbaNumer = Integer.parseInt(editTextLiczba.getText().toString());

                if(radioSumaCyfr.isChecked()){
                    int wynik = 0;

                    while(liczbaNumer!=0){
                        wynik+=liczbaNumer%10;
                        liczbaNumer/=10;
                    }

                    /*
                    int a;
                    for (int i = 0; i < liczbaTekst.length(); i++) {
                        a = Integer.parseInt(""+liczbaTekst.charAt(i));
                        wynik+=a;
                    }
                    */

                    textViewWynik.setText("Wynik: " + wynik);
                }
                else if(radioSilnia.isChecked()){
                    int wynik = 1;

                    for (int i = 1; i <= liczbaNumer ; i++) {
                        wynik*=i;
                    }

                    textViewWynik.setText("Wynik: " + wynik);
                }
                else if(radioDzielniki.isChecked()){
                    int wynik = 0;

                    for (int i = 1; i <= liczbaNumer ; i++) {
                        if(liczbaNumer%i==0){
                            wynik++;
                        }
                    }

                    textViewWynik.setText("Ta liczba ma " + wynik + " dzielników.");
                }
                else if(radioCzynniki.isChecked()){
                    czynnikiPierwsze.clear();

                    int dzielnik = 2;
                    while(liczbaNumer>1){
                        if(liczbaNumer%dzielnik == 0){
                            czynnikiPierwsze.add(dzielnik);
                            liczbaNumer/=dzielnik;
                        }
                        else{
                            dzielnik++;
                        }
                    }

                    textViewWynik.setText(czynnikiPierwsze.toString());
                }
                else if(radioCzyPierwsza.isChecked()){
                    if(czyPierwsza(liczbaNumer)){
                        textViewWynik.setText("Tak, to liczba pierwsza.");
                    }
                    else{
                        textViewWynik.setText("Nie, to nie liczba pierwsza.");
                    }
                }
                else if(radioSito.isChecked()){
                    czyLiczbaPierwsza.clear();

                    int wynik = 0;

                    czyLiczbaPierwsza.add(false);
                    czyLiczbaPierwsza.add(false);

                    for (int i = 2; i < liczbaNumer; i++) {
                        czyLiczbaPierwsza.add(czyPierwsza(i));
                    }

                    for (int i = 0; i < czyLiczbaPierwsza.size(); i++) {
                        if(czyLiczbaPierwsza.get(i).equals(true)){
                            wynik++;
                        }
                    }

                    textViewWynik.setText("Istnieje " + wynik + " liczb pierwszych mniejszych od tej liczby.");
                }
            }
        });
    }

    public boolean czyPierwsza(int n){
        for (int i = 2; i < n; i++) {
            if(n%i == 0){
                return false;
            }
        }
        return true;
    }
}