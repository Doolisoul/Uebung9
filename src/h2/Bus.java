package h2;
import java.util.ArrayList;

public class Bus {
	ArrayList<Passenger> passengers = new ArrayList<>();
	
	public Bus() {
		this.passengers = new ArrayList<>();
	}
	
	public void enterBus(Passenger p) {
		passengers.add(p);
	}
	
	private void exitBus() {
		for (int i = 0; i < passengers.size(); i++) {
			if (passengers.get(i).visited == passengers.get(i).planned) passengers.remove(i);
		}
	}
	
	public void nextStop(Passenger[] boarding) {
		for (int i = 0; i < passengers.size(); i++) {
			passengers.get(i).setVisited(passengers.get(i).visited + 1);     //custom setter
		}
		exitBus();
		for (int j = 0; j < boarding.length; j++) {
			passengers.add(boarding[j]);
		}
		
		
	}
	
	public void nextStop() {
		for (int i = 0; i < passengers.size(); i++) {
			passengers.get(i).setVisited(passengers.get(i).visited + 1);     //custom setter
		}
		exitBus();
	}
	
	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList<Passenger> entfernt = new ArrayList<>();
		for (int i = 0; i < passengers.size(); i++) {
			if (passengers.get(i).ticket == false) {
				entfernt.add(passengers.get(i));
				passengers.remove(i);
				i--;
			}
		}
		return entfernt;
	}
	
	public void transferPassengers(Bus otherBus, String[] passengerNames) {
		for (int i = 0; i < passengers.size(); i++) {
			passengers.get(i).setWechselt(false);
		}
		
		for (int i = 0; i < passengerNames.length; i++) {
			for (int j = 0; j < passengers.size(); j++)
			if (passengerNames[i] == passengers.get(j).name) passengers.get(j).setWechselt(true);
		}
		for (int k = 0; k < passengers.size(); k++) {
			if (passengers.get(k).wechselt) {
				passengers.get(k).setWechselt(false);
				otherBus.enterBus(passengers.get(k));
				passengers.remove(k);
				k--;
			}
		}
	}
}
