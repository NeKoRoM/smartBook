package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.C5481wN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.NjR;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.C5469tN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.C5485wN;
import com.bytedance.sdk.component.qsH.C6119vc;
import com.bytedance.sdk.component.qsH.qsH;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.RandomAccessFile;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class YFl {

    /* JADX INFO: renamed from: a */
    private static final Handler f62264a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    public static final Charset f62265b = Charset.forName(C16907C.UTF8_NAME);

    /* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.tN.YFl$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static class C54911 implements FilenameFilter {

        /* JADX INFO: renamed from: b */
        private Pattern f62266b;

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.f62266b.matcher(str).matches();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m55625a(String str) {
        return m55632h(str, 0);
    }

    /* JADX INFO: renamed from: b */
    public static String m55626b(int i3, int i4) {
        if (i3 >= 0 && i4 > 0) {
            return i3 + "-" + i4;
        }
        if (i3 > 0) {
            return i3 + "-";
        }
        if (i3 >= 0 || i4 <= 0) {
            return null;
        }
        return "-".concat(String.valueOf(i4));
    }

    /* JADX INFO: renamed from: c */
    public static String m55627c(List list) {
        if (list == null || list.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            NjR.C5465Sg c5465Sg = (NjR.C5465Sg) list.get(0);
            if (c5465Sg != null) {
                sb.append(c5465Sg.f62075a);
                sb.append(": ");
                sb.append(c5465Sg.f62076b);
                sb.append("\r\n");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m55628d(Map map) {
        if (map == null || map.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append(": ");
            sb.append(entry.getValue());
            sb.append("\r\n");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m55629e() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    /* JADX INFO: renamed from: f */
    public static int m55630f() {
        return Math.max(Runtime.getRuntime().availableProcessors(), 1);
    }

    /* JADX INFO: renamed from: g */
    public static int m55631g(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.YFl yFl) {
        int iLastIndexOf;
        if (yFl == null) {
            return -1;
        }
        if (yFl.mo55556d() == 200) {
            return m55632h(yFl.mo55559g("Content-Length", null), -1);
        }
        if (yFl.mo55556d() == 206) {
            String strMo55559g = yFl.mo55559g("Content-Range", null);
            if (!TextUtils.isEmpty(strMo55559g) && (iLastIndexOf = strMo55559g.lastIndexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) >= 0 && iLastIndexOf < strMo55559g.length() - 1) {
                return m55632h(strMo55559g.substring(iLastIndexOf + 1), -1);
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public static int m55632h(String str, int i3) {
        if (TextUtils.isEmpty(str)) {
            return i3;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i3;
        }
    }

    /* JADX INFO: renamed from: i */
    public static com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.YFl m55633i(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.YFl yFl, C5469tN c5469tN, String str, int i3) {
        String strM55628d;
        String str2;
        String string;
        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.YFl yFlM55463e = c5469tN.m55463e(str, i3);
        if (yFlM55463e != null) {
            return yFlM55463e;
        }
        int iM55631g = m55631g(yFl);
        String strMo55559g = yFl.mo55559g("Content-Type", null);
        if (iM55631g <= 0 || TextUtils.isEmpty(strMo55559g)) {
            return yFlM55463e;
        }
        C5485wN c5485wNM55554b = yFl.m55554b();
        if (c5485wNM55554b != null) {
            str2 = c5485wNM55554b.f62220b;
            strM55628d = m55628d(c5485wNM55554b.f62223e);
        } else {
            strM55628d = "";
            str2 = strM55628d;
        }
        String strM55627c = m55627c(yFl.mo55560h());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.REQUEST_URL, str2);
            jSONObject.put("requestHeaders", strM55628d);
            jSONObject.put("responseHeaders", strM55627c);
            string = jSONObject.toString();
        } catch (Throwable unused) {
            string = "";
        }
        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.YFl yFl2 = new com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.YFl(str, strMo55559g, iM55631g, i3, string);
        c5469tN.m55465h(yFl2);
        return yFl2;
    }

    /* JADX INFO: renamed from: j */
    public static String m55634j(int i3, int i4) {
        String strM55626b = m55626b(i3, i4);
        if (strM55626b == null) {
            return null;
        }
        return "bytes=".concat(strM55626b);
    }

    /* JADX INFO: renamed from: k */
    public static String m55635k(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.YFl yFl, int i3) {
        StringBuilder sb = new StringBuilder();
        if (i3 <= 0) {
            sb.append("HTTP/1.1 200 OK\r\n");
        } else {
            sb.append("HTTP/1.1 206 Partial Content\r\n");
        }
        sb.append("Accept-Ranges: bytes\r\n");
        sb.append("Content-Type: ");
        sb.append(yFl.f62104b);
        sb.append("\r\n");
        if (i3 <= 0) {
            sb.append("Content-Length: ");
            sb.append(yFl.f62105c);
            sb.append("\r\n");
        } else {
            sb.append("Content-Range: bytes ");
            sb.append(i3);
            sb.append("-");
            sb.append(yFl.f62105c - 1);
            sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
            sb.append(yFl.f62105c);
            sb.append("\r\n");
            sb.append("Content-Length: ");
            sb.append(yFl.f62105c - i3);
            sb.append("\r\n");
        }
        sb.append("Connection: close\r\n");
        sb.append("\r\n");
        String string = sb.toString();
        if (C5481wN.f62206d) {
            Log.i("TAG_PROXY_WRITE_TO_MP", string);
        }
        return string;
    }

    /* JADX INFO: renamed from: l */
    public static String m55636l(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.YFl yFl, int i3) {
        int iM55631g;
        if (yFl == null || !yFl.mo55555c()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(yFl.mo55562j().toUpperCase());
        sb.append(' ');
        sb.append(yFl.mo55556d());
        sb.append(' ');
        sb.append(yFl.mo55561i());
        sb.append("\r\n");
        if (C5481wN.f62206d) {
            Log.i("TAG_PROXY_headers", yFl.mo55562j().toUpperCase() + " " + yFl.mo55556d() + " " + yFl.mo55561i());
        }
        List listM55638n = m55638n(yFl.mo55560h());
        boolean z2 = true;
        if (listM55638n != null) {
            int size = listM55638n.size();
            for (int i4 = 0; i4 < size; i4++) {
                NjR.C5465Sg c5465Sg = (NjR.C5465Sg) listM55638n.get(i4);
                if (c5465Sg != null) {
                    String str = c5465Sg.f62075a;
                    String str2 = c5465Sg.f62076b;
                    sb.append(str);
                    sb.append(": ");
                    sb.append(str2);
                    sb.append("\r\n");
                    if ("Content-Range".equalsIgnoreCase(str) || ("Accept-Ranges".equalsIgnoreCase(str) && "bytes".equalsIgnoreCase(str2))) {
                        z2 = false;
                    }
                }
            }
        }
        if (z2 && (iM55631g = m55631g(yFl)) > 0) {
            sb.append("Content-Range: bytes ");
            sb.append(Math.max(i3, 0));
            sb.append("-");
            sb.append(iM55631g - 1);
            sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
            sb.append(iM55631g);
            sb.append("\r\n");
        }
        sb.append("Connection: close\r\n");
        sb.append("\r\n");
        String string = sb.toString();
        if (C5481wN.f62206d) {
            Log.i("TAG_PROXY_WRITE_TO_MP", string);
        }
        return string;
    }

    /* JADX INFO: renamed from: m */
    public static String m55637m(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.YFl yFl, boolean z2, boolean z3) {
        String strMo55559g;
        if (yFl == null) {
            if (C5481wN.f62206d) {
                Log.e("TAG_PROXY_Response", "response null");
            }
            return "response null";
        }
        if (!yFl.mo55555c()) {
            if (C5481wN.f62206d) {
                Log.e("TAG_PROXY_Response", "response code: " + yFl.mo55556d());
            }
            return "response code: " + yFl.mo55556d();
        }
        String strMo55559g2 = yFl.mo55559g("Content-Type", null);
        if (!m55648x(strMo55559g2)) {
            if (C5481wN.f62206d) {
                Log.e("TAG_PROXY_Response", "Content-Type: ".concat(String.valueOf(strMo55559g2)));
            }
            return "Content-Type: ".concat(String.valueOf(strMo55559g2));
        }
        int iM55631g = m55631g(yFl);
        if (iM55631g <= 0) {
            if (C5481wN.f62206d) {
                Log.e("TAG_PROXY_Response", "Content-Length: ".concat(String.valueOf(iM55631g)));
            }
            return "Content-Length: ".concat(String.valueOf(iM55631g));
        }
        if (z2 && ((strMo55559g = yFl.mo55559g("Accept-Ranges", null)) == null || !strMo55559g.contains("bytes"))) {
            if (C5481wN.f62206d) {
                Log.e("TAG_PROXY_Response", "Accept-Ranges: ".concat(String.valueOf(strMo55559g)));
            }
            return "Accept-Ranges: ".concat(String.valueOf(strMo55559g));
        }
        if (!z3 || yFl.mo55553a() != null) {
            return null;
        }
        if (C5481wN.f62206d) {
            Log.e("TAG_PROXY_Response", "response body null");
        }
        return "response body null";
    }

    /* JADX INFO: renamed from: n */
    public static List m55638n(List list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        if (C5481wN.f62206d) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                NjR.C5465Sg c5465Sg = (NjR.C5465Sg) list.get(i3);
                if (c5465Sg != null) {
                    Log.i("TAG_PROXY_PRE_FILTER", c5465Sg.f62075a + ": " + c5465Sg.f62075a);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NjR.C5465Sg c5465Sg2 = (NjR.C5465Sg) it.next();
            if ("Host".equals(c5465Sg2.f62075a) || "Keep-Alive".equals(c5465Sg2.f62075a) || "Connection".equals(c5465Sg2.f62075a) || "Proxy-Connection".equals(c5465Sg2.f62075a)) {
                arrayList.add(c5465Sg2);
            }
        }
        list.removeAll(arrayList);
        if (C5481wN.f62206d) {
            int size2 = list.size();
            for (int i4 = 0; i4 < size2; i4++) {
                NjR.C5465Sg c5465Sg3 = (NjR.C5465Sg) list.get(i4);
                if (c5465Sg3 != null) {
                    Log.i("TAG_PROXY_POST_FILTER", c5465Sg3.f62075a + ": " + c5465Sg3.f62076b);
                }
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: o */
    public static List m55639o(Map map) {
        if (map != null && !map.isEmpty()) {
            try {
                Set<Map.Entry> setEntrySet = map.entrySet();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : setEntrySet) {
                    arrayList.add(new NjR.C5465Sg((String) entry.getKey(), (String) entry.getValue()));
                }
                return arrayList;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static List m55640p(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (m55647w(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public static void m55641q(qsH qsh) {
        if (qsh != null) {
            if (m55629e()) {
                C6119vc.m57448Sg(qsh);
                if (C5481wN.f62206d) {
                    Log.e("TAG_PROXY_UTIL", "invoke in pool thread");
                    return;
                }
                return;
            }
            qsh.run();
            if (C5481wN.f62206d) {
                Log.e("TAG_PROXY_UTIL", "invoke calling thread");
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m55642r(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m55643s(RandomAccessFile randomAccessFile) {
        if (randomAccessFile != null) {
            try {
                randomAccessFile.getFD().sync();
                randomAccessFile.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m55644t(Runnable runnable) {
        if (runnable != null) {
            if (m55629e()) {
                runnable.run();
            } else {
                f62264a.post(runnable);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m55645u(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m55646v(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static boolean m55647w(String str) {
        if (str != null) {
            return str.startsWith("http://") || str.startsWith("https://");
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public static boolean m55648x(String str) {
        if (str != null) {
            return str.startsWith("video/") || "application/octet-stream".equals(str) || "binary/octet-stream".equals(str);
        }
        return false;
    }
}
