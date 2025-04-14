package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ActivityType;

public class Activity {

  private String activityName;
  private ActivityType activityType;
  
  private String operatorId;

  public Activity(String activityName, ActivityType activityType, String operatorId) {
    this.activityName = activityName;
    this.activityType = activityType;
    this.operatorId = operatorId;
  }

  public String getActivityName() {
    return activityName;
  }

  public ActivityType getActivityType() {
    return activityType;
  }

  public String getOperatorId() {
    return operatorId;
  }

}
