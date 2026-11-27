package com.example.resourceallocation.controller;

import com.example.resourceallocation.dto.CreateResourceRequest;
import com.example.resourceallocation.model.*;
import com.example.resourceallocation.repository.ResourceRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/resources")
public class ResourceController {
	private final ResourceRepository resources;

	public ResourceController(ResourceRepository resources) {
		this.resources = resources;
	}

	@PostMapping
	public Resource create(@Valid @RequestBody CreateResourceRequest req) {
		return resources.save(new Resource(req.name(), req.description()));
	}

	@GetMapping
	public List<Resource> all() {
		return resources.findAll();
	}

	@GetMapping("/available")
	public List<Resource> available() {
		return resources.findByStatus(ResourceStatus.AVAILABLE);
	}

	@GetMapping("/{id}")
	public Resource get(@PathVariable Long id) {
		return resources.findById(id).orElseThrow(() -> new IllegalArgumentException("Resource not found"));
	}
}
