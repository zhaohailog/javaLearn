import java.io.*;

public class _12对象操作流 {
    public static void main(String[] args) throws IOException {

        User user = new User("zhangsan","123456");
        // 对象操作输出流
        // 构造方法中传入的是，字节输出流
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream("./a.txt"));
        objectOutputStream.writeObject(user);
        objectOutputStream.close();
    }
}

// 创建一个User的javaBean标准类，实现Serializable接口
// Serializable接口只是个标记接口，无抽象方法，标明这个类的实例化对象可以被实例化
class User implements Serializable {
    // 如果说，修改了javabean内的内容，导致反序列化出现问题，那么就固定一个序列化序号
    private static final long serialVersionUID = 1L; // 写死序列号，在改变javabean类的内容的时候不会出现问题
    private String username;
    private transient String password; // 此成员变量不参与序列化

    public User() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}
