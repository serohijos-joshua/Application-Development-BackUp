package com.pup.taguig.app.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pup.taguig.app.dto.ActivityRequestDTO;
import com.pup.taguig.app.dto.ActivityResponseDTO;
import com.pup.taguig.app.model.Activity;
import com.pup.taguig.app.repository.ActivityRepository;
import com.pup.taguig.app.service.ActivityService;

@Service
public class ActivityServiceImpl implements ActivityService {
	
	private List<Activity> activities = new ArrayList<Activity>();
	
	@Autowired
	private ActivityRepository activityRepository;
	
	@Override
	public Long addAct(ActivityRequestDTO request) {
		
		Activity activity = new Activity();
		activity.setName(request.getName());
		activity.setDescription(request.getDescription());
		activity.setCreatedAt(LocalDateTime.now()); 
		
		activity = activityRepository.save(activity);
		
		activities.add(activity);

		return activity.getId(); 
	}

	@Override
	public List<ActivityResponseDTO> retrieveAllActivities() {
		
		List<Activity> dbActivities = activityRepository.findAll();
		
		List<ActivityResponseDTO> response = new ArrayList<ActivityResponseDTO>();
		
		for (Activity activity : dbActivities) {
			ActivityResponseDTO dto = new ActivityResponseDTO(
					activity.getId(),
					activity.getName(),
					activity.getDescription(),
					activity.getCreatedAt()
					);
			response.add(dto);
		}
		
		return response;
	}

	@Override
	public Activity getByActivityId(Long id) {
		for (Activity activity : activities) {
            if (activity.getId().equals(id)) {
                return activity;
            }
        }
		return null;
	}

	@Override
	public Activity updateAct(Long id, Activity updatedActivity) {
		for (Activity activity : activities) {
            if (activity.getId().equals(id)) {
                activity.setName(updatedActivity.getName());
                activity.setDescription(updatedActivity.getDescription());
                return activity;
            }
        }
		return null;
	}

	@Override
	public boolean deleteAct(Long id) {
		for (Activity activity : activities) {
            if (activity.getId().equals(id)) {
                activities.remove(activity);
                return true;
            }
        }
		return false;
	}
}