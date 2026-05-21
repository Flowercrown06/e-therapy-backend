package az.nexus.etherapybackend.mapper;

import az.nexus.etherapybackend.dto.request.VacancyRequest;
import az.nexus.etherapybackend.dto.response.VacancyResponse;
import az.nexus.etherapybackend.entity.Vacancy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface VacancyMapper {

    VacancyResponse toResponse(Vacancy vacancy);

    @Mapping(target = "id", ignore = true)
    Vacancy toEntity(VacancyRequest request);

    List<VacancyResponse> toResponseList(List<Vacancy> vacancies);
}