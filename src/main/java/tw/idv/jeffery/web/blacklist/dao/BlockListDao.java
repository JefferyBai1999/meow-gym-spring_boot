package tw.idv.jeffery.web.blacklist.dao;

import tw.idv.jeffery.web.user.pojo.User;

import java.util.List;


public interface BlockListDao {

    int updateBlockState(User user);

    List<User> selectAllBlock();

}
