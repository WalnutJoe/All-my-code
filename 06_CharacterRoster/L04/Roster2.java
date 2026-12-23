package L04;

import java.util.InputMismatchException;
import java.util.Scanner;

import java.io.*;
import java.util.*;

import L01.*;

public class Roster2 {
	final static int ROSTER_SIZE = 20;
	private BaseClass[] characters;

	public Roster2() {
		characters = new BaseClass[ROSTER_SIZE];
	}

	public void showMenu() {
		System.out.println("""
				MAIN MENU
				=========
				1. View Roster
				2. Create Character
				3. Copy Character
				4. Delete Character
				5. View Character
				6. Save Roster
				7. Load Roster
				8. exit
				""");
	}

	public void setSlot(int slot, BaseClass character) {
		characters[slot - 1] = character;
	}

	public BaseClass getSlot(int slot) {
		return characters[slot - 1];
	}

	public String getRosterAsString() {
		System.out.println("Character Roster");
		StringBuilder str = new StringBuilder("");
		for (int i = 0; i < ROSTER_SIZE; i++) {
			str.append((i + 1)).append(" ");
			try {
				BaseClass c = characters[i];
				str.append(c.getClass().getSimpleName()).append(" ").append(c.getName());
			} catch (NullPointerException e) {
				str.append("");
			}
			str.append("\n");
		}
		return str.toString();
	}

	public int promptForEmptySlot(Scanner sc) throws NoAvailableSlotsException {
		boolean hasEmpty = false;
		for (BaseClass c : characters) {
			if (c == null) {
				hasEmpty = true;
				break;
			}
		}
		if (!hasEmpty)
			throw new NoAvailableSlotsException();

		int slot = -1;
		while (true) {
			System.out.print("Select empty slot (0 to exit): ");
			try {
				slot = sc.nextInt();
				if (slot == 0)
					return 0;
				if (slot < 1 || slot > ROSTER_SIZE) {
					System.out.println("Invalid slot number.");
					continue;
				}
				if (characters[slot - 1] != null) {
					System.out.println("There already is a character in that slot.");
				} else {
					return slot;
				}
			} catch (InputMismatchException e) {
				System.out.println("Please enter a valid number.");
				sc.next();
			}
		}
	}

	public int promptForFullSlot(Scanner sc) throws NoAvailableSlotsException {
		boolean hasFull = false;
		for (BaseClass c : characters) {
			if (c != null) {
				hasFull = true;
				break;
			}
		}
		if (!hasFull)
			throw new NoAvailableSlotsException();

		int slot = -1;
		while (true) {
			System.out.print("Select character slot (0 to exit): ");
			try {
				slot = sc.nextInt();
				if (slot == 0)
					return 0;
				if (slot < 1 || slot > ROSTER_SIZE) {
					System.out.println("Invalid slot number.");
					continue;
				}
				if (characters[slot - 1] == null) {
					System.out.println("There is no character in that slot.");
				} else {
					return slot;
				}
			} catch (InputMismatchException e) {
				System.out.println("Please enter a valid number.");
				sc.next();
			}
		}
	}

	public void generateCharacter(Scanner sc) {
		int slot;
		try {
			slot = promptForEmptySlot(sc);
		} catch (NoAvailableSlotsException e) {
			System.out.println("No slots available.");
			return;
		}
		if (slot == 0)
			return;
		int type;
		while (true) {
			System.out.print("Enter 1 for Human, 2 for Dopalite: ");
			try {
				type = sc.nextInt();
				if (type == 1 || type == 2) {
					break;
				} else {
					System.out.println("Please enter a valid number.");
				}
			} catch (InputMismatchException e) {
				System.out.println("Please enter a valid number.");
				sc.nextLine();
			}
		}

		sc.nextLine();
		System.out.print("Enter name: ");
		String name = sc.nextLine();

		BaseClass character;
		if (type == 1) {
			character = new Human(name);
		} else if (type == 2) {
			character = new Dopalite(name);
		} else {
			System.out.println("Invalid type.");
			return;
		}

		System.out.println("Character created: " + character);
		setSlot(slot, character);
	}

	public void copyCharacter(Scanner sc) {
		try {
			int from = promptForFullSlot(sc);
			if (from == 0)
				return;

			int to = promptForEmptySlot(sc);
			if (to == 0)
				return;

			BaseClass original = characters[from - 1];
			BaseClass copy = original;
			setSlot(to, copy);
			System.out.println("Copied character to slot " + to);
		} catch (NoAvailableSlotsException e) {
			System.out.println("No available slot to copy.");
		}
	}

	public void deleteCharacter(Scanner sc) {
		try {
			int slot = promptForFullSlot(sc);
			if (slot == 0)
				return;
			setSlot(slot, null);
			System.out.println("Deleted character from slot " + slot);
		} catch (NoAvailableSlotsException e) {
			System.out.println("No characters to delete.");
		}
	}

	public void viewCharacter(Scanner sc) {
		try {
			int slot = promptForFullSlot(sc);
			if (slot == 0)
				return;
			BaseClass character = characters[slot - 1];
			System.out.println(character);
		} catch (NoAvailableSlotsException e) {
			System.out.println("No characters to view.");
		}
	}
	
	public void saveRoster(Scanner sc) {
		System.out.println("save Roster as... ");
		String fileName = sc.nextLine() + ".csv";
		try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
			writer.println("r,name,str,sta,dex,int,per,soc,race");

			for (int i = 0; i < characters.length; i++) {
				BaseClass c = characters[i];
				if (c != null) {
					String line = String.format(
						"%d,%s,%d,%d,%d,%d,%d,%d,%d",
						i,
						c.getName(),
						c.getStrength(),
						c.getStamina(),
						c.getDexterity(),
						c.getIntelligence(),
						c.getPerception(),
						c.getSociality(),
						c.getRace().equals("Human") ? 1 : 2
					);
					writer.println(line);
				}
			}

			System.out.println("Roster saved to CSV file successfully.");
		} catch (IOException e) {
			System.out.println("Error saving to CSV: " + e.getMessage());
		}
	}

	public void loadRoster(Scanner sc) {
		System.out.println("Load Roster... ");
		String fileName = sc.nextLine() + ".csv";
	    try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
	        String line;
	        boolean firstLine = true;
	        while ((line = br.readLine()) != null) {
	            if (firstLine) {
	                firstLine = false;
	                continue;
	            }

	            String[] parts = line.split(",");
	            System.out.println("Load " + parts.length + " num, Load num： " + Arrays.toString(parts));
	            if (parts.length != 9) {
	                System.out.println("bad input(This should not happen unless the file is modified...): " + line);
	                continue;
	            }

	            int r = Integer.parseInt(parts[0]);
	            String name = parts[1];
	            int str = Integer.parseInt(parts[2]);
	            int sta = Integer.parseInt(parts[3]);
	            int dex = Integer.parseInt(parts[4]);
	            int int_ = Integer.parseInt(parts[5]);
	            int per = Integer.parseInt(parts[6]);
	            int soc = Integer.parseInt(parts[7]);
	            int raceCode = Integer.parseInt(parts[8]);

	            BaseClass character;
	            if (raceCode == 1) {
	                character = new Human(name);
	            } else if (raceCode == 2) {
	                character = new Dopalite(name);
	            } else {
	                System.out.println("unknow race: " + raceCode);
	                continue;
	            }

	            // 用 instanceof 判断子类，并调用 setStats
	            if (character instanceof Human h) {
	                h.setStats(str, sta, dex, int_, per, soc);
	            } else if (character instanceof Dopalite d) {
	                d.setStats(str, sta, dex, int_, per, soc);
	            } else {
	                System.out.println("unknow rase");
	                continue;
	            }

	            characters[r] = character;
	        }
	        System.out.println("Roster loaded successfully.");
	    } catch (IOException e) {
	        System.out.println("Error loading CSV: " + e.getMessage());
	    }
	}


	

	public void start() {
		Scanner in = new Scanner(System.in);
		showMenu();
		boolean quit = false;

		while (!quit) {
			System.out.print("Command (0 for list): ");
			try {
				int command = in.nextInt();
				switch (command) {
				case 0 -> showMenu();
				case 1 -> System.out.println(getRosterAsString());
				case 2 -> generateCharacter(in);
				case 3 -> copyCharacter(in);
				case 4 -> deleteCharacter(in);
				case 5 -> viewCharacter(in);
				case 6 -> saveRoster(in);
				case 7 -> loadRoster(in);
				case 8 -> quit = true;
				default -> System.out.println("Invalid command.");
				}
			} catch (InputMismatchException e) {
				System.out.println("Please enter a valid number.");
				in.next();
			}
		}
	}

	public static void main(String[] args) {
		System.out.println("We are at： " + System.getProperty("user.dir"));
//		Case caseInstance = new Case();
		Roster2 roster = new Roster2();
		roster.start();
	}
}
