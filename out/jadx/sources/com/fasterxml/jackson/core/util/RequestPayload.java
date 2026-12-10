package com.fasterxml.jackson.core.util;

import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes11.dex */
public class RequestPayload implements Serializable {

    /* JADX INFO: renamed from: b */
    protected byte[] f69954b;

    /* JADX INFO: renamed from: c */
    protected CharSequence f69955c;

    /* JADX INFO: renamed from: d */
    protected String f69956d;

    public String toString() {
        byte[] bArr = this.f69954b;
        if (bArr == null) {
            return this.f69955c.toString();
        }
        try {
            return new String(bArr, this.f69956d);
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }
}
