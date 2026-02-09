package job;

import java.util.List;

public interface JobService {

	public List<Job> findAll();
	
	public Job getJobById(Long id);
	
	public void createJob(Job job);
	
	public boolean deleteJob(Long id);
	
	public boolean updateJob(Long id, Job updatedJob);
}
