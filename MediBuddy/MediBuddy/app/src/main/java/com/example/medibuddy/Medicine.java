package com.example.medibuddy;

import java.io.Serializable;

public class Medicine implements Serializable {
    private String name;
    private String dosage;
    private String time;
    private String disease;
    private int hour;
    private int minute;

    // Default constructor required for Gson
    public Medicine() {}

    public Medicine(String name, String dosage, int hour, int minute, String disease) {
        this.name = name;
        this.dosage = dosage;
        this.hour = hour;
        this.minute = minute;
        this.disease = disease;
        this.time = String.format("%02d:%02d", hour, minute);
    }

    // Getters and Setters
    public String getName() { return name; }
    public String getDosage() { return dosage; }
    public String getTime() { return time; }
    public String getDisease() { return disease; }
    public int getHour() { return hour; }
    public int getMinute() { return minute; }

    public void setName(String name) { this.name = name; }
    public void setDosage(String dosage) { this.dosage = dosage; }
    public void setTime(String time) { this.time = time; }
    public void setDisease(String disease) { this.disease = disease; }
    public void setHour(int hour) {
        this.hour = hour;
        this.time = String.format("%02d:%02d", hour, this.minute);
    }
    public void setMinute(int minute) {
        this.minute = minute;
        this.time = String.format("%02d:%02d", this.hour, minute);
    }

    @Override
    public String toString() {
        return name + " - " + dosage + " at " + time + " for " + disease;
    }
}