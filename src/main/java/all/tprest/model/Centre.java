package all.tprest.model;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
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
}
