package com.gigfinder.service;

import com.gigfinder.dto.JobRequestDTO;
import com.gigfinder.dto.JobResponseDTO;
import com.gigfinder.model.Job;
import com.gigfinder.model.Category;
import com.gigfinder.model.SubCategory;
import com.gigfinder.model.ClientProfile;        // ← Changed from User to ClientProfile
import com.gigfinder.model.enums.JobStatus;
import com.gigfinder.repository.JobRepository;
import com.gigfinder.repository.CategoryRepository;
import com.gigfinder.repository.SubCategoryRepository;
import com.gigfinder.repository.ClientProfileRepository;  // ← Changed from UserRepository
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobService {
    
    @Autowired
    private JobRepository jobRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Autowired
    private SubCategoryRepository subCategoryRepository;
    
    // Add ClientProfileRepository to get a dummy client
    @Autowired
    private ClientProfileRepository clientProfileRepository;
    
    public JobResponseDTO createJob(JobRequestDTO request) {
        // Get category
        Category category = categoryRepository.findById(request.getCategoryId())
            .orElseThrow(() -> new RuntimeException("Category not found"));
        
        // Get subcategory if provided
        SubCategory subCategory = null;
        if (request.getSubCategoryId() != null) {
            subCategory = subCategoryRepository.findById(request.getSubCategoryId())
                .orElseThrow(() -> new RuntimeException("SubCategory not found"));
        }
        
        // Get first client as dummy client (temporary solution)
        ClientProfile dummyClient = clientProfileRepository.findAll().stream()
            .findFirst()
            .orElseThrow(() -> new RuntimeException("No clients found - need to create a test client first"));
        
        // Create job
        Job job = Job.builder()
            .title(request.getTitle())
            .description(request.getDescription())
            .category(category)
            .subCategory(subCategory)
            .budget(request.getBudget())
            .address(request.getAddress())
            .status(JobStatus.OPEN)
            .createdAt(OffsetDateTime.now())
            .client(dummyClient)  // ← Now using ClientProfile instead of User
            .build();
        
        Job savedJob = jobRepository.save(job);
        return convertToResponseDTO(savedJob);
    }
    
    public List<JobResponseDTO> getAllOpenJobs() {
        List<Job> jobs = jobRepository.findByStatusOrderByCreatedAtDesc(JobStatus.OPEN);
        return jobs.stream()
            .map(this::convertToResponseDTO)
            .collect(Collectors.toList());
    }
    
    public JobResponseDTO getJobById(Long id) {
        Job job = jobRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Job not found"));
        return convertToResponseDTO(job);
    }
    
    private JobResponseDTO convertToResponseDTO(Job job) {
        return JobResponseDTO.builder()
            .id(job.getId())
            .title(job.getTitle())
            .description(job.getDescription())
            .categoryName(job.getCategory().getName())
            .subCategoryName(job.getSubCategory() != null ? job.getSubCategory().getName() : null)
            .budget(job.getBudget())
            .address(job.getAddress())
            .status(job.getStatus().toString())
            .createdAt(job.getCreatedAt())
            .scheduledAt(job.getScheduledAt())
            .build();
    }
}
