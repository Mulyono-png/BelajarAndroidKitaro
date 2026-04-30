package com.example.belajarandroidkitaro;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdapterMotoGPTeam extends RecyclerView.Adapter<AdapterMotoGPTeam.ViewHolder> {

    private List<MotoGPModel> driverList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(MotoGPModel data);
    }

    public AdapterMotoGPTeam(List<MotoGPModel> driverList, OnItemClickListener listener) {
        this.driverList = driverList;
        this.listener = listener;
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView valueNama, valueNumber, valueTeam;
        ImageView imgDriver;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            valueNama = itemView.findViewById(R.id.valueNama);
            valueNumber = itemView.findViewById(R.id.valueNumber);
            valueTeam = itemView.findViewById(R.id.valueTeam);
            imgDriver = itemView.findViewById(R.id.imgDriver);
        }
    }

    @NonNull
    @Override
    public AdapterMotoGPTeam.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_motogp_team_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterMotoGPTeam.ViewHolder holder, int position) {

        MotoGPModel data = driverList.get(position);

        holder.valueNama.setText(": " + data.getDriverName());
        holder.valueNumber.setText(": " + data.getBackNumber());
        holder.valueTeam.setText(": " + data.getTeamName());
        holder.imgDriver.setImageResource(data.getImageUser());

        holder.imgDriver.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(data);
            }
        });
    }

    @Override
    public int getItemCount() {
        return driverList == null ? 0 : driverList.size();
    }
}