package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ReviewType;

public class PrivateReview extends Review {

  // Private reviews are only visible to the reviewer and the operator of the activity
  private String reviewerEmail;
  private boolean followupRequested = false;
  private boolean isResolved = false;
  private String followupResponse;

  public PrivateReview(
      String name, int rating, String text, String activityId, String reviewNumber) {
    super(name, rating, text, activityId, reviewNumber);
    this.reviewType = ReviewType.PRIVATE;
  }

  public void setReviewerEmail(String email) {
    this.reviewerEmail = email;
  }

  public String getReviewerEmail() {
    return reviewerEmail;
  }

  public void setFollowupRequested(boolean followupRequested) {
    this.followupRequested = followupRequested;
  }

  public boolean isFollowupRequested() {
    return followupRequested;
  }

  public void setResolved(boolean isResolved, String followupResponse) {
    this.isResolved = isResolved;
    this.followupResponse = followupResponse;
  }

  public String getFollowupResponse() {
    return followupResponse;
  }

  public boolean isResolved() {
    return isResolved;
  }

}
