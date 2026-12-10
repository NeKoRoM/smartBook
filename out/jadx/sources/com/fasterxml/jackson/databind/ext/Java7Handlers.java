package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.util.ClassUtil;

/* JADX INFO: loaded from: classes14.dex */
public abstract class Java7Handlers {

    /* JADX INFO: renamed from: a */
    private static final Java7Handlers f70791a;

    static {
        Java7Handlers java7Handlers;
        try {
            java7Handlers = (Java7Handlers) ClassUtil.m65530l(Java7HandlersImpl.class, false);
        } catch (Throwable unused) {
            java7Handlers = null;
        }
        f70791a = java7Handlers;
    }

    /* JADX INFO: renamed from: c */
    public static Java7Handlers m64385c() {
        return f70791a;
    }

    /* JADX INFO: renamed from: a */
    public abstract JsonDeserializer mo64386a(Class cls);

    /* JADX INFO: renamed from: b */
    public abstract JsonSerializer mo64387b(Class cls);
}
