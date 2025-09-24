import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleInputGUI extends JFrame {
    public JTextField inputField;
    private JButton submitButton;

    public SimpleInputGUI() {
        super("请输入你要计算的数据：");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        inputField = new JTextField(20);
        submitButton = new JButton("提交");

        // 修改按钮点击事件 - 在这里处理计算逻辑
        submitButton.addActionListener(new ActionListener() {
            //重写点击逻辑
            @Override
            public void actionPerformed(ActionEvent e) {
                String str = inputField.getText();

                // 检查输入是否为空
                if (str.isEmpty()) {
                    //通知消息
                    JOptionPane.showMessageDialog(SimpleInputGUI.this, "请输入数据！");
                    return;
                }

                try {
                    //处理数据
                    String[] arr = str.split(" ");
                    int[] nums = new int[arr.length];

                    // 解析输入的数字
                    for (int i = 0; i < nums.length; i++) {
                        nums[i] = Integer.parseInt(arr[i]);
                    }

                    String label = "";

                    if (nums.length == 1) {
                        // 圆面积计算
                        double area = nums[0] * nums[0] * 3.14;
                        label = "你计算的圆的面积为：" + area;
                    } else if (nums.length == 2) {
                        // 矩形面积计算
                        int area = nums[0] * nums[1];
                        label = "你计算矩形的面积为：" + area;
                    } else if (nums.length == 3) {
                        // 三角形面积计算（海伦公式）
                        double p = (double)(nums[0] + nums[1] + nums[2]) / 2;
                        double s = Math.sqrt(p * (p - nums[0]) * (p - nums[1]) * (p - nums[2]));
                        label = "你计算三角形的面积为：" + s;
                    }
                    JOptionPane.showMessageDialog(SimpleInputGUI.this, label);
                    // 清空输入框
                    inputField.setText("");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(SimpleInputGUI.this, "请输入有效的数字！");
                }
            }
        });

        // 添加回车键支持
        inputField.addActionListener(submitButton.getActionListeners()[0]);

        panel.add(new JLabel("请输入: "));
        panel.add(inputField);
        panel.add(submitButton);
        add(panel);
        pack();
        //用于设置窗口的位置。当传入参数 null 时，这个方法会将窗口居中显示在屏幕上。
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
