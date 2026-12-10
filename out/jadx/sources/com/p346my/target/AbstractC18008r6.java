package com.p346my.target;

import android.view.View;
import com.p346my.target.nativeads.INativeAd;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.my.target.r6 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC18008r6 {

    /* JADX INFO: renamed from: a */
    public static final WeakHashMap f129033a = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public static void m117743a(View view, INativeAd iNativeAd) {
        INativeAd iNativeAd2;
        m117744a(iNativeAd);
        WeakHashMap weakHashMap = f129033a;
        WeakReference weakReference = (WeakReference) weakHashMap.get(view);
        if (weakReference != null && (iNativeAd2 = (INativeAd) weakReference.get()) != null) {
            iNativeAd2.unregisterView();
        }
        weakHashMap.put(view, new WeakReference(iNativeAd));
    }

    /* JADX INFO: renamed from: a */
    public static void m117744a(INativeAd iNativeAd) {
        INativeAd iNativeAd2;
        for (Map.Entry entry : f129033a.entrySet()) {
            View view = (View) entry.getKey();
            WeakReference weakReference = (WeakReference) entry.getValue();
            if (weakReference != null && ((iNativeAd2 = (INativeAd) weakReference.get()) == null || iNativeAd2 == iNativeAd)) {
                f129033a.remove(view);
                return;
            }
        }
    }
}
