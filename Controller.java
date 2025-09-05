package application;

import java.io.IOException;
import java.util.ArrayList;

import application.BallotBox.BallotType;

public class Controller implements ElctEventsListener {
	private ModelElct model;
	private AbstractElectionsView view;

	public Controller(ModelElct model, AbstractElectionsView  view) {
		this.model = model;
		this.view = view;
		
		model.registerListener(this);
		view.registerListener(this);

	}

	@Override
	public void addBallotToModelEvent(String text, String type) {
		model.addBallotBox(text, type);		
	}
	
//	@Override
//	public void addVoterToModelEvent(String text, String type) {
//		model.addBallotBox(text, type);		
//	}
	
	public void addPartyToModelEvent(String name, char spectrum) {
		model.addPoliticalParty(name, spectrum);
	}
	
	public void addVoterToModelEvent(String name, int id, int yearOfBirth, String party, boolean isIsolated, boolean carryWeapon) {
		model.createNewVoter(name, id, yearOfBirth, party, isIsolated, carryWeapon);
	}
	
	@Override
	public boolean readData(boolean readingApproval) {
		return model.startProgram(readingApproval);
	}

	@Override
	public String getBallots() {
		String res = model.printAllBallotBoxes();
		return res;
	}
	
	@Override
	public String getVoters() {
		String res = model.printAllCitizens();
		return res;
	}
	
	@Override
	public String getParties() {
		String res = model.printAllParties();
		return res;
	}
	
	public String getResults() {
		String res = model.printElectionResults();
		return res;
	}
	
	public boolean usedID(int id) {
		return model.usedID(id);
	}
	
	public ArrayList<String> getPartyNames() {
		return model.getPartyNames();
	}
	
	public ArrayList<String> getVoterNames() {
		return model.getVoterNames();
	}
	
	public boolean getVoterIsolation(int currentVoter) {
		return model.getVoterIsolation(currentVoter);
	}
	
	public void initializeElections() {
		model.initializeElections();
	}
	
	public void vote(int voterIndex, String selectedParty) {
		model.operateElections(voterIndex, selectedParty);
	}
	
	public void saveResults() {
		try {
			model.saveToFile();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
