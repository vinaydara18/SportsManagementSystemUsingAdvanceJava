package com.codegnan.model;

public class Player {

    private int pid;
    private String pname;
    private int page;
    private String pteam;

    public Player() {}

    public Player(int pid, String pname, int page, String pteam) {
        this.pid = pid;
        this.pname = pname;
        this.page = page;
        this.pteam = pteam;
    }

    public int getPid() {
        return pid;
    }
    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getPname() {
        return pname;
    }
    public void setPname(String pname) {
        this.pname = pname;
    }

    public int getPage() {
        return page;
    }
    public void setPage(int page) {
        this.page = page;
    }

    public String getPteam() {
        return pteam;
    }
    public void setPteam(String pteam) {
        this.pteam = pteam;
    }
}
