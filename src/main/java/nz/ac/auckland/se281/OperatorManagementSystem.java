package nz.ac.auckland.se281;

import java.util.ArrayList;
import nz.ac.auckland.se281.Types.ActivityType;
import nz.ac.auckland.se281.Types.Location;
import nz.ac.auckland.se281.Types.ReviewType;

public class OperatorManagementSystem {

  // List of operators moved to the class level to be accessible in all methods
  private ArrayList<Operator> operators = new ArrayList<>();

  // Global list of activities
  private ArrayList<Activity> allActivities = new ArrayList<>();

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}

  public void searchOperators(String keyword) {
    // Trim and normalise the keyword
    keyword = keyword.toLowerCase().trim();

    // Create a searchAll variable
    // (this might be overkill but I want to keep the code readable)
    boolean searchAll = false;

    // Set searchAll to true if the keyword is "*"
    if (keyword.equals("*")) {
      searchAll = true;
    }

    // ArrayList that contains all operators that match the keyword
    ArrayList<Operator> matchingOperators = new ArrayList<>();

    // Check if each operator in the list of operators has a name, location,
    // Or abbreviated location, that matches the keyword
    for (Operator op : operators) {
      String name = op.getName().toLowerCase();
      String fullLocation = op.getFullStringLocation().toLowerCase();
      String abbreviatedLocation = op.getAbbreviatedStringLocation().toLowerCase();

      // If a match is found, add that operator to the matchingOperators list
      if (name.contains(keyword)
          || fullLocation.contains(keyword)
          || abbreviatedLocation.contains(keyword)) {
        matchingOperators.add(op);
      }
    }

    // Total number of operators
    int count = operators.size();
    // Total number of matching operators
    int matchingCount = matchingOperators.size();

    // Variables to use depending on the scenario
    int numberOfOperatorsFound;
    ArrayList<Operator> listOfOperatorsToSearch;

    if (searchAll) {
      numberOfOperatorsFound = count;
      listOfOperatorsToSearch = operators;
    } else {
      numberOfOperatorsFound = matchingCount;
      listOfOperatorsToSearch = matchingOperators;
    }

    // Depending on the number of operators matched, output the respective message(s)
    if (numberOfOperatorsFound == 0) {
      MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
    } else if (numberOfOperatorsFound == 1) {
      MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
      for (Operator op : listOfOperatorsToSearch) {
        MessageCli.OPERATOR_ENTRY.printMessage(
            op.getName(), op.getOperatorId(), op.getFullStringLocation());
      }
    } else {
      MessageCli.OPERATORS_FOUND.printMessage(
          "are", String.valueOf(numberOfOperatorsFound), "s", ":");
      for (Operator op : listOfOperatorsToSearch) {
        MessageCli.OPERATOR_ENTRY.printMessage(
            op.getName(), op.getOperatorId(), op.getFullStringLocation());
      }
    }
  }

  public void createOperator(String operatorName, String location) {
    // Location of the operator created stored as type Location
    Location locationFound = Location.fromString(location);

    // Remove trailing whitespaces from the given operator name
    operatorName = operatorName.trim();

    // Error handling for null or invalid inputs
    if (operatorName.length() < 3) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.printMessage(operatorName);
      return;
    } else if (locationFound == null) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_LOCATION.printMessage(location);
      return;
    }

    // Getting the full and abbreviated form of the locationFound
    String fullStringLocation = locationFound.getFullName();
    String abbreviatedStringLocation = locationFound.getLocationAbbreviation();

    // Check if a duplicate operator exists
    for (Operator op : operators) {
      if (op.getName().equals(operatorName)
          && op.getAbbreviatedStringLocation().equals(abbreviatedStringLocation)) {
        MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.printMessage(
            operatorName, op.getFullStringLocation());
        return;
      }
    }

    int count = 1;
    // Loop through the operators to check if an operator already exists,
    // in the given location. If it does, increment count (aka opNumber)
    for (Operator op : operators) {
      if (op.getLocation().equals(locationFound)) {
        count++;
      }
    }

    // Used for operatorId
    String threeDigitNumber = String.format("%03d", count);

    // Creating and adding a new operator to the class level arraylist: operators
    Operator operator =
        new Operator(operatorName, abbreviatedStringLocation, threeDigitNumber, locationFound);
    operators.add(operator);

    String operatorId = operator.getOperatorId();

    MessageCli.OPERATOR_CREATED.printMessage(operatorName, operatorId, fullStringLocation);
  }

  // CUSTOM METHOD getOperator returns an operator, given an opId.
  // If the opId is invalid, it returns null
  public Operator getOperator(String operatorId) {
    // Search the list of operators for the operator with the matching opId
    for (Operator op : operators) {
      String opId = op.getOperatorId();
      if (opId.equals(operatorId)) {
        return op;
      }
    }
    return null;
  }

  public void viewActivities(String operatorId) {
    // Getting the operator we are working with
    Operator operatorToUse = getOperator(operatorId);

    // If the operatorId does not exist in the list of operators, print the appropriate error
    // message
    if (operatorToUse == null) {
      MessageCli.OPERATOR_NOT_FOUND.printMessage(operatorId);
      return;
    }

    // Get the number of activities the operator has
    int numberOfActivities = operatorToUse.getActivities().size();

    // Depending on the number of activities the operator has, output the respective message(s)
    if (numberOfActivities == 0) {
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
    } else if (numberOfActivities == 1) {
      MessageCli.ACTIVITIES_FOUND.printMessage("is", "1", "y", ":");
      for (Activity act : operatorToUse.getActivities()) {
        MessageCli.ACTIVITY_ENTRY.printMessage(
            act.getActivityName(),
            act.getActivityId(),
            act.getStringActivityType(),
            operatorToUse.getName());
      }
    } else {
      MessageCli.ACTIVITIES_FOUND.printMessage(
          "are", String.valueOf(numberOfActivities), "ies", ":");
      for (Activity act : operatorToUse.getActivities()) {
        MessageCli.ACTIVITY_ENTRY.printMessage(
            act.getActivityName(),
            act.getActivityId(),
            act.getStringActivityType(),
            operatorToUse.getName());
      }
    }
  }

  public void createActivity(String activityName, String activityType, String operatorId) {
    Operator operatorToUse = getOperator(operatorId);

    // Remove trailing whitespaces from the given activity name
    activityName = activityName.trim();

    // Error handling for invalid inputs
    if (operatorToUse == null) {
      MessageCli.ACTIVITY_NOT_CREATED_INVALID_OPERATOR_ID.printMessage(operatorId);
      return;
    } else if (activityName.length() < 3) {
      MessageCli.ACTIVITY_NOT_CREATED_INVALID_ACTIVITY_NAME.printMessage(activityName);
      return;
    }

    // Type of activity is stored as type 'ActivityType'
    ActivityType activityFound = ActivityType.fromString(activityType);

    // Converting the activity type to string so it can be printed correctly
    String stringActivityType = activityFound.getName();

    // Activity number
    int count = operatorToUse.getActivities().size() + 1;

    // Used for activity id
    String activityNumber = String.format("%03d", count);

    // Creating a new activity to add to the list of activities for 'this' operator
    Activity activityToAdd = new Activity(activityName, activityFound, operatorId, activityNumber);
    operatorToUse.addActivity(activityToAdd);

    // Adding the activity to the list of 'all activities'
    allActivities.add(activityToAdd);

    String activityId = activityToAdd.getActivityId();

    MessageCli.ACTIVITY_CREATED.printMessage(
        activityName, activityId, stringActivityType, operatorToUse.getName());
  }

  public void searchActivities(String keyword) {
    // Trim and normalise the keyword
    keyword = keyword.toLowerCase().trim();

    // Create a searchAll variable
    // (this might be overkill but I want to keep the code readable)
    boolean searchAll = false;

    // Set searchAll to true if the keyword is "*"
    if (keyword.equals("*")) {
      searchAll = true;
    }

    // ArrayList that contains all activities that match the keyword
    ArrayList<Activity> matchingActivities = new ArrayList<>();

    // Check if each operator in the list of operators has a
    // operator location (maori, english, or abbrev), that matches the keyword
    for (Operator op : operators) {
      String fullLocation = op.getFullStringLocation().toLowerCase();
      String abbreviatedLocation = op.getAbbreviatedStringLocation().toLowerCase();

      // If a match is found, add the operators activities
      // to the matchingActivities list
      if (fullLocation.contains(keyword) || abbreviatedLocation.contains(keyword)) {
        matchingActivities.addAll(op.getActivities());
      }
    }

    // Check if each activity in the list of activities has a name or activityType
    // that matches the keyword
    for (Activity act : allActivities) {
      String name = act.getActivityName().toLowerCase();
      String activityType = act.getStringActivityType().toLowerCase();

      // If a match is found, add that activity to the matchingActivities list
      if (name.contains(keyword) || activityType.contains(keyword)) {
        matchingActivities.add(act);
      }
    }

    // Total number of activities
    int count = allActivities.size();
    // Total number of matching activities
    int matchingCount = matchingActivities.size();

    // Variables to use depending on the scenario
    int numberOfActivitiesFound;
    ArrayList<Activity> listOfActivitiesToSearch;

    if (searchAll) {
      numberOfActivitiesFound = count;
      listOfActivitiesToSearch = allActivities;
    } else {
      numberOfActivitiesFound = matchingCount;
      listOfActivitiesToSearch = matchingActivities;
    }

    // Depending on the number of activities matched, output the respective message(s)
    if (numberOfActivitiesFound == 0) {
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
    } else if (numberOfActivitiesFound == 1) {
      MessageCli.ACTIVITIES_FOUND.printMessage("is", "1", "y", ":");
      for (Activity act : listOfActivitiesToSearch) {
        Operator op = getOperator(act.getOperatorId());
        MessageCli.ACTIVITY_ENTRY.printMessage(
            act.getActivityName(), act.getActivityId(), act.getStringActivityType(), op.getName());
      }
    } else {
      MessageCli.ACTIVITIES_FOUND.printMessage(
          "are", String.valueOf(numberOfActivitiesFound), "ies", ":");
      for (Activity act : listOfActivitiesToSearch) {
        Operator op = getOperator(act.getOperatorId());
        MessageCli.ACTIVITY_ENTRY.printMessage(
            act.getActivityName(), act.getActivityId(), act.getStringActivityType(), op.getName());
      }
    }
  }

  // CUSTOM METHOD getActivity returns an activity, given an activityId.
  // If the activityId is invalid, it returns null
  public Activity getActivity(String activityId) {
    // Search the list of activities for the activity with the matching actId
    for (Activity act : allActivities) {
      String actId = act.getActivityId();
      if (actId.equals(activityId)) {
        return act;
      }
    }
    return null;
  }

  // CUSTOM METHOD addReview adds a review to the list of reviews for the given activityId.
  // If the activityId or reviewType is invalid, it returns null
  // Else returns the review that was added
  public Review addReview(
      String name, int rating, String text, String activityId, ReviewType reviewType) {
    // Getting the activity we are working with
    Activity activityToUse = getActivity(activityId);

    // If the activityId does not exist in the list of activities, print the appropriate error
    if (activityToUse == null) {
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return null;
    }

    String reviewNumber = String.valueOf(activityToUse.reviews.size() + 1);

    // Check if the review rating is valid (1-5)
    if (rating < 1) {
      rating = 1;
    } else if (rating > 5) {
      rating = 5;
    }

    Review reviewToAdd;
    // Creating a new review to add to the list of reviews for 'this' activity
    if (reviewType == ReviewType.PUBLIC) {
      reviewToAdd = new PublicReview(name, rating, text, activityId, reviewNumber);
    } else if (reviewType == ReviewType.PRIVATE) {
      reviewToAdd = new PrivateReview(name, rating, text, activityId, reviewNumber);
    } else if (reviewType == ReviewType.EXPERT) {
      reviewToAdd = new ExpertReview(name, rating, text, activityId, reviewNumber);
    } else {
      return null;
    }

    activityToUse.reviews.add(reviewToAdd);
    return reviewToAdd;
  }

  public void addPublicReview(String activityId, String[] options) {
    // Setting the reviewType
    ReviewType reviewType = ReviewType.PUBLIC;

    // Setting the reviewRating to an int
    int reviewRating = Integer.valueOf(options[2]);

    // Create a new review and cast it to type PublicReview
    PublicReview reviewToUse =
        (PublicReview) addReview(options[0], reviewRating, options[3], activityId, reviewType);

    // If the activity was not found or if there was any error creating the review, exit the command
    // NOTE: The error message is already taken care of and printed by addReview()
    if (reviewToUse == null) {
      return;
    }

    String isAnonymous = options[1];
    // Check if the review is anonymous or not
    if (isAnonymous.equals("y")) {
      reviewToUse.setAnonymous(true);
    } else if (isAnonymous.equals("n")) {
      reviewToUse.setAnonymous(false);
    }

    MessageCli.REVIEW_ADDED.printMessage(
        reviewType.getName(), reviewToUse.getReviewId(), getActivity(activityId).getActivityName());
  }

  public void addPrivateReview(String activityId, String[] options) {
    // Setting the reviewType
    ReviewType reviewType = ReviewType.PRIVATE;

    // Setting the reviewRating to an int
    int reviewRating = Integer.valueOf(options[2]);

    // Create a new review and cast it to type PrivateReview
    PrivateReview reviewToUse =
        (PrivateReview) addReview(options[0], reviewRating, options[3], activityId, reviewType);

    // If the activity was not found or if there was any error creating the review, exit the command
    // NOTE: The error message is already taken care of and printed by addReview()
    if (reviewToUse == null) {
      return;
    }

    // Setting and assigning the reviewer's email to the review
    String reviewerEmail = options[1];
    reviewToUse.setReviewerEmail(reviewerEmail);

    String followupRequested = options[4];
    // Check if the follow up email is needed or not
    if (followupRequested.equals("y")) {
      reviewToUse.setFollowupRequested(true);
    } else if (followupRequested.equals("n")) {
      reviewToUse.setFollowupRequested(false);
      ;
    }

    MessageCli.REVIEW_ADDED.printMessage(
        reviewType.getName(), reviewToUse.getReviewId(), getActivity(activityId).getActivityName());
  }

  public void addExpertReview(String activityId, String[] options) {
    // Setting the reviewType
    ReviewType reviewType = ReviewType.EXPERT;

    // Setting the reviewRating to an int
    int reviewRating = Integer.valueOf(options[1]);

    // Create a new review and cast it to type ExpertReview
    ExpertReview reviewToUse =
        (ExpertReview) addReview(options[0], reviewRating, options[2], activityId, reviewType);

    // If the activity was not found or if there was any error creating the review, exit the command
    // NOTE: The error message is already taken care of and printed by addReview()
    if (reviewToUse == null) {
      return;
    }

    String recommended = options[3];
    // Check if the review is recommended or not
    if (recommended.equals("y")) {
      reviewToUse.setRecommended(true);
    } else if (recommended.equals("n")) {
      reviewToUse.setRecommended(false);
    }

    MessageCli.REVIEW_ADDED.printMessage(
        reviewType.getName(), reviewToUse.getReviewId(), getActivity(activityId).getActivityName());
  }

  public void displayReviews(String activityId) {
    // Getting the activity we are working with
    Activity activityToUse = getActivity(activityId);

    // If the activityId does not exist in the list of activities, print the appropriate error
    if (activityToUse == null) {
      MessageCli.ACTIVITY_NOT_FOUND.printMessage(activityId);
      return;
    }

    // Get the number of reviews the activity has
    int numberOfReviews = activityToUse.reviews.size();

    // Depending on the number of reviews the activity has, output the respective message(s)
    if (numberOfReviews == 0) {
      MessageCli.REVIEWS_FOUND.printMessage("are", "no", "s", activityToUse.getActivityName());
    } else if (numberOfReviews == 1) {
      MessageCli.REVIEWS_FOUND.printMessage("is", "1", "", activityToUse.getActivityName());
      for (Review rev : activityToUse.reviews) {
        if (rev instanceof PublicReview) {
          PublicReview publicRev = (PublicReview) rev;
          MessageCli.REVIEW_ENTRY_HEADER.printMessage(
              String.valueOf(rev.getReviewRating()),
              String.valueOf(5),
              rev.getReviewType().toString(),
              rev.getReviewId(),
              rev.getReviewerName());
          MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(rev.getReviewText());

          // Check if the review is endorsed or not
          if (publicRev.isEndorsed()) {
            MessageCli.REVIEW_ENTRY_ENDORSED.printMessage();
          }

        } else if (rev instanceof PrivateReview) {
          PrivateReview privateRev = (PrivateReview) rev;
          MessageCli.REVIEW_ENTRY_HEADER.printMessage(
              String.valueOf(rev.getReviewRating()),
              String.valueOf(5),
              rev.getReviewType().toString(),
              rev.getReviewId(),
              rev.getReviewerName());
          MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(rev.getReviewText());

          // Check if a follow up email is needed or not
          if (privateRev.isFollowupRequested()) {
            // Check if the review is resolved or not
            if (privateRev.isResolved()) {
              // Print the follow up response
              MessageCli.REVIEW_ENTRY_RESOLVED.printMessage(privateRev.getFollowupResponse());
            } else {
              // Print the follow up email needed message
              MessageCli.REVIEW_ENTRY_FOLLOW_UP.printMessage(privateRev.getReviewerEmail());
            }
          } else {
            // Print the default message for follow up email not needed
            MessageCli.REVIEW_ENTRY_RESOLVED.printMessage("-");
          }

        } else if (rev instanceof ExpertReview) {
          ExpertReview expertRev = (ExpertReview) rev;
          MessageCli.REVIEW_ENTRY_HEADER.printMessage(
              String.valueOf(rev.getReviewRating()),
              String.valueOf(5),
              rev.getReviewType().toString(),
              rev.getReviewId(),
              rev.getReviewerName());
          MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(rev.getReviewText());

          // Check if the review is recommended or not
          if (expertRev.isRecommended()) {
            MessageCli.REVIEW_ENTRY_RECOMMENDED.printMessage();
          }

          // Check if the review has images or not
          if (expertRev.getImages().size() > 0) {
            // Print the images in the review
            String images = expertRev.getImages().get(0);
            for (int i = 1; i < expertRev.getImages().size(); i++) {
              images += "," + expertRev.getImages().get(i);
            }

            MessageCli.REVIEW_ENTRY_IMAGES.printMessage(images);
          }
        }
      }
    } else {
      MessageCli.REVIEWS_FOUND.printMessage(
          "are", String.valueOf(numberOfReviews), "s", activityToUse.getActivityName());
      for (Review rev : activityToUse.reviews) {
        if (rev instanceof PublicReview) {
          PublicReview publicRev = (PublicReview) rev;
          MessageCli.REVIEW_ENTRY_HEADER.printMessage(
              String.valueOf(rev.getReviewRating()),
              String.valueOf(5),
              rev.getReviewType().toString(),
              rev.getReviewId(),
              rev.getReviewerName());
          MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(rev.getReviewText());

          // Check if the review is endorsed or not
          if (publicRev.isEndorsed()) {
            MessageCli.REVIEW_ENTRY_ENDORSED.printMessage();
          }

        } else if (rev instanceof PrivateReview) {
          PrivateReview privateRev = (PrivateReview) rev;
          MessageCli.REVIEW_ENTRY_HEADER.printMessage(
              String.valueOf(rev.getReviewRating()),
              String.valueOf(5),
              rev.getReviewType().toString(),
              rev.getReviewId(),
              rev.getReviewerName());
          MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(rev.getReviewText());

          // Check if a follow up email is needed or not
          if (privateRev.isFollowupRequested()) {
            // Check if the review is resolved or not
            if (privateRev.isResolved()) {
              // Print the follow up response
              MessageCli.REVIEW_ENTRY_RESOLVED.printMessage(privateRev.getFollowupResponse());
            } else {
              // Print the follow up email needed message
              MessageCli.REVIEW_ENTRY_FOLLOW_UP.printMessage(privateRev.getReviewerEmail());
            }
          } else {
            // Print the default message for follow up email not needed
            MessageCli.REVIEW_ENTRY_RESOLVED.printMessage("-");
          }

        } else if (rev instanceof ExpertReview) {
          ExpertReview expertRev = (ExpertReview) rev;
          MessageCli.REVIEW_ENTRY_HEADER.printMessage(
              String.valueOf(rev.getReviewRating()),
              String.valueOf(5),
              rev.getReviewType().toString(),
              rev.getReviewId(),
              rev.getReviewerName());
          MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(rev.getReviewText());

          // Check if the review is recommended or not
          if (expertRev.isRecommended()) {
            MessageCli.REVIEW_ENTRY_RECOMMENDED.printMessage();
          }

          // Check if the review has images or not
          if (expertRev.getImages().size() > 0) {
            // Print the images in the review
            String images = expertRev.getImages().get(0);
            for (int i = 1; i < expertRev.getImages().size(); i++) {
              images += "," + expertRev.getImages().get(i);
            }

            MessageCli.REVIEW_ENTRY_IMAGES.printMessage(images);
          }
        }
      }
    }
  }

  // CUSTOM METHOD getReview returns a review, given a reviewId.
  // If the reviewId is invalid, it returns null
  public Review getReview(String reviewId) {
    // Search the list of reviews for the review with the matching reviewId
    for (Activity act : allActivities) {
      for (Review rev : act.reviews) {
        if (rev.getReviewId().equals(reviewId)) {
          return rev;
        }
      }
    }
    return null;
  }

  // Only public reviews can be endorsed
  public void endorseReview(String reviewId) {
    // Getting the review we are working with
    Review reviewToUse = getReview(reviewId);

    // If the reviewId does not exist in the list of reviews, print the appropriate error
    if (reviewToUse == null) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return;
    }

    ReviewType reviewType = reviewToUse.getReviewType();

    // Check if the review is a public review or not
    if (reviewType == ReviewType.PUBLIC) {
      PublicReview publicRev = (PublicReview) reviewToUse;
      publicRev.setEndorsed(true);
      MessageCli.REVIEW_ENDORSED.printMessage(reviewId);
    } else {
      MessageCli.REVIEW_NOT_ENDORSED.printMessage(reviewId);
    }
  }

  // Only private reviews can be resolved
  public void resolveReview(String reviewId, String response) {
    // Getting the review we are working with
    Review reviewToUse = getReview(reviewId);

    // If the reviewId does not exist in the list of reviews, print the appropriate error
    if (reviewToUse == null) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return;
    }

    ReviewType reviewType = reviewToUse.getReviewType();

    // Check if the review is a private review or not
    if (reviewType == ReviewType.PRIVATE) {
      PrivateReview privateRev = (PrivateReview) reviewToUse;
      // Set the follow up response to the given response
      privateRev.setResolved(true, response);
      MessageCli.REVIEW_RESOLVED.printMessage(reviewId);
    } else {
      // Print the appropriate error message
      MessageCli.REVIEW_NOT_RESOLVED.printMessage(reviewId);
    }
  }

  // Only expert reviews can have images uploaded to them
  public void uploadReviewImage(String reviewId, String imageName) {
    // Getting the review we are working with
    Review reviewToUse = getReview(reviewId);

    // If the reviewId does not exist in the list of reviews, print the appropriate error
    if (reviewToUse == null) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return;
    }

    ReviewType reviewType = reviewToUse.getReviewType();

    // Check if the review is an expert review or not
    if (reviewType == ReviewType.EXPERT) {
      ExpertReview expertRev = (ExpertReview) reviewToUse;
      expertRev.addImage(imageName);
      MessageCli.REVIEW_IMAGE_ADDED.printMessage(imageName, reviewId);
    } else {
      // Print the appropriate error message
      MessageCli.REVIEW_IMAGE_NOT_ADDED_NOT_EXPERT.printMessage(reviewId);
    }
  }

  // CUSTOM METHOD getAverageRating returns the average rating of the activity
  // If the activity has no reviews, it returns 0
  public int getAverageRating(Activity activity) {
    // Get the number of reviews the activity has
    int numberOfReviews = activity.reviews.size();

    // If the activity has no reviews, return 0
    if (numberOfReviews == 0) {
      return 0;
    }

    // Get the sum of the ratings
    int sum = 0;
    for (Review rev : activity.reviews) {
      // Calculate the sum only for public and expert reviews
      if (rev instanceof PublicReview || rev instanceof ExpertReview) {
        sum += rev.getReviewRating();
      }
    }

    // Return the average rating
    return sum / numberOfReviews;
  }

  // CUSTOM METHOD getTopActivity returns the activity with the highest average rating in a given
  // location.
  // If the location has no activities, only private reviews, or all activities have an average
  // rating of 0, it returns null.
  public Activity getTopActivity(ArrayList<Activity> activities) {
    // If the activities arraylist is empty, return null
    if (activities.size() == 0) {
      return null;
    }

    // Get the first activity in the list to start with
    Activity topActivity = activities.get(0);
    int highestAverageRating = getAverageRating(topActivity);

    // Loop through the activities and find the one with the highest average rating
    for (Activity act : activities) {
      int averageRating = getAverageRating(act);
      if (averageRating > highestAverageRating) {
        topActivity = act;
        highestAverageRating = averageRating;
      }
    }

    // If the highest average rating is 0, return null
    if (highestAverageRating == 0) {
      return null;
    } else { // else return the activity with the highest average rating
      return topActivity;
    }
  }

  public void displayTopActivities() {
    // Create arraylists to store the activities for each location
    ArrayList<Activity> aklActivities = new ArrayList<>();
    ArrayList<Activity> hlzActivities = new ArrayList<>();
    ArrayList<Activity> trgActivities = new ArrayList<>();
    ArrayList<Activity> tuoActivities = new ArrayList<>();
    ArrayList<Activity> wlgActivities = new ArrayList<>();
    ArrayList<Activity> nsnActivities = new ArrayList<>();
    ArrayList<Activity> chcActivities = new ArrayList<>();
    ArrayList<Activity> dudActivities = new ArrayList<>();

    // Loop through the global list of activities and add the activities to the respective location
    // arraylist
    for (Activity act : allActivities) {
      // We need to get the location of the activity
      // The location is 3 characters long and is the following section of the operatorId:
      // "WACT-AKL-001" -> "AKL" or another example "VBJ-AKL-002" -> "AKL"
      // Therefore, the location is a substring of the operatorId, however, we do not know the
      // starting index of it and it can vary from opId to opId
      String operatorId = act.getOperatorId();

      // The location is the substring of the operatorId, starting from the first "-" to the second
      // "-"
      String location =
          operatorId.substring(
              operatorId.indexOf("-") + 1, operatorId.indexOf("-", operatorId.indexOf("-") + 1));
      switch (location) {
        case "AKL":
          aklActivities.add(act);
          break;
        case "HLZ":
          hlzActivities.add(act);
          break;
        case "TRG":
          trgActivities.add(act);
          break;
        case "TUO":
          tuoActivities.add(act);
          break;
        case "WLG":
          wlgActivities.add(act);
          break;
        case "NSN":
          nsnActivities.add(act);
          break;
        case "CHC":
          chcActivities.add(act);
          break;
        case "DUD":
          dudActivities.add(act);
          break;
      }
    }

    // We need to find the highest average rated activity in each location. Once found, we need to
    // immediately print the location, activity name, and average rating.
    // To do this, we will create a method that takes in an activity and returns the average rating:
    // getAverageRating().
    // We will also create a method that takes in an arraylist of activities and returns the
    // activity with the highest average rating: getTopActivity().

    // Getting the top activity in each location and printing it
    // If the top activity is null, print the appropriate message
    Activity aklTopActivity = getTopActivity(aklActivities);
    if (aklTopActivity != null) {
      int aklAverageRating = getAverageRating(aklTopActivity);
      MessageCli.TOP_ACTIVITY.printMessage(
          Types.Location.AKL.getFullName(),
          aklTopActivity.getActivityName(),
          String.valueOf(aklAverageRating));
    } else {
      MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(Types.Location.AKL.getFullName());
    }

    Activity hlzTopActivity = getTopActivity(hlzActivities);
    if (hlzTopActivity != null) {
      int hlzAverageRating = getAverageRating(hlzTopActivity);
      MessageCli.TOP_ACTIVITY.printMessage(
          Types.Location.HLZ.getFullName(),
          hlzTopActivity.getActivityName(),
          String.valueOf(hlzAverageRating));
    } else {
      MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(Types.Location.HLZ.getFullName());
    }

    Activity trgTopActivity = getTopActivity(trgActivities);
    if (trgTopActivity != null) {
      int trgAverageRating = getAverageRating(trgTopActivity);
      MessageCli.TOP_ACTIVITY.printMessage(
          Types.Location.TRG.getFullName(),
          trgTopActivity.getActivityName(),
          String.valueOf(trgAverageRating));
    } else {
      MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(Types.Location.TRG.getFullName());
    }

    Activity tuoTopActivity = getTopActivity(tuoActivities);
    if (tuoTopActivity != null) {
      int tuoAverageRating = getAverageRating(tuoTopActivity);
      MessageCli.TOP_ACTIVITY.printMessage(
          Types.Location.TUO.getFullName(),
          tuoTopActivity.getActivityName(),
          String.valueOf(tuoAverageRating));
    } else {
      MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(Types.Location.TUO.getFullName());
    }

    Activity wlgTopActivity = getTopActivity(wlgActivities);
    if (wlgTopActivity != null) {
      int wlgAverageRating = getAverageRating(wlgTopActivity);
      MessageCli.TOP_ACTIVITY.printMessage(
          Types.Location.WLG.getFullName(),
          wlgTopActivity.getActivityName(),
          String.valueOf(wlgAverageRating));
    } else {
      MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(Types.Location.WLG.getFullName());
    }

    Activity nsnTopActivity = getTopActivity(nsnActivities);
    if (nsnTopActivity != null) {
      int nsnAverageRating = getAverageRating(nsnTopActivity);
      MessageCli.TOP_ACTIVITY.printMessage(
          Types.Location.NSN.getFullName(),
          nsnTopActivity.getActivityName(),
          String.valueOf(nsnAverageRating));
    } else {
      MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(Types.Location.NSN.getFullName());
    }

    Activity chcTopActivity = getTopActivity(chcActivities);
    if (chcTopActivity != null) {
      int chcAverageRating = getAverageRating(chcTopActivity);
      MessageCli.TOP_ACTIVITY.printMessage(
          Types.Location.CHC.getFullName(),
          chcTopActivity.getActivityName(),
          String.valueOf(chcAverageRating));
    } else {
      MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(Types.Location.CHC.getFullName());
    }

    Activity dudTopActivity = getTopActivity(dudActivities);
    if (dudTopActivity != null) {
      int dudAverageRating = getAverageRating(dudTopActivity);
      MessageCli.TOP_ACTIVITY.printMessage(
          Types.Location.DUD.getFullName(),
          dudTopActivity.getActivityName(),
          String.valueOf(dudAverageRating));
    } else {
      MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(Types.Location.DUD.getFullName());
    }
  }
}
