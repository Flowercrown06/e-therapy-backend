package az.nexus.etherapybackend.mapper;

import az.nexus.etherapybackend.dto.response.ApplicationResponse;
import az.nexus.etherapybackend.entity.Application;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ApplicationMapper {

    ApplicationResponse toResponse(Application application);

    List<ApplicationResponse> toResponseList(List<Application> applications);
}