package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ReviewType;

public class PublicReview extends Review {

  // Public reviews are visible to everyone
  private boolean isAnonymous = false;
  private boolean isEndorsed = false;

  public PublicReview(
      String name, int rating, String text, String activityId, String reviewNumber) {
    super(name, rating, text, activityId, reviewNumber);
    this.reviewType = ReviewType.PUBLIC;
  }

  public void setAnonymous(boolean isAnonymous) {
    this.isAnonymous = isAnonymous;
    if (isAnonymous) { 
      this.setReviewerName("Anonymous");
    }
  }

  public boolean isAnonymous() {
    return isAnonymous;
  }

  public void setEndorsed(boolean isEndorsed) {
    this.isEndorsed = isEndorsed;
  }

  public boolean isEndorsed() {
    return isEndorsed;
  }
}
