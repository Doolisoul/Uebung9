package h1;
import java.util.ArrayList;

public class PrioListe {
	ArrayList<Patient> mylist = new ArrayList<>();
	
	
	
	public void addPatient(Patient p) {
		Patient x = new Patient("xy", 99);
		int max = -8;
		
		if (mylist.size() == 0) mylist.add(p);
		else {
			for (int i = 0; i < mylist.size(); i++) {
				x = mylist.get(i);
				if (x.prio < p.prio) {
					max = i;
				}
				
			}
			if (max < 0) {
				mylist.add(0, p);
			}
			else {
				mylist.add(max + 1, p);
			}
		}
	}
	
	public Patient getNextPatient() {
		Patient y = mylist.get(0);
		mylist.remove(0);
		return y;
	}
	
	public int getPosition(Patient p) {
		Patient z = new Patient("XZ", 1234);
		for (int i = 0; i < mylist.size(); i++) {
			z = mylist.get(i);
			if (p == z) return i;
		}
		return -1;
	}
	

}
