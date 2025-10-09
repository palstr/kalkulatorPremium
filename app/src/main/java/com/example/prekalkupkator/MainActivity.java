package com.example.prekalkupkator;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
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

    private EditText editTextLiczba2;

    private Spinner spinnerOpcja;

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

        editTextLiczba2 = findViewById(R.id.editTextNumber2);

        spinnerOpcja = findViewById(R.id.spinner);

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
                    int wynik = sumaCyfr(liczbaNumer);

                    textViewWynik.setText("Wynik: " + wynik);
                }

                else if(radioSilnia.isChecked()){
                    int wynik = silniaLiczby(liczbaNumer);

                    textViewWynik.setText("Wynik: " + wynik);
                }

                else if(radioDzielniki.isChecked()){
                    int wynik = ileDzielnikow(liczbaNumer);

                    textViewWynik.setText("Ta liczba ma " + wynik + " dzielników.");
                }

                else if(radioCzynniki.isChecked()){
                    czynnikiPierwsze(liczbaNumer);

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
                    int wynik = sitoEratostenesa(liczbaNumer);

                    textViewWynik.setText("Istnieje " + wynik + " liczb pierwszych mniejszych od tej liczby.");
                }

                int ktory = spinnerOpcja.getSelectedItemPosition();
                int liczbaNumer2 = Integer.parseInt(editTextLiczba2.getText().toString());

                if(ktory == 0){

                }

                else if(ktory == 1){
                    int wynik = algorytmEuklidesaNWD(liczbaNumer, liczbaNumer2);

                    textViewWynik.setText("NWD wynsi " + wynik);
                }

                else if(ktory == 2){
                    int wynik = algorytmnEuklidesaNWW(liczbaNumer, liczbaNumer2);

                    textViewWynik.setText("NWW wynosi " + wynik);
                }

                else if(ktory == 3){
                    int wynik = potegowanieElementarne(liczbaNumer, liczbaNumer2);

                    textViewWynik.setText("Wynik: " + wynik);
                }


            }
        });
    }

    public int sumaCyfr(int c){
        int wynik = 0;

        while(c!=0){
            wynik+=c%10;
            c/=10;
        }

        return wynik;
    }

    public int silniaLiczby(int d){
        int wynik = 1;

        for (int i = 1; i <= d ; i++) {
            wynik*=i;
        }

        return wynik;
    }

    public int ileDzielnikow(int e){
        int wynik = 0;

        for (int i = 1; i <= e ; i++) {
            if(e%i==0){
                wynik++;
            }
        }

        return wynik;
    }

    public void czynnikiPierwsze(int f){
        czynnikiPierwsze.clear();

        int dzielnik = 2;
        while(f>1){
            if(f%dzielnik == 0){
                czynnikiPierwsze.add(dzielnik);
                f/=dzielnik;
            }
            else{
                dzielnik++;
            }
        }
    }

    public boolean czyPierwsza(int g){
        for (int i = 2; i < g; i++) {
            if(g%i == 0){
                return false;
            }
        }
        return true;
    }

    public int sitoEratostenesa(int h){
        czyLiczbaPierwsza.clear();

        int wynik = 0;

        czyLiczbaPierwsza.add(false);
        czyLiczbaPierwsza.add(false);

        for (int i = 2; i <= h; i++) {
            czyLiczbaPierwsza.add(true);
        }

        for (int i = 0; i < czyLiczbaPierwsza.size()-1; i++) {
            if(czyLiczbaPierwsza.get(i) == true){
                wynik++;
                for (int j = 2*i; j < czyLiczbaPierwsza.size()-1; j+=i) {
                    if(czyLiczbaPierwsza.get(j) == true){
                        czyLiczbaPierwsza.set(j, false);
                    }
                }
            }
        }

        return wynik;
    }

    public int algorytmEuklidesaNWD(int liczba1, int liczba2){

        while(liczba1!=liczba2){
            if(liczba1>liczba2){
                liczba1 -= liczba2;
            }
            else{
                liczba2 -= liczba1;
            }
        }

        return liczba1;
    }

    public int algorytmnEuklidesaNWW(int liczba1, int liczba2){
        int wynik = (liczba1*liczba2)/algorytmEuklidesaNWD(liczba1, liczba2);

        return wynik;
    }

    public int potegowanieElementarne(int podstawa, int wykladnik){
        int wynik = 1;

        for (int i = 0; i < wykladnik ; i++) {
            wynik *= podstawa;
        }

        return wynik;
    }

    public int szybkiePotegowanie(int podstawa, int wykladnik){
        int wynik = 1;

        return wynik;
    }

    public double pierwiastekZLiczby(int liczba, double dokladnosc){
        double wynik = 1;
        double drugibok = liczba;

        while(Math.abs(wynik - drugibok) > dokladnosc){
            wynik+= dokladnosc;
            drugibok = liczba/wynik;
        }

        return wynik;
    }
}