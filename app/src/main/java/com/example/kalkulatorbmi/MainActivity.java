package com.example.kalkulatorbmi;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    HitungBMI hitungBMI = new HitungBMI(); //Membuat object dari class HitungBMI (konsep OOP biasa)

    EditText txtBeratBadanJAVA, txtTinggibadanJAVA; //Deklarasi object bernama txtBeratBadan dan txtTinggiBadan yang merupakan EditText
    TextView txtStatusBadanJAVA; //Deklarasi object bernama txtStatusBadan yang merupakan TextView
    Button btnCekBMIJAVA, btnClearJAVA; //Deklarasi object bernama btnCekBMI yang merupakan Button

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtBeratBadanJAVA = findViewById(R.id.txtBeratBadanXML); //Menyambungkan elemen dengan id txtBeratBadan yang ada di activity_main.xml kesini
        txtTinggibadanJAVA = findViewById(R.id.txtTinggiBadanXML); //Menyambungkan elemen dengan id txtTinggiBadan yang ada di activity_main.xml kesini
        txtStatusBadanJAVA = findViewById(R.id.txtStatusBadanXML); //Menyambungkan elemen dengan id txtStatusBadan yang ada di activity_main.xml kesini
        btnCekBMIJAVA = findViewById(R.id.btnCekBMIXML); //Menyambungkan elemen dengan id btnCekBMI yang ada di activity_main.xml kesini

        //btnCekBMI.setOnClickListener dibawah ini maksudnya adalah untuk me-listen (mengamati) btnCekBMI apakah ada click, apabila ada click, maka jalankan perintah didalamnya
        btnCekBMIJAVA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String stringBeratBadan = txtBeratBadanJAVA.getText().toString(); //Mengambil value yang ada di EditText txtBeratBadan dan dimasukan ke variabel stringBeratBadan
                String stringTinggiBadan = txtTinggibadanJAVA.getText().toString(); //Mengambil value yang ada di EditText txtTinggiBadan dan dimasukan ke variabel stringTinggiBadan

                if (stringBeratBadan.isEmpty() || stringTinggiBadan.isEmpty()) {
                    txtStatusBadanJAVA.setText("Harap isi semua data");
                    return;
                }

                //Pada 2 baris code di atas, hasil yang didapatkan dari EditText adalah berbentuk STRING (defaultnya memang string)
                //Sedangkan yang kita butuhkan adalah berbentuk double, maka kita convert dulu 2 string tersebut ke tipe data double
                double beratBadan = Double.parseDouble(stringBeratBadan);
                double tinggiBadan = Double.parseDouble(stringTinggiBadan);

                String statusBadan = hitungBMI.hitungBMI(beratBadan, tinggiBadan); //Mengeksekusi method hitungBMI yang ada di class HitungBMI
                txtStatusBadanJAVA.setText(statusBadan); //men-set tulisan yang ada di TextView sesuai dengan hasil dari perhitungan BMI
            }
        });

        btnClearJAVA = findViewById(R.id.btnClearXML);
        btnClearJAVA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtBeratBadanJAVA.setText("");
                txtTinggibadanJAVA.setText("");
                txtStatusBadanJAVA.setText("");
            }
        });
    }
}