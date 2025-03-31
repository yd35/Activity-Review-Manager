package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.Location;

public class Operator {

  private String name;
  private String location;
  private String operatorId;

  public Operator(String name, String location, String operatorId) {
    this.name = name;
    this.location = location;
    this.operatorId = operatorId;
  }

  public String getName() {
    return name;
  }

  public String getLocation() {
    return location;
  }
  
  public String getFullLocation() {
    Location locationFound = Location.fromString(location);
    String fullLocation = locationFound.getFullName();
    return fullLocation;
  }

  public String getOperatorId() {
    return operatorId;
  }

}
