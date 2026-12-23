package C09;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class Process implements Comparable<Process> {
	
	String name;
	int pid;
	int priority;
	
	public Process(String nm, int i, int pr) {
		name = nm;
		pid = i;
		priority = pr;
	}
	
	@Override
	public int compareTo(Process o) {
		return pid - o.pid;
	}
	
	public String toString() {
		return name + " (" + pid + ") priority " + priority;
	}
	
	public static void main(String[] args) {
		Process[] test = new Process[]{
			new Process("javac", 11, 3),
			new Process("emacs", 13, 4),
			new Process("gdb", 10, 2),
			new Process("init", 1, 1)
		};
		
		Arrays.sort(test);
		System.out.println(Arrays.toString(test));
		
		ProcessCompareNames pcn = new ProcessCompareNames();
		Arrays.sort(test, pcn);
		System.out.println(Arrays.toString(test));
		
		Arrays.sort(test, new Comparator<Process>() {

			@Override
			public int compare(Process o1, Process o2) {
				return o1.priority - o2.priority;
			}
			
		});
		System.out.println(Arrays.toString(test));
	}

	

}
