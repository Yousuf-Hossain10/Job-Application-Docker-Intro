package review.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import company.Company;
import company.CompanyService;
import review.Review;
import review.ReviewRepository;
import review.ReviewService;

@Service
public class ReviewServiceImpl implements ReviewService {
	
	private ReviewRepository reviewRepository;
	
	private CompanyService companyService;

	
	
	public ReviewServiceImpl(ReviewRepository reviewRepository) {
		this.reviewRepository = reviewRepository;
	}




	@Override
	public List<Review> getAllReviews(Long comapnyId) {
		// TODO Auto-generated method stub
		List<Review> reviews = reviewRepository.findByCompanyId(comapnyId);
		return null;
	}




	@Override
	public boolean addReview(Long companyId, review.Review review) {
		// TODO Auto-generated method stub
		
		Company company = companyService.getCompanyById(companyId);
		
		if(company!=null) {
			review.setCompany(company);
			reviewRepository.save(review);
			return true;
		}
		
		return false;
	}




	@Override
	public Review getReview(Long comapnyId, Long reviewId) {
		// TODO Auto-generated method stub
		List<Review> reviews = reviewRepository.findByCompanyId(comapnyId);
		return reviews.stream() 
		.filter(review -> review.getId().equals(reviewId))
		.findFirst()
		.orElse(null);
	}




	@Override
	public boolean updateReview(Long companyId, Long reviewId, Review updatedReview) {
		// TODO Auto-generated method stub
		if(companyService.getCompanyById(companyId)!=null) {
			updatedReview.setCompany(companyService.getCompanyById(companyId));
			updatedReview.setDescription(updatedReview.getDescription());
			updatedReview.setTitle(updatedReview.getTitle());
			updatedReview.setRating(updatedReview.getRating());
			
			reviewRepository.save(updatedReview);
			
			return true;
		}
		return false;
	}




	@Override
	public boolean deleteReview(Long companyId, Long reviewId) {
		// TODO Auto-generated method stub
		if(companyService.getCompanyById(companyId)!=null
				&& reviewRepository.existsById(reviewId)) {
			
			Review review = reviewRepository.findById(reviewId).orElse(null);
			
			Company company = review.getCompany();
			company.getReviews().remove(review);
			review.setCompany(null);
			companyService.updateCompany(company, companyId);
			reviewRepository.deleteById(reviewId);
			
			return true;
		}
		return false;
	}

}
