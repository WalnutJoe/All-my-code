package L01;

public class Human extends BaseClass implements Diplomacy {
    public Human(String name) {
        super(name);
        rollAttributes();
    }

    @Override
    public int getAttribute(int index) {
        return attributes[index];
    }

//    @Override
//    public void setAttribute(int index, int value) {
//        int min = 3, max = 18;
//        if (index == INTELLIGENCE) {
//            min = 2; max = 17;
//        } if (index == SOCIALITY) {
//            min = 4; max = 19;
//        }
//        attributes[index] = Math.max(min, Math.min(max, value));
//    }
//	
//or....
    @Override
    public void setAttribute(int index, int value) {
	    attributes[index] = value;
    }

    @Override
    public void rollAttributes() {
        for (int i = 0; i < attributes.length; i++) {
        	if (i == SOCIALITY) 
        		setAttribute(i, roll(3, 6, 1));
        	else if (i == INTELLIGENCE)
        		setAttribute(i, roll(3, 6,-1));
        	else
        		setAttribute(i, roll(3, 6, 0));  // 3d6
        }
    }

    @Override
    public void negotiate(String topic) {
        System.out.println(name + " is negotiating " + topic);
    }

    @Override
    public String getRace() {
        return "Human";
    }

    @Override
    public String toString() {
        return super.toString() + "Race: " + getRace() + "\n";
    }
}

