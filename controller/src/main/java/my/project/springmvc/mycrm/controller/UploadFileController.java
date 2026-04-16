package my.project.springmvc.mycrm.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import my.project.springmvc.mycrm.service.UploadService;

@Controller
public class UploadFileController {
	
	@Autowired
	private UploadService uploadService;
	
	@GetMapping("/persons/upload-file")
	public String uploadFile(){
		return "persons/upload-file";
	}
	
	@PostMapping("/persons/upload-file")
	public String save(@RequestParam("file") MultipartFile multipartFile)throws IOException{
		uploadService.saveFile(multipartFile);
		return "persons/upload-file";
	}
	
	@PostMapping("/persons/upload-files")
	public String uploadFile(@RequestParam("files") MultipartFile[] multipartFiles) throws IOException{
		uploadService.saveFiles(multipartFiles);
		return "redirect:/persons/upload-file";
	}	

}
