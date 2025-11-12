package com.jsp.Movie.Controller;


import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.jsp.Movie.Entity.Movie;
import com.jsp.Movie.repository.Movie_Repository;


import lombok.AllArgsConstructor;


@Controller
@AllArgsConstructor
public class Movie_Controller {
	
	Movie_Repository movieRepository;
	
	@GetMapping("/")
	public String loadMain(ModelMap map) {
		List<Movie> movies = movieRepository.findAll();
		if(!movies.isEmpty())
			map.put("movies", movies);
		return "main.html";
	}
   
	@GetMapping("/add")
	public String loadAdd() {
		return "add.html";
	}
	

	
	@PostMapping("/add")
	public String add(@ModelAttribute Movie movie, RedirectAttributes attributes) {
		movieRepository.save(movie);
		attributes.addFlashAttribute("meassage" ,"Movie Record added Success");
		return "redirect:/";
		
	}
	@GetMapping("/delete/{id}")
	public String delete(@PathVariable long id,RedirectAttributes attributes ) {
		movieRepository.deleteById(id);
		attributes.addFlashAttribute("meassage" ,"Movie Record deletd Success");
		return "redirect:/";
		
	}
	
	@GetMapping("/edit/{id}")
	public String edit(@PathVariable Long id, ModelMap map) {
		Movie movie=movieRepository.findById(id).orElseThrow();
		map.put("movie", movie);
		return "edit.html";
	}
	@PostMapping("/edit")
	public String upadte (@ModelAttribute Movie movie, RedirectAttributes attributes) {
		movieRepository.save(movie);
		attributes.addFlashAttribute("meassage" ,"Movie Record updated Success");
		return"redirect:/";
		
	}
}


