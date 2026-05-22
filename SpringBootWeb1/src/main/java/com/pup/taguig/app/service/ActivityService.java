package com.pup.taguig.app.service;

import java.util.List;

import com.pup.taguig.app.dto.ActivityRequestDTO;
import com.pup.taguig.app.dto.ActivityResponseDTO;
import com.pup.taguig.app.model.Activity;

public interface ActivityService {
	
	public Long addAct(ActivityRequestDTO activity);
	
	public List<ActivityResponseDTO> retrieveAllActivities();
	
	public Activity getByActivityId(Long id);
	
	public Activity updateAct(Long id, Activity activity);
	
	public boolean deleteAct(Long id);

}