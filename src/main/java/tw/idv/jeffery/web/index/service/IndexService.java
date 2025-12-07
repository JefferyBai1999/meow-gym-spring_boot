package tw.idv.jeffery.web.index.service;

import java.util.List;

import tw.idv.jeffery.web.coach.pojo.CoachProfiles;
import tw.idv.jeffery.web.promotions.pojo.CoursePromo;
import tw.idv.jeffery.web.user.pojo.User;

public interface IndexService {
	List<CoursePromo> findAllPromo();
	Boolean isOnSale (CoursePromo coursePromo);
	List<CoachProfiles> findAllCoach();
	Boolean coachApprovalStatus(User user);
}
