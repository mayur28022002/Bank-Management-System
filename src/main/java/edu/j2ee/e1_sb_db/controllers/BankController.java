package edu.j2ee.e1_sb_db.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.j2ee.e1_sb_db.dto.BankDto;
import edu.j2ee.e1_sb_db.services.BankService;

@RestController
@RequestMapping("/banks")
public class BankController {

	private BankService bankService;

	public BankController(BankService bankService) {
		this.bankService = bankService;
	}

	// handler methods :
	@GetMapping("/{id}")
	public BankDto getBank(@PathVariable int id) {
		return bankService.getBank(id);
	}
	
	@GetMapping
	public List<BankDto> getAllBanks(){
		return bankService.getAllBanks();
	}
	
	@PostMapping
	public BankDto createBank(@RequestBody BankDto dto) {
		return bankService.createBank(dto);
	}
	
	@PutMapping("/{id}")
	public BankDto updateBank(@PathVariable int id,
			@RequestBody BankDto dto) {
		return bankService.updateBank(id, dto);
	}
	
	@DeleteMapping("/{id}")
	public void deleteBank(@PathVariable int id) {
		bankService.deleteBank(id);
	}
	
	@DeleteMapping
	public void deleteAllBanks() {
		bankService.deleteAllBanks();
	}
}
