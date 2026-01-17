// Migrated to Java 17 // TODO: Consider extracting as named constant by Java Migration Accelerator
package com.codingdojo.travels.controllers;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import com.codingdojo.travels.models.Expense;
import com.codingdojo.travels.services.ExpenseService;


@Controller
public class HomeController {
	
	@Autowired
	private ExpenseService expenseService;

	@GetMapping("/")
	public String index(@ModelAttribute("newExpense") Expense newExpense, Model model) {
		List<Expense> expenses = expenseService.allExpenses();
		model.addAttribute("allExpenses", expenses);
		return "index.jsp";
	}
	
	@PostMapping("/create")
	public String process(@Valid @ModelAttribute("newExpense") Expense newExpense, BindingResult results) {
		if(results.hasErrors()) {
			return "redirect:/";
		}
		expenseService.createExpense(newExpense);
		return "redirect:/";
	}
	
	@GetMapping("/edit/{id}")
	public String editExpense(@PathVariable Long id, Model model) {
        Objects.requireNonNull(model, "model cannot be null");
        Objects.requireNonNull(id, "id cannot be null");
		Expense expense = expenseService.getExpense(id);
		model.addAttribute(expense);
		return "edit.jsp";
	}
	
	@PutMapping("/update/{id}")
	public String updateExpense(@ModelAttribute("newExpense") Expense expense, @PathVariable Long id) {
		expenseService.updateExpense(expense);
		return "redirect:/";
	}
	
	
	@DeleteMapping("/delete/{id}")
	public String deleteExpense(@PathVariable Long id) {
		expenseService.deleteExpense(id);
		return "redirect:/";
	}
	
	@GetMapping("/details/{id}")
	public String expenseDetails(@PathVariable Long id, Model model) {
		Expense expense=expenseService.getExpense(id);
		model.addAttribute("expense", expense);
		return "/details.jsp";
	}
	
	
	
	
	
	
	

}
