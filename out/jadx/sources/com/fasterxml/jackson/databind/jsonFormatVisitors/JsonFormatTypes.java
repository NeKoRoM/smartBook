package com.fasterxml.jackson.databind.jsonFormatVisitors;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public enum JsonFormatTypes {
    STRING,
    NUMBER,
    INTEGER,
    BOOLEAN,
    OBJECT,
    ARRAY,
    NULL,
    ANY;


    /* JADX INFO: renamed from: k */
    private static final Map f71012k = new HashMap();

    static {
        for (JsonFormatTypes jsonFormatTypes : values()) {
            f71012k.put(jsonFormatTypes.name().toLowerCase(), jsonFormatTypes);
        }
    }
}
