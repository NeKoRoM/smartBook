package org.jsoup;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class UnsupportedMimeTypeException extends IOException {

    /* JADX INFO: renamed from: b */
    private final String f186494b;

    /* JADX INFO: renamed from: c */
    private final String f186495c;

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ". Mimetype=" + this.f186494b + ", URL=" + this.f186495c;
    }
}
