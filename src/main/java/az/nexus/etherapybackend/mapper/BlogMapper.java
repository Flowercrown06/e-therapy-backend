package az.nexus.etherapybackend.mapper;

import az.nexus.etherapybackend.dto.request.BlogRequest;
import az.nexus.etherapybackend.dto.response.BlogResponse;
import az.nexus.etherapybackend.entity.Blog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BlogMapper {

    BlogResponse toResponse(Blog blog);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Blog toEntity(BlogRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntityFromRequest(BlogRequest request, @MappingTarget Blog blog);

    List<BlogResponse> toResponseList(List<Blog> blogs);
}