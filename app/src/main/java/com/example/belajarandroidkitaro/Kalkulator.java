package com.example.belajarandroidkitaro;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Kalkulator extends AppCompatActivity {

    EditText edAngka1;
    EditText edAngka2;
    Button btnTambah;
    Button btnKali;
    Button btnKurang;
    Button btnBagi;
    TextView txtHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_kalkulator);
        edAngka1 = (EditText) findViewById(R.id.edAngka1);
        edAngka2 = (EditText) findViewById(R.id.edAngka2);
        btnTambah = (Button) findViewById(R.id.btnTambah);
        btnKali = (Button) findViewById(R.id.btnKali);
        btnKurang = (Button) findViewById(R.id.btnKurang);
        btnBagi = (Button) findViewById(R.id.btnBagi);
        txtHasil = (TextView) findViewById(R.id.txtHasil);
        btnTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int angka1 = Integer.parseInt(edAngka1.getText().toString());
                int angka2 = Integer.parseInt(edAngka2.getText().toString());
                int hasil = angka1 + angka2;
                txtHasil.setText("Hasil :" + hasil);
            }
        });
        btnKali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int angka1 = Integer.parseInt(edAngka1.getText().toString());
                int angka2 = Integer.parseInt(edAngka2.getText().toString());
                int hasil = angka1 * angka2;
                txtHasil.setText("Hasil :" + hasil);
            }
        });
        btnKurang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int angka1 = Integer.parseInt(edAngka1.getText().toString());
                int angka2 = Integer.parseInt(edAngka2.getText().toString());
                int hasil = angka1 - angka2;
                txtHasil.setText("Hasil :" + hasil);
            }
        });
        btnBagi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double angka1 = Double.parseDouble(edAngka1.getText().toString());
                double angka2 = Double.parseDouble(edAngka2.getText().toString());

                double hasil = angka1 / angka2;

                txtHasil.setText(String.format("Hasil : %.2f", hasil));

            }
        });
    }
}