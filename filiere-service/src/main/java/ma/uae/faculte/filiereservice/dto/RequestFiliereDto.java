
package ma.uae.faculte.filiereservice.dto;

import jakarta.validation.constraints.NotBlank;

public record RequestFiliereDto(
        @NotBlank String code,
        @NotBlank String libelle
) {
}
