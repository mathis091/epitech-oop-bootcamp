package Observer;

import java.util.*;

public class Order implements Observable {
  private String position;
  private String destination;
  private int timeBeforeArrival;
  private List<Observable> observers = new ArrayList<>();

  public String getPosition() {
    return this.position;
  }

  public String getDestination() {
    return this.destination;
  }

  public int getTimeBeforeArrival() {
    return this.timeBeforeArrival;
  }

  public void setData(String position, String destination, int timeBeforeArrival) {
    this.position = position;
    this.destination = destination;
    this.timeBeforeArrival = timeBeforeArrival;
  }
}
