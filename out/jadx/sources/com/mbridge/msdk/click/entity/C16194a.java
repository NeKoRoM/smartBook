package com.mbridge.msdk.click.entity;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.mbridge.msdk.click.entity.a */
/* JADX INFO: loaded from: classes10.dex */
public final class C16194a {

    /* JADX INFO: renamed from: a */
    public String f121990a;

    /* JADX INFO: renamed from: b */
    public String f121991b;

    /* JADX INFO: renamed from: c */
    public String f121992c;

    /* JADX INFO: renamed from: d */
    public String f121993d;

    /* JADX INFO: renamed from: e */
    public int f121994e;

    /* JADX INFO: renamed from: f */
    public int f121995f;

    /* JADX INFO: renamed from: g */
    public String f121996g;

    /* JADX INFO: renamed from: h */
    public String f121997h;

    /* JADX INFO: renamed from: a */
    public final String m111615a() {
        return "statusCode=" + this.f121995f + ", location=" + this.f121990a + ", contentType=" + this.f121991b + ", contentLength=" + this.f121994e + ", contentEncoding=" + this.f121992c + ", referer=" + this.f121993d;
    }

    @NonNull
    public final String toString() {
        return "ClickResponseHeader{location='" + this.f121990a + "', contentType='" + this.f121991b + "', contentEncoding='" + this.f121992c + "', referer='" + this.f121993d + "', contentLength=" + this.f121994e + ", statusCode=" + this.f121995f + ", url='" + this.f121996g + "', exception='" + this.f121997h + "'}";
    }
}
