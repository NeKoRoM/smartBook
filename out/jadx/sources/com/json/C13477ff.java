package com.json;

import android.net.Uri;
import android.util.Log;
import android.util.Pair;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLException;

/* JADX INFO: renamed from: com.ironsource.ff */
/* JADX INFO: loaded from: classes13.dex */
public class C13477ff {

    /* JADX INFO: renamed from: a */
    private static final String f100201a = "POST";

    /* JADX INFO: renamed from: b */
    private static final String f100202b = "GET";

    /* JADX INFO: renamed from: c */
    private static final String f100203c = "ISHttpService";

    /* JADX INFO: renamed from: com.ironsource.ff$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a {

        /* JADX INFO: renamed from: h */
        private static final int f100204h = 15000;

        /* JADX INFO: renamed from: i */
        private static final int f100205i = 15000;

        /* JADX INFO: renamed from: j */
        private static final String f100206j = "UTF-8";

        /* JADX INFO: renamed from: a */
        final String f100207a;

        /* JADX INFO: renamed from: b */
        final String f100208b;

        /* JADX INFO: renamed from: c */
        final String f100209c;

        /* JADX INFO: renamed from: d */
        final int f100210d;

        /* JADX INFO: renamed from: e */
        final int f100211e;

        /* JADX INFO: renamed from: f */
        final String f100212f;

        /* JADX INFO: renamed from: g */
        ArrayList<Pair<String, String>> f100213g;

        /* JADX INFO: renamed from: com.ironsource.ff$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes14.dex */
        static class C28349a {

            /* JADX INFO: renamed from: b */
            String f100215b;

            /* JADX INFO: renamed from: d */
            String f100217d;

            /* JADX INFO: renamed from: a */
            List<Pair<String, String>> f100214a = new ArrayList();

            /* JADX INFO: renamed from: c */
            String f100216c = "POST";

            /* JADX INFO: renamed from: e */
            int f100218e = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;

            /* JADX INFO: renamed from: f */
            int f100219f = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;

            /* JADX INFO: renamed from: g */
            String f100220g = "UTF-8";

            C28349a() {
            }

            /* JADX INFO: renamed from: a */
            C28349a m94670a(int i3) {
                this.f100218e = i3;
                return this;
            }

            /* JADX INFO: renamed from: a */
            C28349a m94671a(Pair<String, String> pair) {
                this.f100214a.add(pair);
                return this;
            }

            /* JADX INFO: renamed from: a */
            C28349a m94672a(String str) {
                this.f100217d = str;
                return this;
            }

            /* JADX INFO: renamed from: a */
            C28349a m94673a(List<Pair<String, String>> list) {
                this.f100214a.addAll(list);
                return this;
            }

            /* JADX INFO: renamed from: a */
            a m94674a() {
                return new a(this);
            }

            /* JADX INFO: renamed from: b */
            C28349a m94675b(int i3) {
                this.f100219f = i3;
                return this;
            }

            /* JADX INFO: renamed from: b */
            C28349a m94676b(String str) {
                this.f100220g = str;
                return this;
            }

            /* JADX INFO: renamed from: c */
            C28349a m94677c(String str) {
                this.f100215b = str;
                return this;
            }

            /* JADX INFO: renamed from: d */
            C28349a m94678d(String str) {
                this.f100216c = str;
                return this;
            }
        }

        public a(C28349a c28349a) {
            this.f100207a = c28349a.f100215b;
            this.f100208b = c28349a.f100216c;
            this.f100209c = c28349a.f100217d;
            this.f100213g = new ArrayList<>(c28349a.f100214a);
            this.f100210d = c28349a.f100218e;
            this.f100211e = c28349a.f100219f;
            this.f100212f = c28349a.f100220g;
        }

        /* JADX INFO: renamed from: a */
        boolean m94669a() {
            return "POST".equals(this.f100208b);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C14186vo m94661a(String str, String str2, List<Pair<String, String>> list) throws Exception {
        Uri uriBuild = Uri.parse(str).buildUpon().encodedQuery(str2).build();
        a.C28349a c28349a = new a.C28349a();
        c28349a.m94677c(uriBuild.toString()).m94672a(str2).m94678d("GET").m94673a(list);
        return m94667b(c28349a.m94674a());
    }

    /* JADX INFO: renamed from: a */
    private static HttpURLConnection m94662a(a aVar) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(aVar.f100207a).openConnection()));
        httpURLConnection.setConnectTimeout(aVar.f100210d);
        httpURLConnection.setReadTimeout(aVar.f100211e);
        httpURLConnection.setRequestMethod(aVar.f100208b);
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: a */
    private static void m94663a(HttpURLConnection httpURLConnection, a aVar) throws Exception {
        if (aVar.m94669a()) {
            byte[] bytes = aVar.f100209c.getBytes(aVar.f100212f);
            httpURLConnection.setRequestProperty("Content-Length", Integer.toString(bytes.length));
            m94665a(httpURLConnection, bytes);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m94664a(HttpURLConnection httpURLConnection, List<Pair<String, String>> list) throws ProtocolException {
        for (Pair<String, String> pair : list) {
            httpURLConnection.setRequestProperty((String) pair.first, (String) pair.second);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m94665a(HttpURLConnection httpURLConnection, byte[] bArr) throws Exception {
        httpURLConnection.setDoOutput(true);
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        try {
            dataOutputStream.write(bArr);
            dataOutputStream.flush();
        } finally {
            dataOutputStream.close();
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m94666a(String str, String str2) {
        return (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) ? false : true;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0067: MOVE (r8 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:32:0x0067 */
    /* JADX INFO: renamed from: b */
    public static C14186vo m94667b(a aVar) throws Exception {
        HttpURLConnection httpURLConnectionM94662a;
        InputStream inputStream;
        InputStream inputStream2;
        if (!m94666a(aVar.f100207a, aVar.f100209c)) {
            throw new InvalidParameterException("not valid params");
        }
        C14186vo c14186vo = new C14186vo();
        InputStream inputStream3 = null;
        inputStream3 = null;
        inputStream3 = null;
        inputStream3 = null;
        inputStream3 = null;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                httpURLConnectionM94662a = m94662a(aVar);
                try {
                    m94664a(httpURLConnectionM94662a, aVar.f100213g);
                    m94663a(httpURLConnectionM94662a, aVar);
                    inputStream3 = httpURLConnectionM94662a.getInputStream();
                    c14186vo.f104340a = httpURLConnectionM94662a.getResponseCode();
                    if (inputStream3 != null) {
                        c14186vo.f104341b = C14265xt.m98971a(inputStream3);
                    }
                    if (inputStream3 != null) {
                        inputStream3.close();
                    }
                } catch (InterruptedIOException e3) {
                    e = e3;
                    Log.d(f100203c, "Failed post to " + aVar.f100207a + " exception: " + e.getMessage());
                    throw e;
                } catch (SSLException e4) {
                    e = e4;
                    Log.d(f100203c, "Failed post to " + aVar.f100207a + " exception: " + e.getMessage());
                    throw e;
                } catch (IOException e5) {
                    e = e5;
                    inputStream = inputStream3;
                    httpURLConnection = httpURLConnectionM94662a;
                    C13582i9.m95343d().m95345a(e);
                    if (httpURLConnection != null && httpURLConnection.getHeaderFields().isEmpty()) {
                        throw new C14295ym(e);
                    }
                    if (httpURLConnection != null) {
                        int responseCode = httpURLConnection.getResponseCode();
                        c14186vo.f104340a = responseCode;
                        if (responseCode >= 400) {
                            Log.d(f100203c, "Failed post to " + aVar.f100207a + " StatusCode: " + c14186vo.f104340a);
                            if (inputStream != null) {
                                InputStream inputStream4 = inputStream;
                                httpURLConnectionM94662a = httpURLConnection;
                                inputStream3 = inputStream4;
                                inputStream3.close();
                            } else {
                                httpURLConnectionM94662a = httpURLConnection;
                            }
                        }
                    }
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    if (inputStream3 != null) {
                        inputStream3.close();
                    }
                    if (httpURLConnectionM94662a != null) {
                        httpURLConnectionM94662a.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                httpURLConnectionM94662a = null;
                inputStream3 = inputStream2;
            }
        } catch (InterruptedIOException e6) {
            e = e6;
            Log.d(f100203c, "Failed post to " + aVar.f100207a + " exception: " + e.getMessage());
            throw e;
        } catch (SSLException e7) {
            e = e7;
            Log.d(f100203c, "Failed post to " + aVar.f100207a + " exception: " + e.getMessage());
            throw e;
        } catch (IOException e8) {
            e = e8;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnectionM94662a = null;
        }
        httpURLConnectionM94662a.disconnect();
        return c14186vo;
    }

    /* JADX INFO: renamed from: b */
    public static C14186vo m94668b(String str, String str2, List<Pair<String, String>> list) throws Exception {
        a.C28349a c28349a = new a.C28349a();
        c28349a.m94677c(str).m94672a(str2).m94678d("POST").m94673a(list);
        return m94667b(c28349a.m94674a());
    }
}
