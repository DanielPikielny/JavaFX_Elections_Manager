package application;
import java.util.Calendar;
import java.util.GregorianCalendar;

public interface ElectionsUX {

	int YEAR = new GregorianCalendar().get(Calendar.YEAR);
	public void addBallotBox(String ballotAddress, int ballotType);
	public void addPartilessVoter() throws Exception;
	public void addPoliticalParty(String partyName, char partySpectrum);
	public void addVoterWithParty() throws Exception;
	public void setVoterParty(int existingID) throws Exception;
	public void printAllBallotBoxes();
	public void printAllCitizens();
	public void printAllParties();
	public void operateElections();
	public void printElectionResults();
}
