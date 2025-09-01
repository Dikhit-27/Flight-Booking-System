package com.payment.service;

import java.util.ArrayList;
import java.util.List;

import com.payment.models.*;
import com.payment.models.TransactionDetails;

/**
 *
 * @author Dikhit
 */
public interface PaymentService {
	

	TransactionDetails createTransaction(Double amount);

}
