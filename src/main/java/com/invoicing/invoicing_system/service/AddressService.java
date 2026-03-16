package com.invoicing.invoicing_system.service;

import com.invoicing.invoicing_system.model.Address;
import java.util.List;

public interface AddressService {
    Address create(Address address);
    Address update(Address address);
    void delete(Long id);
    Address getById(Long id);
    List<Address> getAll();
}
