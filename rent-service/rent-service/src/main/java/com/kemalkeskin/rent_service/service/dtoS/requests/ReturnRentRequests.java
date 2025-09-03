package com.kemalkeskin.rent_service.service.dtoS.requests;

import java.time.LocalDate;

public class ReturnRentRequests {

    private  LocalDate returnDate;




    public ReturnRentRequests() {
    }

    public ReturnRentRequests(LocalDate returnDate) {

        this.returnDate = returnDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
