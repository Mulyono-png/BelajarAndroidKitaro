package com.example.belajarandroidkitaro;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;

import java.util.ArrayList;

public class MotoGPTeam extends AppCompatActivity {

    RecyclerView rvMotoGp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_moto_gp_team);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rvMotoGp = findViewById(R.id.rvMotoGP);

        ArrayList<MotoGPModel> ListDataMotoGP = new ArrayList<>();

        MotoGPModel Driver1 = new MotoGPModel("Alex Marquez", "73", "Gresini Racing MotoGP", R.drawable.alex);
        MotoGPModel Driver2 = new MotoGPModel("Marco Bezzecchi", "72", "Aprilia Racing", R.drawable.bazzecchi);
        MotoGPModel Driver3 = new MotoGPModel("Marc Marquez", "93", "Ducati Lenovo Team", R.drawable.marc);
        MotoGPModel Driver4 = new MotoGPModel("Fabio Di Giannantonio", "49", "Pertamina Enduro VR46 Racing Team", R.drawable.giannantonio);
        MotoGPModel Driver5 = new MotoGPModel("Francesco Bagnaia", "63", "Ducati Lenovo Team", R.drawable.bagnaia);
        MotoGPModel Driver6 = new MotoGPModel("Franco Morbidelli", "21", "Pertamina Enduro VR46 Racing Team", R.drawable.morbidelli);
        MotoGPModel Driver7 = new MotoGPModel("Fermin Aldeguer", "54", "Gresini Racing MotoGP", R.drawable.aldeguer);
        MotoGPModel Driver8 = new MotoGPModel("Jorge Martin", "89", "Aprilia Racing", R.drawable.martin);
        MotoGPModel Driver9 = new MotoGPModel("Fabio Quartararo", "20", "Monster Energy Yamaha MotoGP", R.drawable.quartararo);
        MotoGPModel Driver10 = new MotoGPModel("Alex Rins", "42", "Monster Energy Yamaha MotoGP", R.drawable.rins);
        MotoGPModel Driver11 = new MotoGPModel("Toprak Razgatlioglu", "7", "Prima Pramac Yamaha", R.drawable.razgatlioglu);
        MotoGPModel Driver12 = new MotoGPModel("Miguel Oliveira", "88", "Prima Pramac Yamaha", R.drawable.grid2026);
        MotoGPModel Driver13 = new MotoGPModel("Pedro Acosta", "31", "Red Bull KTM Factory Racing", R.drawable.acosta);
        MotoGPModel Driver14 = new MotoGPModel("Brad Binder", "33", "Red Bull KTM Factory Racing", R.drawable.grid2026);
        MotoGPModel Driver15 = new MotoGPModel("Maverick Vinales", "12", "Red Bull KTM Tech3", R.drawable.vinales);
        MotoGPModel Driver16 = new MotoGPModel("Jack Miller", "43", "Red Bull KTM Tech3", R.drawable.miller);
        MotoGPModel Driver17 = new MotoGPModel("Raul Fernandez", "25", "Trackhouse Racing", R.drawable.fernandez);
        MotoGPModel Driver18 = new MotoGPModel("Ai Ogura", "79", "Trackhouse Racing", R.drawable.ogura);
        MotoGPModel Driver19 = new MotoGPModel("Luca Marini", "10", "Repsol Honda Team", R.drawable.marini);
        MotoGPModel Driver20 = new MotoGPModel("Joan Mir", "36", "Repsol Honda Team", R.drawable.mir);
        MotoGPModel Driver21 = new MotoGPModel("Johann Zarco", "5", "LCR Honda Castrol", R.drawable.zarco);
        MotoGPModel Driver22 = new MotoGPModel("Takaaki Nakagami", "30", "LCR Honda Idemitsu", R.drawable.grid2026);

        ListDataMotoGP.add(Driver1);
        ListDataMotoGP.add(Driver2);
        ListDataMotoGP.add(Driver3);
        ListDataMotoGP.add(Driver4);
        ListDataMotoGP.add(Driver5);
        ListDataMotoGP.add(Driver6);
        ListDataMotoGP.add(Driver7);
        ListDataMotoGP.add(Driver8);
        ListDataMotoGP.add(Driver9);
        ListDataMotoGP.add(Driver10);
        ListDataMotoGP.add(Driver11);
        ListDataMotoGP.add(Driver12);
        ListDataMotoGP.add(Driver13);
        ListDataMotoGP.add(Driver14);
        ListDataMotoGP.add(Driver15);
        ListDataMotoGP.add(Driver16);
        ListDataMotoGP.add(Driver17);
        ListDataMotoGP.add(Driver18);
        ListDataMotoGP.add(Driver19);
        ListDataMotoGP.add(Driver20);
        ListDataMotoGP.add(Driver21);
        ListDataMotoGP.add(Driver22);

        AdapterMotoGPTeam adapter = new AdapterMotoGPTeam(ListDataMotoGP, new AdapterMotoGPTeam.OnItemClickListener() {
            @Override
            public void onItemClick(MotoGPModel data) {
                Intent intent = new Intent(MotoGPTeam.this, DetailListDriver.class);
                intent.putExtra("nama", data.getDriverName());
                intent.putExtra("team", data.getTeamName());
                intent.putExtra("nomor", data.getBackNumber());
                intent.putExtra("image", data.getImageUser());
                startActivity(intent);
            }
        });

        rvMotoGp.setLayoutManager(new LinearLayoutManager(this));
        rvMotoGp.setAdapter(adapter);


    }
}