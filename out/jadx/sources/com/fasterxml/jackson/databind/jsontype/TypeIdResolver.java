package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.DatabindContext;
import com.fasterxml.jackson.databind.JavaType;

/* JADX INFO: loaded from: classes13.dex */
public interface TypeIdResolver {
    /* JADX INFO: renamed from: a */
    String mo64792a(Object obj);

    /* JADX INFO: renamed from: b */
    String mo64793b();

    /* JADX INFO: renamed from: c */
    JavaType mo64794c(DatabindContext databindContext, String str);

    /* JADX INFO: renamed from: d */
    void mo64795d(JavaType javaType);

    /* JADX INFO: renamed from: e */
    String mo64796e(Object obj, Class cls);

    /* JADX INFO: renamed from: f */
    String mo64797f();
}
