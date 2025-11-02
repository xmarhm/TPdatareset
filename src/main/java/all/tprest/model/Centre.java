package all.tprest.model;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import lombok.Builder;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "centres")
public class Centre {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name="nom_centre", nullable=false)
    private String nomCentre;

    private String adresse;

    @OneToMany(mappedBy = "centre", fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<Etudiant> etudiants;

    public Long getId() {
        return id;
    }

    public String getNomCentre() {
        return nomCentre;
    }

    public String getAdresse() {
        return adresse;
    }

    public List<Etudiant> getEtudiants() {
        return etudiants;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNomCentre(String nomCentre) {
        this.nomCentre = nomCentre;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setEtudiants(List<Etudiant> etudiants) {
        this.etudiants = etudiants;
    }
}
