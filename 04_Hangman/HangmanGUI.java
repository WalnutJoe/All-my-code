package L10;

// 导入图形界面相关类
import javax.swing.*; // 提供 JFrame, JPanel, JLabel, JButton 等 GUI 控件
import java.awt.*; // 提供颜色、布局管理器、字体等
import java.awt.event.*; // 提供事件监听器，如 ActionListener

// 导入文件处理和集合类
import java.io.File; // 表示文件对象
import java.io.FileNotFoundException; // 文件未找到异常
import java.util.List; // 接口，表示有序元素列表
import java.util.ArrayList; // 实现 List 接口的类
import java.util.Set; // 接口，表示不重复元素集合
import java.util.HashSet; // 实现 Set 接口的类
import java.util.Random; // 随机数生成器
import java.util.Scanner; // 用于读取文件或输入

// 类声明，HangmanGUI 是主类，继承 JFrame 表示它是一个窗口
public class HangmanGUI extends JFrame {
    // 最大允许猜错次数
    private static final int MAX_GUESSES = 6;
    // 要读取的字典文件名称
    private static final String DICTIONARY_FILE = "dictionary.txt";

    // 成员变量定义：
    private List<String> dictionary; // 用于存放从文件读取的单词
    private String wordToGuess; // 当前被选择要猜的单词
    private Set<Character> correctGuesses; // 玩家猜对的字符集合
    private Set<Character> incorrectGuesses; // 玩家猜错的字符集合

    // 图形界面组件：
    private JLabel wordLabel; // 显示单词当前状态（下划线或字母） 
    private JLabel wordLengthLabel; // 显示剩余猜测次数的大数字
    private JButton[] letterButtons; // 储存26个字母按钮

    private JPanel lettersPanel; // 放置键盘字母的面板
    private JPanel leftPanel; // 左边显示剩余次数的面板
    private JPanel rightPanel; // 右边显示单词与键盘的面板

    // 构造函数：构建界面并初始化游戏
    //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    public HangmanGUI() {
        loadDictionary(DICTIONARY_FILE); // 加载词典
        setupGUI(); // 设置界面
        startNewGame(); // 启动新游戏
    }
    //~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

    // 加载词典文件的方法
    private void loadDictionary(String filename) {
        dictionary = new ArrayList<>(); // 初始化列表
        try (Scanner scanner = new Scanner(new File(filename))) { // 创建文件扫描器
            while (scanner.hasNext()) {
                String word = scanner.next().toUpperCase(); // 转为大写
                if (word.length() >= 5) { // 至少5个字母才有效
                    dictionary.add(word); // 添加到字典
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error! Dictionary file not found!");
            System.exit(0); // 退出程序
        }
    }

    // 设置图形界面方法
    private void setupGUI() {
        setTitle("Hangman Game"); // 设置窗口标题
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 点击关闭按钮时退出
        setSize(720, 540); // 设置窗口大小
        setLayout(new BorderLayout()); // 总体布局为边界布局，分为上下左右中

        getContentPane().setBackground(new Color(30, 60, 180)); // 设置窗口背景色为深蓝色

        // 剩余猜测次数标签（左侧大数字）
        // 创建一个JLabel标签，显示剩余猜测次数，使用SwingConstants.CENTER居中显示
        wordLengthLabel = new JLabel(String.valueOf(MAX_GUESSES), SwingConstants.CENTER);
        wordLengthLabel.setFont(new Font("Serif", Font.BOLD, 200)); // 设置字体样式，粗体，字号200，Serif字体
        wordLengthLabel.setForeground(Color.WHITE); // 白色字体

        // 单词显示标签，同理
        wordLabel = new JLabel("", SwingConstants.CENTER);
        wordLabel.setFont(new Font("Serif", Font.BOLD, 50));
        wordLabel.setForeground(Color.YELLOW);

        // 左侧面板设置，主要是加入左侧的大数字
        leftPanel = new JPanel(new BorderLayout()); // 使用边界布局，分为上下左右中
        leftPanel.setOpaque(false); // 设置为透明以显示背景色
        leftPanel.add(wordLengthLabel, BorderLayout.CENTER); // 中央放置大数字标签
        add(leftPanel, BorderLayout.WEST); // 添加到主窗口左侧

        // 右侧面板设置，下面编写按钮后用到了，用于承载按钮
        rightPanel = new JPanel(new BorderLayout());// 使用边界布局，分为上下左右中
        rightPanel.setOpaque(false);// 设置为透明以显示背景色

        // 顶部显示单词
        JPanel topRight = new JPanel(new BorderLayout());// 使用边界布局，分为上下左右中
        topRight.setOpaque(false);// 设置为透明以显示背景色
        topRight.add(wordLabel, BorderLayout.CENTER);// 把单词显示放在顶部中间
        rightPanel.add(topRight, BorderLayout.NORTH);// 添加到主窗口北侧

        // 键盘按键区域
        // 创建用于放字母按钮的面板，使用GridLayout网格布局，6行1列0间隔
        lettersPanel = new JPanel(new GridLayout(6, 1, 0, 0)); // 六行，每行一排
        lettersPanel.setOpaque(false); // 设置为透明以显示背景色

        // 设计键盘字母分布（6行）
        String[] rows = {
            "ABCDE", "FGHIJ", "KLMNO", "PQRST", "UVWXY", "Z"
        };

        letterButtons = new JButton[26]; // 初始化按钮数组
        int idx = 0; // 当前按钮索引

        // 为每一行字母生成按钮并添加
        for (String row : rows) { //遍历每一行，或者说遍历类似ABCDE的字符串
            JPanel rowPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
            //使用FlowLayout向右对齐，水平和垂直间隔为0
            rowPanel.setOpaque(false); // 设置为透明以显示背景色（不是按钮透明）
            for (char ch : row.toCharArray()) { //另一组遍历，遍历这一行的每个字母
                JButton btn = new JButton(String.valueOf(ch)); //根据字母创建一个Jbutton
                btn.setFont(new Font("SansSerif", Font.BOLD, 20)); //设置按钮字体为SansSerif，加粗字号20
                btn.setFocusable(false); // 不获得焦点，禁止按钮获得焦点，避免焦点框影响观感
                btn.addActionListener(new GuessHandler(ch)); // 点击这个按钮时，触发猜测逻辑，开始判定猜测是否正确
                letterButtons[idx++] = btn; //将按钮存入数组，可以统一操作，例如统一禁用以及启用
                rowPanel.add(btn); //将按钮添加到当前行的面板
            }
            lettersPanel.add(rowPanel); // 添加整行到主面板
        }
        rightPanel.add(lettersPanel, BorderLayout.CENTER); // 添加键盘到右侧中部

        add(rightPanel, BorderLayout.CENTER); // 添加右侧面板
        
        JButton resetButton = new JButton("Reset"); // 添加一个重置按钮
        resetButton.setFont(new Font("SansSerif", Font.PLAIN, 20)); // 设置按钮字体为SansSerif，加粗字号20
        resetButton.setFocusable(false); // 不获得焦点，禁止按钮获得焦点，避免焦点框影响观感
        
        resetButton.addActionListener(e -> startNewGame()); //很简单，再跑一遍startNewGame就好了
        
        JPanel bottomPanel = new JPanel(); // 创建下方区域面板
        bottomPanel.setOpaque(false); // 下方区域不透明
        bottomPanel.add(resetButton); // 将重置按钮添加入这个区域面板
        add(bottomPanel, BorderLayout.SOUTH); //区域面板放在底部
        
        setVisible(true); // 显示窗口
    }

    // 开始新一轮游戏
    private void startNewGame() {
        wordToGuess = dictionary.get(new Random().nextInt(dictionary.size())); //随机选择一个单词
        correctGuesses = new HashSet<>(); // 为玩家猜测过的正确的字母添加一个Hashset
        incorrectGuesses = new HashSet<>(); // 为玩家猜测过的错误的字母添加一个Hashset

        for (JButton btn : letterButtons) {
            btn.setEnabled(true); // 遍历所有按钮，所有按钮启用
        }

        wordLengthLabel.setText(String.valueOf(MAX_GUESSES)); // 初始化剩余猜测次数
        updateDisplay(); // 更新单词显示，显示我们要猜测的单词的现状
        System.out.println("[DEBUG] The word is: \n" + wordToGuess); // 控制台DEBUG
    }

    // 更新界面显示方法
    private void updateDisplay() {	
    	StringBuilder sb = new StringBuilder();
    	for (char c : wordToGuess.toCharArray()) { //遍历每一个字符，如果这个字符被猜中，那么显示它，否则显示_
    		if (correctGuesses.contains(c)) {
    			sb.append(c).append(' '); //记得空格
    		} else {
    			sb.append("_ ");
    		}
    	}
    	wordLabel.setText(sb.toString().trim()); //把拼好的字符串放到wordLabel里面显示，trim去掉头尾多余的空格
    	int guessesLeft = MAX_GUESSES - incorrectGuesses.size(); //设置一个新的数字，应该是总猜测次数减去已经猜测的次数
    	wordLengthLabel.setText(String.valueOf(guessesLeft)); //将剩余猜测的次数放进去显示
    }

    // 检查是否所有字母都已猜中
    private boolean allGuessed() {
        for (char c : wordToGuess.toCharArray()) { //在已经猜过的字母里面使用.contains查找正确答案的每一个字母，直到最后，一旦发现不在里面，直接返回false
            if (!correctGuesses.contains(c)) return false;
        }
        return true;
    }

    // 游戏结束处理：显示结果，禁用所有按钮
    private void endGame(boolean won) { //游戏结束，若收到true则获得won标签表示赢了
        for (JButton btn : letterButtons) { //遍历所有按钮，禁用全部
            btn.setEnabled(false);
        }

        if (won) { //新窗口，打印输赢和单词
            JOptionPane.showMessageDialog(this, "You win! The word was: " + wordToGuess);
        } else {
            JOptionPane.showMessageDialog(this, "You lost! The word was: " + wordToGuess);
        }
    }

    // 内部类：按钮点击的事件处理器
    private class GuessHandler implements ActionListener {
        private char guess; // 本次猜测的字符

        public GuessHandler(char c) {
            this.guess = c; // 重新设置一下
        }

        public void actionPerformed(ActionEvent e) {
            ((JButton) e.getSource()).setEnabled(false); // 禁用当前猜测字符对应的按钮
            if (wordToGuess.indexOf(guess) >= 0) { //找一下本次猜测的字母是否在需要猜测的单词里面至少有一个
                correctGuesses.add(guess); // 猜对，放入猜对组合
            } else {
                incorrectGuesses.add(guess); // 猜错，放入猜错组合
            }

            updateDisplay(); // 更新界面

            if (allGuessed()) { //在已经猜过的字母里面使用.contains查找正确答案的每一个字母，直到最后，一旦发现不在里面，说明猜测未结束，继续游戏
                endGame(true); //游戏结束，赢了，传递true
            } else if (incorrectGuesses.size() >= MAX_GUESSES) { //已经猜错的字母数大于等于最大猜测次数，输了
                endGame(false); //游戏结束，输了，传递false
            }
        }
    }

    // 主函数，启动 GUI 程序
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HangmanGUI());
        
    }
}
