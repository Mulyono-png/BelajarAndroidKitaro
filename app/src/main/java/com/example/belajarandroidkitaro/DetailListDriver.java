package com.example.belajarandroidkitaro;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailListDriver extends AppCompatActivity {

    TextView tvNama, tvTeam, tvNomor;
    ImageView imgDriver;
    Button btnClose;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_list_driver);

        tvNama = findViewById(R.id.tvNama);
        tvTeam = findViewById(R.id.tvTeam);
        tvNomor = findViewById(R.id.tvNomor);
        imgDriver = findViewById(R.id.imgDriver);
        btnClose = findViewById(R.id.btnClose);

        String nama = getIntent().getStringExtra("nama");
        String team = getIntent().getStringExtra("team");
        String nomor = getIntent().getStringExtra("nomor");
        int image = getIntent().getIntExtra("image", 0);

        tvNama.setText(nama);
        tvTeam.setText(team);
        tvNomor.setText(nomor);
        imgDriver.setImageResource(image);

        btnClose.setOnClickListener(v -> finish());
    }
}