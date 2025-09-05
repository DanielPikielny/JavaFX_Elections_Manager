package application;

import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Date;

public class ModelElct {

	public final static boolean ISOLATION = true;
	public final static String LEFTIST = "left wing";
	public final static String RIGHTIST = "right wing";
	public final static String CENTER = "central ideology";
	public static final String F_NAME = "1.txt";
	public static Scanner reader = new Scanner(System.in);
	boolean electionsTookPlace = false;
	MySet<Voter> citizenList;
	ArrayList<BallotBox> ballotList;
	ArrayList<Party> partyList;
	ArrayList<ElctEventsListener> listeners;


	public ModelElct() {
		citizenList = new MySet<Voter>();
		ballotList = new ArrayList<BallotBox>();
		partyList = new ArrayList<Party>();
		listeners = new ArrayList<ElctEventsListener>();
	}

	public boolean startProgram(boolean readingApproval) {
		if (readingApproval) {
			try {
				readFile();
				return true;
			} catch (FileNotFoundException e) {
				//e.printStackTrace();
				return false;
			} catch (ClassNotFoundException e) {
				//e.printStackTrace();
				return false;
			} catch (IOException e) {
				//e.printStackTrace();
				return false;
			}
		}
		else {
			ballotList.add(new BallotBox("Bene Ephraim 218", BallotBox.BallotType.REGULAR));
			ballotList.add(new BallotBox("Kadesh Operation 38", BallotBox.BallotType.MILITARY));
			ballotList.add(new BallotBox("Chaim Levanon 30", BallotBox.BallotType.COVID));
			ballotList.add(new BallotBox("Rav Aluf David Elazar 18", BallotBox.BallotType.MILITARY_COVID));
			Date date = new Date();
			partyList.add(new Party("none", "no spectrum", date));//Party arraylist for citizens who don't belong in a party
			partyList.add(new Party("HaLikud", RIGHTIST, date));
			partyList.add(new Party("Yesh Atid", CENTER, date));
			partyList.add(new Party("Kahol Lavan", LEFTIST, date));
			citizenList.add(new Voter("Moshe", 591857169, 2000, partyList.get(0), ballotList.get(3), true, false));
			citizenList.add(new Voter("Ohad", 851765893, 1979, partyList.get(0), ballotList.get(2), true, false));
			citizenList.add(new Voter("Iris", 965175618, 1988, partyList.get(0), ballotList.get(2), true, false));
			citizenList.add(new Voter("Rachel", 546262418, 2001, partyList.get(0), ballotList.get(1), false, true));
			citizenList.add(new Voter("Liran", 543535562, 1994, partyList.get(0), ballotList.get(0), false, false));
			citizenList.add(new Voter("Benjamin", 123456789, 1949, partyList.get(1), ballotList.get(0), false, false));
			citizenList.add(new Voter("Yuli", 234567891, 1958, partyList.get(1), ballotList.get(2), true, false));
			citizenList.add(new Voter("Yair", 345678912, 1963, partyList.get(2), ballotList.get(0), false, false));
			citizenList.add(new Voter("Orna", 456789123, 1962, partyList.get(2), ballotList.get(2), true, false));
			citizenList.add(new Voter("Beni", 567891234, 1959, partyList.get(3), ballotList.get(0), false, false));
			citizenList.add(new Voter("Pnina", 678912345, 1981, partyList.get(3), ballotList.get(0), false, false));
			for (int i = 0; i < citizenList.size(); i++) {
				Voter v = citizenList.get(i);
				v.getBallot().addVoter(v);
				v.getParty().addVoter(v);
			}
		}
		return true;
	}

	public void addBallotBox(String ballotAddress, String ballotType) {
		ballotList.add(new BallotBox(ballotAddress, ballotType));
		return;
	}

	public void addPoliticalParty(String partyName, char partySpectrum) {
		Date dateCreated = new Date();
		if(partySpectrum == 'L') {
			partyList.add(new Party(partyName, LEFTIST, dateCreated));
		}
		if(partySpectrum == 'R') {
			partyList.add(new Party(partyName, RIGHTIST, dateCreated));
		}
		if(partySpectrum == 'C') {
			partyList.add(new Party(partyName, CENTER, dateCreated));
		}
	}
	
	public boolean usedID(int ID) {
		for (int i = 0; i < citizenList.size(); i++){
			if(ID == citizenList.get(i).getID()) {
				return true;
			}
		}
		return false;
	}

	public ArrayList<String> getPartyNames() {
		ArrayList<String> res = new ArrayList<String>();
		for (Party p : partyList) {
			res.add(p.getName());
		}
		return res;
	}

	public ArrayList<String> getVoterNames() {
		ArrayList<String> res = new ArrayList<String>();
		for (int i = 0; i < citizenList.size(); i++) {
			res.add(citizenList.get(i).getName());
		}
		return res;
	}

	public boolean getVoterIsolation(int currentVoter) {
		return citizenList.get(currentVoter).getIsIsolated();
	}

	public String printAllBallotBoxes() {
		String res = "";
		for(int i = 1; i < ballotList.size(); i++) {
			res += ballotList.get(i).toString();
		}
		return res;
	}

	public String printAllCitizens() {
		String res = "";
		for(int i = 0; i < citizenList.size(); i++) {
			res += citizenList.get(i).toString();
		}
		return res;
	}

	public String printAllParties(){
		String res = "";
		for(int i = 1; i < partyList.size(); i++) {
			res += partyList.get(i).toString();
		}
		return res;
	}

	public void initializeElections() {
		for(int i = 1; i < ballotList.size(); i++) {
			ballotList.get(i).initializeVotingResults(partyList.size());
		}
	}

	public void operateElections(int voterIndex, String partyName) {//ArrayList<Integer> selectedParty
		int temp = -1;
		for(int i = 0; i < partyList.size(); i++) {
			if(partyName == partyList.get(i).getName()) {
				temp = i;
				break;
			}
		}
		citizenList.get(voterIndex).getBallot().castVote(temp);
	}

	public String printElectionResults() {
		String str = "";
		int[] finalResults = new int[partyList.size()];
		int topVotes = -1, winner = -1, winnerCount = 0, totalNumberOfVotes = 0;
		for(int i = 1; i < ballotList.size(); i++) {
			BallotBox ballot = ballotList.get(i);
			str += "In ballot " + ballot.getAdress() + " the results are:\n";
			for(int j = 0; j < partyList.size(); j++) {
				finalResults[j] += ballot.getResults(j);
				str += partyList.get(j).getName() + ": " + ballot.getResults(j) + " votes.\n";
			}
			totalNumberOfVotes += ballot.getNumberOfVotes();
			str += "The voting percentage in this ballot was " + ballot.votingPercentage() + "%\n\n";
		}
		str += "Total results:\n";
		for(int i = 1; i < partyList.size(); i++) {
			if (finalResults[i] > topVotes) {
				topVotes = finalResults[i];
			}
			str += partyList.get(i).getName() + ": " + finalResults[i] + " total votes.\n";
		}
		for(int i = 0; i < partyList.size(); i++) {
			if(finalResults[i] == topVotes) {
				winnerCount++;
				winner = i;
			}
		}
		double percentageOfVotes = (int)((totalNumberOfVotes * 10000.0) / citizenList.size()) / 100.0;
		str += "otal voting percentage:  " + percentageOfVotes + "%\n";
		if(winnerCount > 1) {
			str += "This is a draw. Let's go for another round!\n";
		}
		else {
			str += "The winner is: " + partyList.get(winner).getName() + "\n";
		}
		return str;
	}

	public void createNewVoter(String name, int id, int yearOfBirth, String party, boolean isIsolated, boolean carryWeapon) {
		int temp = -1;
		for(int i = 0; i < partyList.size(); i++) {
			if(party == partyList.get(i).getName()) {
				temp = i;
			}
		}
		//look for the emptiest eligible ballot
		int chosenBallot = -1;
		int minNumVoters = 0;
		boolean check = false;
		while (!check) {
			for (int i = 1; i < ballotList.size(); i++) {
				boolean voterEligibility = ballotList.get(i).checkVoterEligibility(Voter.getAge(yearOfBirth), isIsolated);
				if (ballotList.get(i).getNumberOfVoters() <= minNumVoters && voterEligibility) {//found the right ballot
					check = true;
					chosenBallot = i;
					break;
				}
			}
			if (!check) {
				minNumVoters++;
			}
		}
		Voter voter = new Voter(name, id, yearOfBirth, partyList.get(temp), ballotList.get(chosenBallot), isIsolated, carryWeapon);
		citizenList.add(voter);
		int num = -1;
		partyList.get(temp).addVoter(voter);
		ballotList.get(voter.getBallot().getballotIndex()).addVoter(voter);
	}

	public void saveToFile() throws FileNotFoundException, IOException {
		ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream(F_NAME));
		o.writeObject(citizenList);
		o.writeObject(ballotList);
		o.writeObject(partyList);
		o.close();
	}

	@SuppressWarnings("unchecked")
	public void readFile() throws FileNotFoundException, IOException, ClassNotFoundException {
		FileInputStream f;
		ObjectInputStream i = new ObjectInputStream(f = new FileInputStream(F_NAME));
		while (f.available() > 0) {
			citizenList = (MySet<Voter>) i.readObject();
			ballotList = (ArrayList<BallotBox>) i.readObject();
			BallotBox.numberOfBallots = ballotList.size();
			partyList = (ArrayList<Party>) i.readObject();
		}
		i.close();
	}

	public boolean isElectionsTookPlace() {
		return electionsTookPlace;
	}

	public void setElectionsTookPlace(boolean electionsTookPlace) {
		this.electionsTookPlace = electionsTookPlace;
	}

//	public void fireAddBallotEvent(BallotBox ballot) {
//		for (ElctEventsListener l : listeners) {
//			l.addBallotToModelEvent(ballot.getAdress(), ballot.getType().name());
//		}
//	}
//
//	public void fireLoadDataFromFile(boolean readingApproval) {
//		for (ElctEventsListener l : listeners) {
//			l.readData(readingApproval);
//		}
//	}

	public void registerListener(ElctEventsListener listener) {
		listeners.add(listener);
	}
}
