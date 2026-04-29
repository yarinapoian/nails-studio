package com.example.nails_studio.modules.client.contracts;

public interface ClientService {
    ClientDto getClient(Long id);
    ClientDto registerClient(String fullName, String phoneNumber, String email, String note);
    ClientDto updateClient(Long id, String fullName, String phoneNumber, String email, String note);
    void deleteClient(Long id);
}

