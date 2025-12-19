package h2;

public class Passenger {
	String name = new String();
	int planned;
	int visited;
	boolean ticket;
	
	boolean wechselt; //custom
	
	public Passenger(String name, int planned, boolean ticket) {
		this.name = name;
		this.planned = planned;
		this.ticket = ticket;
		this.visited = 0;
	}
	
	public void setVisited(int visited) { //custom
		this.visited = visited;
	}
	
	public void setWechselt (boolean wechselt) { //custom
		this.wechselt = wechselt;
	}

}
