import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import java.io.File;

public class App2 {
    public static void main(String[] args) {
        // 一、==============文件系统加载Ioc容器配置文件,路径为绝对路径
        // warn: mac中有问题，路径重叠的错------
//        File file = new File("/Users/zhaohailong/Desktop/javaClass/04阶段四_热门框架_01第一章：1-Spring框架_dayo1_Spring框架/loadProperties/src/main/resources/applicationContext.xml");
//        ApplicationContext context = new FileSystemXmlApplicationContext(file.getAbsolutePath());
//        BookDao bookDao = (BookDao)context.getBean("bookDao");
//        bookDao.save();

        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        // 二、================强转方式获取bean
        //BookDao bookDao = (BookDao)context.getBean("bookDao");
        // 字节码文件方式获取bean
        // BookDao bookDao2 = context.getBean("bookDao", BookDao.class);
        // 类型获取bean
        //BookDao bookDao3 = context.getBean(BookDao.class);


        // 三、============= Spring1.0获取配置文件方式
        // 最顶层的接口是BeanFactory,用实现类XmlBeanFactory（已经废弃）实现
        // 注意：XmlBeanFactory是懒加载的，对应的bean不会走构造方法
        // ClassPathXmlApplicationContext默认非懒加载
        Resource classPathResource = new ClassPathResource("applicationContext.xml");
        BeanFactory beanFactory = new XmlBeanFactory(classPathResource);
        BookDao bookDao = beanFactory.getBean("bookDao",BookDao.class);
        bookDao.save();


        // 总结：
        // 1.用类路径类加载配置文件（ApplicationContent）  不用FileSystemContext
        // 2.不用XMLBeanFactory(已废弃)
        // 3.加载Bean要么强转，或者字节码文件的方式。不用类型（类型不唯一，会出错）

    }
}
