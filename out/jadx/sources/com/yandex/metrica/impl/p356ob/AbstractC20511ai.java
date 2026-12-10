package com.yandex.metrica.impl.p356ob;

import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ai */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC20511ai {

    /* JADX INFO: renamed from: a */
    @NonNull
    final Socket f147021a;

    /* JADX INFO: renamed from: b */
    @NonNull
    final InterfaceC20676gi f147022b;

    /* JADX INFO: renamed from: c */
    @NonNull
    final C19962Ei f147023c;

    /* JADX INFO: renamed from: d */
    @NonNull
    final Uri f147024d;

    /* JADX INFO: renamed from: e */
    @NonNull
    final C20703hi f147025e;

    AbstractC20511ai(@NonNull Socket socket, @NonNull Uri uri, @NonNull InterfaceC20676gi interfaceC20676gi, @NonNull C19962Ei c19962Ei, @NonNull C20703hi c20703hi) {
        this.f147021a = socket;
        this.f147024d = uri;
        this.f147022b = interfaceC20676gi;
        this.f147023c = c19962Ei;
        this.f147025e = c20703hi;
    }

    /* JADX INFO: renamed from: a */
    private void m131788a(@NonNull OutputStream outputStream) throws IOException {
        outputStream.write("\r\n".getBytes());
    }

    /* JADX INFO: renamed from: a */
    private void m131789a(@NonNull OutputStream outputStream, @NonNull String str, @NonNull String str2) throws IOException {
        outputStream.write((str + ": " + str2).getBytes());
        m131788a(outputStream);
    }

    /* JADX INFO: renamed from: a */
    abstract void mo131024a();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: a */
    void m131790a(@NonNull String str, @NonNull Map<String, String> map, @NonNull byte[] bArr) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        this.f147025e.m132235b();
        ?? r2 = 0;
        String str2 = null;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(this.f147021a.getOutputStream());
                try {
                    bufferedOutputStream3.write(str.getBytes());
                    m131788a(bufferedOutputStream3);
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String key = entry.getKey();
                        m131789a(bufferedOutputStream3, key, entry.getValue());
                        str2 = key;
                    }
                    m131788a(bufferedOutputStream3);
                    bufferedOutputStream3.write(bArr);
                    bufferedOutputStream3.flush();
                    this.f147025e.m132236c();
                    ((RunnableC20757ji) this.f147022b).m132373b(this.f147021a.getLocalPort(), this.f147025e);
                    r2 = str2;
                    bufferedOutputStream = bufferedOutputStream3;
                } catch (IOException e3) {
                    e = e3;
                    bufferedOutputStream2 = bufferedOutputStream3;
                    ((RunnableC20757ji) this.f147022b).m132370a("io_exception_during_sync", e);
                    bufferedOutputStream = bufferedOutputStream2;
                    r2 = bufferedOutputStream2;
                } catch (Throwable th) {
                    th = th;
                    r2 = bufferedOutputStream3;
                    C20345U2.m131415a((Closeable) r2);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e4) {
            e = e4;
        }
        C20345U2.m131415a((Closeable) bufferedOutputStream);
    }
}
