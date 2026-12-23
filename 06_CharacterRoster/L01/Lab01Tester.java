package L01;

public class Lab01Tester {

    public static void main(String[] args) {
        // Make sure the Human works
        Human testHuman = new Human("Bob Builder");
        while (testHuman.getAttribute(BaseClass.DEXTERITY) < 16)
            testHuman.rollAttributes();
        System.out.println(testHuman);
        testHuman.negotiate("Salary");
        System.out.println();

        // Make sure the Dopalite works
        Dopalite testDopalite = new Dopalite("fizztle strad");
        int bobInt = testHuman.getAttribute(BaseClass.INTELLIGENCE);
        while (testDopalite.getAttribute(BaseClass.INTELLIGENCE) > bobInt)
            testDopalite.rollAttributes();
        System.out.println(testDopalite);
        testDopalite.changeShape("Trump");
    }
}
