package com.emplyoeeManagement.project.service;


import java.util.List;


import org.springframework.stereotype.Service;

import com.emplyoeeManagement.project.entity.Role;
import com.emplyoeeManagement.project.entity.User;
import com.emplyoeeManagement.project.exceptionHandler.userNotfoundException;
import com.emplyoeeManagement.project.repositary.empRepositary;
import com.emplyoeeManagement.project.repositary.roleRepositary;

@Service
public class empService {

	private final empRepositary repositary;
	private final roleRepositary Rolerepo;


	

	public empService(empRepositary repositary, roleRepositary rolerepo) {
		
		this.repositary = repositary;
		Rolerepo = rolerepo;
	}

	// Adding employee
	public User addEmploye(User empl) {

	    if (empl.getRole() != null && empl.getRole().getName() != null) {

	        String roleName = empl.getRole().getName();

	        Role role = Rolerepo.findByName(roleName)
	                .orElseGet(() -> {
	                    Role newRole = new Role();
	                    newRole.setName(roleName);
	                    return Rolerepo.save(newRole); // create only if not exists
	                });

	        empl.setRole(role); // attach managed role
	    }

	    return repositary.save(empl);
	}

	

	// GEt all Employee List
	public List<User> getEmpList() {

		return repositary.findAll();

	}

	// Update All users
	public User updateEmp(int id, User updateUsers) {

	    User existingUser = repositary.findById(id)
	            .orElseThrow(() ->
	                    new userNotfoundException("User not found with id : " + id)
	            );

	    existingUser.setEmployeename(updateUsers.getEmployeename());
	    existingUser.setSalary(updateUsers.getSalary());
	    existingUser.setUsername(updateUsers.getUsername());
	    existingUser.setPassword(updateUsers.getPassword());

	    if (updateUsers.getRole() != null && updateUsers.getRole().getName() != null) {

	        String roleName = updateUsers.getRole().getName();

	        Role role = Rolerepo.findByName(roleName)
	                .orElseGet(() -> {
	                    Role newRole = new Role();
	                    newRole.setName(roleName);
	                    return Rolerepo.save(newRole);
	                });

	        existingUser.setRole(role);
	    }

	    return repositary.save(existingUser);
	}


     // Delete Employee By Id
	public String deleteEmp(int id) {
		repositary.deleteById(id);

		return "Successfully removed the employee" + id;

	}

}
