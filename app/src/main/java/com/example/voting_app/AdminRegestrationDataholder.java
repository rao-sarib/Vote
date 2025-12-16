package com.example.voting_app;

public class AdminRegestrationDataholder {
    String Adminnamest,Adminemailst,Adminnumberst,Adminpasswordst;

    public AdminRegestrationDataholder(String adminnamest, String adminemailst, String adminnumberst, String adminpasswordst) {
        Adminnamest = adminnamest;
        Adminemailst = adminemailst;
        Adminnumberst = adminnumberst;
        Adminpasswordst = adminpasswordst;
    }

    public String getAdminnamest() {
        return Adminnamest;
    }

    public void setAdminnamest(String adminnamest) {
        Adminnamest = adminnamest;
    }

    public String getAdminemailst() {
        return Adminemailst;
    }

    public void setAdminemailst(String adminemailst) {
        Adminemailst = adminemailst;
    }

    public String getAdminnumberst() {
        return Adminnumberst;
    }

    public void setAdminnumberst(String adminnumberst) {
        Adminnumberst = adminnumberst;
    }

    public String getAdminpasswordst() {
        return Adminpasswordst;
    }

    public void setAdminpasswordst(String adminpasswordst) {
        Adminpasswordst = adminpasswordst;
    }
}
