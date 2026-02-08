package observer;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 */
public interface Subject {

  List<Observer> mesObservers = new ArrayList<Observer>();
  
  /**
   * 
   * @param observer
   */
  public void attach(Observer observer);
  
  /**
   * 
   * @param observer
   */
  public void detach(Observer observer);
  
  /**
   * 
   */
  public void Notify();
  
}
