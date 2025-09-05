package application;

import java.util.ArrayList;

public interface ElctEventsListener {
	
	void addBallotToModelEvent(String text, String type);
	void addPartyToModelEvent(String name, char spectrum);
	void addVoterToModelEvent(String name, int id, int yearOfBirth, String party, boolean isIsolated, boolean carryWeapon);
	boolean readData(boolean readingApproval);
	void vote(int voterIndex, String selectedParty);
	void saveResults();
	boolean usedID(int id);
	String getBallots();
	String getVoters();
	String getParties();
	String getResults();
	void initializeElections();
	ArrayList<String> getPartyNames();
	ArrayList<String> getVoterNames();
	boolean getVoterIsolation(int currentVoter);
	
}
