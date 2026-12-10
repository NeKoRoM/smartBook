package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonProcessingException;

/* JADX INFO: loaded from: classes.dex */
public abstract class DatabindException extends JsonProcessingException {
    protected DatabindException(String str) {
        super(str);
    }

    protected DatabindException(String str, JsonLocation jsonLocation) {
        this(str, jsonLocation, null);
    }

    protected DatabindException(String str, JsonLocation jsonLocation, Throwable th) {
        super(str, jsonLocation, th);
    }

    protected DatabindException(String str, Throwable th) {
        this(str, null, th);
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo62990e(Object obj, String str);
}
