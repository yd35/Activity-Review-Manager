package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ReviewType;

public abstract class Review {

  protected ReviewType reviewType;

  private String reviewerName;
  private int reviewRating;
  private String reviewText;

  private String activityId;
  private String reviewId;

  public Review(String name, int rating, String text, String activityId, String reviewNumber) {
    this.reviewerName = name;
    this.reviewRating = rating;
    this.reviewText = text;

    this.activityId = activityId;
    this.reviewId = activityId + "-R" + reviewNumber;
  }

  public ReviewType getReviewType() {
    return reviewType;
  }

  public String getReviewerName() {
    return reviewerName;
  }

  protected void setReviewerName(String name) {
    this.reviewerName = name;
  }

  public int getReviewRating() {
    return reviewRating;
  }

  public String getReviewText() {
    return reviewText;
  }

  public String getActivityId() {
    return activityId;
  }

  public String getReviewId() {
    return reviewId;
  }
}
