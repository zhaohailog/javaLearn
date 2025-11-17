import org.dom4j.Attribute;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import javax.xml.parsers.SAXParser;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class _1xml文件解析 {
    public static void main(String[] args) throws DocumentException {
        // 使用dom4j进行xml文件的解析

        // 获取解析器对象
        SAXReader saxReader = new SAXReader();
        // 解析器对象磁盘读取xml文件，写入内存，返回doc对象
        Document read = saxReader.read(new File("./xml/Students.xml"));
        // 获取xml根元素
        Element root = read.getRootElement();
       // 获取根元素的所有的子Student元素结合
        List<Element> students = root.elements("Student");
        // 学生集合
        ArrayList<Student> studentList = new ArrayList<Student>();
        for (Element studentElement : students) {
            // Student元素的id属性对象
            Attribute idAttribute = studentElement.attribute("id");
            // 获取id属性的值
            String id = idAttribute.getValue();
            // 获取Student元素的子元素name
            Element nameElement = studentElement.element("name");
            // 获取name元素的值
            String name = nameElement.getText();
            // 获取age元素的子元素name
            Element ageElement = studentElement.element("age");
            // 获取age元素的值
            String age = ageElement.getText();
            // 数据包装成对象
            Student student = new Student(name,Integer.parseInt(age),id);
            studentList.add(student);

        }

        System.out.println(studentList);
    }
}

class Student {
    private String name;
    private int age;
    private String id;

    public Student() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Student(String name, int age, String id) {
        this.name = name;
        this.age = age;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", id='" + id + '\'' +
                '}';
    }
}
