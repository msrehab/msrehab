package it.unibo.msrehab.model;

import flexjson.JSON;
import flexjson.JSONSerializer;
import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import org.joda.time.LocalDateTime;

/**
 * Class modeling a magnetic resonance of the
 * multiple sclerosis rehabilitation system
 */


@Entity
@Table(name = "magneticresonance")
@NamedQueries({
    @NamedQuery(name = "MagneticResonance.findAll", query = "SELECT l FROM MagneticResonance l ORDER BY l.id ASC"),
    @NamedQuery(name = "MagneticResonance.delete", query = "DELETE FROM MagneticResonance l WHERE l.id= :id"),
    @NamedQuery(name = "MagneticResonance.findAllByClinicalprofileid", query = "SELECT l FROM MagneticResonance l WHERE l.clinicalprofileid= :clinicalprofileid ORDER BY l.timestamp DESC")})

public class MagneticResonance implements Serializable {
    
    @JSON(include = false)
    private static final long serialVersionUID = 1L;
    
    @Column(name = "id", table = "magneticresonance", nullable = false)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    // Patient id
    @Column(name = "clinicalprofileid", table = "magneticresonance")
    @Basic
    private Integer clinicalprofileid;
        
    // Report
    @Column(name = "report", table = "magneticresonance")
    @Basic
    private String report;
    
    // Report
    @Column(name = "date", table = "magneticresonance")
    @Basic
    private LocalDateTime date;

    @Column(name = "timestamp", table = "magneticresonance")
    @Basic
    private Long timestamp;     
    
    public static boolean isValid(MagneticResonance mr) {
        return (isUseridValid(mr.getClinicalprofileid()));
    }
        
    public static boolean isUseridValid(Integer userid) {
        return (userid == null || userid > 0);
    }    
    
    public boolean isNew() {
        return (this.id == null);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getClinicalprofileid() {
        return clinicalprofileid;
    }

    public void setClinicalprofileid(Integer clinicalprofileid) {
        this.clinicalprofileid = clinicalprofileid;
    }

    public String getReport() {
        return report;
    }

    public void setReport(String report) {
        this.report = report;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Long getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }
    
    public String toJSONString() {
        return new JSONSerializer().exclude("*.class").serialize(this);
    }

}