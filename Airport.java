import java.util.ArrayList;
public class Airport {
	Airport (String code) {
        this.planes.add(new Airplane("SW 1001"));
        this.planes.add(new Airplane("SW 1002"));
        this.planes.add(new Airplane("SW 1003"));
        this.planes.add(new Airplane("SW 1004"));
        this.planes.add(new Airplane("SW 1005"));

	}
	String name;
	String code;
	String address;
	ArrayList<Airplane> planes = new ArrayList<Airplane>();

	void depart(Airplane airplane) {

	}

	void arrive(Airplane airplane) {

    }
}
