package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.W1 */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC20394W1 implements Runnable {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20281Rd f146625a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20306Sd f146626b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final AbstractC20319T1 f146627c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC21032tn f146628d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20369V1 f146629e;

    public RunnableC20394W1(@NonNull C20281Rd c20281Rd, @NonNull C20306Sd c20306Sd, @NonNull AbstractC20319T1 abstractC20319T1, @NonNull InterfaceC21032tn interfaceC21032tn, @NonNull C20369V1 c20369v1, @NonNull String str) {
        this.f146625a = c20281Rd;
        this.f146626b = c20306Sd;
        this.f146627c = abstractC20319T1;
        this.f146628d = interfaceC21032tn;
        this.f146629e = c20369v1;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0170 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0164  */
    @Override // java.lang.Runnable
    public void run() {
        HttpsURLConnection httpsURLConnectionM131481a;
        OutputStream outputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        Throwable th;
        InputStream inputStream;
        boolean zM131335q;
        BufferedOutputStream bufferedOutputStream2;
        OutputStream outputStream2;
        InputStream inputStream2;
        Throwable th2;
        byte[] bArrM131327g;
        if (!this.f146628d.mo132901c() || !this.f146625a.mo131171a() || !this.f146626b.mo131171a()) {
            this.f146627c.mo130639s();
            return;
        }
        boolean zM131333n = this.f146627c.m131333n();
        this.f146627c.m131324d();
        Boolean boolValueOf = null;
        while (this.f146628d.mo132901c() && zM131333n) {
            C20369V1 c20369v1 = this.f146629e;
            AbstractC20319T1 abstractC20319T1 = this.f146627c;
            c20369v1.getClass();
            zM131333n = false;
            try {
                if (abstractC20319T1.mo131334p()) {
                    httpsURLConnectionM131481a = abstractC20319T1.m131324d().m131481a();
                    try {
                        for (Map.Entry<String, List<String>> entry : abstractC20319T1.m131326f().entrySet()) {
                            httpsURLConnectionM131481a.setRequestProperty(entry.getKey(), TextUtils.join(StringUtils.COMMA, entry.getValue()));
                        }
                        if (2 != abstractC20319T1.m131325e() || (bArrM131327g = abstractC20319T1.m131327g()) == null || bArrM131327g.length <= 0) {
                            outputStream = null;
                            bufferedOutputStream = null;
                        } else {
                            Long lM131330k = abstractC20319T1.m131330k();
                            Integer numM131331l = abstractC20319T1.m131331l();
                            httpsURLConnectionM131481a.setDoOutput(true);
                            if (lM131330k != null) {
                                httpsURLConnectionM131481a.setRequestProperty("Send-Timestamp", String.valueOf(TimeUnit.MILLISECONDS.toSeconds(lM131330k.longValue())));
                            }
                            if (numM131331l != null) {
                                httpsURLConnectionM131481a.setRequestProperty("Send-Timezone", String.valueOf(numM131331l));
                            }
                            outputStream = httpsURLConnectionM131481a.getOutputStream();
                            try {
                                bufferedOutputStream = new BufferedOutputStream(outputStream, bArrM131327g.length);
                                try {
                                    bufferedOutputStream.write(abstractC20319T1.m131327g());
                                    bufferedOutputStream.flush();
                                    C20345U2.m131415a((Closeable) outputStream);
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    bufferedOutputStream2 = bufferedOutputStream;
                                    outputStream2 = outputStream;
                                    inputStream2 = null;
                                    th = th2;
                                    inputStream = inputStream2;
                                    outputStream = outputStream2;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    bufferedInputStream = null;
                                    try {
                                        abstractC20319T1.m131319a(th);
                                        C20345U2.m131415a((Closeable) bufferedOutputStream);
                                        C20345U2.m131415a((Closeable) bufferedInputStream);
                                        C20345U2.m131415a((Closeable) outputStream);
                                        C20345U2.m131415a((Closeable) inputStream);
                                        C20345U2.m131416a(httpsURLConnectionM131481a);
                                        zM131335q = false;
                                        boolValueOf = Boolean.valueOf(zM131335q);
                                        if (zM131335q) {
                                        }
                                    } catch (Throwable th4) {
                                        C20345U2.m131415a((Closeable) bufferedOutputStream);
                                        C20345U2.m131415a((Closeable) bufferedInputStream);
                                        C20345U2.m131415a((Closeable) outputStream);
                                        C20345U2.m131415a((Closeable) inputStream);
                                        C20345U2.m131416a(httpsURLConnectionM131481a);
                                        throw th4;
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                bufferedOutputStream = null;
                                bufferedInputStream = null;
                                th = th;
                                inputStream = null;
                                abstractC20319T1.m131319a(th);
                                C20345U2.m131415a((Closeable) bufferedOutputStream);
                                C20345U2.m131415a((Closeable) bufferedInputStream);
                                C20345U2.m131415a((Closeable) outputStream);
                                C20345U2.m131415a((Closeable) inputStream);
                                C20345U2.m131416a(httpsURLConnectionM131481a);
                                zM131335q = false;
                                boolValueOf = Boolean.valueOf(zM131335q);
                                if (zM131335q) {
                                }
                            }
                        }
                        int responseCode = httpsURLConnectionM131481a.getResponseCode();
                        abstractC20319T1.m131316a(responseCode);
                        abstractC20319T1.f146301g = httpsURLConnectionM131481a.getHeaderFields();
                        if (responseCode == 400 || responseCode == 500) {
                            bufferedInputStream = new BufferedInputStream(httpsURLConnectionM131481a.getErrorStream(), 8000);
                            inputStream = null;
                        } else {
                            inputStream = httpsURLConnectionM131481a.getInputStream();
                            try {
                                bufferedInputStream = new BufferedInputStream(inputStream, 8000);
                                try {
                                    abstractC20319T1.m131322b(C20368V0.m131471a(bufferedInputStream, Integer.MAX_VALUE));
                                    C20345U2.m131415a((Closeable) inputStream);
                                } catch (Throwable th6) {
                                    th = th6;
                                    abstractC20319T1.m131319a(th);
                                    C20345U2.m131415a((Closeable) bufferedOutputStream);
                                    C20345U2.m131415a((Closeable) bufferedInputStream);
                                    C20345U2.m131415a((Closeable) outputStream);
                                    C20345U2.m131415a((Closeable) inputStream);
                                    C20345U2.m131416a(httpsURLConnectionM131481a);
                                    zM131335q = false;
                                }
                            } catch (Throwable th7) {
                                OutputStream outputStream3 = outputStream;
                                inputStream2 = inputStream;
                                th2 = th7;
                                bufferedOutputStream2 = bufferedOutputStream;
                                outputStream2 = outputStream3;
                                th = th2;
                                inputStream = inputStream2;
                                outputStream = outputStream2;
                                bufferedOutputStream = bufferedOutputStream2;
                                bufferedInputStream = null;
                                abstractC20319T1.m131319a(th);
                                C20345U2.m131415a((Closeable) bufferedOutputStream);
                                C20345U2.m131415a((Closeable) bufferedInputStream);
                                C20345U2.m131415a((Closeable) outputStream);
                                C20345U2.m131415a((Closeable) inputStream);
                                C20345U2.m131416a(httpsURLConnectionM131481a);
                                zM131335q = false;
                                boolValueOf = Boolean.valueOf(zM131335q);
                                if (zM131335q) {
                                }
                            }
                        }
                        zM131335q = abstractC20319T1.m131335q();
                        C20345U2.m131415a((Closeable) bufferedOutputStream);
                        C20345U2.m131415a((Closeable) bufferedInputStream);
                        C20345U2.m131415a((Closeable) outputStream);
                        C20345U2.m131415a((Closeable) inputStream);
                        C20345U2.m131416a(httpsURLConnectionM131481a);
                    } catch (Throwable th8) {
                        th = th8;
                        outputStream = null;
                    }
                } else {
                    abstractC20319T1.m131319a((Throwable) null);
                    C20345U2.m131415a((Closeable) null);
                    C20345U2.m131415a((Closeable) null);
                    C20345U2.m131415a((Closeable) null);
                    C20345U2.m131415a((Closeable) null);
                    C20345U2.m131416a((HttpsURLConnection) null);
                    zM131335q = false;
                }
            } catch (Throwable th9) {
                th = th9;
                httpsURLConnectionM131481a = null;
                outputStream = null;
            }
            boolValueOf = Boolean.valueOf(zM131335q);
            if (zM131335q && this.f146627c.mo130710A()) {
                zM131333n = true;
            }
        }
        if (Boolean.TRUE.equals(boolValueOf)) {
            this.f146626b.m131291c();
        } else if (Boolean.FALSE.equals(boolValueOf)) {
            this.f146626b.m131292d();
        }
    }
}
