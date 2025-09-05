package application;

import java.io.Serializable;
import java.util.ArrayList;
//import application.BallotEventsListener;

public class BallotBox implements Serializable {
	
	public enum BallotType {
		NONE, REGULAR, MILITARY, COVID, MILITARY_COVID 
	}
	private static final long serialVersionUID = 1L;
	public static int numberOfBallots = 0;
	private int numberOfVotes;
	private int ballotIndex;
	private String adress;
	private BallotType type;
	private int[] votingResults;
	private ArrayList<Voter> allVoters;
	private ArrayList<BallotEventsListener> listeners;
	
	
	public BallotBox(String adress, String type) {
		ballotIndex = numberOfBallots;
		numberOfBallots++;
		this.numberOfVotes = 0;
		this.adress = adress;
		this.type = BallotType.valueOf(type);
		this.allVoters = new ArrayList<Voter>();
		listeners = new ArrayList<BallotEventsListener>();
	}

	public BallotBox(String adress, BallotType type) {
		ballotIndex = numberOfBallots;
		numberOfBallots++;
		this.numberOfVotes = 0;
		this.adress = adress;
		this.type = type;
		this.allVoters = new ArrayList<Voter>();
		listeners = new ArrayList<BallotEventsListener>();
	}

	public void registerListener(BallotEventsListener listener) {
		listeners.add(listener);
	}

	public boolean checkVoterEligibility(Voter voter) {
		return checkVoterEligibility(voter.getAge(), voter.getIsIsolated());
	}
	
	public int getNumberOfVotes() {
		return numberOfVotes;
	}
	
	public int getballotIndex() {
		return ballotIndex;
	}
	
	public int getNumberOfVoters() {
		return allVoters.size();
	}
	
	public String getAdress() {
		return adress;
	}
	
	public BallotType getType() {
		return type;
	}
	
	public boolean checkVoterEligibility(int voterAge, boolean isIsolated) {
		if ((voterAge > 21) && isIsolated && this.type != BallotType.COVID) {
			return false;
		}
		if ((voterAge >= 18) && (voterAge <= 21) && !isIsolated && this.type != BallotType.MILITARY) {
			return false;
		}
		if ((voterAge >= 18) && (voterAge <= 21) && isIsolated && this.type != BallotType.MILITARY_COVID) {
			return false;
		}
		return true;
	}
	
	public String toString() {
		String s = new String();
		if(adress == "") {
			adress = "none entered";
		}
		s += "Ballot number " + ballotIndex + ", " + type.name().toLowerCase() + " ballot, adress: " + adress + ".\nIn this ballot the following citizens are registered:\n";
		for(int i = 0; i < allVoters.size(); i++) {
			s += allVoters.get(i).toString();
		}
		s += "\n";
		return s;
	}
	
	public boolean equals(Object obj) {
    	if (obj.getClass().equals(this.getClass())) {
    		BallotBox tmp = (BallotBox) obj;
    		return tmp.allVoters == allVoters;
    	}
    	return false;
    }
	
	public void castVote(int partyIndex) {
		votingResults[partyIndex]++;
		numberOfVotes++;
	}
	
	public double votingPercentage() {
		double percent = ((int)(numberOfVotes * 10000.0 / allVoters.size())) / 100.0;
		return percent;
	}

	public void initializeVotingResults(int size) {
		this.votingResults = new int[size];
	}
	
	public int getResults(int partyNumber) {
		return votingResults[partyNumber];
	}
	
	public void addVoter(Voter voter) {
		if (checkVoterEligibility(voter)) {
			allVoters.add(voter);
//			fireAddVoterEventToBallot(voter);
		}
		return;
	}
	
//	private void fireAddVoterEventToBallot(Voter voter) {
//		for (BallotEventsListener l : listeners) {
//			l.addedVoterToModelEventBallot(voter);
//		}
//	}
}
