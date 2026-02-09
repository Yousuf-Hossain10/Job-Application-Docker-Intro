package job.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import job.Job;
import job.JobRepository;
import job.JobService;

@Service
public class JobServiceImpl implements JobService {

	List<Job> jobs = new ArrayList<>();
	
	JobRepository jobRepository;
	
	public JobServiceImpl(JobRepository jobRepository) {
		
		this.jobRepository = jobRepository;
	}

	@Override
	public List<Job> findAll() {
		// TODO Auto-generated method stub
		return jobRepository.findAll();
	}
	
	@Override
	public Job getJobById(Long id) {
		// TODO Auto-generated method stub
		
		return jobRepository.findById(id).orElse(null);
	}

	@Override
	public void createJob(Job job) {
		// TODO Auto-generated method stub
		jobRepository.save(job);
	}

	@Override
	public boolean deleteJob(Long id) {
		// TODO Auto-generated method stub
		
		try {
			jobRepository.deleteById(id);
			
			return true;
		
		}catch(Exception e){
			
			return false;
		}
	}

	@Override
	public boolean updateJob(Long id, Job updatedJob) {
		// TODO Auto-generated method stub
		Optional<Job> jobOptional = jobRepository.findById(id);
			
		if(jobOptional.isPresent()) {
				
				Job job = jobOptional.get();
				
				job.setDescription(job.getDescription());
				job.setLocation(job.getLocation());
				job.setMaxSalary(job.getMaxSalary());
				job.setMinSalary(job.getMinSalary());
				job.setTitle(job.getTitle());
				
				jobRepository.save(job);
	
				return true;
			}
		return false;
	}

}
