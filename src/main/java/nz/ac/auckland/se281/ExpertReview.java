package nz.ac.auckland.se281;

import java.util.ArrayList;

public class ExpertReview extends Review {

  // Expert reviews are visible to everyone
  private ArrayList<String> images = new ArrayList<>();

  private boolean recommended = false;

  public ExpertReview(String name, int rating, String text, String activityId, String reviewNumber) {
    super(name, rating, text, activityId, reviewNumber);
  }

  public void setRecommended(boolean recommended) {
    this.recommended = recommended;
  }

  public boolean isRecommended() {
    return recommended;
  }

  public void addImage(String image) {
    images.add(image);
  }

  public ArrayList<String> getImages() {
    return images;
  }

}
