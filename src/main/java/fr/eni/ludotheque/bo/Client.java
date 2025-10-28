package fr.eni.ludotheque.bo;

import lombok.*;

@Data
@NoArgsConstructor
@RequiredArgsConstructor
public class Client {

    @EqualsAndHashCode.Exclude
    private Integer  noClient;
    @NonNull private String nom;
    @NonNull private String prenom;
    @NonNull private String email;
    private String noTelephone;
    @NonNull private Adresse address;
}
