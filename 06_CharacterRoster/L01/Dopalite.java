package L01;

public class Dopalite extends BaseClass implements Shapeshifting {
	public Dopalite(String name) {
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
//        if (index == STRENGTH) {
//            min = 2; max = 12;
//        } if (index == DEXTERITY) {
//            min = 5; max = 20;
//        } if (index == PERCEPTION) {
//            min = 4; max = 19;
//        }
//        attributes[index] = Math.max(min, Math.min(max, value));
//    }
//or....
	@Override
	public void setAttribute(int index, int value) {
		attributes[index] = value;
	}

	@Override
	public void rollAttributes() {
		for (int i = 0; i < attributes.length; i++) {
			if (i == STRENGTH)
				setAttribute(i, roll(2, 6, 0));
			else if (i == DEXTERITY)
				setAttribute(i, roll(5, 4, 0));
			else if (i == PERCEPTION)
				setAttribute(i, roll(5, 4, -1));
			else
				setAttribute(i, roll(3, 6, 0)); // 3d6
		}
	}

	@Override
	public void changeShape(String shape) {
		System.out.println(name + " is changing into " + shape);
	}

	@Override
	public String getRace() {
		return "Dopalite";
	}

	@Override
	public String toString() {
		return super.toString() + "Race: " + getRace() + "\n";
	}
}
