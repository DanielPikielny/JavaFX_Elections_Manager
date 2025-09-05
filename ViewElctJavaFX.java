package application;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javax.swing.JOptionPane;
import application.BallotBox.BallotType;

public class ViewElctJavaFX implements AbstractElectionsView {
	private ArrayList<ElctEventsListener> allListeners = new ArrayList<ElctEventsListener>();
	private Text text = new Text("Select an action:");
	private Button defaultClose = new Button("Close");
	//ballot related variables
	private Button btnAddBallotBox = new Button("Add a ballot box");
	private RadioButton rbRegularBallot = new RadioButton("Regular");
	private RadioButton rbMilitaryBallot = new RadioButton("Military ballot");
	private RadioButton rbCovidBallot = new RadioButton("Covid ballot");
	private RadioButton rbMilitaryCovidBallot = new RadioButton("Military-covid ballot");
	private Button finishBallot = new Button("Create ballotbox");
	private Label ballotBoxType = new Label(BallotBox.BallotType.REGULAR.name());
	//voter related variables
	private Button btnAddVoter = new Button("Add a voter");
	private ComboBox<Integer> comboVoterBirth = new ComboBox<>();
	private ComboBox<String> comboVoterParty = new ComboBox<>();
	private CheckBox isolationCheckbox = new CheckBox("");
	private CheckBox carryWeaponCheckbox = new CheckBox("Only for soldiers");
	private Integer yearOfBirth = ElectionsUX.YEAR - 18; 
	private String votersParty = "none";
	private boolean isIsolated = false;
	private boolean carryWeapon = false;
	private Button finishVoter = new Button("Add the voter");
	//party related variables
	private Button btnAddParty = new Button("Add a party");
	private RadioButton rbLeft = new RadioButton("Left wing");
	private RadioButton rbRight = new RadioButton("Right wing");
	private RadioButton rbCenter = new RadioButton("Centrism");
	private char spectrum = 'L';
	private Button finishParty = new Button("Create party");
	//print all parties
	private Button btnPrintAllParties = new Button("Display all parties");
	//print all ballots
	private Button btnPrintAllBallots = new Button("Display all ballots");
	//print all voters
	private Button btnPrintAllVoters = new Button("Display all voters");
	//election operation
	private Button btnRunElections = new Button("Run elections");
	private ComboBox<String> comboVote = new ComboBox<>();
	private CheckBox isolationCheck = new CheckBox("Only for isolated citizens");
	private String selectedParty = "";
	private boolean electionsTookPlace = false;
	private Button btnVote = new Button("Vote");
	//print election results
	private Button btnPrintResults = new Button("Print results");
	//close and save
	private Button btnSave = new Button("Close and save");

	public ViewElctJavaFX(Stage primaryStage) {
		try {
			primaryStage.setTitle("Main menu");
			GridPane gridPaneRoot = new GridPane();
			gridPaneRoot.setPadding(new Insets(10));
			gridPaneRoot.setHgap(10);
			gridPaneRoot.setVgap(10);
			Scene scene = new Scene(gridPaneRoot, 350, 350);
			primaryStage.setScene(scene);
			primaryStage.setResizable(false);
			primaryStage.centerOnScreen();
			gridPaneRoot.add(text, 1, 0);
			gridPaneRoot.add(btnAddBallotBox, 0, 1);
			gridPaneRoot.add(btnAddVoter, 0, 2);
			gridPaneRoot.add(btnAddParty, 0, 3);
			gridPaneRoot.add(btnPrintAllBallots, 1, 1);
			gridPaneRoot.add(btnPrintAllVoters, 1, 2);
			gridPaneRoot.add(btnPrintAllParties, 1, 3);
			gridPaneRoot.add(btnRunElections, 2, 1);
			gridPaneRoot.add(btnPrintResults, 2, 2);
			gridPaneRoot.add(btnSave, 2, 3);
			primaryStage.show();
			btnAddBallotBox.setOnAction(new EventHandler<ActionEvent>() {
				public void handle(ActionEvent event) {
					try {
						handleRadioBallot();
						GridPane gpRoot = new GridPane();
						gpRoot.setPadding(new Insets(10));
						gpRoot.setHgap(10);
						gpRoot.setVgap(10);
						Stage stage = new Stage();
						stage.setTitle("Create a new ballot box");
						stage.centerOnScreen();
						stage.setScene(new Scene(gpRoot, 350, 250));
						Label ballotAdresslbl = new Label("Ballot adress:");
						TextField ballotAdresstxt = new TextField();
						VBox vbox = new VBox(15, rbRegularBallot, rbMilitaryBallot, rbCovidBallot, rbMilitaryCovidBallot);
						TitledPane tpane = new TitledPane("Select ballot type:", vbox);
						tpane.setCollapsible(false);
						finishBallot.setOnAction(new EventHandler<ActionEvent>() {
							@Override 
							public void handle(ActionEvent arg0) {
								for (ElctEventsListener l : allListeners) {
									l.addBallotToModelEvent(ballotAdresstxt.getText(), ballotBoxType.getText()); //BallotType.valueOf(label.getText()));
								}
								stage.close();
							}
						});
						gpRoot.add(ballotAdresslbl, 0, 0);
						gpRoot.add(ballotAdresstxt, 1, 0);
						gpRoot.add(tpane, 0, 1);
						gpRoot.add(finishBallot, 1, 2);
						stage.setResizable(false);
						stage.show();
					}
					catch(Exception e) {
						e.printStackTrace();
					}
				}
			});

			btnAddParty.setOnAction(new EventHandler<ActionEvent>() {
				public void handle(ActionEvent event) {
					try {
						handleRadioParty();
						GridPane gpRoot = new GridPane();
						gpRoot.setPadding(new Insets(10));
						gpRoot.setHgap(10);
						gpRoot.setVgap(10);
						Stage stage = new Stage();
						stage.setTitle("Create a new party");
						stage.setScene(new Scene(gpRoot, 300, 300));
						stage.centerOnScreen();
						Label partyNamelbl = new Label("Party name:");
						TextField partyNametxt = new TextField();
						VBox vbox = new VBox(15, rbLeft, rbCenter, rbRight);
						TitledPane tpane = new TitledPane("Party idiology:", vbox);
						tpane.setCollapsible(false);
						finishParty.setOnAction(new EventHandler<ActionEvent>() {
							@Override 
							public void handle(ActionEvent arg0) {
								for (ElctEventsListener l : allListeners) {
									l.addPartyToModelEvent(partyNametxt.getText(), spectrum); //BallotType.valueOf(label.getText()));
								}
								stage.close();
							}
						});
						gpRoot.add(partyNamelbl, 0, 0);
						gpRoot.add(partyNametxt, 1, 0);
						gpRoot.add(tpane, 0, 1);
						gpRoot.add(finishParty, 0, 2);
						stage.setResizable(false);
						stage.show();
					}
					catch(Exception e) {
						e.printStackTrace();
					}
				}
			});

			btnAddVoter.setOnAction(new EventHandler<ActionEvent>() {
				public void handle(ActionEvent event) {
					try {
						handleComboVoterAge();
						handleComboVoterParty();
						handleVoterCheckBox();
						Stage stage = new Stage();
						stage.setTitle("Add a new voter");
						GridPane gpRoot = new GridPane();
						gpRoot.setPadding(new Insets(10));
						gpRoot.setHgap(10);
						gpRoot.setVgap(10);
						Label voterNamelbl = new Label("Name:");
						TextField voterNameTxt = new TextField();
						Label voterIDlbl = new Label("ID number:");
						TextField voterIDTxt = new TextField();
						Label voterAgelbl = new Label("Year of birth:");
						Label voterPartylbl = new Label("Party:");
						Label isolationlbl = new Label("Check if under isolation:");
						Label carryWeaponlbl = new Label("Check if carries weapon:");
						gpRoot.add(voterNamelbl, 0, 0);
						gpRoot.add(voterNameTxt, 1, 0);
						gpRoot.add(voterIDlbl, 0, 1);
						gpRoot.add(voterIDTxt, 1, 1);
						gpRoot.add(voterAgelbl, 0, 2);
						gpRoot.add(comboVoterBirth, 1, 2);
						gpRoot.add(voterPartylbl, 0, 3);
						gpRoot.add(comboVoterParty, 1, 3);
						gpRoot.add(isolationlbl, 0, 4);
						gpRoot.add(isolationCheckbox, 1, 4);
						gpRoot.add(carryWeaponlbl, 0, 5);
						gpRoot.add(carryWeaponCheckbox, 1, 5);
						gpRoot.add(finishVoter, 1, 6);
						stage.setScene(new Scene(gpRoot, 350, 270));
						stage.setResizable(false);
						stage.centerOnScreen();
						finishVoter.setOnAction(new EventHandler<ActionEvent>() {
							@Override 
							public void handle(ActionEvent arg0) {
								int id = Integer.parseInt(voterIDTxt.getText());
								for (ElctEventsListener l : allListeners) {
									if ((voterIDTxt.getText().matches("^[0-9]{9}$") && !l.usedID(id))) {
										l.addVoterToModelEvent(voterNameTxt.getText(), id, comboVoterBirth.getValue(), comboVoterParty.getValue(), isolationCheckbox.isSelected(), carryWeaponCheckbox.isSelected()); //BallotType.valueOf(label.getText()));
										stage.close();
									}
									else {
										if(l.usedID(id)) {
											Stage stage = new Stage();
											Label idTakenIDlbl = new Label("This ID is already in use");
											stage.setTitle("ID error");
											BorderPane pane = new BorderPane(idTakenIDlbl);
											pane.setBottom(defaultClose);
											pane.setPadding(new Insets(20));
											stage.setAlwaysOnTop(true);
											stage.setResizable(false);
											stage.centerOnScreen();
											Scene scene = new Scene(pane, 250, 100);
											stage.setScene(scene);
											defaultClose.setOnAction(new EventHandler<ActionEvent>() {
												@Override
												public void handle(ActionEvent arg0) {
													stage.close();
												}
											});
											stage.show();
										}
										else {
											Stage stage = new Stage();
											Label idErrorlbl = new Label("An ID must be a 9 digital number");
											stage.setTitle("ID error");
											BorderPane pane = new BorderPane(idErrorlbl);
											pane.setBottom(defaultClose);
											pane.setPadding(new Insets(20));
											stage.setAlwaysOnTop(true);
											stage.setResizable(false);
											stage.centerOnScreen();
											Scene scene = new Scene(pane, 340, 100);
											stage.setScene(scene);
											defaultClose.setOnAction(new EventHandler<ActionEvent>() {
												@Override
												public void handle(ActionEvent arg0) {
													stage.close();
												}
											});
											stage.show();
										}
									}
									
								}

							}
						});
						stage.show();
					}
					catch(Exception e) {
						e.printStackTrace();
					}
				}
			});

			btnPrintAllParties.setOnAction(new EventHandler<ActionEvent>() {
				public void handle(ActionEvent event) {
					try {
						Stage stage = new Stage();
						Text partyText = new Text();
						String str = "";
						for (ElctEventsListener l : allListeners) {
							str += l.getParties();
						}
						partyText.setText(str);
						BorderPane root = new BorderPane(partyText);
						root.setBottom(defaultClose);
						root.setPadding(new Insets(25));
						ScrollPane sp = new ScrollPane();
						sp.setContent(root);
						Scene scene = new Scene(sp, 900, 600); 
						stage.setTitle("All parties");
						stage.setScene(scene);
						stage.setResizable(false);
						stage.centerOnScreen();
						defaultClose.setOnAction(new EventHandler<ActionEvent>() {
							@Override 
							public void handle(ActionEvent arg0) {
								stage.close();
							}
						});
						stage.show();
					}
					catch(Exception e) {
						e.printStackTrace();
					}
				}
			});

			btnPrintAllVoters.setOnAction(new EventHandler<ActionEvent>() {
				public void handle(ActionEvent event) {
					try {
						Stage stage = new Stage();
						Text voterText = new Text();
						String str = "";
						for (ElctEventsListener l : allListeners) {
							str += l.getVoters();
						}
						voterText.setText(str);
						BorderPane root = new BorderPane(voterText);
						root.setBottom(defaultClose);
						root.setPadding(new Insets(25));
						ScrollPane sp = new ScrollPane();
						sp.setContent(root);
						Scene scene = new Scene(sp, 900, 600); 
						stage.setTitle("All voters");
						stage.setScene(scene);
						stage.setResizable(false);
						stage.centerOnScreen();
						defaultClose.setOnAction(new EventHandler<ActionEvent>() {
							@Override 
							public void handle(ActionEvent arg0) {
								stage.close();
							}
						});
						stage.show();
					}
					catch(Exception e) {
						e.printStackTrace();
					}
				}
			});

			btnSave.setOnAction(new EventHandler<ActionEvent>() {
				public void handle(ActionEvent arg0) {
					for (ElctEventsListener l : allListeners) {
						l.saveResults();
					}
					primaryStage.close();
				}
			});

			btnPrintAllBallots.setOnAction(new EventHandler<ActionEvent>() {
				public void handle(ActionEvent event) {
					try {
						Stage stage = new Stage();
						Text ballotText = new Text();
						String str = "";
						for (ElctEventsListener l : allListeners) {
							str += l.getBallots();
						}
						ballotText.setText(str);
						BorderPane root = new BorderPane(ballotText);
						root.setBottom(defaultClose);
						root.setPadding(new Insets(25));
						ScrollPane sp = new ScrollPane();
						sp.setContent(root);
						Scene scene = new Scene(sp, 900, 600); 
						stage.setTitle("All ballots");
						stage.setScene(scene);
						stage.setResizable(false);
						stage.centerOnScreen();
						defaultClose.setOnAction(new EventHandler<ActionEvent>() {
							@Override 
							public void handle(ActionEvent arg0) {
								stage.close();
							}
						});
						stage.show();
					}
					catch(Exception e) {
						e.printStackTrace();
					}
				}
			});

			btnPrintResults.setOnAction(new EventHandler<ActionEvent>() {
				public void handle(ActionEvent event) {
					try {
						if(electionsTookPlace) {
							Stage stage = new Stage();
							Text resultTxt = new Text();
							String str = "";
							for (ElctEventsListener l : allListeners) {
								str += l.getResults();
							}
							resultTxt.setText(str);
							BorderPane root = new BorderPane(resultTxt);
							root.setBottom(defaultClose);
							root.setPadding(new Insets(25));
							ScrollPane sp = new ScrollPane();
							sp.setContent(root);
							Scene scene = new Scene(sp, 900, 600); 
							stage.setTitle("Elections results");
							stage.setScene(scene);
							defaultClose.setOnAction(new EventHandler<ActionEvent>() {
								@Override 
								public void handle(ActionEvent arg0) {
									stage.close();
								}
							});
							stage.show();
						}
						else {
							Stage stage = new Stage();
							Label noElectionslbl = new Label("No results yet.\nYou must operate elections at least one.");
							stage.setTitle("No elections occured");
							VBox vbox = new VBox(25, noElectionslbl, defaultClose);
							vbox.setPadding(new Insets(20));
							stage.setAlwaysOnTop(true);
							stage.setResizable(false);
							stage.centerOnScreen();
							Scene scene = new Scene(vbox, 290, 120);
							stage.setScene(scene);
							defaultClose.setOnAction(new EventHandler<ActionEvent>() {
								@Override 
								public void handle(ActionEvent arg0) {
									stage.close();
								}
							});
							stage.show();
						}
					}
					catch(Exception e) {
						e.printStackTrace();
					}
				}
			});

			btnRunElections.setOnAction(new EventHandler<ActionEvent>() {
				public void handle(ActionEvent event) {
					for (ElctEventsListener l : allListeners) {
						l.initializeElections();
					}
					List<String> voters = new ArrayList<String>();
					for (ElctEventsListener l : allListeners) {
						voters.addAll(l.getVoterNames());
					}
					//	List<String> electionResult = new ArrayList<>();
					try {
						operateElections(voters, 0);
					}
					catch(Exception e) {
						e.printStackTrace();
					}
				}
			}
					);
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

	private void handleRadioBallot() {
		ToggleGroup t = new ToggleGroup();
		rbRegularBallot.setToggleGroup(t);
		rbMilitaryBallot.setToggleGroup(t);
		rbCovidBallot.setToggleGroup(t);
		rbMilitaryCovidBallot.setToggleGroup(t);
		rbRegularBallot.setSelected(true);
		EventHandler<ActionEvent> handler = e -> updateBallot();
		rbRegularBallot.setOnAction(handler);
		rbMilitaryBallot.setOnAction(handler);
		rbCovidBallot.setOnAction(handler);
		rbMilitaryCovidBallot.setOnAction(handler);
	}

	private void handleRadioParty() {
		ToggleGroup t = new ToggleGroup();
		rbLeft.setToggleGroup(t);
		rbCenter.setToggleGroup(t);
		rbRight.setToggleGroup(t);
		rbLeft.setSelected(true);
		EventHandler<ActionEvent> handler = e -> updateParty();
		rbLeft.setOnAction(handler);
		rbCenter.setOnAction(handler);
		rbRight.setOnAction(handler);
	}

	private void updateBallot() {
		BallotBox.BallotType ballotType = BallotBox.BallotType.REGULAR;
		if (rbMilitaryBallot.isSelected())
			ballotType = BallotBox.BallotType.MILITARY;
		else if (rbCovidBallot.isSelected())
			ballotType = BallotBox.BallotType.COVID;
		else if (rbMilitaryCovidBallot.isSelected())
			ballotType = BallotBox.BallotType.MILITARY_COVID;
		ballotBoxType.setText(ballotType.name());
	}

	private void updateParty() {
		if (rbLeft.isSelected())
			spectrum = 'L';
		else if (rbCenter.isSelected())
			spectrum = 'C';
		else if (rbRight.isSelected())
			spectrum = 'R';
	}

	private void handleComboVoterAge() {
		for(int i = ElectionsUX.YEAR - 18; i > 1900; i--) { //Voter has to be at least 18 years old
			comboVoterBirth.getItems().add(i);
		}
		comboVoterBirth.getSelectionModel().select(0);
		comboVoterBirth.setOnAction(e -> {
			updateVoter();
		});
	}

	private void handleComboVoterParty() {
		comboVoterParty.getItems().clear();
		for (ElctEventsListener l : allListeners) {
			comboVoterParty.getItems().addAll(l.getPartyNames());
		}
		comboVoterParty.getSelectionModel().select(0);
		comboVoterParty.setOnAction(e -> {
			updateVoter();
		});
	}

	private void handleCheckBoxVoteProtect() {
		isolationCheckbox.setOnAction(e -> updateVoter());
	}

	private void handleComboVote(int currentVoter) {
		comboVote.getItems().clear();
		for (ElctEventsListener l : allListeners) {
			comboVote.getItems().addAll(l.getPartyNames());
		}
		comboVote.getSelectionModel().select(0);
		comboVote.setOnAction(e -> {
			updateVote(currentVoter);
		});
	}

	private void updateVote(int currentVoter) {
		selectedParty = comboVote.getValue();
	}

	private void handleVoterCheckBox() {
		isolationCheckbox.setOnAction(e -> updateVoter());
	}

	private void operateElections(List<String> voters, int voterIndex) {
		handleComboVote(voterIndex);
		handleCheckBoxVoteProtect();
		Stage stage = new Stage();
		Label voterNamelbl = new Label("Select party:");
		Label voterprotectlbl = new Label("Wears a protective suit:");
		stage.setTitle(voters.get(voterIndex) + "'s vote");
		GridPane gpRoot = new GridPane();
		gpRoot.setPadding(new Insets(10));
		gpRoot.setHgap(10);
		gpRoot.setVgap(10);
		Scene scene = new Scene(gpRoot, 400, 300); 
		stage.setScene(scene);	
		gpRoot.add(voterprotectlbl, 0, 0);
		gpRoot.add(isolationCheck, 1, 0);
		gpRoot.add(voterNamelbl, 0, 1);
		gpRoot.add(comboVote, 1, 1);
		gpRoot.add(btnVote, 0, 3);
		isolationCheck.setSelected(false);
		for (ElctEventsListener l : allListeners) {
			if (!(l.getVoterIsolation(voterIndex))) {
				isolationCheck.setDisable(true);
			}
			if (l.getVoterIsolation(voterIndex)) {
				isolationCheck.setDisable(false);
			}
		}
		stage.setResizable(false);
		stage.centerOnScreen();
		stage.show();
		btnVote.setOnAction(new EventHandler<ActionEvent>() {
			@Override 
			public void handle(ActionEvent arg0) {
				for (ElctEventsListener l : allListeners) {
					if(l.getVoterIsolation(voterIndex) != isolationCheck.isSelected()) {
						Stage stage = new Stage();
						Label noProtectlbl = new Label("An isolated citizen cannot vote without a protective suit.\nVote denied");
						stage.setTitle("No protection");
						BorderPane pane = new BorderPane(noProtectlbl);
						pane.setBottom(defaultClose);
						pane.setPadding(new Insets(20));
						stage.setAlwaysOnTop(true);
						stage.setResizable(false);
						stage.centerOnScreen();
						Scene scene = new Scene(pane, 340, 100);
						stage.setScene(scene);
						stage.show();

						defaultClose.setOnAction(new EventHandler<ActionEvent>() {
							@Override
							public void handle(ActionEvent arg0) {
								stage.close();
							}
						});
					}
					else {
						l.vote(voterIndex, comboVote.getValue());
					}
				}
				stage.close();
				if(voterIndex < voters.size()-1) {
					operateElections(voters, voterIndex+1);
					//					if(voterIndex < voters.size()-2) {
					//						updateVote(voterIndex+1);
					//					}
				}
				else {
					electionsTookPlace = true;
				}
			}
		});
	}

	private void updateVoter() {
		yearOfBirth = comboVoterBirth.getValue();
		votersParty = comboVoterParty.getValue();
		if (ElectionsUX.YEAR - yearOfBirth > 21) {
			carryWeaponCheckbox.setSelected(false);
			carryWeaponCheckbox.setDisable(true);
		}
		if (ElectionsUX.YEAR - yearOfBirth <= 21) {
			carryWeaponCheckbox.setDisable(false);
		}
		isIsolated = isolationCheckbox.isSelected() ? true : false;
		carryWeapon = carryWeaponCheckbox.isSelected() ? true : false;
	}

	@Override
	public void registerListener(ElctEventsListener newListener) {
		allListeners.add(newListener);
	}
}
