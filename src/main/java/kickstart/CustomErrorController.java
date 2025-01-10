package kickstart;

import org.springframework.boot.web.error.ErrorAttributeOptions;
import org.springframework.boot.web.servlet.error.ErrorAttributes;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.WebRequest;

import java.util.Map;

@Controller
public class CustomErrorController implements org.springframework.boot.web.servlet.error.ErrorController {

	private final ErrorAttributes errorAttributes;

	public CustomErrorController(ErrorAttributes errorAttributes) {
		this.errorAttributes = errorAttributes;
	}

	// Map "/error" requests
	@RequestMapping("/error")
	public String handleError(WebRequest webRequest, Model model) {
		// Retrieve error details
		Map<String, Object> errorDetails = errorAttributes.getErrorAttributes(webRequest, ErrorAttributeOptions.defaults());

		// Extract specific error information
		String status = String.valueOf(errorDetails.get("status"));
		String message = String.valueOf(errorDetails.get("error"));

		// Add attributes to the model for use in the Thymeleaf template
		model.addAttribute("status", status);
		model.addAttribute("message", message);

		return "custom-error"; // Resolves to "src/main/resources/templates/error/custom-error.html"
	}
}
