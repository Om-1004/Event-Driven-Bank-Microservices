package com.micro.accounts.service;

import com.micro.accounts.dto.CustomerDTO;

public interface IAccountService {

    /**
     *
     * @param customerDTO
     */
    void createAccount(CustomerDTO customerDTO);


}
