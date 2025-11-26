package model;
import java.sql.Date;

public class Member {
    private int id;
    private String username;
    private String password;
    private String name;
    private Date birth;
    private String email;

    public Member(){}

    // getters / setters
    public int getId(){ return id; }
    public void setId(int id){ this.id = id; }

    public String getUsername(){ return username; }
    public void setUsername(String username){ this.username = username; }

    public String getPassword(){ return password; }
    public void setPassword(String password){ this.password = password; }

    public String getName(){ return name; }
    public void setName(String name){ this.name = name; }

    public Date getBirth(){ return birth; }
    public void setBirth(Date birth){ this.birth = birth; }

    public String getEmail(){ return email; }
    public void setEmail(String email){ this.email = email; }
}
