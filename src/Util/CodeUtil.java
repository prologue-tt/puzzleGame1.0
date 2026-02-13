package Util;


import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

/**
 * 验证码生成工具类（适配拼图游戏登录界面）
 */
public class CodeUtil {
    // 验证码字符集
    private static final String CODE_CHAR = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    // 验证码宽度/高度（适配你的界面）
    private static final int WIDTH = 120;
    private static final int HEIGHT = 40;
    // 随机数对象
    private static final Random RANDOM = new Random();

    /**
     * 生成随机验证码字符串（4位）
     */
    public static String generateCode() {
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            code.append(CODE_CHAR.charAt(RANDOM.nextInt(CODE_CHAR.length())));
        }
        return code.toString();
    }

    /**
     * 根据验证码字符串生成验证码图片
     */
    public static BufferedImage generateCodeImage(String code) {
        // 创建图片缓冲区
        BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics g = image.getGraphics();

        // 1. 绘制背景（浅灰色）
        g.setColor(Color.LIGHT_GRAY);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // 2. 绘制边框
        g.setColor(Color.GRAY);
        g.drawRect(0, 0, WIDTH - 1, HEIGHT - 1);

        // 3. 绘制随机干扰线
        for (int i = 0; i < 5; i++) {
            g.setColor(new Color(RANDOM.nextInt(256), RANDOM.nextInt(256), RANDOM.nextInt(256)));
            g.drawLine(RANDOM.nextInt(WIDTH), RANDOM.nextInt(HEIGHT),
                    RANDOM.nextInt(WIDTH), RANDOM.nextInt(HEIGHT));
        }

        // 4. 绘制验证码字符
        g.setFont(new Font("Arial", Font.BOLD, 28));
        for (int i = 0; i < code.length(); i++) {
            g.setColor(new Color(RANDOM.nextInt(256), RANDOM.nextInt(256), RANDOM.nextInt(256)));
            g.drawString(String.valueOf(code.charAt(i)), 20 * i + 10, 30);
        }

        g.dispose(); // 释放资源
        return image;
    }
}