package com.crestifer.fragpagertwo;

public class FragCaller {
    int userbg;

    String username,userno;

    public FragCaller(int userbg, String username, String userno){
        this.userbg=userbg;
        this.username=username;
        this.userno=userno;
    }

    public int getUserbg() {
        return userbg;
    }

    public void setUserbg(int userbg) {
        this.userbg = userbg;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUserno() {
        return userno;
    }

    public void setUserno(String userno) {
        this.userno = userno;
    }

}
