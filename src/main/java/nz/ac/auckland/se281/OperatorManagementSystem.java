package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}

  public void searchOperators(String keyword) {
    // TODO implement
    if (keyword.equals("*")) {
      MessageCli.CUSTOM.printMessage("There are no matching operators found.");
    } else {
      MessageCli.CUSTOM.printMessage("error");
    }

  }

  public void createOperator(String operatorName, String location) {
    // TODO implement
    Location locationFound = Location.fromString(location);
    String locationAsString = locationFound.getFullName();

    String operatorInitials = "";
    String words[] = operatorName.split(" ");

    // Loop through the operator name appending the first letter to operatorInitials
    for (String word : words) {
      operatorInitials += word.charAt(0);
    }

    MessageCli.OPERATOR_CREATED.printMessage(operatorName, operatorInitials, locationAsString);
  }

  public void viewActivities(String operatorId) {
    // TODO implement
  }

  public void createActivity(String activityName, String activityType, String operatorId) {
    // TODO implement
  }

  public void searchActivities(String keyword) {
    // TODO implement
  }

  public void addPublicReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addPrivateReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addExpertReview(String activityId, String[] options) {
    // TODO implement
  }

  public void displayReviews(String activityId) {
    // TODO implement
  }

  public void endorseReview(String reviewId) {
    // TODO implement
  }

  public void resolveReview(String reviewId, String response) {
    // TODO implement
  }

  public void uploadReviewImage(String reviewId, String imageName) {
    // TODO implement
  }

  public void displayTopActivities() {
    // TODO implement
  }
}
