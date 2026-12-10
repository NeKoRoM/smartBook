package com.bykv.p040vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.p040vk.openvk.preload.falconx.loader.C5585a;
import com.bykv.p040vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p040vk.openvk.preload.falconx.p065a.C5584a;
import com.bykv.p040vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.p040vk.openvk.preload.geckox.net.INetWork;
import com.bykv.p040vk.openvk.preload.geckox.p079f.C5643b;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5659c;
import com.json.C13474fc;
import java.io.File;
import java.io.InputStream;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.c */
/* JADX INFO: loaded from: classes12.dex */
public final class C5607c {

    /* JADX INFO: renamed from: a */
    static File f62757a;

    /* JADX INFO: renamed from: b */
    static Context f62758b;

    /* JADX INFO: renamed from: c */
    static String f62759c;

    /* JADX INFO: renamed from: g */
    private static final Set<String> f62760g = new HashSet(Arrays.asList("js", "css", "html", "ico", "jpeg", "jpg", "png", "gif", "woff", "svg", "ttf", "woff2", "webp", "otf", "sfnt"));

    /* JADX INFO: renamed from: d */
    INetWork f62761d;

    /* JADX INFO: renamed from: e */
    private Map.Entry<String, JSONObject> f62762e;

    /* JADX INFO: renamed from: f */
    private Map.Entry<String, JSONObject> f62763f;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.c$a */
    static class a {

        /* JADX INFO: renamed from: a */
        private static C5607c f62764a = new C5607c(0);
    }

    private C5607c() {
    }

    /* synthetic */ C5607c(byte b3) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static int m56038a(ILoader iLoader, String str) {
        if (iLoader == null || str == null) {
            return 0;
        }
        try {
            C5585a c5585a = new C5585a(f62758b, "cca47107bfcbdb211d88f3385aeede40", f62757a);
            String str2 = str + File.separator;
            if (c5585a.f62677b.get()) {
                throw new RuntimeException("released!");
            }
            C5643b c5643b = c5585a.f62676a;
            if (c5643b.f62803b.get()) {
                throw new RuntimeException("released");
            }
            if (TextUtils.isEmpty(str2)) {
                throw new RuntimeException("relativePath empty");
            }
            return c5643b.m56069a(str2.trim()).m56064b(str2);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C5607c m56039a() {
        return a.f62764a;
    }

    /* JADX INFO: renamed from: a */
    public static C5607c m56040a(Context context) {
        f62758b = context;
        if (f62757a == null) {
            f62757a = new File(f62758b.getCacheDir() + File.separator + "gecko");
        }
        return a.f62764a;
    }

    /* JADX INFO: renamed from: a */
    private static String m56041a(String str, JSONObject jSONObject) {
        try {
            return jSONObject.getJSONObject(str).getString("md5");
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m56042a(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                Map.Entry<String, JSONObject> entry = this.f62762e;
                if (entry == null || !str.equals(entry.getKey())) {
                    String strM56120a = C5659c.m56120a(new C5585a(f62758b, "cca47107bfcbdb211d88f3385aeede40", f62757a).getInputStream(str + "/manifest.json"));
                    if (TextUtils.isEmpty(strM56120a)) {
                        return null;
                    }
                    this.f62762e = new AbstractMap.SimpleEntry(str, new JSONObject(strM56120a));
                }
                Map.Entry<String, JSONObject> entry2 = this.f62763f;
                if (entry2 == null || !str.equals(entry2.getKey())) {
                    String strM56120a2 = C5659c.m56120a(new C5585a(f62758b, "cca47107bfcbdb211d88f3385aeede40", f62757a).getInputStream(str + "/md5_url_map.json"));
                    if (TextUtils.isEmpty(strM56120a2)) {
                        return null;
                    }
                    this.f62763f = new AbstractMap.SimpleEntry(str, new JSONObject(strM56120a2));
                }
                JSONObject value = this.f62762e.getValue();
                JSONObject value2 = this.f62763f.getValue();
                String strM56041a = m56041a(str2, value2);
                if (value.has(strM56041a)) {
                    JSONObject jSONObject = value.getJSONObject(strM56041a);
                    m56045a(value, strM56041a, str2);
                    return jSONObject;
                }
                String strM56047b = m56047b(str2);
                if (strM56047b == null) {
                    return null;
                }
                String strM56041a2 = m56041a(strM56047b, value2);
                if (value.has(strM56041a2)) {
                    JSONObject jSONObject2 = value.getJSONObject(strM56041a2);
                    m56045a(value, strM56041a2, str2);
                    return jSONObject2;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m56043a(ILoader iLoader) {
        if (iLoader != null) {
            try {
                iLoader.release();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m56044a(String str) {
        f62759c = str;
    }

    /* JADX INFO: renamed from: a */
    private void m56045a(JSONObject jSONObject, String str, String str2) {
        try {
            if ("once".equals(jSONObject.getJSONObject(str).optJSONObject("cacheStrategy").optString("hitStrategy"))) {
                jSONObject.remove(str);
                m56048c(str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static C5585a m56046b() {
        try {
            return new C5585a(f62758b, "cca47107bfcbdb211d88f3385aeede40", f62757a);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m56047b(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf("?");
        return iIndexOf == -1 ? str : str.substring(0, iIndexOf);
    }

    /* JADX INFO: renamed from: c */
    private void m56048c(String str) {
        try {
            if (this.f62761d == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f62761d.syncDoGet(str);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final WebResourceResponseModel m56049a(ILoader iLoader, String str, String str2) {
        String strOptString;
        try {
            if (iLoader == null) {
                return new WebResourceResponseModel(-1, null);
            }
            if (!TextUtils.isEmpty(str2) && !str2.matches("^https?:\\/\\/www\\.google-analytics\\.com/(?:ga|urchin|analytics)\\.js") && !str2.matches("^https?:\\/\\/www\\.googletagmanager\\.com\\/(gtag\\/js|gtm\\.js)") && !str2.matches("^https?:\\/\\/analytics\\.tiktok\\.com\\/i18n\\/pixel") && !str2.matches("https?:\\/\\/connect\\.facebook\\.net\\/(.*)\\/fbevents\\.js") && !str2.matches("https?:\\/\\/mc\\.yandex\\.ru\\/") && !str2.contains("jsonp") && !str2.contains("Callback") && !str2.contains("analytics.tiktok.com/i18n/pixel") && !str2.contains("google-analytics.com/analytics") && !str2.contains("connect.facebook.net")) {
                JSONObject jSONObjectM56042a = m56042a(str, str2);
                Set<String> set = f62760g;
                String strM56047b = m56047b(str2);
                int iLastIndexOf = strM56047b.lastIndexOf(".");
                int i3 = set.contains(iLastIndexOf == -1 ? "" : strM56047b.substring(iLastIndexOf + 1)) ? 2 : -1;
                if (jSONObjectM56042a != null && (strOptString = jSONObjectM56042a.optString(C13474fc.c.f100190b, null)) != null) {
                    JSONObject jSONObject = jSONObjectM56042a.has("respHeader") ? jSONObjectM56042a.getJSONObject("respHeader") : null;
                    if (jSONObject == null) {
                        return new WebResourceResponseModel(i3, null);
                    }
                    String str3 = str + File.separator + strOptString;
                    InputStream inputStream = !iLoader.exist(str3) ? null : iLoader.getInputStream(str3);
                    if (inputStream == null) {
                        return new WebResourceResponseModel(i3, null);
                    }
                    HashMap map = new HashMap();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject.getString(next));
                    }
                    return new WebResourceResponseModel(i3, C5584a.m56002a(inputStream, map));
                }
                return new WebResourceResponseModel(i3, null);
            }
            return new WebResourceResponseModel(1, null);
        } catch (Throwable unused) {
            return new WebResourceResponseModel(-1, null);
        }
    }
}
