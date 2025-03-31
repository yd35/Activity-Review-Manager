package nz.ac.auckland.se281;

import java.util.ArrayList;

import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {

  // List of operators moved to the class level to be accessible in all methods
  private ArrayList<Operator> operators = new ArrayList<>();

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}

  public void searchOperators(String keyword) {
    // TODO implement
    
    // Total number of operators
    int count = operators.size();

    if (count == 0) {
      MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
    } else if (count == 1) {
      MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
      for (Operator op : operators) {
        MessageCli.OPERATOR_ENTRY.printMessage(op.getName(), op.getOperatorID(), op.getFullLocation());
      }
    } else {
      MessageCli.OPERATORS_FOUND.printMessage("are", String.valueOf(count), "s", ":");
      for (Operator op : operators) {
        MessageCli.OPERATOR_ENTRY.printMessage(op.getName(), op.getOperatorID(), op.getFullLocation());
      }
    }
  }

  public void createOperator(String operatorName, String location) {
    // TODO implement

    Location locationFound = Location.fromString(location);
    String locationAsString = locationFound.getFullName();
    String abbreviatedLocation = locationFound.getLocationAbbreviation();

    String operatorInitials = "";
    String words[] = operatorName.split(" ");

    // Checking if a duplicate operator exists
    for (Operator op : operators) {
      if (op.getName().equals(operatorName) && op.getLocation().equals(abbreviatedLocation)) {
        MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.printMessage(operatorName, op.getFullLocation());
        return;
      }
    }

    // Loop through the operator name appending the first letter to operatorInitials
    for (String word : words) {
      operatorInitials += word.charAt(0);
    }

    int count = 1;
    // Loop through the operators to check if the operator already exists
    for (Operator op : operators) {
      if (op.getLocation().equals(abbreviatedLocation)) {
        count++;
      }
    }

    // Creating/concatenating the operatorID
    String operatorID = operatorInitials + "-" + abbreviatedLocation + "-" + String.format("%03d", count);

    // Creating and adding a new operator to the class level arraylist: operators
    Operator operator = new Operator(operatorName, abbreviatedLocation, operatorID);
    operators.add(operator);

    MessageCli.OPERATOR_CREATED.printMessage(operatorName, operatorID, locationAsString);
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
