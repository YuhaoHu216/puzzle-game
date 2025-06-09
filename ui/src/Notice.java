import javax.swing.*;

public class Notice extends JFrame {


    public Notice(){
        this.setSize(700,300);
        this.setLayout(null);
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(2);
        this.setTitle("需知");
        JLabel content1 = new JLabel("1.因为目前还没连接数据库，所以无法注册，可以用已有的用户名HYH或者HJH，密码均为123");
        content1.setBounds(10,0,510,20);
        this.getContentPane().add(content1);

        JLabel content2 = new JLabel("2.用上下左右键控制白块周围的拼图向白块移动");
        content2.setBounds(10,20,510,20);
        this.getContentPane().add(content2);

        JLabel content3 = new JLabel("3.精力有限，还有几个管理系统要做，所以一个人物就只有一张图，图是用python缩放和截图的（python做这些事真的方便）");
        content3.setBounds(10,40,700,20);
        this.getContentPane().add(content3);

        JLabel content4 = new JLabel("4.游玩中按'a'键可看完整图，还有个一键通关键等自己发现，或者加我好友问我");
        content4.setBounds(10,60,510,20);
        this.getContentPane().add(content4);

        JLabel content5 = new JLabel("5.禁止用于商业活动，仅供学习交流，出事与作者无关");
        content5.setBounds(10,80,510,20);
        this.getContentPane().add(content5);



        this.setVisible(true);


    }



}
