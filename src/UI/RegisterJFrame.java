package UI;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class RegisterJFrame extends JFrame implements MouseListener {

    JTextField registerUsername = new JTextField();
    JTextField registerPassword = new JTextField();
    JTextField checkPassword = new JTextField();

    JButton registerButton = new JButton();
    JButton resetButton = new JButton();

    String pathRegister = "D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\login\\注册按钮.png";
    String pathRegisterPressed = "D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\login\\注册按下.png";
    String pathReset = "D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\register\\重置按钮.png";
    String pathResetPressed = "D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\register\\重置按下.png";

    public RegisterJFrame() {
        //初始化界面
        initJFrame();

        initView();

        this.setVisible(true);
    }


    private void initJFrame() {
        //设置界面的宽高
        this.setSize(488,440);
        //设置界面的标题
        this.setTitle("拼图v1.0  注册界面");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式
        this.setDefaultCloseOperation(3);
        //取消默认的居中放置，只有取消了才会按照XY轴的形式添加组件
        this.setLayout(null);
        //让界面显示出来，建议写在最后
        this.setVisible(true);
    }

    private void initView() {
        JLabel usernameJLabel = new JLabel("注册用户名");
        //设置用户名标签的位置和大小
        usernameJLabel.setBounds(90, 135, 65, 17);
        //将用户名标签添加到界面
        this.getContentPane().add(usernameJLabel);
        registerUsername.setBounds(195, 134, 200, 30);
        this.getContentPane().add(registerUsername);

        //密码
        JLabel passwordText = new JLabel("注册密码");
        passwordText.setBounds(90, 195, 60, 16);
        this.getContentPane().add(passwordText);

        registerPassword.setBounds(195, 195, 200, 30);
        this.getContentPane().add(registerPassword);

        //二次输入密码
        JLabel checkPasswordText = new JLabel("确认密码");
        checkPasswordText.setBounds(90, 256, 60, 16);
        this.getContentPane().add(checkPasswordText);

        checkPassword.setBounds(195, 256, 200, 30);
        this.getContentPane().add(checkPassword);

        //注册按钮
        registerButton.setBounds(123, 310, 128, 47);
        registerButton.setIcon(new ImageIcon(pathRegister));
        //去除按钮的默认边框
        registerButton.setBorderPainted(false);
        //去除按钮的默认背景
        registerButton.setContentAreaFilled(false);
        this.getContentPane().add(registerButton);

        //重置按钮
        resetButton.setBounds(256, 310, 128, 47);
        resetButton.setIcon(new ImageIcon(pathReset));
        //去除按钮的默认边框
        resetButton.setBorderPainted(false);
        //去除按钮的默认背景
        resetButton.setContentAreaFilled(false);
        this.getContentPane().add(resetButton);


        //添加背景图片
        JLabel background = new JLabel(new ImageIcon("D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\login\\loginBackground.png"));
        background.setBounds(0, 0, 470, 390);
        this.getContentPane().add(background);

    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
