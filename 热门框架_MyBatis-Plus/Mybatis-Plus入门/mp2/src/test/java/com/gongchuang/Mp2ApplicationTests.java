package com.gongchuang;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@SpringBootTest
class Mp2ApplicationTests {

    @Autowired
    private BookDao bookDao;

    @Autowired
    private UserDao userDao;
//    @Test
//    void testGetAll() {
//        List<MyBook> myBooks = bookDao.selectList(null);
//        System.out.println("所有数据是：" + myBooks);
//    }
//
//
//    @Test
//    void testInsert() {
//        MyBook myBook = new MyBook();
//        myBook.setName("test");
//        myBook.setType("book");
//        myBook.setDesription("啊哈哈");
//        bookDao.insert(myBook);
//    }
//
//    @Test
//    void testDelete() {
//       bookDao.deleteById(-1810255870);
//
//    }
//
//    @Test
//    void testUpdate() {
//        MyBook myBook = new MyBook();
//        myBook.setId(1);
//        myBook.setName("计算机类666");
//        bookDao.updateById(myBook);
//    }
//
//    @Test
//    void testSelectById() {
//        MyBook myBook = bookDao.selectById(1);
//        System.out.println(myBook);
//    }
//
//
//    // 分页查询
//    @Test
//    void testSelectByPage() {
//        IPage page = new Page(1,2);
//        bookDao.selectPage(page, null);
//        System.out.println("当前页" + page.getCurrent());
//        System.out.println("当前页个数" + page.getSize());
//        System.out.println("所有页" + page.getPages());
//        System.out.println("总条数" + page.getTotal());
//        System.out.println("数据：" + page.getRecords());
//
//    }



    // 条件查询
    // lambda格式

    // lt : 小于
    @Test
    void testSelectByCondition_lt() {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        // 查询年龄小于17岁的
        wrapper.lt(User::getAge, 17);
        List<User> users = userDao.selectList(wrapper);
        System.out.println("年龄小于17岁的数据：" + users);
    }

    // gt : 大于
    @Test
    void testSelectByCondition_gt() {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        // 查询年龄大于17岁的
        wrapper.gt(User::getAge, 17);
        List<User> users = userDao.selectList(wrapper);
        System.out.println("年龄大于17岁的数据：" + users);
    }

    // 大于且小于(不包含)
    @Test
    void testSelectByCondition_ltAndgt() {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.gt(User::getAge, 13).lt(User::getAge, 17);
        List<User> users = userDao.selectList(wrapper);
        System.out.println("啊哈哈年龄大于13岁并小于17数据：" + users);
    }

    // 大于或者小于（不包含）
    @Test
    void testSelectByCondition_gtOrlt() {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.gt(User::getAge, 17).or().lt(User::getAge, 13);
        List<User> users = userDao.selectList(wrapper);
        System.out.println("阿哈哈年龄大于17岁或者小于13数据：" + users);
    }

    // 条件查询，null的控制
    // 大于13小于17
    @Test
    void testSelectByCondition_13And17() {
        Integer minAge = 13;
        Integer maxAge = null; // 如果为null,合法的话就是max
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.gt(minAge != null,User::getAge, minAge).lt(maxAge != null,User::getAge, maxAge);
        List<User> users = userDao.selectList(wrapper);
        System.out.println("阿哈哈年龄大于minAge岁或者小于maxAge数据：" + users);
    }


    // 查询投影
    // 查询结果，部分属性
    @Test
    void testSelectSomeProperty() {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(User::getAge);
        List<User> users = userDao.selectList(wrapper);
        System.out.println("部分属性age:" + users);
    }


    // 查询不存在属性
    // （age的个数（count））
    @Test
    void testSelectPage() {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.select("count(*) as count","age");
        wrapper.groupBy("age");
        List<Map<String, Object>> maps = userDao.selectMaps(wrapper);
        System.out.println("新属性count,按照age：" + maps);
    }


    // 登录验证
    @Test
    void testLogin(){
        String username = "1234";
        String password = "1234";
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(username != null,User::getUsername, username).eq(password != null,User::getPassword, password);
        // selectOne: 如果多条，报错！！
        User user = userDao.selectOne(wrapper);
        System.out.println("登录" + user);

    }

    // 年龄11-12（包含）
    @Test
    void testAge(){

        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.between(User::getAge, 11, 12);
        List<User> users = userDao.selectList(wrapper);
        System.out.println("11到12:" + users);

    }

    // 模糊查询
    // 左边以J开头，姓名
    @Test
    void testSelectlike(){
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.likeRight(User::getName,"J");
        List<User> users = userDao.selectList(wrapper);
        System.out.println("查询姓名以J开头的用户" + users);
    }

    // 分组查询聚合函数
    // 性别数量统计
    @Test
    void testSexNums(){
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.select("sex","count(*) as count");
        wrapper.groupBy("sex");
        List<Map<String, Object>> maps = userDao.selectMaps(wrapper);
        System.out.println("性别，数量：" + maps);
    }


    @Test
    void selectAll(){
        List<User> users = userDao.selectList(null);
        System.out.println(users);
    }


    // 多个删除（id）
//    @Test
//    void deleteByIds(){
//        userDao.deleteByIds(Arrays.asList(new Integer[]{3, 4})); // 多个删除（id）
////        userDao.selectByIds(Arrays.asList(new Integer[]{3, 4})); // 多个id查询
//    }


    // 乐观锁:一种并发修改导致数据错误的解决方案；（数量级在2000内）
    @Test
    void updateByIds(){

        User user = userDao.selectById(4);
        User user1 = userDao.selectById(4);

        // ✅
        user.setName("Jack666");
        userDao.updateById(user);

        // ❎
        user1.setName("Jack888");
        userDao.updateById(user1);

    }

}
