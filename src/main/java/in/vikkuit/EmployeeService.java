package in.vikkuit;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class EmployeeService {
	private EmployeeRepo empRepo;
	private AddressRepo addrRepo;
	
	public EmployeeService(EmployeeRepo empRepo, AddressRepo addrRepo) {
		this.addrRepo=addrRepo;
		this.empRepo=empRepo;
	}
	
	@Transactional(rollbackOn = Exception.class)
	public void save() {
		Employee emp=new Employee();
		emp.setName("Sanjay");
		emp.setSalary(109080d);
		
		Employee empSaved=empRepo.save(emp);
		int a=1/0;										// raising an exception 
		Address addr=new Address();
		addr.setCity("Delhi");
		addr.setCountry("India");
		addr.setState("Delhi");
		addr.setEmpId(empSaved.getId());
		
		addrRepo.save(addr);		
		
	}
}
