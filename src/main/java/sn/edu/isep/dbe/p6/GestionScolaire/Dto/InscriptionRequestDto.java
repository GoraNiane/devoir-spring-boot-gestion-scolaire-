package sn.edu.isep.dbe.p6.GestionScolaire.Dto;

import java.time.LocalDate;

public class InscriptionRequestDto {

    private Integer apprenantId;
    private Integer departementId;
    private LocalDate dateInscription;
    private String anneeAcademique;
    private String statut;

    public InscriptionRequestDto() {}

    public Integer getApprenantId() { return apprenantId; }
    public void setApprenantId(Integer apprenantId) { this.apprenantId = apprenantId; }

    public Integer getDepartementId() { return departementId; }
    public void setDepartementId(Integer departementId) { this.departementId = departementId; }

    public LocalDate getDateInscription() { return dateInscription; }
    public void setDateInscription(LocalDate dateInscription) { this.dateInscription = dateInscription; }

    public String getAnneeAcademique() { return anneeAcademique; }
    public void setAnneeAcademique(String anneeAcademique) { this.anneeAcademique = anneeAcademique; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}
