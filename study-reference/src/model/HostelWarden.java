package model;
public class HostelWarden extends Staff {
 public HostelWarden(String id,String name,String email){super(id,name,email);}
 @Override public String performDuty(){return getName()+": Check occupancy and review complaints";}
}
