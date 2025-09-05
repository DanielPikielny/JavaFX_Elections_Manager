package application;

import java.io.Serializable;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class Voter implements Serializable{
	private static final long serialVersionUID = 1L;
	private String name;
	private int id;
	private int yearOfBirth;
	private BallotBox ballot;
	public boolean isIsolated;
	public Party party;
	private boolean carryWeapon;
	private final static int YEAR = new GregorianCalendar().get(Calendar.YEAR);
	
	public Voter(String name, int id, int yearOfBirth, Party party, BallotBox ballot, boolean isIsolated, boolean carryWeapon) {
		try {
			setID(id);
			this.name = name;
			this.id = id;
			this.yearOfBirth = yearOfBirth;
			this.party = party;
			this.ballot = ballot;
			this.isIsolated = isIsolated;
			this.carryWeapon = carryWeapon;
		}
		catch(IllegalArgumentException ex) {
			System.out.println(ex.getMessage());
		}

	}
	
	private void setID(int newID) throws IllegalArgumentException {
		if (newID >= 100000000 && newID <= 999999999) {
			this.id = newID;
		}
		else {
			throw new IllegalArgumentException("Exception in ID: An ID is a 9 digit number");
		}
	}
	
	public static int getAge(int yearOfBirth) {
		return YEAR-yearOfBirth;
	}

	public int getAge() {
		return getAge(this.yearOfBirth);
	}
	
	public boolean getIsIsolated() {
		return isIsolated;
	}
	
	public String getName() {
		return name;
	}
	
	public String getPartyName() {
		return party.getName();
	}
	
	public int getID() {
		return id;
	}
	
	public BallotBox getBallot() {
		return ballot;
	}
	
	public Party getParty() {
		return party;
	}
	
	public boolean setParty(Party party) {
		this.party = party;
		return true;
	}
	
	public String toString() {
		String s, t, r, i = "";
		if (this.isIsolated) {
			s = ", under isolation. ";
		}
		else {
			s = ", not isolated. ";
		}
		if(this.party.getName().equals("none")) {
			t = name + " is not a member of any political party.";
		}
		else {
			t = name + " is a member of " + this.party.getName() + ".";
		}
		if(getAge() < 18) {
			r = " has no voting right yet";
		}
		else {
			r = ", goes to ballot " + ballot.getAdress();
		}
		if (getAge() >= 18 && getAge() <= 21 && carryWeapon){
			i = " and is an armed soldier";
		}
		else {
			if (getAge() >= 18 && getAge() <= 21 && !carryWeapon) {
				i = " and is an unarmed soldier";
			}
		}
		String voterString = name + ", " + id + ", " + getAge() + " years old" + i + "" + r + "" + s + "" + t + "\n";
		return voterString;
	}
	
	public boolean equals(Object obj) {
    	if (obj.getClass().equals(this.getClass())) {
    		Voter tmp = (Voter) obj;
    		return tmp.id == id;
    	}
    	return false;
    }
}
