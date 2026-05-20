package com.capstone.payroll.controller;

import com.capstone.payroll.model.Employee;
import com.capstone.payroll.model.Loan;
import com.capstone.payroll.repository.EmployeeRepository;
import com.capstone.payroll.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Controller
public class LoanController {

    @Autowired private LoanRepository loanRepository;
    @Autowired private EmployeeRepository employeeRepository;

    @GetMapping("/loans")
    public String viewLoans(Model model) {
        model.addAttribute("loans", loanRepository.findAll());
        model.addAttribute("employees", employeeRepository.findAll());
        return "loans";
    }

    @PostMapping("/loans/save")
    public String saveLoan(@RequestParam Long employeeId,
                           @RequestParam String loanType,
                           @RequestParam BigDecimal totalAmount,
                           @RequestParam BigDecimal deductionPerCutoff) {
        
        Employee emp = employeeRepository.findById(employeeId).orElse(null);
        if (emp != null) {
            Loan loan = new Loan();
            loan.setEmployee(emp);
            loan.setLoanType(loanType);
            loan.setTotalAmount(totalAmount);
            loan.setRemainingBalance(totalAmount); // Initial balance is the full amount
            loan.setDeductionPerCutoff(deductionPerCutoff);
            loan.setDateGranted(LocalDate.now());
            loan.setStatus("ACTIVE");
            
            loanRepository.save(loan);
        }
        return "redirect:/loans";
    }
}