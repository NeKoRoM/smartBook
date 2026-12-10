package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.util.Arrays;
import java.util.zip.GZIPInputStream;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ba */
/* JADX INFO: loaded from: classes9.dex */
public class C20531ba {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final a f147079a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C21085vm f147080b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ba$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static class a {
    }

    public C20531ba() {
        this(new a(), new C21085vm());
    }

    @VisibleForTesting
    public C20531ba(@NonNull a aVar, @NonNull C21085vm c21085vm) {
        this.f147079a = aVar;
        this.f147080b = c21085vm;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public byte[] m131856a(@Nullable byte[] bArr, @NonNull String str) {
        Throwable th;
        GZIPInputStream gZIPInputStream;
        ByteArrayInputStream byteArrayInputStream;
        try {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 16);
            a aVar = this.f147079a;
            byte[] bytes = str.getBytes();
            aVar.getClass();
            C20627en c20627en = new C20627en(AESEncrypter.DEFAULT_ALGORITHM, bytes, bArrCopyOfRange);
            if (C20345U2.m131420a(bArr)) {
                return null;
            }
            byte[] bArrM132044a = c20627en.m132044a(bArr, 16, bArr.length - 16);
            this.f147080b.getClass();
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArrM132044a);
                try {
                    gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                    try {
                        byte[] bArrM131471a = C20368V0.m131471a(gZIPInputStream, Integer.MAX_VALUE);
                        C20345U2.m131415a((Closeable) gZIPInputStream);
                        C20345U2.m131415a((Closeable) byteArrayInputStream);
                        return bArrM131471a;
                    } catch (Throwable th2) {
                        th = th2;
                        C20345U2.m131415a((Closeable) gZIPInputStream);
                        C20345U2.m131415a((Closeable) byteArrayInputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    gZIPInputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                gZIPInputStream = null;
                byteArrayInputStream = null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
