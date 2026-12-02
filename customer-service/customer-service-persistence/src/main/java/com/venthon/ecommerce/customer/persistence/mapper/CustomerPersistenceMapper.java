package com.venthon.ecommerce.customer.persistence.mapper;


import com.example.ecommerce.domain.valueobject.PhoneNumber;
import com.venthon.ecommerce.customer.domain.dto.CustomerResult;
import com.venthon.ecommerce.customer.domain.entity.Customer;
import com.venthon.ecommerce.customer.persistence.entity.CustomerEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface CustomerPersistenceMapper {
    @Mapping(source="id.value", target = "id")
    @Mapping(source="email.value", target = "email")
    //@Mapping(source="phoneNumber.value", target = "phoneNumber")
    @Mapping(target = "phoneNumber", source = "phoneNumber.number")
    CustomerEntity customerToCustomerEntity(Customer customer);


    @Mapping(source="id", target = "id.value")
    @Mapping(source="email", target = "email.value")
    @Mapping(source = "phoneNumber", target = "phoneNumber", qualifiedByName = "toPhoneNumber")
    Customer customerEntityToCustomer(CustomerEntity customerEntity);

    @Named("toPhoneNumber")
    default PhoneNumber toPhoneNumber(String phoneNumber) {
        return phoneNumber == null ? null : new PhoneNumber(phoneNumber);
    }

    CustomerResult toCustomerResult(CustomerEntity customerEntity);
}
