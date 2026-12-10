package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.core.network.model.HttpRequest;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;

/* JADX INFO: renamed from: com.my.target.la */
/* JADX INFO: loaded from: classes14.dex */
public class C17898la {

    /* JADX INFO: renamed from: c */
    public static final String[] f128483c = {"http://play.google.com", "https://play.google.com", "http://market.android.com", "https://market.android.com", "https://appgallery.huawei.com/", "https://appgallery.cloud.huawei.com/", "market://", "samsungapps://", "appmarket://", "hiapplink://", "https://apps.rustore.ru", "https://backapi.rustore.ru"};

    /* JADX INFO: renamed from: a */
    public final String f128484a;

    /* JADX INFO: renamed from: b */
    public a f128485b;

    /* JADX INFO: renamed from: com.my.target.la$a */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo116744a(String str);
    }

    public C17898la(String str) {
        this.f128484a = str;
    }

    /* JADX INFO: renamed from: a */
    public static String m117273a(String str) {
        try {
            return URLDecoder.decode(str, C16907C.UTF8_NAME);
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("UrlResolver: Unable to decode url - " + th.getMessage());
            return str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m117274b(String str) {
        try {
            return URLEncoder.encode(str, C16907C.UTF8_NAME);
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("UrlResolver: Unable to encode url - " + th.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m117275c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(HttpRequest.DEFAULT_SCHEME);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m117276d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : f128483c) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m117277e(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (URLUtil.isHttpsUrl(str)) {
                return !TextUtils.isEmpty(new URL(str).getHost());
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static C17898la m117278g(String str) {
        return new C17898la(str);
    }

    /* JADX INFO: renamed from: a */
    public C17898la m117279a(a aVar) {
        this.f128485b = aVar;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m117280a(Context context) {
        final String str = (String) C17754d2.m116649a().m116485a(this.f128484a, null, context).m116562c();
        if (this.f128485b == null) {
            return;
        }
        AbstractC17733c0.m116553e(new Runnable() { // from class: com.my.target.tc
            @Override // java.lang.Runnable
            public final void run() {
                this.f129243b.m117282f(str);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m117281b(Context context) {
        final Context applicationContext = context.getApplicationContext();
        AbstractC17733c0.m116552d(new Runnable() { // from class: com.my.target.uc
            @Override // java.lang.Runnable
            public final void run() {
                this.f129295b.m117280a(applicationContext);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m117282f(String str) {
        a aVar = this.f128485b;
        if (aVar != null) {
            aVar.mo116744a(str);
            this.f128485b = null;
        }
    }
}
