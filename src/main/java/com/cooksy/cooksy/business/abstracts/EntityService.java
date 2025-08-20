package com.cooksy.cooksy.business.abstracts;

import java.util.List;

import com.cooksy.cooksy.core.results.DataResult;
import com.cooksy.cooksy.core.results.Result;


public interface EntityService<T> {

	Result add(T entity);

	DataResult<List<T>> getAll();

	Result update(long id,T entity);

	Result delete(long id);
}
