package com.easybytes.accounts.service;


import com.easybytes.accounts.dto.CustomerDto;

public interface IAccountsService {

//    @param customerDto - CustomerDto Object
    void createAccount(CustomerDto customerDto);

    // @param mobileNumber - Input mobile number
    // @return Accounts details on a given mobile number
    CustomerDto fetchAccount(String mobileNumber);

    // @param customerDto - customerdto object
    // @return boolean indicating if the update of account details is successful or not
    Boolean updateAccount(CustomerDto customerDto);

    // @param mobilenumber - input mobile number
    // @return boolean indicating if the delete of account details is successful or not
    Boolean deleteAccount(String mobileNumber);
}
