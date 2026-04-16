package my.project.springmvc.mycrm.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadService {
	
	public void saveFile(MultipartFile multiFile) throws IOException {
		
		if(multiFile.isEmpty()) {
			throw new IllegalArgumentException("File rỗng");
		}
		String dir = "E:/uploads";
		
		String randomName = UUID.randomUUID() + "-" + multiFile.getOriginalFilename();
		Path uploadPath = Paths.get(dir);
		
		Path filePath = uploadPath.resolve(randomName);
		Files.createDirectories(uploadPath);
		
		multiFile.transferTo(filePath.toFile());
	
	}
	public void saveFiles(MultipartFile[] multiFiles) throws IOException {
			
			String dir = "E:/uploads";
			Path uploadPath = Paths.get(dir);	
			Files.createDirectories(uploadPath);
			
			for(MultipartFile files : multiFiles) {
				if(files.isEmpty()) {
					throw new IllegalArgumentException("File rỗng");
				}
				String randomName = UUID.randomUUID() + "-" + files.getOriginalFilename();
				Path filePath = uploadPath.resolve(randomName);
				
				files.transferTo(filePath.toFile());
			}
		}
	
}
