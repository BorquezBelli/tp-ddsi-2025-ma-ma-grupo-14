package ar.utn.ba.vistas.dto.auth;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import ar.utn.ba.vistas.dto.auth.Rol;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RolesDTO {
    private String username;
    private List<Rol> roles;
}
