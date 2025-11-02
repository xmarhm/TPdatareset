package all.tprest.model;




import all.tprest.enums.Genre;
import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "etudiants")
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name="nom_etudiant", nullable=false)
    private String nom;

    @Column(name="prenom_etudiant")
    private String prenom;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    @ManyToOne
    @JoinColumn(name = "id_centre")
    private Centre centre;

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public Genre getGenre() {
        return genre;
    }

    public Centre getCentre() {
        return centre;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public void setCentre(Centre centre) {
        this.centre = centre;
    }
}
