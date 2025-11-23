package level2.models;

import level2.interfaces.Observer;

public class StockBrokerAgency implements Observer {

    private double quantity;
    private String name;

    public StockBrokerAgency(String name){
        this.name = name;

    }

    @Override
    public void stockMarketUp(double upQuantity){
         this.quantity = upQuantity;
        System.out.println(name+" received notification : Stock market went UP to "+upQuantity);
    }

    @Override

    public void stockMarketDown(double downQuantity){
        this.quantity = downQuantity;
        System.out.println(name+" received notification : Stock market went DOWN to "+downQuantity);
    }


}
