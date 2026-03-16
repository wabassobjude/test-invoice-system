package com.invoicing.invoicing_system.service.impl;

import com.invoicing.invoicing_system.model.Address;
import com.invoicing.invoicing_system.repository.AddressRepository;
import com.invoicing.invoicing_system.service.AddressService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {
    private final AddressRepository addressRepository;

    public AddressServiceImpl(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    @Override
    public Address create(Address address) {
        return addressRepository.save(address);
    }

    @Override
    public Address update(Address address) {
        if (!addressRepository.existsById(address.getId())) {
            throw new RuntimeException("Address not found with id: " + address.getId());
        }
        return addressRepository.save(address);
    }

    @Override
    public void delete(Long id) {
        if (!addressRepository.existsById(id)) {
            throw new RuntimeException("Address not found with id: " + id);
        }
        addressRepository.deleteById(id);
    }

    @Override
    public Address getById(Long id) {
        return addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found with id: " + id));
    }

    @Override
    public List<Address> getAll() {
        return addressRepository.findAll();
    }
}
