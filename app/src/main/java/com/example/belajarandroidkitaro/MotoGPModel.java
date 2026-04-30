package com.example.belajarandroidkitaro;

public class MotoGPModel {

    private String driverName;
    private String backNumber;
    private String teamName;
    private int imageUser;

    public MotoGPModel(String driverName, String backNumber, String teamName, int imageUser) {
        this.driverName = driverName;
        this.backNumber = backNumber;
        this.teamName = teamName;
        this.imageUser = imageUser;
    }

    public String getDriverName() {
        return driverName;
    }

    public String getBackNumber() {
        return backNumber;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getImageUser() {
        return imageUser;
    }
}