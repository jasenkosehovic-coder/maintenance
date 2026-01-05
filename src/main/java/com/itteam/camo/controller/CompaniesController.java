package com.itteam.camo.controller;

import com.itteam.camo.dto.CompanyOptionDTO;
import com.itteam.camo.repositories.CompaniesRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/companies")
public class CompaniesController {

  private static final Logger LOG = LoggerFactory.getLogger(CompaniesController.class);

  private final CompaniesRepository companiesRepository;

  public CompaniesController(CompaniesRepository companiesRepository) {
    this.companiesRepository = companiesRepository;
  }

  @GetMapping
  public ResponseEntity<List<CompanyOptionDTO>> getActiveCompanies() {
    LOG.debug("CompaniesController::getActiveCompanies:entry");
    List<CompanyOptionDTO> companies = companiesRepository.findAllByActiveTrueOrderByNameAsc()
        .stream()
        .map(company -> new CompanyOptionDTO(company.getCompanyId(), company.getName()))
            .toList();
    return ResponseEntity.ok(companies);
  }
}
