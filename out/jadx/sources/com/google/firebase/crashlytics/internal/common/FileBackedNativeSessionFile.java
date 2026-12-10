package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes13.dex */
class FileBackedNativeSessionFile implements NativeSessionFile {

    /* JADX INFO: renamed from: a */
    private final File f89264a;

    /* JADX INFO: renamed from: b */
    private final String f89265b;

    /* JADX INFO: renamed from: c */
    private final String f89266c;

    FileBackedNativeSessionFile(String str, String str2, File file) {
        this.f89265b = str;
        this.f89266c = str2;
        this.f89264a = file;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    private byte[] m82934c() {
        byte[] bArr = new byte[Segment.SIZE];
        try {
            InputStream stream = getStream();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    if (stream == null) {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        if (stream != null) {
                            stream.close();
                        }
                        return null;
                    }
                    while (true) {
                        try {
                            int i3 = stream.read(bArr);
                            if (i3 <= 0) {
                                gZIPOutputStream.finish();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                gZIPOutputStream.close();
                                byteArrayOutputStream.close();
                                stream.close();
                                return byteArray;
                            }
                            gZIPOutputStream.write(bArr, 0, i3);
                        } catch (Throwable th) {
                            try {
                                gZIPOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    byteArrayOutputStream.close();
                    throw th4;
                }
            } catch (Throwable th5) {
                if (stream != null) {
                    try {
                        stream.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                }
                throw th5;
            }
            if (stream != null) {
                stream.close();
            }
            throw th5;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    /* JADX INFO: renamed from: a */
    public String mo82743a() {
        return this.f89266c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    /* JADX INFO: renamed from: b */
    public CrashlyticsReport.FilesPayload.File mo82744b() {
        byte[] bArrM82934c = m82934c();
        if (bArrM82934c != null) {
            return CrashlyticsReport.FilesPayload.File.m83466a().mo83230b(bArrM82934c).mo83231c(this.f89265b).mo83229a();
        }
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public InputStream getStream() {
        if (this.f89264a.exists() && this.f89264a.isFile()) {
            try {
                return new FileInputStream(this.f89264a);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }
}
