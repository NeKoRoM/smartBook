package com.json.mediationsdk.server;

import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13582i9;
import com.json.InterfaceC13908pd;
import com.json.mediationsdk.C13784p;
import com.json.mediationsdk.logger.IronLog;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class HttpFunctions {
    public static final String ERROR_PREFIX = "ERROR:";

    /* JADX INFO: renamed from: a */
    private static final int f102036a = 15000;

    /* JADX INFO: renamed from: b */
    private static final String f102037b = "GET";

    /* JADX INFO: renamed from: c */
    private static final String f102038c = "POST";

    /* JADX INFO: renamed from: d */
    private static final String f102039d = "UTF-8";

    /* JADX INFO: renamed from: e */
    private static final String f102040e = "Bad Request - 400";

    /* JADX INFO: renamed from: f */
    private static final ExecutorService f102041f = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.server.HttpFunctions$a */
    /* JADX INFO: loaded from: classes6.dex */
    class RunnableC13788a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f102042a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f102043b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC13908pd f102044c;

        RunnableC13788a(String str, String str2, InterfaceC13908pd interfaceC13908pd) {
            this.f102042a = str;
            this.f102043b = str2;
            this.f102044c = interfaceC13908pd;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            HttpURLConnection httpURLConnectionM96799b;
            OutputStream outputStream;
            try {
                httpURLConnectionM96799b = HttpFunctions.m96799b(this.f102042a);
                try {
                    outputStream = httpURLConnectionM96799b.getOutputStream();
                    try {
                        try {
                            HttpFunctions.m96801b(this.f102043b, outputStream);
                            int responseCode = httpURLConnectionM96799b.getResponseCode();
                            boolean z2 = responseCode == 200;
                            if (!z2) {
                                IronLog.INTERNAL.error("invalid response code " + responseCode + " sending request");
                            }
                            this.f102044c.mo97423a(z2);
                        } catch (Exception e3) {
                            e = e3;
                            C13582i9.m95343d().m95345a(e);
                            IronLog.INTERNAL.error("exception while sending request " + e.getMessage());
                            this.f102044c.mo97423a(false);
                        }
                    } catch (Throwable th) {
                        th = th;
                        HttpFunctions.m96800b(outputStream, httpURLConnectionM96799b, null);
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    outputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    outputStream = null;
                    HttpFunctions.m96800b(outputStream, httpURLConnectionM96799b, null);
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                httpURLConnectionM96799b = null;
                outputStream = null;
            } catch (Throwable th3) {
                th = th3;
                httpURLConnectionM96799b = null;
                outputStream = null;
            }
            HttpFunctions.m96800b(outputStream, httpURLConnectionM96799b, null);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static String m96795a(BufferedReader bufferedReader) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb.append(line);
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static HttpURLConnection m96799b(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        return httpURLConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m96800b(OutputStream outputStream, HttpURLConnection httpURLConnection, BufferedReader bufferedReader) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error("exception while closing output stream " + e3.getMessage());
            }
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (IOException e4) {
                C13582i9.m95343d().m95345a(e4);
                IronLog.INTERNAL.error("exception while closing reader " + e4.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m96801b(String str, OutputStream outputStream) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
        bufferedWriter.write(str);
        bufferedWriter.flush();
        bufferedWriter.close();
    }

    public static String getStringFromURL(String str) throws Exception {
        return getStringFromURL(str, null);
    }

    public static String getStringFromURL(String str, C13784p.c cVar) throws Throwable {
        HttpURLConnection httpURLConnection;
        BufferedReader bufferedReader;
        Exception e3;
        BufferedReader bufferedReader2;
        Throwable th;
        try {
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            try {
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setDoInput(true);
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() == 400) {
                    if (cVar != null) {
                        cVar.mo96667a(f102040e);
                    }
                    m96800b(null, httpURLConnection, null);
                    return null;
                }
                bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                try {
                    String strM96795a = m96795a(bufferedReader2);
                    m96800b(null, httpURLConnection, bufferedReader2);
                    return strM96795a;
                } catch (Exception e4) {
                    e3 = e4;
                    try {
                        C13582i9.m95343d().m95345a(e3);
                        m96800b(null, httpURLConnection, bufferedReader2);
                        return null;
                    } catch (Throwable th2) {
                        bufferedReader = bufferedReader2;
                        th = th2;
                        BufferedReader bufferedReader3 = bufferedReader;
                        th = th;
                        bufferedReader2 = bufferedReader3;
                        m96800b(null, httpURLConnection, bufferedReader2);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    m96800b(null, httpURLConnection, bufferedReader2);
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                e3 = e;
                bufferedReader2 = null;
                C13582i9.m95343d().m95345a(e3);
                m96800b(null, httpURLConnection, bufferedReader2);
                return null;
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
                BufferedReader bufferedReader4 = bufferedReader;
                th = th;
                bufferedReader2 = bufferedReader4;
                m96800b(null, httpURLConnection, bufferedReader2);
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            httpURLConnection = null;
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
            bufferedReader = null;
        }
    }

    @Nullable
    public static String sendPostRequest(String str, String str2, C13784p.c cVar) {
        Throwable th;
        BufferedReader bufferedReader;
        OutputStream outputStream;
        Exception e3;
        HttpURLConnection httpURLConnectionM96799b;
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnectionM96799b = m96799b(str);
            try {
                httpURLConnectionM96799b.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                outputStream = httpURLConnectionM96799b.getOutputStream();
                try {
                    m96801b(str2, outputStream);
                    int responseCode = httpURLConnectionM96799b.getResponseCode();
                    if (responseCode != 200) {
                        if (responseCode == 400 && cVar != null) {
                            cVar.mo96667a(f102040e);
                        }
                        m96800b(outputStream, httpURLConnectionM96799b, null);
                        return null;
                    }
                    bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnectionM96799b.getInputStream()));
                    try {
                        String strM96795a = m96795a(bufferedReader);
                        m96800b(outputStream, httpURLConnectionM96799b, bufferedReader);
                        return strM96795a;
                    } catch (Exception e4) {
                        e3 = e4;
                        try {
                            C13582i9.m95343d().m95345a(e3);
                            IronLog.INTERNAL.error("exception while sending request " + e3.getMessage());
                            m96800b(outputStream, httpURLConnectionM96799b, bufferedReader);
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            httpURLConnection = httpURLConnectionM96799b;
                            httpURLConnectionM96799b = httpURLConnection;
                            m96800b(outputStream, httpURLConnectionM96799b, bufferedReader);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        m96800b(outputStream, httpURLConnectionM96799b, bufferedReader);
                        throw th;
                    }
                } catch (Exception e5) {
                    e3 = e5;
                    bufferedReader = null;
                    C13582i9.m95343d().m95345a(e3);
                    IronLog.INTERNAL.error("exception while sending request " + e3.getMessage());
                    m96800b(outputStream, httpURLConnectionM96799b, bufferedReader);
                    return null;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = null;
                    httpURLConnection = httpURLConnectionM96799b;
                    httpURLConnectionM96799b = httpURLConnection;
                    m96800b(outputStream, httpURLConnectionM96799b, bufferedReader);
                    throw th;
                }
            } catch (Exception e6) {
                e3 = e6;
                outputStream = null;
            } catch (Throwable th5) {
                th = th5;
                bufferedReader = null;
                outputStream = null;
            }
        } catch (Exception e7) {
            e3 = e7;
            httpURLConnectionM96799b = null;
            outputStream = null;
        } catch (Throwable th6) {
            th = th6;
            bufferedReader = null;
            outputStream = null;
            httpURLConnectionM96799b = httpURLConnection;
            m96800b(outputStream, httpURLConnectionM96799b, bufferedReader);
            throw th;
        }
    }

    public static void sendPostRequest(String str, String str2, InterfaceC13908pd interfaceC13908pd) {
        f102041f.submit(new RunnableC13788a(str, str2, interfaceC13908pd));
    }
}
