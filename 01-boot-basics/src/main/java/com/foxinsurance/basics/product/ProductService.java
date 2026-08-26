package com.foxinsurance.basics.product;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
	
 public List<InsuranceProduct> findAll(){ return List.of(
  new InsuranceProduct("AUTO","Auto Insurance","Vehicle protection"),
  new InsuranceProduct("HOME","Home Insurance","Home and property protection"),
  new InsuranceProduct("TRAVEL","Travel Insurance","Trip protection"),
  new InsuranceProduct("HEALTH","Health Insurance","Health coverage demo")); }
}
