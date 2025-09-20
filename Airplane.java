import java.util.ArrayList;

public class Airplane {
    Airplane(String code) {
        this.airports.add(new Airport("AUS"));
        this.airports.add(new Airport("CUN"));
        this.airports.add(new Airport("AOU"));
        this.airports.add(new Airport("DAK"));
        this.airports.add(new Airport("MIA"));
        this.airports.add(new Airport("ATL"));
        this.airports.add(new Airport("ATL"));
        this.airports.add(new Airport("LAX"));
        this.airports.add(new Airport("SFO"));
        this.airports.add(new Airport("JFK"));
        this.airports.add(new Airport("PHL"));
    } 
    String name;
    String code;
    ArrayList<Airport> airports = new ArrayList<Airport>();// ("AUS", "CUN", "AOU", "DAK", "MIA", "ATL", "LAX", "SFO", "JFK", "PHL");
    void depart(Airplane airplane) {

    }
    void arrive(Airplane airplane) {

    }
}