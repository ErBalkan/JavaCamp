package com.erbalkan.core.base;

import java.time.LocalDateTime;

public abstract class BaseEntity<TID> {
    private TID id;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;

    public TID getId() {return id;}
    public void setId(TID id) {this.id = id;}

    public LocalDateTime getCreatedDate() {return createdDate;}
    public void setCreatedDate(LocalDateTime createdDate) {this.createdDate = createdDate;}

    public LocalDateTime getUpdatedDate() {return updatedDate;}
    public void setUpdatedDate(LocalDateTime updatedDate) {this.updatedDate = updatedDate;}
    
}
