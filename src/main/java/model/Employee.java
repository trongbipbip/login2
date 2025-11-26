package model;

public class Employee {
    private int id;
    private int tblMemberId;
    private int tblPhongBanId;
    private String bankAccount;
    private int baseSalary;

    public Employee(){}

    // getters / setters...
    public int getId(){ return id; }
    public void setId(int id){ this.id = id; }

    public int getTblMemberId(){ return tblMemberId; }
    public void setTblMemberId(int tblMemberId){ this.tblMemberId = tblMemberId; }

    public int getTblPhongBanId(){ return tblPhongBanId; }
    public void setTblPhongBanId(int tblPhongBanId){ this.tblPhongBanId = tblPhongBanId; }

    public String getBankAccount(){ return bankAccount; }
    public void setBankAccount(String bankAccount){ this.bankAccount = bankAccount; }

    public int getBaseSalary(){ return baseSalary; }
    public void setBaseSalary(int baseSalary){ this.baseSalary = baseSalary; }
}
