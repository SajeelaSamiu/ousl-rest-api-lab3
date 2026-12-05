package com.lab3.lab3;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/util")
public class UtilityController {

	// GET /util/calc?a=10&b=4&op=add   (op: add, sub, mul, div)
	@GetMapping("/calc")
	public Map<String, Object> calc(@RequestParam double a,
									@RequestParam double b,
									@RequestParam String op) {
		double result = switch (op.toLowerCase()) {
			case "add" -> a + b;
			case "sub" -> a - b;
			case "mul" -> a * b;
			case "div" -> {
				if (b == 0) {
					throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot divide by zero");
				}
				yield a / b;
			}
			default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Unknown op. Use add, sub, mul or div");
		};
		return Map.of("a", a, "b", b, "op", op, "result", result);
	}

	// GET /util/temperature?value=100&from=C&to=F   (units: C, F, K)
	@GetMapping("/temperature")
	public Map<String, Object> temperature(@RequestParam double value,
										   @RequestParam String from,
										   @RequestParam String to) {
		double celsius = switch (from.toUpperCase()) {
			case "C" -> value;
			case "F" -> (value - 32) * 5 / 9;
			case "K" -> value - 273.15;
			default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unit must be C, F or K");
		};
		double result = switch (to.toUpperCase()) {
			case "C" -> celsius;
			case "F" -> celsius * 9 / 5 + 32;
			case "K" -> celsius + 273.15;
			default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unit must be C, F or K");
		};
		return Map.of("value", value, "from", from.toUpperCase(),
				"to", to.toUpperCase(), "result", Math.round(result * 100.0) / 100.0);
	}

	// GET /util/palindrome?text=Never odd or even
	@GetMapping("/palindrome")
	public Map<String, Object> palindrome(@RequestParam String text) {
		String cleaned = text.toLowerCase().replaceAll("[^a-z0-9]", "");
		boolean isPalindrome = new StringBuilder(cleaned).reverse().toString().equals(cleaned);
		return Map.of("text", text, "palindrome", isPalindrome);
	}
}