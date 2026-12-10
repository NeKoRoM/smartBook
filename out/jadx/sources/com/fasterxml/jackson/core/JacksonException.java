package com.fasterxml.jackson.core;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class JacksonException extends IOException {
    protected JacksonException(String str) {
        super(str);
    }

    protected JacksonException(String str, Throwable th) {
        super(str, th);
    }

    /* JADX INFO: renamed from: a */
    public abstract JsonLocation mo61867a();

    /* JADX INFO: renamed from: b */
    public abstract String mo61868b();

    /* JADX INFO: renamed from: c */
    public abstract Object mo61869c();
}
