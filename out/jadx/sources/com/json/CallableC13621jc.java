package com.json;

import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.IronSourceStorageUtils;
import com.json.sdk.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.Callable;
import okio.Segment;

/* JADX INFO: renamed from: com.ironsource.jc */
/* JADX INFO: loaded from: classes13.dex */
class CallableC13621jc implements Callable<C13905pa> {

    /* JADX INFO: renamed from: d */
    private static final String f100812d = "FileWorkerThread";

    /* JADX INFO: renamed from: e */
    private static final String f100813e = "X-Android-Protocols";

    /* JADX INFO: renamed from: f */
    private static final String f100814f = "http/1.1,h2";

    /* JADX INFO: renamed from: a */
    private final C13868oa f100815a;

    /* JADX INFO: renamed from: b */
    private final String f100816b;

    /* JADX INFO: renamed from: c */
    private long f100817c;

    CallableC13621jc(C13868oa c13868oa, String str, long j3) {
        this.f100815a = c13868oa;
        this.f100816b = str;
        this.f100817c = j3;
    }

    /* JADX INFO: renamed from: a */
    int m95488a(byte[] bArr, String str) throws Exception {
        return IronSourceStorageUtils.saveFile(bArr, str);
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C13905pa call() throws Throwable {
        int i3;
        if (this.f100817c == 0) {
            this.f100817c = 1L;
        }
        C13905pa c13905paM95490a = null;
        for (int i4 = 0; i4 < this.f100817c; i4++) {
            c13905paM95490a = m95490a(this.f100815a.m97214e(), i4, this.f100815a.m97210a(), this.f100815a.m97212c(), this.f100815a.m97215f());
            int iM97397b = c13905paM95490a.m97397b();
            if (iM97397b != 1008 && iM97397b != 1009) {
                break;
            }
        }
        if (c13905paM95490a != null && c13905paM95490a.m97396a() != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f100816b);
            String str = File.separator;
            sb.append(str);
            sb.append(this.f100815a.m97211b().getName());
            String string = sb.toString();
            String str2 = this.f100815a.m97213d() + str + C14244x8.f104552E + this.f100815a.m97211b().getName();
            try {
                if (m95488a(c13905paM95490a.m97396a(), str2) == 0) {
                    c13905paM95490a.m97393a(1006);
                } else if (!m95491a(str2, string)) {
                    c13905paM95490a.m97393a(C14244x8.f104565j);
                }
            } catch (FileNotFoundException e3) {
                C13582i9.m95343d().m95345a(e3);
                i3 = 1018;
                c13905paM95490a.m97393a(i3);
            } catch (Error e4) {
                C13582i9.m95343d().m95345a(e4);
                if (!TextUtils.isEmpty(e4.getMessage())) {
                    Logger.m98226i(f100812d, e4.getMessage());
                }
                i3 = 1019;
                c13905paM95490a.m97393a(i3);
            } catch (Exception e5) {
                C13582i9.m95343d().m95345a(e5);
                if (!TextUtils.isEmpty(e5.getMessage())) {
                    Logger.m98226i(f100812d, e5.getMessage());
                }
                c13905paM95490a.m97393a(1009);
            }
        }
        return c13905paM95490a;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x018b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x018d A[Catch: all -> 0x0189, TRY_LEAVE, TryCatch #6 {all -> 0x0189, blocks: (B:104:0x0185, B:108:0x018d), top: B:119:0x0185 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0185 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0124 A[Catch: all -> 0x0120, PHI: r4 r8
      0x0124: PHI (r4v13 java.net.HttpURLConnection) = 
      (r4v8 java.net.HttpURLConnection)
      (r4v9 java.net.HttpURLConnection)
      (r4v10 java.net.HttpURLConnection)
      (r4v11 java.net.HttpURLConnection)
      (r4v14 java.net.HttpURLConnection)
     binds: [B:73:0x0122, B:92:0x0158, B:86:0x0147, B:98:0x0169, B:80:0x0136] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r8v24 int) = (r8v14 int), (r8v17 int), (r8v19 int), (r8v21 int), (r8v27 int) binds: [B:73:0x0122, B:92:0x0158, B:86:0x0147, B:98:0x0169, B:80:0x0136] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0120, blocks: (B:70:0x011c, B:74:0x0124, B:79:0x0133, B:85:0x0144, B:91:0x0155, B:97:0x0166), top: B:113:0x0018 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    C13905pa m95490a(String str, int i3, int i4, int i5, boolean z2) throws Throwable {
        HttpURLConnection httpURLConnection;
        C13905pa c13905pa = new C13905pa();
        if (TextUtils.isEmpty(str)) {
            c13905pa.m97394a(str);
            c13905pa.m97393a(1007);
            return c13905pa;
        }
        InputStream inputStream = null;
        Object[] objArr = 0;
        InputStream inputStream2 = null;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        int responseCode = 0;
        try {
            try {
                try {
                    try {
                        URL url = new URL(str);
                        url.toURI();
                        httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
                        try {
                            httpURLConnection.setRequestMethod(C13293am.f99294a);
                            if (z2) {
                                try {
                                    httpURLConnection.setRequestProperty(f100813e, f100814f);
                                } catch (IllegalStateException e3) {
                                    C13582i9.m95343d().m95345a(e3);
                                }
                            }
                            httpURLConnection.setConnectTimeout(i4);
                            httpURLConnection.setReadTimeout(i5);
                            httpURLConnection.connect();
                            responseCode = httpURLConnection.getResponseCode();
                            if (responseCode < 200 || responseCode >= 400) {
                                Logger.m98226i(f100812d, " RESPONSE CODE: " + responseCode + " URL: " + str + " ATTEMPT: " + i3);
                                responseCode = 1011;
                            } else {
                                inputStream2 = httpURLConnection.getInputStream();
                                c13905pa.m97395a(m95492a(inputStream2));
                            }
                            if (inputStream2 != null) {
                                inputStream2.close();
                            }
                        } catch (FileNotFoundException e4) {
                            e = e4;
                            C13582i9.m95343d().m95345a(e);
                            i3 = 1018;
                            if (0 != 0) {
                                (objArr2 == true ? 1 : 0).close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            c13905pa.m97394a(str);
                            c13905pa.m97393a(i3);
                            return c13905pa;
                        } catch (Error e5) {
                            e = e5;
                            C13582i9.m95343d().m95345a(e);
                            responseCode = 1019;
                            if (!TextUtils.isEmpty(e.getMessage())) {
                                Logger.m98226i(f100812d, e.getMessage());
                            }
                            if (0 != 0) {
                                (objArr3 == true ? 1 : 0).close();
                            }
                            if (httpURLConnection != null) {
                            }
                            c13905pa.m97394a(str);
                            c13905pa.m97393a(responseCode);
                            return c13905pa;
                        } catch (MalformedURLException e6) {
                            e = e6;
                            C13582i9.m95343d().m95345a(e);
                            i3 = 1004;
                            if (0 != 0) {
                                (objArr4 == true ? 1 : 0).close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            c13905pa.m97394a(str);
                            c13905pa.m97393a(i3);
                            return c13905pa;
                        } catch (SocketTimeoutException e7) {
                            e = e7;
                            C13582i9.m95343d().m95345a(e);
                            i3 = 1008;
                            if (0 != 0) {
                                (objArr5 == true ? 1 : 0).close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            c13905pa.m97394a(str);
                            c13905pa.m97393a(i3);
                            return c13905pa;
                        } catch (URISyntaxException e8) {
                            e = e8;
                            C13582i9.m95343d().m95345a(e);
                            i3 = 1010;
                            if (0 != 0) {
                                (objArr6 == true ? 1 : 0).close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            c13905pa.m97394a(str);
                            c13905pa.m97393a(i3);
                            return c13905pa;
                        } catch (Exception e9) {
                            e = e9;
                            C13582i9.m95343d().m95345a(e);
                            if (!TextUtils.isEmpty(e.getMessage())) {
                                Logger.m98226i(f100812d, e.getMessage());
                            }
                            i3 = 1009;
                            if (0 != 0) {
                                (objArr7 == true ? 1 : 0).close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            c13905pa.m97394a(str);
                            c13905pa.m97393a(i3);
                            return c13905pa;
                        }
                    } catch (Throwable th) {
                        C13582i9.m95343d().m95345a(th);
                        IronLog.INTERNAL.error(th.toString());
                        c13905pa.m97394a(str);
                        c13905pa.m97393a(i3);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        try {
                            inputStream.close();
                            if (0 != 0) {
                                (objArr == true ? 1 : 0).disconnect();
                            }
                        } catch (Throwable th3) {
                            C13582i9.m95343d().m95345a(th3);
                            IronLog.INTERNAL.error(th3.toString());
                            c13905pa.m97394a(str);
                            c13905pa.m97393a(0);
                            throw th;
                        }
                    } else if (0 != 0) {
                        (objArr == true ? 1 : 0).disconnect();
                    }
                    c13905pa.m97394a(str);
                    c13905pa.m97393a(0);
                    throw th;
                }
            } catch (FileNotFoundException e10) {
                e = e10;
                httpURLConnection = null;
            } catch (Error e11) {
                e = e11;
                httpURLConnection = null;
            } catch (MalformedURLException e12) {
                e = e12;
                httpURLConnection = null;
            } catch (SocketTimeoutException e13) {
                e = e13;
                httpURLConnection = null;
            } catch (URISyntaxException e14) {
                e = e14;
                httpURLConnection = null;
            } catch (Exception e15) {
                e = e15;
                httpURLConnection = null;
            } catch (Throwable th4) {
                th = th4;
                if (0 != 0) {
                    inputStream.close();
                    if (0 != 0) {
                        (objArr == true ? 1 : 0).disconnect();
                    }
                } else if (0 != 0) {
                    (objArr == true ? 1 : 0).disconnect();
                }
                c13905pa.m97394a(str);
                c13905pa.m97393a(0);
                throw th;
            }
            httpURLConnection.disconnect();
        } catch (Throwable th5) {
            C13582i9.m95343d().m95345a(th5);
            IronLog.INTERNAL.error(th5.toString());
        }
        c13905pa.m97394a(str);
        c13905pa.m97393a(responseCode);
        return c13905pa;
    }

    /* JADX INFO: renamed from: a */
    boolean m95491a(String str, String str2) throws Exception {
        return IronSourceStorageUtils.renameFile(str, str2);
    }

    /* JADX INFO: renamed from: a */
    byte[] m95492a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Segment.SIZE];
        while (true) {
            int i3 = inputStream.read(bArr, 0, Segment.SIZE);
            if (i3 == -1) {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
    }
}
