package com.anik.service;

import com.anik.models.CartDTO;
import com.anik.models.CartItem;

public interface CartItemService {
	
	public CartItem createItemforCart(CartDTO cartdto);
	
}
