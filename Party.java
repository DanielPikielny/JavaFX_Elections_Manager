package application;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
//import application.PartyEventsListener;

public class Party implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private String name;
	private String politicalSpectrum;
	private Date dateCreated = new Date();
	private ArrayList<Voter> candidates;
	private ArrayList<PartyEventsListener> listeners;
	
	public Party(String name, String politicalSpectrum, Date dateCreated) {
		this.name = name;
		this.politicalSpectrum = politicalSpectrum;
		this.dateCreated = dateCreated;
		this.candidates = new ArrayList<Voter>();
		listeners = new ArrayList<PartyEventsListener>();
	}

	public String toString() {
		String str1 = name + " is a " + politicalSpectrum + " party, and was founded on " + dateCreated;
		String str2;
		if (candidates.size() == 0) {
			str2 = "\nThis party has no candidates yet\n";
		}
		else {
			str2 = "\n" + name + "'s candidates are:\n";
			for (int i = 0; i < candidates.size(); i++) {
				str2 += (i+1) + "- " + candidates.get(i).toString();
			}
		}
		return str1 + "" + str2 + "\n";
	}
	
	public void addVoter(Voter voter) {
		candidates.add(voter);
//		fireAddVoterEventToParty(voter);
	}
	
//	private void fireAddVoterEventToParty(Voter voter) {
//		for (PartyEventsListener l : listeners) {
//			l.addedVoterToModelEventParty(voter);
//		}
//	}

	public void removeVoter(Voter voter) {
		candidates.remove(voter);
	}

	public String getName() {
		return name;
	}
	
	public boolean equals(Object obj) {
    	if (obj.getClass().equals(this.getClass())) {
    		Party tmp = (Party) obj;
    		return tmp.name == name;
    	}
    	return false;
    }
}
