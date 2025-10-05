package com.A6.moviecrud.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.A6.moviecrud.entity.Movie;
import com.A6.moviecrud.repository.MovieRepository;

@Controller
public class MovieController {

	@Autowired
	MovieRepository repository;

	@GetMapping("/")
	public String loadMain() {
		return "main.html";
	}

	@GetMapping("/insert")
	public String loadInsertForm() {
		return "insert.html";
	}

	@PostMapping("/insert")
	public String saveRecord(Movie movie, ModelMap map) {
		repository.save(movie);
		map.put("message", "Movie Added Success");
		return "main.html";
	}

	@GetMapping("/fetch")
	public String fetch(ModelMap map) {
		List<Movie> movies = repository.findAll();
		if (movies.isEmpty()) {
			map.put("message", "No Records Present");
			return "main.html";
		}
		map.put("movies", movies);
		return "fetch.html";
	}
	
	@GetMapping("/delete/{id}")
	public String deleteMovie(@PathVariable Long id ) {
		repository.deleteById(id);
		return "redirect:/fetch";
		
}
@GetMapping("/update")	
public String getUpdateForm(@RequestParam Long id, ModelMap model)
{
		Optional<Movie>o=repository.findById(id);
		model.put("movie",o.get());
		return "update.html";
}
@PostMapping("/update")
public String update(@ModelAttribute Movie movie)
{
	repository.save(movie);
	return "redirect:/fetch";
}


}