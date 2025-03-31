package nz.ac.auckland.se281;

public class Operator {

  private String name;
  private String location;
  private String operatorID;

  public Operator(String name, String location, String operatorID) {
    this.name = name;
    this.location = location;
    this.operatorID = operatorID;
  }

  public String getName() {
    return name;
  }

  public String getLocation() {
    return location;
  }
  
  public String getOperatorID() {
    return operatorID;
  }

}
