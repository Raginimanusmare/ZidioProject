package com.example.DTO;



	import com.example.Enum.Status;

	public class UpdateApplicationStatusDTO {

	    private Long id;
	    private Status status;

	    public UpdateApplicationStatusDTO() {}

	    public UpdateApplicationStatusDTO(Long id, Status status) {
	        this.id = id;
	        this.status = status;
	    }

	    public Long getId() {
	        return id;
	    }
	    public void setId(Long id) {
	        this.id = id;
	    }

	    public Status getStatus() {
	        return status;
	    }
	    public void setStatus(Status status) {
	        this.status = status;
	    }
	}



