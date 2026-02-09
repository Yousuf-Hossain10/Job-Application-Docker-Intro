package review;

import java.util.List;

public interface ReviewService {

	List<Review> getAllReviews(Long comapnyId);
	
	boolean addReview(Long companyId, Review review);
	
	Review getReview(Long comapnyId, Long reviewId);
	
	boolean updateReview(Long companyId, Long reviewId, Review review);
	
	boolean deleteReview(Long companyId, Long reviewId);
}
