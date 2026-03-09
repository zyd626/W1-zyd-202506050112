/**
 * 温度转换器程序（Java版）
 * 支持摄氏度(C)与华氏度(F)之间互转
 */
import java.util.Scanner;

public class TemperatureConverter {

    /**
     * 将摄氏度转换为华氏度
     * @param c 摄氏温度
     * @return 对应的华氏温度
     */
    
    public static double celsiusToFahrenheit(double c) {
        return c * 9.0 / 5.0 + 32.0;
    }

    /**
     * 将华氏度转换为摄氏度
     * @param f 华氏温度
     * @return 对应的摄氏温度
     */
    
    public static double fahrenheitToCelsius(double f) {
        return (f - 32.0) * 5.0 / 9.0;
    }

    public static void main(String[] args) {
            // 创建Scanner对象接收用户输入（替代Python的input函数）
            Scanner scanner = new Scanner(System.in);
        
            // 提示用户输入
            System.out.print("请输入要转换的温度与单位（例如 36.6 C 或 97 F）：");
            String s = scanner.nextLine().trim();
        
            // 处理空输入
            if (s.isEmpty()) {
                System.out.println("输入为空，程序退出。");
                scanner.close();
                return;
            }

            // 拆分输入字符串（替代Python的split()）
            String[] parts = s.split("\\s+"); // 按任意空白字符拆分
            double value;    
            String unit = "C"; // 默认单位

            try {
                // 解析数值（替代Python的float()）
                value = Double.parseDouble(parts[0]);
                // 解析单位（兼容大小写）
                if (parts.length > 1) {
                    unit = parts[1].toUpperCase();
                }
            } catch (Exception e) {
                System.out.println("输入解析失败，请按示例输入数值与单位，例如：36.6 C");
                scanner.close();
                return;
            }

        // 执行转换并输出结果
        if (unit.startsWith("C")) {
            double f = celsiusToFahrenheit(value);
            // 格式化输出（保留两位小数，替代Python的f-string）
            System.out.printf("%.1f °C = %.2f °F%n", value, f);
        } else if (unit.startsWith("F")) {
            double c = fahrenheitToCelsius(value);
            System.out.printf("%.1f °F = %.2f °C%n", value, c);
        } else {
            System.out.println("未知单位，请使用 C 或 F。");
        }

        // 关闭Scanner（Java资源释放）
        scanner.close();
    }
}
