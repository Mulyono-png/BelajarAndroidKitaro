package com.example.belajarandroidkitaro;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ComfirmRegister extends AppCompatActivity {

    TextView tvUsername, tvEmail, tvPassword, tvWa, tvAlamat;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comfirm_register);

        tvUsername = findViewById(R.id.tvUsername);
        tvEmail = findViewById(R.id.tvEmail);
        tvPassword = findViewById(R.id.tvPassword);
        tvWa = findViewById(R.id.tvWa);
        tvAlamat = findViewById(R.id.tvAlamat);

        String username = getIntent().getStringExtra("username");
        String email = getIntent().getStringExtra("email");
        String password = getIntent().getStringExtra("password");
        String wa = getIntent().getStringExtra("wa");
        String alamat = getIntent().getStringExtra("alamat");

        tvUsername.setText(username);
        tvEmail.setText(email);
        tvPassword.setText(password);
        tvWa.setText(wa);
        tvAlamat.setText(alamat);


    };

}