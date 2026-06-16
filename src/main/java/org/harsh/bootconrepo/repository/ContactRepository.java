package org.harsh.bootconrepo.repository;

import org.harsh.bootconrepo.entity.Contact;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends CrudRepository<Contact, Integer>
{
	public Contact findByFirstName(String firstName);
}
