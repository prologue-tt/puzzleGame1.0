package UI;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class GameJFrame extends JFrame implements KeyListener , ActionListener {
    int[][] data = new int[4][4];
    int[][] winData = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 0}};
    int step=0;

    String path="D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\actor\\actor1\\";

    int actorNumber=3;
    int animalNumber=2;

    JMenuItem restartGame = new JMenuItem("重新游戏");
    JMenuItem restartLogin = new JMenuItem("重新登录");
    JMenuItem closeGame = new JMenuItem("关闭游戏");
    JMenuItem contactUs = new JMenuItem("联系我们");

    JMenuItem actor = new JMenuItem("演员");
    JMenuItem animal = new JMenuItem("动物");

    //记录0所在坐标
    int x,y;
    public GameJFrame() {
        //初始化界面
        initJFrame();
        //初始化菜单
        initMenu();
        //打乱顺序；
        initData();
        //初始化图片
        initPicture();

        this.setVisible(true);
    }


    private void initJFrame() {
        //设置界面的宽高
        this.setSize(603, 680);
        //设置界面的标题
        this.setTitle("拼图单机版 v1.0");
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
        //添加键盘监听事件
        this.addKeyListener(this);
    }

    private void initMenu() {
        JMenuBar menuBar = new JMenuBar();

        JMenu functions = new JMenu("功能");
        JMenu aboutUs = new JMenu("关于我们");

        JMenu changePicture=new JMenu("更换图片");
        changePicture.add(actor);
        changePicture.add(animal);


        functions.add(restartGame);
        functions.add(restartLogin);
        functions.add(closeGame);
        functions.add(changePicture);

        aboutUs.add(contactUs);

        menuBar.add(functions);
        menuBar.add(aboutUs);

        this.setJMenuBar(menuBar);
        //给条目绑定事件
        restartGame.addActionListener(this);
        restartLogin.addActionListener(this);
        closeGame.addActionListener(this);
        contactUs.addActionListener(this);
        actor.addActionListener(this);
        animal.addActionListener(this);
    }


    private void initData() {
        int[] temp = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 0};
        //打乱顺序
        for (int i = 0; i < temp.length; i++) {
            int randomIndex = (int) (Math.random() * temp.length);
            int tempNum = temp[i];
            temp[i] = temp[randomIndex];
            temp[randomIndex] = tempNum;
        }
        //将temp中的数据赋值给data
        for (int i = 0; i < temp.length; i++) {
            if (temp[i] == 0) {
                x = i / 4;
                y = i % 4;
            }
            data[i / 4][i % 4] = temp[i];
        }


    }

    private void initPicture() {
        //先清空已有图片
        this.getContentPane().removeAll();
        //判断胜利
        if(victory()){
            JLabel victoryLabel = new JLabel(new ImageIcon("D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\win.png"));
            victoryLabel.setBounds(50, 283, 433, 200);
            this.getContentPane().add(victoryLabel);
        }

        JLabel stepLabel = new JLabel("步数："+step);
        stepLabel.setBounds(50, 30, 100, 20);
        this.getContentPane().add(stepLabel);


        //imageIcon->jlabel->添加到界面
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                //创建原始图片图标
                ImageIcon imageIcon = new ImageIcon(path+ + data[i][j] + ".jpg");
                java.awt.Image originalImage = imageIcon.getImage();

                //将图片缩放到110x110的尺寸
                java.awt.Image scaledImage = originalImage.getScaledInstance(102, 102, java.awt.Image.SCALE_SMOOTH);
                ImageIcon scaledIcon = new ImageIcon(scaledImage);
                //设置jlabel
                JLabel imageLabel = new JLabel(scaledIcon);
                imageLabel.setBounds(j * 102 + 93, i * 102 + 160, 102, 102);
                //给图片添加边框
                imageLabel.setBorder(new BevelBorder(0));
                getContentPane().add(imageLabel);


            }

        }
        //添加背景图片
        ImageIcon backgroundImage = new ImageIcon("D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\background.png");
        java.awt.Image originalBackground = backgroundImage.getImage();

        //将图片缩放到508x560的尺寸
        java.awt.Image scaledBackground = originalBackground.getScaledInstance(600, 720, java.awt.Image.SCALE_SMOOTH);
        ImageIcon scaledBackgroundIcon = new ImageIcon(scaledBackground);
        JLabel backgroundLabel = new JLabel(scaledBackgroundIcon);
        backgroundLabel.setBounds(0, -10, 600, 720);


        this.getContentPane().add(backgroundLabel);
        //刷新
        this.getContentPane().repaint();

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code=e.getKeyCode();
        if(code==65){
            this.getContentPane().removeAll();
            //添加全图
            ImageIcon allImage = new ImageIcon(path+"16.jpg");
            java.awt.Image originalAll = allImage.getImage();

            //将图片缩放到508x560的尺寸
            java.awt.Image scaledAll= originalAll.getScaledInstance(408, 408, java.awt.Image.SCALE_SMOOTH);
            ImageIcon scaledAllIcon = new ImageIcon(scaledAll);
            JLabel allLabel = new JLabel(scaledAllIcon);
            allLabel.setBounds(93, 160, 408, 408);


            this.getContentPane().add(allLabel);

            //添加背景图片
            ImageIcon backgroundImage = new ImageIcon("D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\background.png");
            java.awt.Image originalBackground = backgroundImage.getImage();

            //将图片缩放到508x560的尺寸
            java.awt.Image scaledBackground = originalBackground.getScaledInstance(600, 720, java.awt.Image.SCALE_SMOOTH);
            ImageIcon scaledBackgroundIcon = new ImageIcon(scaledBackground);
            JLabel backgroundLabel = new JLabel(scaledBackgroundIcon);
            backgroundLabel.setBounds(0, -10, 600, 720);


            this.getContentPane().add(backgroundLabel);
            //刷新
            this.getContentPane().repaint();
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(victory()){return;}
        //上38  下40  左37  右39
        int code = e.getKeyCode();


        if(code==38){
            if(x==0){
                return;
            }
            movePicture(x-1,y);

        }else if(code==40){
            if(x==3){return;}
            movePicture(x+1,y);
        }else if(code==37){
            if(y==0){return;}
            movePicture(x,y-1);
        }else if(code==39){
            if(y==3){return;}
            movePicture(x,y+1);
        }else if(code==65){
            initPicture();
        }else if(code==87){
            //win
            data=new int[][]{{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,0}};
            initPicture();
        }

        initPicture();
    }

    private void movePicture(int x1,int y1){
        //交换data中的数据
        data[x][y]=data[x1][y1];

        data[x1][y1] = 0;
        x=x1;
        y=y1;
        step++;
    }

    public boolean victory(){
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++) {
                if(data[i][j]!=winData[i][j]){
                    return false;
                }
            }
        }
        return true;
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if(source==restartGame){//重新游戏
            step = 0;
            initData();
            initPicture();

        }else if(source==restartLogin){//重新登录
            this.setVisible(false);
            new LoginJFrame();

        }else if(source==closeGame){//关闭游戏
            System.exit(0);
        }else if(source==contactUs){//联系我们
            JOptionPane.showMessageDialog(this,"联系我们：123456789@qq.com");
        }else if(source==actor){//演员
            Random rand=new Random();
            path="D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\actor\\actor"+rand.nextInt(actorNumber)+"\\";
            System.out.println(path);
            step=0;
            initData();
            initPicture();
        }else if(source==animal) {//动物
            Random rand=new Random();
            path="D:\\陶婷\\个人学习\\Java\\puzzleGame\\image\\animal\\animal"+rand.nextInt(animalNumber)+"\\";
            step=0;
            initData();
            initPicture();
        }

    }
}
