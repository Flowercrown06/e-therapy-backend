package az.nexus.etherapybackend.mapper;

import az.nexus.etherapybackend.dto.request.ContactRequest;
import az.nexus.etherapybackend.dto.response.ContactResponse;
import az.nexus.etherapybackend.entity.Contact;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ContactMapper {

    @Mapping(target = "id", ignore = true)
    Contact toEntity(ContactRequest request);

    ContactResponse toResponse(Contact contact);

    List<ContactResponse> toResponseList(List<Contact> contacts);
}