package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes14.dex */
class BytesBackedNativeSessionFile implements NativeSessionFile {

    /* JADX INFO: renamed from: a */
    private final byte[] f89149a;

    /* JADX INFO: renamed from: b */
    private final String f89150b;

    /* JADX INFO: renamed from: c */
    private final String f89151c;

    BytesBackedNativeSessionFile(String str, String str2, byte[] bArr) {
        this.f89150b = str;
        this.f89151c = str2;
        this.f89149a = bArr;
    }

    /* JADX INFO: renamed from: c */
    private byte[] m82741c() {
        if (m82742d()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(this.f89149a);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m82742d() {
        byte[] bArr = this.f89149a;
        return bArr == null || bArr.length == 0;
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    /* JADX INFO: renamed from: a */
    public String mo82743a() {
        return this.f89151c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    /* JADX INFO: renamed from: b */
    public CrashlyticsReport.FilesPayload.File mo82744b() {
        byte[] bArrM82741c = m82741c();
        if (bArrM82741c == null) {
            return null;
        }
        return CrashlyticsReport.FilesPayload.File.m83466a().mo83230b(bArrM82741c).mo83231c(this.f89150b).mo83229a();
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public InputStream getStream() {
        if (m82742d()) {
            return null;
        }
        return new ByteArrayInputStream(this.f89149a);
    }
}
