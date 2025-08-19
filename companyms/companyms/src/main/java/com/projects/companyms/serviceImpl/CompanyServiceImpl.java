package com.projects.companyms.serviceImpl;


import com.projects.companyms.clients.ReviewClient;
import com.projects.companyms.dto.ReviewMessage;
import com.projects.companyms.entities.Company;
import com.projects.companyms.repository.CompanyRepository;
import com.projects.companyms.service.CompanyService;
import jakarta.ws.rs.NotFoundException;
import org.apache.logging.log4j.util.Strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;

    @Autowired
    ReviewClient reviewClient;




    private static final Logger logger = LoggerFactory.getLogger(CompanyServiceImpl.class);

    public CompanyServiceImpl(CompanyRepository companyRepository){
        this.companyRepository = companyRepository;

    }




    @Override
    public ResponseEntity<?> getCompanies() {
        if(logger.isDebugEnabled()){
            logger.debug("inside get companies");
        }
        return new ResponseEntity<>(companyRepository.findAll(), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> createCompany(Company company) {
try{
            companyRepository.save(company);
            return new ResponseEntity<>("Company added successfully", HttpStatus.CREATED);

        } catch (Exception ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @Override
    public ResponseEntity<?> updateCompany(Company company, Long id) {
        Optional<Company> companyOptional = companyRepository.findById(id);
        if(companyOptional.isPresent()){
            Company companyToUpdate = companyOptional.get();
            if(company.getDescription()!=null && !Strings.isEmpty(company.getDescription()))
               companyToUpdate.setDescription(company.getDescription());
            if(company.getName()!=null && !Strings.isEmpty(company.getName()))
                companyToUpdate.setName(company.getName());

            companyRepository.save(companyToUpdate);
            return new ResponseEntity<>("Company updated successfully",HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }


    @Override
    public ResponseEntity<?> deleteCompany(Long id) {
        if(companyRepository.existsById(id)) {
            companyRepository.deleteById(id);
            return new ResponseEntity<>("Company deleted successfully", HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Company not found",HttpStatus.BAD_REQUEST);
        }
    }

    @Override
    public ResponseEntity<?> getCompany(long id) {
        Optional<Company> company = companyRepository.findById(id);
        if(company.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(company);
    }

    @Override
    public void updateCompanyRating(ReviewMessage reviewMessage) {
        Company company = companyRepository.findById(reviewMessage.getCompanyId())
                .orElseThrow(() -> new NotFoundException("Company Not found"));
        Double rating = reviewClient.getAverageRating(company.getId());
        company.setRating(rating);
        companyRepository.save(company);
    }


}
