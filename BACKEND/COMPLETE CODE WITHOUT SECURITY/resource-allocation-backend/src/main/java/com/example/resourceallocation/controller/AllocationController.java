package com.example.resourceallocation.controller;

import com.example.resourceallocation.dto.*;
import com.example.resourceallocation.model.AllocationRequest;
import com.example.resourceallocation.service.AllocationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/allocations")
public class AllocationController {
	private final AllocationService service;

	public AllocationController(AllocationService service) {
		this.service = service;
	}

	@PostMapping("/request")
	public AllocationRequest request(@Valid @RequestBody AllocationCreateRequest req) {
		return service.request(req);
	}

	@GetMapping
	public List<AllocationRequest> all() {
		return service.all();
	}

	@GetMapping("/user/{userId}")
	public List<AllocationRequest> byUser(@PathVariable Long userId) {
		return service.byUser(userId);
	}

	@PutMapping("/{id}/approve")
	public AllocationRequest approve(@PathVariable Long id, @RequestBody(required = false) DecisionRequest req) {
		return service.approve(id, req == null ? null : req.comment());
	}

	@PutMapping("/{id}/reject")
	public AllocationRequest reject(@PathVariable Long id, @RequestBody(required = false) DecisionRequest req) {
		return service.reject(id, req == null ? null : req.comment());
	}
}
