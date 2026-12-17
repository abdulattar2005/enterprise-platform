package com.abdul.ep;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity public class Enterprise {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  @NotBlank private String name;
  @NotBlank private String industry;
  @Min(0) private int employees;
  public Long getId() { return id; }
  public String getName() { return name; }
  public void setName(String v) { name = v; }
  public String getIndustry() { return industry; }
  public void setIndustry(String v) { industry = v; }
  public int getEmployees() { return employees; }
  public void setEmployees(int v) { employees = v; }
}
