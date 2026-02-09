package company.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import company.Company;
import company.CompanyRepository;
import company.CompanyService;

@Service
public class CompanyServiceImpl implements CompanyService {

	public CompanyRepository companyRepository;
	
	
	
	public CompanyServiceImpl(CompanyRepository companyRepository) {

		this.companyRepository = companyRepository;
	}

	@Override
	public List<Company> getAllCompanies() {
		// TODO Auto-generated method stub
		return companyRepository.findAll();
	}

	@Override
	public boolean updateCompany(Company company, Long id) {
		Optional<Company> companyOptional = companyRepository.findById(id);
		
		if(companyOptional.isPresent()) {
				
				Company updatedCompany = companyOptional.get();
				
				updatedCompany.setDescription(company.getDescription());
				updatedCompany.setName(company.getName());
				updatedCompany.setJobs(company.getJobs());
				
				companyRepository.save(updatedCompany);

				return true;
			}
		return false;
	}

	@Override
	public void createCompany(Company company) {
		// TODO Auto-generated method stub
		
		companyRepository.save(company);	
	}

	@Override
	public boolean deleteCompany(Long id) {
		// TODO Auto-generated method stub
		
		if(companyRepository.existsById(id)) {
			
			companyRepository.deleteById(id);
			
			return true;
		}
			
		return false;
	}

	@Override
	public Company getCompanyById(Long id) {
		// TODO Auto-generated method stub
		return companyRepository.findById(id).orElse(null);
	}

}
