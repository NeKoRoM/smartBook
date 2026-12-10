package org.jose4j.http;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class Response implements SimpleResponse {

    /* JADX INFO: renamed from: a */
    private int f186282a;

    /* JADX INFO: renamed from: b */
    private String f186283b;

    /* JADX INFO: renamed from: c */
    private Map f186284c;

    /* JADX INFO: renamed from: d */
    private String f186285d;

    public String toString() {
        return "SimpleResponse{statusCode=" + this.f186282a + ", statusMessage='" + this.f186283b + "', headers=" + this.f186284c + ", body='" + this.f186285d + "'}";
    }
}
