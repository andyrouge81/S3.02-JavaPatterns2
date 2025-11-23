package level2.models;

import level2.interfaces.Observer;

import java.util.ArrayList;
import java.util.List;

public class StockAgent {

    private double quantity;

    private List<Observer> listeners;

    public StockAgent(){

        listeners = new ArrayList<>();

    }

    public void addObserver(Observer observer){
       if (observer == null) {
           throw new IllegalStateException("Error adding an observer");
       }
        this.listeners.add(observer);
    }



    public void deleteObserver(Observer observer){
        this.listeners.remove(observer);
    }



    public void notifyObserversUp(double changeQuantity) {
        for (Observer ob : listeners) {
            ob.stockMarketUp(changeQuantity);

        }
    }

    public void notifyObserversDown(double changeQuantity) {
        for (Observer ob : listeners) {
            ob.stockMarketDown(changeQuantity);


        }
    }

    public void setStockMarketUp(double UpQuantity){
        this.quantity = UpQuantity;
        notifyObserversUp(quantity);
    }

    public void setStockMarketDown(double downQuantity){
        this.quantity = downQuantity;
        notifyObserversDown(quantity);
    }

}


