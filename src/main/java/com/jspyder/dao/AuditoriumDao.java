package com.jspyder.dao;

import com.jspyder.entity.AuditoriumEntity;

public interface AuditoriumDao {
    void addAuditorium(AuditoriumEntity auditoriumEntity);

    void addAuditorium();
    AuditoriumEntity getAuditorium(long audiId);
    void updateAuditorium(Long audiId);
    void deleteAuditorium(Long audiId);

}
