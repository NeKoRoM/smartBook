package com.bykv.p040vk.openvk.preload.geckox.p079f;

import android.content.Context;
import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.f.b */
/* JADX INFO: loaded from: classes8.dex */
public final class C5643b {

    /* JADX INFO: renamed from: a */
    public final Map<String, C5639a> f62802a = new HashMap();

    /* JADX INFO: renamed from: b */
    public AtomicBoolean f62803b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public String f62804c;

    /* JADX INFO: renamed from: d */
    private String f62805d;

    public C5643b(Context context, String str, File file) {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("access key empty");
        }
        this.f62805d = str;
        if (file != null) {
            this.f62804c = new File(file, str).getAbsolutePath();
            return;
        }
        this.f62804c = new File(context.getFilesDir(), "gecko_offline_res_x" + File.separator + str).getAbsolutePath();
    }

    /* JADX INFO: renamed from: a */
    public final C5639a m56069a(String str) {
        C5639a c5639a;
        int iIndexOf = str.indexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        if (iIndexOf == -1) {
            new RuntimeException("channel：".concat(str));
        }
        String strSubstring = str.substring(0, iIndexOf);
        synchronized (this.f62802a) {
            try {
                c5639a = this.f62802a.get(strSubstring);
                if (c5639a == null) {
                    c5639a = new C5639a(this.f62804c, strSubstring);
                    this.f62802a.put(strSubstring, c5639a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5639a;
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, Long> m56070a() {
        HashMap map = new HashMap();
        synchronized (this.f62802a) {
            try {
                Collection<C5639a> collectionValues = this.f62802a.values();
                if (collectionValues == null) {
                    return map;
                }
                for (C5639a c5639a : collectionValues) {
                    map.put(c5639a.f62796b, c5639a.f62798d);
                }
                return map;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
