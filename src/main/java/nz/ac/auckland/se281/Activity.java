package nz.ac.auckland.se281;

import java.util.ArrayList;

import nz.ac.auckland.se281.Types.ActivityType;

public class Activity {

  private ArrayList<Review> reviews = new ArrayList<>();

  private String activityName;
  private ActivityType activityType;
  
  private String operatorId;
  private String activityId;

  public Activity(String activityName, ActivityType activityType, String operatorId, String activityNumber) {
    this.activityName = activityName;
    this.activityType = activityType;
    this.operatorId = operatorId;
    
    this.activityId = operatorId + "-" + activityNumber;
  }

  public String getActivityName() {
    return activityName;
  }

  public ActivityType getActivityType() {
    return activityType;
  }

  public String getStringActivityType() {
    return activityType.getName();
  }

  public String getOperatorId() {
    return operatorId;
  }

  public String getActivityId() {
    return activityId;
  }

}
