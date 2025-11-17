package com.daohe;

import com.daohe.config.SpringConfig;
import com.daohe.domain.Account;
import com.daohe.service.AccountService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static java.time.LocalTime.now;

public class App {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        AccountService bean = context.getBean(AccountService.class);
        Account account = new Account();
        account.setName("TomCat");
        account.setMoney(100);

        Account account1 = new Account();
        account1.setName("Jeson");
        account1.setMoney(100);
        bean.transMoney(account,account1,"用户：" + account.getName() + "给用户" + account1.getName() + "转账" + account.getMoney(),now().toString());
    }
}
