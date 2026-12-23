package C09;

import java.util.Comparator;

public class ProcessCompareNames implements Comparator<Process>{

	@Override
	public int compare(Process o1, Process o2) {
		return o1.name.compareTo(o2.name);
	}

}
