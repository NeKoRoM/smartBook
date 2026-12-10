package com.mbridge.msdk.videocommon.download;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Patterns;
import android.webkit.URLUtil;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.download.d */
/* JADX INFO: loaded from: classes3.dex */
public class C17523d {

    /* JADX INFO: renamed from: c */
    private static C17523d f127199c;

    /* JADX INFO: renamed from: a */
    private CopyOnWriteArrayList<String> f127200a;

    /* JADX INFO: renamed from: b */
    private ConcurrentMap<String, Object> f127201b;

    /* JADX INFO: renamed from: d */
    private C17526g f127202d;

    /* JADX INFO: renamed from: e */
    private C17524e f127203e;

    /* JADX INFO: renamed from: f */
    private boolean f127204f;

    /* JADX INFO: renamed from: g */
    private final String f127205g = CampaignEx.JSON_KEY_LOCAL_REQUEST_ID;

    /* JADX INFO: renamed from: h */
    private final String f127206h = "down_type";

    private C17523d() {
        this.f127204f = false;
        try {
            this.f127202d = C17526g.m115968a();
            this.f127203e = C17524e.a.f127209a;
            this.f127200a = new CopyOnWriteArrayList<>();
            this.f127201b = new ConcurrentHashMap();
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b != null) {
                this.f127204f = c16180gM111490b.m111392z(1);
            }
        } catch (Throwable th) {
            C16489af.m112968b("H5DownLoadManager", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C17523d m115960a() {
        try {
            if (f127199c == null) {
                f127199c = new C17523d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f127199c;
    }

    /* JADX INFO: renamed from: a */
    public final String m115961a(String str) {
        try {
            if (Patterns.WEB_URL.matcher(str).matches() || URLUtil.isValidUrl(str)) {
                Uri uri = Uri.parse(str);
                String path = uri.getPath();
                if (TextUtils.isEmpty(path) || !TextUtils.isEmpty(uri.getQueryParameter("urlDebug"))) {
                    return str;
                }
                if (!path.toLowerCase().endsWith(".zip")) {
                    C17524e c17524e = this.f127203e;
                    return c17524e != null ? c17524e.m115964a(str) : str;
                }
                C17526g c17526g = this.f127202d;
                if (c17526g != null) {
                    return c17526g.m115970a(str);
                }
                return null;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return str;
    }
}
