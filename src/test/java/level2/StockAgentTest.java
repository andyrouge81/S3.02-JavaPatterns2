package level2;

import level2.interfaces.Observer;
import level2.models.StockAgent;
import level2.models.StockBrokerAgency;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;


import static org.junit.jupiter.api.Assertions.assertTrue;

public class StockAgentTest {



    @Test
    void testStockMarketUp(){

        ByteArrayOutputStream outPut = new ByteArrayOutputStream();
        PrintStream console = System.out;
        System.setOut((new PrintStream(outPut)));


        StockAgent agent = new StockAgent();

        Observer alpha = new StockBrokerAgency("Alpha Brokers");
        Observer zenith = new StockBrokerAgency("Zenith Investments");

        agent.addObserver(alpha);
        agent.addObserver(zenith);

        agent.setStockMarketUp(150.75);

        System.setOut(console);

        String result = outPut.toString();

        assertTrue(result.contains("Alpha Brokers received notification : Stock market went UP to 150.75"));
        assertTrue(result.contains("Zenith Investments received notification : Stock market went UP to 150.75"));

    }

    @Test
    void testStockMarketDown(){

        ByteArrayOutputStream outPut = new ByteArrayOutputStream();
        PrintStream console = System.out;
        System.setOut(new PrintStream(outPut));

        StockAgent agent = new StockAgent();

        Observer alpha = new StockBrokerAgency("Alpha Brokers");
        Observer zenith = new StockBrokerAgency("Zenith Investments");

        agent.addObserver(alpha);
        agent.addObserver(zenith);

        agent.setStockMarketDown(145.5);

        System.setOut(console);

        String result = outPut.toString();

        assertTrue(result.contains("Alpha Brokers received notification : Stock market went DOWN to 145.5"));
        assertTrue(result.contains("Zenith Investments received notification : Stock market went DOWN to 145.5"));
    }



}
