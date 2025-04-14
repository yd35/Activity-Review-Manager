package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ActivityType;

public class Activity extends Operator {

  private String activityName;
  private ActivityType activityType; 
  
  public Activity(String stringLoc, String threeDigitNum, String activityName, ActivityType activityType) {
    super(stringLoc, threeDigitNum);
    this.activityName = activityName;
    this.activityType = activityType;
  }

}
