package com.cooksy.cooksy.business.abstracts;

import com.cooksy.cooksy.core.entity.User;
import com.cooksy.cooksy.core.results.DataResult;
import com.cooksy.cooksy.core.results.Result;
import com.cooksy.cooksy.security.TokenResponse;

public interface AuthService {

	Result register(User user);

	DataResult<TokenResponse> login(String userName, String password);

}
