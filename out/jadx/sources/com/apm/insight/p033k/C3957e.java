package com.apm.insight.p033k;

import android.text.TextUtils;
import com.apm.insight.C3944i;
import com.apm.insight.Npth;
import com.apm.insight.p034l.C3975j;
import com.apm.insight.p034l.C3981p;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C12918ad;
import com.json.C13293am;
import com.json.C14107tj;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import okio.Segment;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.k.e */
/* JADX INFO: loaded from: classes8.dex */
public class C3957e {

    /* JADX INFO: renamed from: a */
    public static boolean f52190a;

    /* JADX INFO: renamed from: b */
    private static InterfaceC3960h f52191b;

    /* JADX INFO: renamed from: com.apm.insight.k.e$a */
    public enum a {
        NONE(0),
        GZIP(1),
        DEFLATER(2);


        /* JADX INFO: renamed from: d */
        final int f52196d;

        a(int i3) {
            this.f52196d = i3;
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.k.e$b */
    /* JADX INFO: loaded from: classes5.dex */
    public enum b {
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5),
        MOBILE_5G(6),
        WIFI_24GHZ(7),
        WIFI_5GHZ(8),
        MOBILE_3G_H(9),
        MOBILE_3G_HP(10);


        /* JADX INFO: renamed from: l */
        final int f52209l;

        b(int i3) {
            this.f52209l = i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3964l m44830a(long j3, String str, byte[] bArr, a aVar, String str2, boolean z2) throws IOException {
        String str3;
        String str4;
        StringBuilder sb;
        if (!Npth.isStopUpload() && str != null) {
            if (bArr == null) {
                bArr = new byte[0];
            }
            int length = bArr.length;
            if (a.GZIP == aVar && length > 128) {
                bArr = m44846b(bArr);
                str3 = "gzip";
            } else if (a.DEFLATER != aVar || length <= 128) {
                str3 = null;
            } else {
                bArr = m44841a(bArr);
                str3 = "deflate";
            }
            String str5 = str3;
            byte[] bArr2 = bArr;
            if (bArr2 == null) {
                return new C3964l(InterfaceC13347c3.c.b.f99504c);
            }
            if (!z2) {
                return m44834a(str, bArr2, str2, str5, C13293am.f99295b, true, false);
            }
            byte[] bArrMo44543a = C3944i.m44758i().getEncryptImpl().mo44543a(bArr2);
            if (bArrMo44543a != null) {
                if (TextUtils.isEmpty(new URL(str).getQuery())) {
                    str4 = "?";
                    if (!str.endsWith("?")) {
                        sb = new StringBuilder();
                        sb.append(str);
                        sb.append(str4);
                        str = sb.toString();
                    }
                } else {
                    str4 = C14170v8.i.f104244c;
                    if (!str.endsWith(C14170v8.i.f104244c)) {
                        sb = new StringBuilder();
                        sb.append(str);
                        sb.append(str4);
                        str = sb.toString();
                    }
                }
                str = str + "tt_data=a";
                str2 = "application/octet-stream;tt-data=a";
                bArr2 = bArrMo44543a;
            }
            return m44834a(str, bArr2, str2, str5, C13293am.f99295b, true, true);
        }
        return new C3964l(InterfaceC13347c3.c.b.f99503b);
    }

    /* JADX INFO: renamed from: a */
    public static C3964l m44831a(String str, String str2) {
        return m44832a(str, str2, m44845b());
    }

    /* JADX INFO: renamed from: a */
    public static C3964l m44832a(String str, String str2, boolean z2) {
        try {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                return m44830a(2097152L, str, str2.getBytes(), a.GZIP, "application/json; charset=utf-8", z2);
            }
            return new C3964l(InterfaceC13347c3.c.b.f99503b);
        } catch (Throwable th) {
            C3981p.m45048b(th);
            return new C3964l(207, th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3964l m44833a(String str, String str2, File... fileArr) {
        return m44843b(str, str2, fileArr);
    }

    /* JADX INFO: renamed from: a */
    private static C3964l m44834a(String str, byte[] bArr, String str2, String str3, String str4, boolean z2, boolean z3) {
        return m44844b(str, bArr, str2, str3, str4, z2, z3);
    }

    /* JADX INFO: renamed from: a */
    private static String m44835a(String str, Map map) {
        if (TextUtils.isDigitsOnly(str) || map == null || map.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (!str.contains("?")) {
            sb.append("?");
        }
        try {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    if (!sb.toString().endsWith("?")) {
                        sb.append(C14170v8.i.f104244c);
                    }
                    sb.append(m44851d(entry.getKey().toString(), C16907C.UTF8_NAME));
                    sb.append(C14170v8.i.f104242b);
                    sb.append(m44851d(entry.getValue().toString(), C16907C.UTF8_NAME));
                }
            }
            return sb.toString();
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44836a(InterfaceC3960h interfaceC3960h) {
        f52191b = interfaceC3960h;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44837a() {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44838a(String str, String str2, String str3, String str4, List<String> list) {
        if (Npth.isStopUpload()) {
            return false;
        }
        try {
            C3962j c3962j = new C3962j(str, C16907C.UTF8_NAME, false);
            c3962j.m44875a(C14107tj.SESSION_HISTORY_KEY_AD_ID, str2);
            c3962j.m44875a("device_id", str3);
            c3962j.m44875a(C12918ad.f95495y, C14170v8.f103965d);
            c3962j.m44875a("process_name", str4);
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                File file = new File(it.next());
                if (file.exists()) {
                    HashMap map = new HashMap();
                    map.put("logtype", "alog");
                    map.put("scene", "Crash");
                    c3962j.m44874a(file.getName(), file, map);
                }
            }
            try {
                return new JSONObject(c3962j.m44873a()).optInt("errno", -1) == 200;
            } catch (JSONException unused) {
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m44839a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Segment.SIZE];
        while (true) {
            int i3 = inputStream.read(bArr);
            if (-1 == i3) {
                inputStream.close();
                try {
                    return byteArrayOutputStream.toByteArray();
                } finally {
                    C3975j.m44967a(byteArrayOutputStream);
                }
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m44840a(String str, Map<String, String> map, byte[] bArr) {
        try {
            return m44830a(2097152L, m44835a(str, map), bArr, a.GZIP, "application/json; charset=utf-8", false).m44889b();
        } catch (IOException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m44841a(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Segment.SIZE);
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[Segment.SIZE];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
        }
        deflater.end();
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: b */
    public static C3964l m44842b(String str, String str2) {
        return m44832a(str, str2, m44837a());
    }

    /* JADX INFO: renamed from: b */
    public static C3964l m44843b(String str, String str2, File... fileArr) {
        if (Npth.isStopUpload()) {
            return new C3964l(InterfaceC13347c3.c.b.f99503b);
        }
        try {
            C3962j c3962j = new C3962j(m44849c(str, m44845b() ? "have_dump=true&encrypt=true" : "have_dump=true"), C16907C.UTF8_NAME, true);
            c3962j.m44876a("json", str2, false);
            c3962j.m44877a(C14170v8.h.f104164b, fileArr);
            try {
                return new C3964l(0, new JSONObject(c3962j.m44873a()));
            } catch (JSONException e3) {
                return new C3964l(0, e3);
            }
        } catch (IOException e4) {
            e4.printStackTrace();
            return new C3964l(207);
        }
    }

    /* JADX INFO: renamed from: b */
    private static C3964l m44844b(String str, byte[] bArr, String str2, String str3, String str4, boolean z2, boolean z3) {
        InputStream inputStream;
        byte[] bArrM44839a;
        DataOutputStream dataOutputStream;
        HttpURLConnection httpURLConnection = null;
        GZIPInputStream gZIPInputStream = null;
        try {
            InterfaceC3960h interfaceC3960h = f52191b;
            if (interfaceC3960h != null) {
                try {
                    str = interfaceC3960h.m44869a(str, bArr);
                } catch (Throwable unused) {
                }
            }
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            try {
                if (z2) {
                    httpURLConnection2.setDoOutput(true);
                } else {
                    httpURLConnection2.setDoOutput(false);
                }
                if (str2 != null) {
                    httpURLConnection2.setRequestProperty("Content-Type", str2);
                }
                if (str3 != null) {
                    httpURLConnection2.setRequestProperty("Content-Encoding", str3);
                }
                httpURLConnection2.setRequestProperty("Accept-Encoding", "gzip");
                if (str4 == null) {
                    throw new IllegalArgumentException("request method is not null");
                }
                httpURLConnection2.setRequestMethod(str4);
                if (bArr != null && bArr.length > 0) {
                    try {
                        dataOutputStream = new DataOutputStream(httpURLConnection2.getOutputStream());
                        try {
                            dataOutputStream.write(bArr);
                            dataOutputStream.flush();
                            C3975j.m44967a(dataOutputStream);
                        } catch (Throwable th) {
                            th = th;
                            C3975j.m44967a(dataOutputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        dataOutputStream = null;
                    }
                }
                int responseCode = httpURLConnection2.getResponseCode();
                if (responseCode != 200) {
                    C3964l c3964l = new C3964l(InterfaceC13347c3.c.b.f99508g, "http response code " + responseCode);
                    try {
                        httpURLConnection2.disconnect();
                    } catch (Exception unused2) {
                    }
                    C3975j.m44967a((Closeable) null);
                    return c3964l;
                }
                InputStream inputStream2 = httpURLConnection2.getInputStream();
                try {
                    if ("gzip".equalsIgnoreCase(httpURLConnection2.getContentEncoding())) {
                        try {
                            GZIPInputStream gZIPInputStream2 = new GZIPInputStream(inputStream2);
                            try {
                                bArrM44839a = m44839a(gZIPInputStream2);
                                C3975j.m44967a(gZIPInputStream2);
                            } catch (Throwable th3) {
                                th = th3;
                                gZIPInputStream = gZIPInputStream2;
                                C3975j.m44967a(gZIPInputStream);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } else {
                        bArrM44839a = m44839a(inputStream2);
                    }
                    C3964l c3964lM44847c = m44847c(bArrM44839a);
                    try {
                        httpURLConnection2.disconnect();
                    } catch (Exception unused3) {
                    }
                    C3975j.m44967a(inputStream2);
                    return c3964lM44847c;
                } catch (Throwable th5) {
                    httpURLConnection = httpURLConnection2;
                    inputStream = inputStream2;
                    th = th5;
                    try {
                        C3981p.m45046a(th);
                        return new C3964l(207, th);
                    } finally {
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Exception unused4) {
                            }
                        }
                        C3975j.m44967a(inputStream);
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                httpURLConnection = httpURLConnection2;
                inputStream = null;
            }
        } catch (Throwable th7) {
            th = th7;
            inputStream = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m44845b() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m44846b(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Segment.SIZE);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                C3981p.m45048b(th);
                return null;
            } finally {
                gZIPOutputStream.close();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static C3964l m44847c(byte[] bArr) {
        return new C3964l(204, bArr);
    }

    /* JADX INFO: renamed from: c */
    public static String m44848c() {
        return C3944i.m44758i().getJavaCrashUploadUrl();
    }

    /* JADX INFO: renamed from: c */
    private static String m44849c(String str, String str2) {
        try {
            if (TextUtils.isEmpty(new URL(str).getQuery())) {
                if (!str.endsWith("?")) {
                    str = str + "?";
                }
            } else if (!str.endsWith(C14170v8.i.f104244c)) {
                str = str + C14170v8.i.f104244c;
            }
            return str + str2;
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m44850d() {
        return C3944i.m44758i().getAlogUploadUrl();
    }

    /* JADX INFO: renamed from: d */
    private static String m44851d(String str, String str2) {
        if (str2 == null) {
            str2 = C16907C.UTF8_NAME;
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m44852e() {
        return C3944i.m44758i().getLaunchCrashUploadUrl();
    }

    /* JADX INFO: renamed from: f */
    public static String m44853f() {
        return C3944i.m44758i().getExceptionUploadUrl();
    }

    /* JADX INFO: renamed from: g */
    public static String m44854g() {
        return C3944i.m44758i().getNativeCrashUploadUrl();
    }
}
