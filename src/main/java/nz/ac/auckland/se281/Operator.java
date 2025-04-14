package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.Location;

public class Operator {

  private String name;
  private String abbreviatedStringLocation;
  private String threeDigitNumber;
  
  private String operatorId;

  private Location location;

  public Operator(String stringLoc, String threeDigitNum) {
    this.abbreviatedStringLocation = stringLoc;
    this.threeDigitNumber = threeDigitNum;
    this.operatorId = this.getOperatorInitials() + "-" + abbreviatedStringLocation + "-" + threeDigitNumber;
  }

  public Operator(String name, String stringLoc, String threeDigitNum, Location location) {
    this.name = name;
    this.abbreviatedStringLocation = stringLoc;
    this.threeDigitNumber = threeDigitNum;
    this.location = location;
    this.operatorId = this.getOperatorInitials() + "-" + abbreviatedStringLocation + "-" + threeDigitNumber;
  }

  public String getName() {
    return name;
  }

  public String getAbbreviatedStringLocation() {
    return abbreviatedStringLocation;
  }
  
  public String getFullStringLocation() {
    return location.getFullName();
  }

  public String getOperatorId() {
    return operatorId;
  }

  public Location getLocation() {
    return location;
  }

  private String getOperatorInitials() {
    String operatorInitials = "";
    String words[] = name.split(" ");

    // Loop through the operator name appending the first letter to operatorInitials
    for (String word : words) {
      operatorInitials += word.charAt(0);
    }

    return operatorInitials;
  }

}
