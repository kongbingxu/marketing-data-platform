package com.br.marketing.domain.extraction.model.entity.context;

import lombok.Data;

import java.util.Map;

public abstract class AssembleContextItem<T> {

    public abstract String getItemName();

    public abstract T collect();

}