package com.pup.taguig.app.controller;

import com.pup.taguig.app.dto.ActivityRequestDTO;
import com.pup.taguig.app.dto.ActivityResponseDTO;
import com.pup.taguig.app.model.Activity;
import com.pup.taguig.app.service.ActivityService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/activities")
public class ActivityController {

    private List<ActivityResponseDTO> activities = null;
    
    @Autowired
    private ActivityService activityService; 

    @PostMapping("/")
    public Long createActivity(@RequestBody ActivityRequestDTO activity) {
    	Long result = null;
    	
    	if (Objects.nonNull(activity)) {
    		result = activityService.addAct(activity);
    	}
        return result;
    }
    
    @GetMapping("/")
    public List<ActivityResponseDTO> getAllActivities() {
        return activityService.retrieveAllActivities();
    }

    @GetMapping("/{id}")
    public Activity getActivityById(@PathVariable Long id) {
    	if (Objects.nonNull(id)) {
			return activityService.getByActivityId(id);
		}
        int size = (activities != null) ? activities.size() : 0;
		System.out.println("Total Activities in List: " + size);
		return null;
    }
    
    @PutMapping("/{id}")
    public Activity updateActivity(@PathVariable Long id, @RequestBody Activity updatedData) {
    	if (Objects.nonNull(id)) {
			return activityService.updateAct(id, updatedData);
		}
        return null;
    }
    
    @DeleteMapping("/{id}")
    public String deleteActivity(@PathVariable Long id) {
    	if (Objects.nonNull(id)) {
			boolean isDeleted = activityService.deleteAct(id);
            if (isDeleted) {
                return "Activity deleted successfully.";
            } else {
                return "Activity not found.";
            }
		}
    	return "Invalid ID provided.";
    }
}