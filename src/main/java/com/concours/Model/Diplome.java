package com.concours.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
@Entity
@Table(name = "diplome")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Diplome {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "diplome")
    private String diplome;

    @Column(name = "specialite")
    private String specialite;

    @Column(name = "faculte")
    private String faculte;

    @Column(name = "annee_obtention")
    private String anneeObtention;

    @Column(name = "moyenne_1")
    private String moyenne1;

    @Column(name = "moyenne_2")
    private String moyenne2;

    @Column(name = "moyenne_3")
    private String moyenne3;

    @Column(name = "moyenne_bac")
    private String moyenneBac;
    
    
    @Column(name = "moyenne_m1")
    private String moyennemaster1;
    @Column(name = "moyenne_m2")
    private String moyennemaster2;
    
    
    @Column(name = "moyenne_d1")
    private String moyenned;

    @Column(name = "moyenne_in1")
    private String moyennein1;

    @Column(name = "moyenne_in2")
    private String moyennein2;

    @Column(name = "moyenne_in3")
    private String moyennein3;


    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidat_id")
    private CandidatInfo candidat;

	public Diplome() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	
	
	public Diplome(Long id, String diplome, String specialite, String faculte, String anneeObtention, String moyenne1,
			String moyenne2, String moyenne3, String moyenneBac, String moyennemaster1, String moyennemaster2,
			String moyenned, String moyennein1, String moyennein2, String moyennein3, CandidatInfo candidat) {
		super();
		this.id = id;
		this.diplome = diplome;
		this.specialite = specialite;
		this.faculte = faculte;
		this.anneeObtention = anneeObtention;
		this.moyenne1 = moyenne1;
		this.moyenne2 = moyenne2;
		this.moyenne3 = moyenne3;
		this.moyenneBac = moyenneBac;
		this.moyennemaster1 = moyennemaster1;
		this.moyennemaster2 = moyennemaster2;
		this.moyenned = moyenned;
		this.moyennein1 = moyennein1;
		this.moyennein2 = moyennein2;
		this.moyennein3 = moyennein3;
		this.candidat = candidat;
	}





	@Override
	public String toString() {
		return "Diplome [id=" + id + ", diplome=" + diplome + ", specialite=" + specialite + ", faculte=" + faculte
				+ ", anneeObtention=" + anneeObtention + ", moyenne1=" + moyenne1 + ", moyenne2=" + moyenne2
				+ ", moyenne3=" + moyenne3 + ", moyenneBac=" + moyenneBac + ", moyennemaster1=" + moyennemaster1
				+ ", moyennemaster2=" + moyennemaster2 + ", moyenned=" + moyenned + ", moyennein1=" + moyennein1
				+ ", moyennein2=" + moyennein2 + ", moyennein3=" + moyennein3 + ", candidat=" + candidat + "]";
	}





	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDiplome() {
		return diplome;
	}

	public void setDiplome(String diplome) {
		this.diplome = diplome;
	}

	public String getSpecialite() {
		return specialite;
	}

	public void setSpecialite(String specialite) {
		this.specialite = specialite;
	}

	public String getFaculte() {
		return faculte;
	}

	public void setFaculte(String faculte) {
		this.faculte = faculte;
	}

	public String getAnneeObtention() {
		return anneeObtention;
	}

	public void setAnneeObtention(String anneeObtention) {
		this.anneeObtention = anneeObtention;
	}

	public String getMoyenne1() {
		return moyenne1;
	}

	public void setMoyenne1(String moyenne1) {
		this.moyenne1 = moyenne1;
	}

	public String getMoyenne2() {
		return moyenne2;
	}

	public void setMoyenne2(String moyenne2) {
		this.moyenne2 = moyenne2;
	}

	public String getMoyenne3() {
		return moyenne3;
	}

	public void setMoyenne3(String moyenne3) {
		this.moyenne3 = moyenne3;
	}

	public String getMoyenneBac() {
		return moyenneBac;
	}

	public void setMoyenneBac(String moyenneBac) {
		this.moyenneBac = moyenneBac;
	}

	public String getMoyennemaster1() {
		return moyennemaster1;
	}

	public void setMoyennemaster1(String moyennemaster1) {
		this.moyennemaster1 = moyennemaster1;
	}

	public String getMoyennemaster2() {
		return moyennemaster2;
	}

	public void setMoyennemaster2(String moyennemaster2) {
		this.moyennemaster2 = moyennemaster2;
	}

	public String getMoyenned() {
		return moyenned;
	}

	public void setMoyenned(String moyenned) {
		this.moyenned = moyenned;
	}

	public String getMoyennein1() {
		return moyennein1;
	}

	public void setMoyennein1(String moyennein1) {
		this.moyennein1 = moyennein1;
	}

	public String getMoyennein2() {
		return moyennein2;
	}

	public void setMoyennein2(String moyennein2) {
		this.moyennein2 = moyennein2;
	}

	public String getMoyennein3() {
		return moyennein3;
	}

	public void setMoyennein3(String moyennein3) {
		this.moyennein3 = moyennein3;
	}

	public CandidatInfo getCandidat() {
		return candidat;
	}

	public void setCandidat(CandidatInfo candidat) {
		this.candidat = candidat;
	}

	
    
}
