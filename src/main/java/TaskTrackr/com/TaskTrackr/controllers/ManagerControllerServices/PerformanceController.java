package TaskTrackr.com.TaskTrackr.controllers.ManagerControllerServices;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import TaskTrackr.com.TaskTrackr.ServiceIMP.ManagerServicesIMP.PerformanceServiceIMP;

@CrossOrigin
@RestController
@RequestMapping("api/manager/")
public class PerformanceController {
	
	@Autowired
	private PerformanceServiceIMP performanceService;
	

	@GetMapping("team/performance/{managerId}")
	public ResponseEntity<Double> getTeamPerformance(@PathVariable("managerId") Long managerId) throws BadRequestException{
		
		try {
			return ResponseEntity.status(HttpStatus.OK).body(performanceService.getTeamOverallPerformance(managerId));
		} catch (Exception e) {
			throw new BadRequestException("ERROR : " + e.getMessage());
		}
		
	}
	
}
