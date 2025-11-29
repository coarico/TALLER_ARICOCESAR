package com.espe.course.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;

public class CourseDTO implements Serializable {
    
    private Long id;
    
    @NotBlank(message = "El nombre del curso es obligatorio")
    @Size(min = 3, max = 200, message = "El nombre debe tener entre 3 y 200 caracteres")
    private String name;
    
    @Size(max = 1000, message = "La descripción no puede exceder 1000 caracteres")
    private String description;
    
    @NotNull(message = "La duración en horas es obligatoria")
    @Min(value = 1, message = "La duración debe ser al menos 1 hora")
    @Max(value = 500, message = "La duración no puede exceder 500 horas")
    private Integer durationHours;
    
    @NotBlank(message = "La categoría es obligatoria")
    @Size(min = 2, max = 100, message = "La categoría debe tener entre 2 y 100 caracteres")
    private String category;
    
    @NotBlank(message = "El estado es obligatorio")
    @Pattern(regexp = "^(ACTIVE|INACTIVE|PENDING)$", message = "El estado debe ser ACTIVE, INACTIVE o PENDING")
    private String status;
    
    // Getters y Setters
    public Long getId() { 
        return id; 
    }
    
    public void setId(Long id) { 
        this.id = id; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public void setName(String name) { 
        this.name = name; 
    }
    
    public String getDescription() { 
        return description; 
    }
    
    public void setDescription(String description) { 
        this.description = description; 
    }
    
    public Integer getDurationHours() { 
        return durationHours; 
    }
    
    public void setDurationHours(Integer durationHours) { 
        this.durationHours = durationHours; 
    }
    
    public String getCategory() { 
        return category; 
    }
    
    public void setCategory(String category) { 
        this.category = category; 
    }
    
    public String getStatus() { 
        return status; 
    }
    
    public void setStatus(String status) { 
        this.status = status; 
    }
}
