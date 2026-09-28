package com.spring.NerdGamerz.model;
import org.springframework.context.i18n.LocaleContextHolder;
import java.util.Locale;


public class Traduction {
    private Integer id;
    private String labelFr;
    private String labelEn;

    public Traduction(Integer id, String labelEn, String labelFr){
        this.id = id;
        this.labelEn = labelEn;
        this.labelFr = labelFr;
    }

    public Traduction(){this.id = null; this.labelEn = null; this.labelFr = null;}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLabelFr() {
        return labelFr;
    }

    public void setLabelFr(String labelFr) {
        this.labelFr = labelFr;
    }

    public String getLabelEn() {
        return labelEn;
    }

    public void setLabelEn(String labelEn) {
        this.labelEn = labelEn;
    }

    public String getLabel(){
        Locale locale = LocaleContextHolder.getLocale();
        return locale.getLanguage().equals("en") ? this.labelEn : this.labelFr;
    }
}
