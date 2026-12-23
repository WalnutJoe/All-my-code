package L08;

import java.io.*;
import java.util.*;

public class Hangman {

	private static final int MAX_INCORRECT_GUESSES = 6; // 最高猜测次数
	private static final String DICTIONARY_FILE = "dictionary.txt"; // 文件地点

	public static void main(String[] args) {
		List<String> dictionary = loadDictionary(DICTIONARY_FILE); // 使用list存储所有单词，叫dictionary
		if (dictionary.isEmpty()) { // 如果单词是空的，return杀掉程序
			System.out.println("No valid words in dictionary. Exiting.");
			return;
		}

		Scanner input = new Scanner(System.in); // 建立sc
		System.out.println("Welcome to Hangman!");

		while (true) { // 游戏开始循环，直到不继续玩
			String wordToGuess = getRandomWord(dictionary); // 随机在dictionary中选择一个单词作为本轮的答案
			playGame(wordToGuess, input); // 开始本轮游戏

			System.out.print("Do you want to play again? (y/n): ");
			String response = input.nextLine().trim().toLowerCase(); //是否开始下一轮打字，去掉空格变成小写，若为y，开始下一轮循环，否则break程序结束
			if (!response.equals("y")) {
				System.out.println("Thank you for playing!");
				break;
			}
		}

		input.close();
	}

	// 使用list存储所有单词，被第13行引用，这里是为了将找到的txt中的单词剥离出来
	private static List<String> loadDictionary(String filename) {
		List<String> words = new ArrayList<>(); // 建立list
		try (Scanner scanner = new Scanner(new File(filename))) {
			while (scanner.hasNext()) { // 开始循环，如果文件中还有下一行，继续，否则停止循环
				String word = scanner.next().toUpperCase(); // 读取文件中的下一行，变成大写后暂时存入String word
				if (word.length() >= 5) { // 将所有长度大于等于5的word加入words List
					words.add(word);
				}
			}
		} catch (FileNotFoundException e) { // 防止报错崩溃，找不到文件就抛出找不到
			System.out.println("Error: Dictionary file not found.");
		}
		return words; // 文件存储成功，返回整个words list
	}

	// 第22行的具体，随机在dictionary中选择一个单词作为本轮的答案，这里是如何随机
	private static String getRandomWord(List<String> words) {
		Random rand = new Random(); // 建立random
		return words.get(rand.nextInt(words.size())); // 一口气完成，返回.get到的随机一个，最大范围为words.size()
	}

	// 本轮游戏开始，第23行
	private static void playGame(String word, Scanner input) {
		Set<Character> correctGuesses = new HashSet<>(); // 为玩家猜测过的正确的字母添加一个Hashset
		Set<Character> incorrectGuesses = new HashSet<>();// 为玩家猜测过的错误的字母添加一个Hashset
		// 本来想用Set<String>来着，一个大佬告诉我单个的老实用Character，没办法了，转换吧

		while (true) { // 开始循环直到生命结束或者猜测成功
			System.out.println("\nHidden Word: " + getMaskedWord(word, correctGuesses)); // 将答案和玩家正确猜测的字母传递到getMaskedWord，等待返回类似
																							// _ _ A _B
			System.out.println("Incorrect Guesses: " + getIncorrectLetters(incorrectGuesses)); // 将玩家猜错的字母传递到getIncorrectLetters，等待返回类似
																								// O R Z
			System.out.println("Life Left: " + (MAX_INCORRECT_GUESSES - incorrectGuesses.size())); // 找出incorrectGuesses有几个字母，和最高猜测次数相减，得出剩余猜测次数

			System.out.println("[DEBUG] The word is: " + word); // DEBUG测试，直接给出答案

			System.out.print("Enter next guess: ");
			String guessInput = input.nextLine().toUpperCase(); // 输入下一次猜测

			if (guessInput.length() != 1 || !Character.isLetter(guessInput.charAt(0))) { // 检测是否长度不为一或者输入的第一个不是字母
				System.out.println("Invalid input. Please enter a single letter."); // 告知错误重新循环
				continue;
			}

			char guess = guessInput.charAt(0); // 将String的第一个变成char

			if (correctGuesses.contains(guess) || incorrectGuesses.contains(guess)) { // 检测是否猜过这个字母，方法为使用.contains查找猜对的和猜错的HashSet中是否有这个字母
				System.out.println("You've already guessed that letter."); // 告知错误重新循环
				continue;
			}

			if (word.contains(String.valueOf(guess))) { // 检测此次猜测是否正确，方法为使用.contains在word（正确答案）中查找（将我们输入的guess转换为String）是否在里面
				correctGuesses.add(guess); // 是，那么就加入在correctGuesses中
				System.out.println("Good guess!");
			} else {
				incorrectGuesses.add(guess); // 不是，那么就加入到incorrectGuesses中
				System.out.println("Sorry, there were no " + guess + "'s.");
			}

			if (allLettersGuessed(word, correctGuesses)) { // 判断是否赢了，向allLettersGuessed传递正确答案和已经猜过的字母，等待回复
				System.out.println("\nWord found. Well done!");
				System.out.println("The word was: " + word); // 赢了，break
				break;
			}

			if (incorrectGuesses.size() >= MAX_INCORRECT_GUESSES) { // 判断是否输了，如果猜错的Hashset中的字母大于等于最大猜测次数，失败
				System.out.println("\nYou've run out of guesses. You lost!");
				System.out.println("The word was: " + word); // 输了，break
				break;
			}
		}
	}

	// 第65行，返回类似 _ R _ D _
	private static String getMaskedWord(String word, Set<Character> correctGuesses) {
		StringBuilder sb = new StringBuilder(); // 建立StringBuilder
		for (char c : word.toCharArray()) { // word.toCharArray()把正确答案变成一个字符组，然后遍历整个字符组
			if (correctGuesses.contains(c)) { // 判断这个字符是否已经被猜中，方法为使用.contains在正确的猜测中找这个字符
				sb.append(c).append(" "); // StringBuilder添加这个字符和空格
			} else { // 此字符未猜中，添加_ 一直遍历结束
				sb.append("_ ");
			}
		}
		return sb.toString().trim(); // 返回StringBuilder外加.trim()去除前后空格
	}

	// 第66行，将玩家猜错的字母传递到getIncorrectLetters，等待返回类似 O R Z
	private static String getIncorrectLetters(Set<Character> incorrectGuesses) {
		if (incorrectGuesses.isEmpty()) // 检测猜错字母的Hashset是否为空，是则返回空
			return "";
		StringBuilder sb = new StringBuilder(); // 若不为空，建立StringBuilder
		for (char c : incorrectGuesses) { // 遍历猜错字母的Hashset，每一个字母都在StringBuilder里加上它们和空格
			sb.append(c).append(" ");
		}
		return sb.toString().trim(); // 返回StringBuilder外加.trim()去除前后空格
	}

	// 第94行，判断是否赢了
	private static boolean allLettersGuessed(String word, Set<Character> correctGuesses) {
		for (char c : word.toCharArray()) { // word.toCharArray()把正确答案变成一个字符组，然后遍历整个字符组
			if (!correctGuesses.contains(c)) // 在已经猜过的字母里面使用.contains查找正确答案的每一个字母，直到最后，一旦发现不在里面，直接返回false
				return false;
		}
		return true; //查找完全部字母，没有被返回false，恭喜，赢了，返回true
	}

}
