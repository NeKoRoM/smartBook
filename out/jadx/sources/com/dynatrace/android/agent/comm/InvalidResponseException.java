package com.dynatrace.android.agent.comm;

/* JADX INFO: loaded from: classes14.dex */
public class InvalidResponseException extends Exception {

    /* JADX INFO: renamed from: b */
    private HttpResponse f68561b;

    public InvalidResponseException(String str, HttpResponse httpResponse) {
        super(str);
        this.f68561b = httpResponse;
    }

    public InvalidResponseException(String str, Throwable th, HttpResponse httpResponse) {
        super(str, th);
        this.f68561b = httpResponse;
    }

    /* JADX INFO: renamed from: a */
    public HttpResponse m61073a() {
        return this.f68561b;
    }
}
