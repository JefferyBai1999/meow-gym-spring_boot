package tw.idv.jeffery.web.promotions.service;

import java.io.IOException;
import java.util.List;

import tw.idv.jeffery.core.service.CoreService;
import tw.idv.jeffery.web.course.pojo.Course;
import tw.idv.jeffery.web.promotions.pojo.CoursePromo;

public interface PromotionsService extends CoreService {

	List<CoursePromo> selectAll();

	CoursePromo apply(CoursePromo coursePromo) throws IOException;

	List<Course> findCourseAndPromotionAll();

	int delete(CoursePromo coursePromo);

}
