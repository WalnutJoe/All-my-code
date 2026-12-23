package L03;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import L01.*;


import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class RosterTest {
    Roster testRoster;

    @BeforeEach
    void setUp() {
       testRoster = new Roster();
    }

    @Test
    void getEmptyRosterAsString() {
        String s = testRoster.getRosterAsString();
        Scanner sc = new Scanner(s);
        for (int i = 1; i < 21; i++) {
            assertEquals (sc.nextInt(), i);
        }
    }

    @Test
    void getRosterAsString() {
        Human human = new Human("Test Human");
        Dopalite dopalite = new Dopalite("Test Dopalite");
        testRoster.setSlot(1, human);
        testRoster.setSlot(2, dopalite);

        String s = testRoster.getRosterAsString();
        Scanner sc = new Scanner(s);
        assertTrue(sc.nextLine().equals("1 Human Test Human"));
        assertTrue(sc.nextLine().equals("2 Dopalite Test Dopalite"));
        for (int i = 3; i < 21; i++) {
            assertEquals (sc.nextInt(), i);
        }
    }

    @Test
    void promptForEmptySlot() {
        testRoster.setSlot(5, new Human("test"));
        int n = testRoster.promptForEmptySlot(new Scanner("23\nq\n5\n1\n"));
        assertEquals(n, 1);
    }

    @Test
    void promptForEmptySlotWhenSlotsFull() {
        BaseClass human = new Human("test Human");
        BaseClass dopalite = new Dopalite("test Dopalite");
        for (int i = 0; i < 20; i+=2) {
            testRoster.setSlot(i+1, human);
            testRoster.setSlot(i+2, dopalite);
        }
        System.out.println(testRoster.getRosterAsString());
        assertThrows(NoAvailableSlotsException.class, ()->testRoster.promptForEmptySlot(new Scanner("23 0 5 1")));
    }

    @Test
    void promptForFullSlot() {
        BaseClass human = new Human("test human");
        testRoster.setSlot(5, human);
        int n = testRoster.promptForFullSlot(new Scanner("23\nq\n1\n5\n"));
        assertEquals(n, 5);
    }

    @Test
    void promptForFullSlotWhenEmpty() {
        assertThrows(NoAvailableSlotsException.class, ()->testRoster.promptForFullSlot(new Scanner("23 0 5 1")));
    }

    @Test
    void generateCharacter() {
        Scanner sc = new Scanner("1\n0\n11\n1\nBob Builder\n");
        testRoster.generateCharacter(sc);
        BaseClass c = testRoster.getSlot(1);
        assertNotNull(c);
        assertEquals(c.toString().contains("Human"), true);
        sc = new Scanner("2\n2\nDrizzt\n");
        testRoster.generateCharacter(sc);
        c = testRoster.getSlot(2);
        assertNotNull(c);
        assertEquals(c.toString().contains("Dopalite"), true);
        sc.close();
    }

    @Test
    void CopyCharacter() {
        testRoster.setSlot(1, new Human("test human"));
        Scanner sc = new Scanner("1 2");
        testRoster.copyCharacter(sc);
        BaseClass c = testRoster.getSlot(1);
        BaseClass c2 = testRoster.getSlot(2);
        assertTrue(c.toString().equals(c2.toString()));
    }
    
    @Test
    void saveAndLoad() {
        testRoster.setSlot(1, new Human("test human"));
        BaseClass save = testRoster.getSlot(1);
        String nameBefore = save.getName();
        int strBefore = save.getStrength();
        int staBefore = save.getStamina();
        int dexBefore = save.getDexterity();
        int intBefore = save.getIntelligence();
        int perBefore = save.getPerception();
        int socBefore = save.getSociality();
        
        testRoster.saveRoster();
        testRoster = null;
        Roster testRoster2 = new Roster();
        testRoster2.loadRoster("roster.csv");
        assertNotNull(testRoster2);
        
        BaseClass load = testRoster2.getSlot(1);
        assertEquals(nameBefore, load.getName());
        assertEquals(strBefore, load.getStrength());
        assertEquals(staBefore, load.getStamina());
        assertEquals(dexBefore, load.getDexterity());
        assertEquals(intBefore, load.getIntelligence());
        assertEquals(perBefore, load.getPerception());
        assertEquals(socBefore, load.getSociality());
        
    }
    
}