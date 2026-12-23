package L06;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.*;

public class TreeDirTest {

    private static File testRoot;

    @BeforeAll
    public static void setup() throws IOException {
        // 创建一个临时测试目录结构
        testRoot = new File("tempTestDir");
        File folderA = new File(testRoot, "folderA");
        File fileA = new File(folderA, "fileA.txt");
        File fileRoot = new File(testRoot, "fileRoot.txt");

        if (!folderA.exists()) folderA.mkdirs(); // 创建文件夹
        if (!fileA.exists()) fileA.createNewFile(); // 创建文件
        if (!fileRoot.exists()) fileRoot.createNewFile();
    }

    @Test
    public void testPrintTreeOutputContainsFilesAndFolders() throws IOException {
        // 捕捉控制台输出
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        // 调用待测试的函数
        TreeDir.printTree(testRoot, 0);

        // 还原 System.out
        System.setOut(originalOut);

        // 将捕捉到的输出转成字符串
        String output = outputStream.toString();

        // 检查目录和文件是否出现在输出中
        assertTrue(output.contains("tempTestDir"));
        assertTrue(output.contains("folderA"));
        assertTrue(output.contains("fileA.txt"));
        assertTrue(output.contains("fileRoot.txt"));
    }
}

