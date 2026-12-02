package model;
public class HostelAdministrator extends Staff {
 public HostelAdministrator(String id,String name,String email){super(id,name,email);}
 @Override public String performDuty(){return getName()+": Register students and allocate rooms";}
}
