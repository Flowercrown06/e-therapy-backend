package az.nexus.etherapybackend.mapper;

import az.nexus.etherapybackend.dto.request.ReservationRequest;
import az.nexus.etherapybackend.dto.response.ReservationResponse;
import az.nexus.etherapybackend.entity.Reservation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ReservationMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    Reservation toEntity(ReservationRequest request);

    @Mapping(target = "status", expression = "java(reservation.getStatus() != null ? reservation.getStatus().name() : null)")
    ReservationResponse toResponse(Reservation reservation);

    List<ReservationResponse> toResponseList(List<Reservation> reservations);
}