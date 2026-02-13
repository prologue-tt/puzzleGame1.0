package UI;

import javax.swing.*;
import Util.CodeUtil;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import Backend.User;

public class LoginJFrame extends JFrame implements MouseListener {
    static ArrayList<User> userList = new ArrayList<>();
    static {
        userList.add(new User("admin","123456"));
        userList.add(new User("zhangsan","123456"));
    }


    JButton register = new JButton();
    JButton login = new JButton();

    JTextField username = new JTextField();
    JTextField password = new JTextField();
    JTextField code = new JTextField();
    String codeStr;

    //登陆注册按钮颜色深浅
    String pathLogin = "D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\login\\登录按钮.png";
    String pathRegister = "D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\login\\注册按钮.png";
    String pathRegisterPressed = "D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\login\\注册按下.png";
    String pathLoginPressed= "D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\login\\登录按下.png";

    public LoginJFrame() {
        initJFrame();

        initView();

        this.setVisible(true);
    }

    public void initView() {
        //用户名
        //创建用户名标签
        JLabel usernameJLabel = new JLabel("用户名");
        //设置用户名标签的位置和大小
        usernameJLabel.setBounds(116, 135, 47, 17);
        //将用户名标签添加到界面
        this.getContentPane().add(usernameJLabel);

        //2.添加用户名输入框

        username.setBounds(195, 134, 200, 30);
        this.getContentPane().add(username);

        //3.添加密码文字
        JLabel passwordText = new JLabel("密码");
        passwordText.setBounds(130, 195, 32, 16);
        this.getContentPane().add(passwordText);

        //4.密码输入框

        password.setBounds(195, 195, 200, 30);
        this.getContentPane().add(password);

        //验证码提示
        JLabel codeText = new JLabel("验证码");
        codeText.setBounds(133, 256, 50, 30);
        this.getContentPane().add(codeText);

        //验证码的输入框

        code.setBounds(195, 256, 100, 30);
        this.getContentPane().add(code);

        codeStr = CodeUtil.generateCode();
        JLabel rightCode = new JLabel();
        //设置内容
        rightCode.setText(codeStr);
        //位置和宽高
        rightCode.setBounds(300, 256, 50, 30);
        //添加到界面
        this.getContentPane().add(rightCode);

        //5.添加登录按钮

        login.setBounds(123, 310, 128, 47);
        login.setIcon(new ImageIcon(pathLogin));
        //去除按钮的默认边框
        login.setBorderPainted(false);
        //去除按钮的默认背景
        login.setContentAreaFilled(false);
        this.getContentPane().add(login);

        //6.添加注册按钮

        register.setBounds(256, 310, 128, 47);
        register.setIcon(new ImageIcon(pathRegister));
        //去除按钮的默认边框
        register.setBorderPainted(false);
        //去除按钮的默认背景
        register.setContentAreaFilled(false);
        this.getContentPane().add(register);

        //7.添加背景图片
        JLabel background = new JLabel(new ImageIcon("D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\login\\loginBackground.png"));
        background.setBounds(0, 0, 470, 390);
        this.getContentPane().add(background);

        //绑定事件监听
        register.addMouseListener(this);
        login.addMouseListener(this);

    }


    private void initJFrame() {
        //设置界面的宽高
        this.setSize(488,430);
        //设置界面的标题
        this.setTitle("拼图v1.0  登录界面");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式
        this.setDefaultCloseOperation(3);
        //取消默认的居中放置，只有取消了才会按照XY轴的形式添加组件
        this.setLayout(null);
        //让界面显示出来，建议写在最后
     //   this.setVisible(true);
    }

    public void showJDialog(String content) {
        //创建一个弹框对象
        JDialog jDialog = new JDialog();
        //给弹框设置大小
        jDialog.setSize(200, 150);
        //让弹框置顶
        jDialog.setAlwaysOnTop(true);
        //让弹框居中
        jDialog.setLocationRelativeTo(null);
        //弹框不关闭永远无法操作下面的界面
        jDialog.setModal(true);

        //创建Jlabel对象管理文字并添加到弹框当中
        JLabel warning = new JLabel(content);
        warning.setBounds(0, 0, 200, 150);
        jDialog.getContentPane().add(warning);

        //让弹框展示出来
        jDialog.setVisible(true);
        login.setIcon(new ImageIcon(pathLogin));
    }


    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        Object source  = e.getSource();
        if(source == register){
            register.setIcon(new ImageIcon(pathRegisterPressed));
        }else if(source == login){
            login.setIcon(new ImageIcon(pathLoginPressed));
        }

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        Object source  = e.getSource();
        if (source == register) {
            this.setVisible(false);
            new RegisterJFrame();
        }else if(source == login){
            checkLogin();

        }

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    public void checkLogin(){
        //获取验证码
        String inputCodeStr = code.getText();
        String inputUsername=username.getText();
        String inputPassword=password.getText();
        if(inputCodeStr.equals("")||inputUsername.equals("")||inputPassword.equals("")){
            showJDialog("当前未填写完整信息");
            return;
        } else if(!inputCodeStr.equals(codeStr)){
            showJDialog("验证码错误");
            return;
        }

        int k=-1;
        User user=userList.get(0);
        for (int i=0;i<userList.size();i++){
             user = userList.get(i);
            if(user.getName().equals(inputUsername)){
                k=i;
                break;
            }
        }

        if(k ==- 1){
            showJDialog("当前用户名未注册！");
            return;
        }
        if(!inputPassword.equals(user.getPassword())){
            showJDialog("密码错误");
            return;
        }
        this.setVisible(false);
        new GameJFrame();
    }
}
