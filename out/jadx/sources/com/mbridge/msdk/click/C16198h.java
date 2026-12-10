package com.mbridge.msdk.click;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import com.mbridge.msdk.click.entity.C16194a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.zip.GZIPInputStream;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: renamed from: com.mbridge.msdk.click.h */
/* JADX INFO: loaded from: classes7.dex */
public class C16198h {

    /* JADX INFO: renamed from: a */
    private static final String f122011a = "h";

    /* JADX INFO: renamed from: b */
    private C16180g f122012b;

    /* JADX INFO: renamed from: c */
    private String f122013c;

    /* JADX INFO: renamed from: d */
    private boolean f122014d = true;

    /* JADX INFO: renamed from: e */
    private final int f122015e = 3145728;

    /* JADX INFO: renamed from: f */
    private C16194a f122016f;

    public C16198h() {
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        this.f122012b = c16180gM111490b;
        if (c16180gM111490b == null) {
            C16181h.m111482a();
            this.f122012b = C16182i.m111503a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0040 A[Catch: all -> 0x000f, TryCatch #5 {all -> 0x000f, blocks: (B:4:0x0008, B:9:0x0013, B:22:0x003c, B:24:0x0040, B:25:0x004d), top: B:41:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0058 A[Catch: Exception -> 0x0031, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0031, blocks: (B:18:0x002d, B:27:0x0058), top: B:39:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private String m111634a(InputStream inputStream, boolean z2) throws Throwable {
        Throwable th;
        Exception e3;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            if (z2) {
                try {
                    try {
                        inputStream = new GZIPInputStream(inputStream);
                    } catch (Exception e4) {
                        e3 = e4;
                        if (this.f122016f == null) {
                            C16194a c16194a = new C16194a();
                            this.f122016f = c16194a;
                            c16194a.f121997h = e3.getMessage();
                        }
                        C16489af.m112967b(f122011a, e3.getMessage());
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return sb.toString();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e5) {
                            C16489af.m112967b(f122011a, e5.getMessage());
                        }
                    }
                    throw th;
                }
            }
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                } catch (Exception e6) {
                    e3 = e6;
                    bufferedReader = bufferedReader2;
                    if (this.f122016f == null) {
                        C16194a c16194a2 = new C16194a();
                        this.f122016f = c16194a2;
                        c16194a2.f121997h = e3.getMessage();
                    }
                    C16489af.m112967b(f122011a, e3.getMessage());
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    return sb.toString();
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            }
            bufferedReader2.close();
        } catch (Exception e7) {
            C16489af.m112967b(f122011a, e7.getMessage());
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public final C16194a m111635a(String str, boolean z2, boolean z3, CampaignEx campaignEx) {
        int i3;
        HttpURLConnection httpURLConnection = null;
        if (!URLUtil.isNetworkUrl(str)) {
            return null;
        }
        String strReplace = str.replace(" ", "%20");
        this.f122016f = new C16194a();
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(strReplace).openConnection()));
            try {
                httpURLConnection2.setRequestMethod(C13293am.f99294a);
                if ((!z2 && !z3) || campaignEx == null) {
                    httpURLConnection2.setRequestProperty("User-Agent", C16485ab.m112902g());
                }
                if (z2 && campaignEx != null && campaignEx.getcUA() == 1) {
                    httpURLConnection2.setRequestProperty("User-Agent", C16485ab.m112902g());
                }
                if (z3 && campaignEx != null && campaignEx.getImpUA() == 1) {
                    httpURLConnection2.setRequestProperty("User-Agent", C16485ab.m112902g());
                }
                httpURLConnection2.setRequestProperty("Accept-Encoding", "gzip");
                if (this.f122012b.m111301aJ() && !TextUtils.isEmpty(this.f122013c)) {
                    httpURLConnection2.setRequestProperty("referer", this.f122013c);
                }
                httpURLConnection2.setConnectTimeout(MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
                httpURLConnection2.setReadTimeout(MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
                httpURLConnection2.setInstanceFollowRedirects(false);
                httpURLConnection2.connect();
                this.f122016f.f121990a = httpURLConnection2.getHeaderField(HttpHeaders.LOCATION);
                this.f122016f.f121993d = httpURLConnection2.getHeaderField("Referer");
                this.f122016f.f121995f = httpURLConnection2.getResponseCode();
                this.f122016f.f121991b = httpURLConnection2.getContentType();
                this.f122016f.f121994e = httpURLConnection2.getContentLength();
                this.f122016f.f121992c = httpURLConnection2.getContentEncoding();
                boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(this.f122016f.f121992c);
                C16194a c16194a = this.f122016f;
                if (c16194a.f121995f == 200 && this.f122014d && (i3 = c16194a.f121994e) > 0 && i3 < 3145728 && !TextUtils.isEmpty(strReplace)) {
                    try {
                        String strM111634a = m111634a(httpURLConnection2.getInputStream(), zEqualsIgnoreCase);
                        if (!TextUtils.isEmpty(strM111634a)) {
                            byte[] bytes = strM111634a.getBytes();
                            if (bytes.length > 0 && bytes.length < 3145728) {
                                this.f122016f.f121996g = strM111634a.trim();
                            }
                        }
                    } catch (Throwable th) {
                        C16489af.m112967b(f122011a, th.getMessage());
                    }
                }
                this.f122013c = strReplace;
                httpURLConnection2.disconnect();
                return this.f122016f;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = httpURLConnection2;
                try {
                    this.f122016f.f121997h = th.getMessage();
                    return this.f122016f;
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
