package com.br.marketing.infrastructure.trace;

import lombok.Data;

import java.util.List;

@Data
public class TraceStack {

    private String traceId;

    private List<TraceItem> traceLine;

}
