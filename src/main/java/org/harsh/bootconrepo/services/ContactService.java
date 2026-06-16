package org.harsh.bootconrepo.services;

import java.util.List;

import org.harsh.bootconrepo.dto.ContactDTO;

public interface ContactService
{
	public ContactDTO getContactById(int id);
	public List<ContactDTO> getAllContacts();
	public void addNewContact(ContactDTO dto);
	public ContactDTO getContactByName(String firstName);
}
