package com.example.voting_app;

public class AddoneDataholder {
    String Candidate1,Party1;

    public AddoneDataholder(String candidate1, String party1) {
        Candidate1 = candidate1;
        Party1 = party1;
    }

    public String getCandidate1() {
        return Candidate1;
    }

    public void setCandidate1(String candidate1) {
        Candidate1 = candidate1;
    }

    public String getParty1() {
        return Party1;
    }

    public void setParty1(String party1) {
        Party1 = party1;
    }
}
