package my.project.springmvc.mycrm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class UploadFile {
	
	@GetMapping("/upload-file")
	public String uploadFile(){
		return "upload-file";
	}
	
	@PostMapping("/upload-file")
	public String uploadFile(@RequestParam("file") MultipartFile multipartFile){
		
		return "upload-file";
	}
	
	
}
