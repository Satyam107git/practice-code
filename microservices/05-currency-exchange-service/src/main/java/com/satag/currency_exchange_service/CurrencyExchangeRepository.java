package com.satag.currency_exchange_service;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CurrencyExchangeRepository extends JpaRepository<CurrencyExchange, Long> {
    CurrencyExchange findByFromAndTo(String from, String to);
}

//JpaRepository → CrudRepository already contains:
//
//findById(ID id)
//
//findAll()
//
//save()
//
//deleteById()
//
//etc.
//
//So these basic CRUD methods are already implemented.
//You don’t have to write them, you just get them for free.