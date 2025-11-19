package kr.co.sysoft.myrestfulservice.dao;

import kr.co.sysoft.myrestfulservice.bean.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

@Component
public class UserDaoService {
    private static List<User> users = new ArrayList<User>();

    private static int usersConunt = 3;

    static {
        users.add(new User(1, "siyakim", new Date(), "pwd1", "111-111"));
        users.add(new User(2, "nameog", new Date(), "pwd2", "222-222"));
        users.add(new User(3, "jaemin", new Date(), "pwd3", "333-333"));
    }

    public List<User> findAll() {
        return users;
    }

    public User save(User user) {
        if(user.getId()==null){
            user.setId(++usersConunt);
        }
        if(user.getJoinDate()==null){
            user.setJoinDate(new Date());
        }

        users.add(user);
        return user;
    }

    public User findOne(int id){
        for(User user:users){
            if(user.getId()==id){
                return user;
            }
        }

        return null;
    }

    public User deleteById(int id){
        Iterator<User> iterator = users.iterator();
        while(iterator.hasNext()){
            User user = iterator.next();
            if(user.getId()==id){
                iterator.remove();
                return user;
            }
        }

        return null;
    }
}
