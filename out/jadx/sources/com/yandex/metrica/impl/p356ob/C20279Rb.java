package com.yandex.metrica.impl.p356ob;

import java.io.Closeable;
import java.io.InputStream;
import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.p400io.ByteStreamsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rb */
/* JADX INFO: loaded from: classes13.dex */
public final class C20279Rb {

    /* JADX INFO: renamed from: a */
    private final C20205Ob f146080a;

    /* JADX INFO: renamed from: b */
    private final C20255Qb f146081b;

    public C20279Rb(@NotNull C20205Ob c20205Ob, @NotNull C20255Qb c20255Qb) {
        this.f146080a = c20205Ob;
        this.f146081b = c20255Qb;
    }

    /* JADX INFO: renamed from: a */
    public final void m131169a() {
        InputStream inputStream;
        Throwable th;
        int i3;
        HttpsURLConnection httpsURLConnectionM130873a = this.f146080a.m130873a();
        if (httpsURLConnectionM130873a == null) {
            this.f146081b.m131014a();
            return;
        }
        InputStream inputStream2 = null;
        try {
            httpsURLConnectionM130873a.connect();
            int responseCode = httpsURLConnectionM130873a.getResponseCode();
            try {
                inputStream2 = httpsURLConnectionM130873a.getInputStream();
                Intrinsics.m151743i(inputStream2, "inputStream");
                int length = ByteStreamsKt.m151479c(inputStream2).length;
                httpsURLConnectionM130873a.disconnect();
                C20345U2.m131415a((Closeable) inputStream2);
                this.f146081b.m131015a(new C20255Qb.a(responseCode == 200, responseCode, length, null, 8));
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStream2;
                i3 = responseCode;
                try {
                    this.f146081b.m131015a(new C20255Qb.a(false, i3, 0, Reflection.m151767b(th.getClass()).mo151714I() + ": " + th.getLocalizedMessage(), 5));
                } finally {
                    httpsURLConnectionM130873a.disconnect();
                    C20345U2.m131415a((Closeable) inputStream);
                }
            }
        } catch (Throwable th3) {
            inputStream = null;
            th = th3;
            i3 = 0;
        }
    }
}
