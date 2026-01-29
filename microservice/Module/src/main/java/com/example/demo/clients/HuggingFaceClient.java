package com.example.demo.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import java.util.Map;
import java.util.List;

@FeignClient(name = "huggingface-api", url = "https://api-inference.huggingface.co/models")
	public interface HuggingFaceClient {

	    @PostMapping("/{modelId}")
	    List<Map<String, Object>> callModel(
	        @PathVariable("modelId") String modelId,
	        @RequestHeader("Authorization") String token,
	        @RequestBody Map<String, Object> body
	    );
	}
