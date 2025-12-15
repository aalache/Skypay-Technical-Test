package com.skypay.banking.helpers;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateProvider {
    public String today(){
        return new SimpleDateFormat("dd/MM/yyyy").format(new Date());
    }
}
