package L01;

public abstract class BaseClass implements Cloneable{
	public static final int STRENGTH = 0;
    public static final int STAMINA = 1;
    public static final int DEXTERITY = 2;
    public static final int INTELLIGENCE = 3;
    public static final int PERCEPTION = 4;
    public static final int SOCIALITY = 5;

    public static final String[] ATTRIBUTE_NAMES = {
        "Strength", "Stamina", "Dexterity", "Intelligence", "Perception", "Sociality"
    };

    public String name;
    
    
    public String getName() {
        return name;
    }
    public int getStrength() {
        return STRENGTH;
    }
    public int getStamina() {
        return STAMINA;
    }
    public int getDexterity() {
        return DEXTERITY;
    }
    public int getIntelligence() {
        return INTELLIGENCE;
    }
    public int getPerception() {
        return PERCEPTION;
    }
    public int getSociality() {
        return SOCIALITY;
    }
    
    public abstract String getRace();
    
//    @Override
//    public BaseClass clone() {
//        try {
//            return (BaseClass) super.clone();
//        } catch (CloneNotSupportedException e) {
//            throw new AssertionError(); // 不太可能触发
//        }
//    }
    
    
    protected int[] attributes = new int[6];
    
    public int str, sta, dex, int_, per, soc;

    public BaseClass(String name) {
        this.name = name;
    }
    
    public void setStats(int str, int sta, int dex, int int_, int per, int soc) {
        this.str = str;
        this.sta = sta;
        this.dex = dex;
        this.int_ = int_;
        this.per = per;
        this.soc = soc;
    }
    
    public void setStr(int str) {
        this.str = str;
    }

    public void setSta(int sta) {
        this.sta = sta;
    }

    public void setDex(int dex) {
        this.dex = dex;
    }

    public void setInt(int int_) {
        this.int_ = int_;
    }

    public void setPer(int per) {
        this.per = per;
    }

    public void setSoc(int soc) {
        this.soc = soc;
    }
    

    public abstract int getAttribute(int index);
    public abstract void setAttribute(int index, int value);
    public abstract void rollAttributes();

    public int roll(int dice, int sides, int mod) {
        int total = 0;
        for (int i = 0; i < dice; i++) {
            total += (int)(Math.random() * sides) + 1;
        }
        return total + mod;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name + "\n");
        for (int i = 0; i < attributes.length; i++) {
            sb.append(ATTRIBUTE_NAMES[i]).append(": ").append(attributes[i]).append("\n");
        }
        return sb.toString();
    }
}
