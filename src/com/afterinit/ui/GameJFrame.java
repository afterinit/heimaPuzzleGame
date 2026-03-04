package com.afterinit.ui;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class GameJFrame extends JFrame implements KeyListener , ActionListener {
    //游戏相关的所有逻辑都写在这个类中
    int[][] data = new int[4][4];

    //记录空白方块所在位置
    int x=0;
    int y=0;

    //游戏步数
    int step=0;

    //定义一个变量，记录当前展示图片的路径
    String path="image/animal/animal3/";

    //定义一个二维数组，存储正确的数据
    int[][] win ={
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,0},
    };

    //创建选项下面的条目对象
    JMenuItem replayItem = new JMenuItem("重新游戏");
    JMenuItem reLoginItem = new JMenuItem("重新登录");
    JMenuItem closeItem = new JMenuItem("关闭游戏");

    //公众号
    JMenuItem accountItem = new JMenuItem("公众号");

    //更换图片
    JMenuItem girlItem = new JMenuItem("美女");
    JMenuItem animalItem = new JMenuItem("动物");
    JMenuItem sportItem = new JMenuItem("运动");

    public GameJFrame() {
        //初始化界面
        initJFrame();

        //初始化菜单
        initJMenuBar();

        //初始化数据（打乱）
        initData();

        //初始化图片
        initImage();


        //让界面显示出来
        this.setVisible(true);
    }

    private void initData() {
        //把0~15打乱添加到二维数组中

        //定义一个一维数组
        int[] tempArr={0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        Random r=new Random();
        for (int i = 0; i < tempArr.length; i++) {
            int index= r.nextInt(tempArr.length);

            //交换数据
            int temp=tempArr[i];
            tempArr[i]=tempArr[index];
            tempArr[index]=temp;
        }
        for (int i = 0; i < tempArr.length; i++){
            if(tempArr[i]==0){
                x=i/4;
                y=i%4;
            }

            data[i/4][i%4]=tempArr[i];
        }
    }

    private void initImage() {
        //清空原本已经出现的所有图片
        this.getContentPane().removeAll();


        if(victory()){
            //显示胜利的图标
            JLabel winJLabel=new JLabel(new ImageIcon("image/win.png"));
            winJLabel.setBounds(203,283,197,73);
            this.getContentPane().add(winJLabel);
        }

        JLabel stepCount = new JLabel("步数"+step);
        stepCount.setBounds(50,3,100,20);
        this.getContentPane().add(stepCount);





        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int num=data[i][j];


                //创建图片ImageIcon对象
                ImageIcon icon = new ImageIcon(path+num+".jpg");
                //创建一个JLabel的对象（管理容器）
                JLabel jLabel = new JLabel(icon);
                //指定图片位置
                jLabel.setBounds(j*105+83,i*105+134,105,105);
                //给图片添加边框
                jLabel.setBorder(new BevelBorder(BevelBorder.LOWERED));

                //把管理容器添加到界面中
                this.getContentPane().add(jLabel);
            }
        }


        //添加背景图片
        ImageIcon bg=new ImageIcon("image/background.png");
        JLabel background=new JLabel(bg);
        background.setBounds(40,40,508,560);
        this.getContentPane().add(background);


        //刷新一下界面
        this.getContentPane().repaint();

    }

    private void initJMenuBar() {
        //创建整个的菜单对象
        JMenuBar jMenuBar = new JMenuBar();

        //创建菜单上面的的两个选项的对象
        JMenu functionJMenu = new JMenu("功能");
        JMenu aboutJMenu = new JMenu("关于我们");
        JMenu changeImage =new JMenu("更换图片");



        //将每个选项下面的条目添加到选项中
        functionJMenu.add(changeImage);
        functionJMenu.add(replayItem);
        functionJMenu.add(reLoginItem);
        functionJMenu.add(closeItem);


        changeImage.add(girlItem);
        changeImage.add(animalItem);
        changeImage.add(sportItem);


        aboutJMenu.add(accountItem);

        //将菜单里面的两个选项添加到菜单之中
        jMenuBar.add(functionJMenu);
        jMenuBar.add(aboutJMenu);

        //给条目绑定事件
        replayItem.addActionListener(this);
        reLoginItem.addActionListener(this);
        closeItem.addActionListener(this);
        accountItem.addActionListener(this);
        girlItem.addActionListener(this);
        animalItem.addActionListener(this);
        sportItem.addActionListener(this);


        //给整个界面设置菜单
        this.setJMenuBar(jMenuBar);
    }

    private void initJFrame() {
        //设置界面的宽高
        this.setSize(603,680);
        //设置界面的标题
        this.setTitle("拼图单机版 v1.0");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        //取消默认的居中放置
        this.setLayout(null);

        //给整个界面添加键盘监听事件
        this.addKeyListener(this);


    }


    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        //如果游戏胜利则直接结束代码
        if(victory()){
            return;
        }


        int code =e.getKeyCode();
        if(code ==65){
            //把界面中所有图片全部删除
            this.getContentPane().removeAll();

            ImageIcon icon = new ImageIcon(path+"all.jpg");
            JLabel all=new JLabel(icon);
            all.setBounds(83,134,420,420);
            this.getContentPane().add(all);

            //加载背景图片
            ImageIcon bg=new ImageIcon("image/background.png");
            JLabel background=new JLabel(bg);
            background.setBounds(40,40,508,560);
            this.getContentPane().add(background);
            //刷新界面
            this.getContentPane().repaint();

        }

    }

    @Override
    public void keyReleased(KeyEvent e) {
        //如果游戏胜利则直接结束代码
        if(victory()){
            return;
        }



        int code =e.getKeyCode();
        if(code==37){
            //左
            if(y<3) {
                data[x][y] = data[x][y+1];
                data[x][y+1] = 0;
                y++;

                //每移动一次，计数器就自增一次
                step++;

                initImage();
            }



        }else if(code==38){
            //上
            if(x<3) {
                data[x][y] = data[x + 1][y];
                data[x + 1][y] = 0;
                x++;
                //每移动一次，计数器就自增一次
                step++;

                initImage();
            }


        }else if(code==39){
            //右
            if(y>0) {
                data[x][y] = data[x][y-1];
                data[x][y-1] = 0;
                y--;
                //每移动一次，计数器就自增一次
                step++;

                initImage();
            }


        }else if(code==40){
            //下
            if(x>0) {
                data[x][y] = data[x - 1][y];
                data[x - 1][y] = 0;
                x--;
                //每移动一次，计数器就自增一次
                step++;

                initImage();
            }

        }//查看原图后恢复游戏
        else if(code==65){
            initImage();
        }//一键通关
        else if(code==87){
            data=new int[][]{
                    {1,2,3,4},
                    {5,6,7,8},
                    {9,10,11,12},
                    {13,14,15,0}
            };
            initImage();
        }

    }

    public boolean victory(){
        for(int i=0;i< data.length;i++){
            for (int j = 0; j < data[i].length; j++) {
                if(data[i][j]!=win[i][j]){
                    return false;
                }
            }
        }
        return true;
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        Object obj=e.getSource();

        if(obj==replayItem){
            System.out.println("重新游戏");
            //再次打乱二维数组中的数据
            initData();
            //计步器清零
            step=0;
            //重新加载图片
            initImage();

        }else if(obj==reLoginItem){
            System.out.println("重新登录");
            //关闭当前界面
            this.setVisible(false);
            //打开登录界面
            new LoginJFrame();

        }else if(obj==closeItem){
            System.out.println("关闭游戏");
            System.exit(0);

        }else if(obj==accountItem){
            System.out.println("公众号");

            //创建一个弹窗对象
            JDialog jDialog=new JDialog();

            //创建一个管理图片的容器对象JLabel
            JLabel jLabel= new JLabel(new ImageIcon("image/about.png"));

            //设置位置与宽高
            jLabel.setBounds(0,0,258,258);

            //把图片添加到弹框之中
            jDialog.add(jLabel);

            //设置弹框大小
            jDialog.setSize(344,344);

            //设置弹框置顶
            jDialog.setAlwaysOnTop(true);

            //让弹框居中
            jDialog.setLocationRelativeTo(null);

            //弹框不关闭无法操作下面的界面
            jDialog.setModal(true);

            //让弹框显示出来
            jDialog.setVisible(true);

        }else if(obj==girlItem){
            Random r=new Random();
            int p=r.nextInt(12)+1;
            path = "image/girl/girl"+p+"/";
            step=0;
            initData();
            initImage();
        }else if(obj==animalItem){
            Random r=new Random();
            int p=r.nextInt(7)+1;
            path = "image/animal/animal"+p+"/";
            step=0;
            initData();
            initImage();
        }else if(obj==sportItem){
            Random r=new Random();
            int p=r.nextInt(9)+1;
            path = "image/sport/sport"+p+"/";
            step=0;
            initData();
            initImage();
        }

    }
}
