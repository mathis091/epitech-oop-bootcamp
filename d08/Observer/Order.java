package Observer;

import java.util.*;

public class Order implements Observable {
  private String position;
  private String destination;
  private int timeBeforeArrival;
  private List<Observer> observers = new ArrayList<>();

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

    this.notifyObservers();
  }

  @Override
  public void addObserver(Observer observer) {
    this.observers.add(observer);
  }

  @Override 
  public boolean notifyObservers() {
    if (this.observers.isEmpty()) {
      return false;
    }
    
    for (Observer observer : this.observers) {
      observer.update(this);
    }
    return true;
  }
}
