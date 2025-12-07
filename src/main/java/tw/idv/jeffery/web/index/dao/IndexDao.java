package tw.idv.jeffery.web.index.dao;

import java.util.List;

import tw.idv.jeffery.core.dao.CoreDao;
import tw.idv.jeffery.web.coach.pojo.CoachProfiles;
import tw.idv.jeffery.web.promotions.pojo.CoursePromo;
import tw.idv.jeffery.web.user.pojo.User;

public interface IndexDao extends CoreDao<CoursePromo, Integer>{

	List<CoachProfiles> selectAllCoach();

	User selectUserById(Integer userId);

}
