package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zm */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC21193zm {

    /* JADX INFO: renamed from: a */
    private static Map<String, C20066Im> f149406a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static Map<String, C21139xm> f149407b = new HashMap();

    /* JADX INFO: renamed from: c */
    private static final Object f149408c = new Object();

    /* JADX INFO: renamed from: d */
    private static final Object f149409d = new Object();

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f149410e = 0;

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C20066Im m133544a() {
        return C20066Im.m130544g();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C21139xm m133545a(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return C21139xm.m133394g();
        }
        C21139xm c21139xm = f149407b.get(str);
        if (c21139xm == null) {
            synchronized (f149409d) {
                try {
                    c21139xm = f149407b.get(str);
                    if (c21139xm == null) {
                        c21139xm = new C21139xm(str);
                        f149407b.put(str, c21139xm);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c21139xm;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C20066Im m133546b(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return C20066Im.m130544g();
        }
        C20066Im c20066Im = f149406a.get(str);
        if (c20066Im == null) {
            synchronized (f149408c) {
                try {
                    c20066Im = f149406a.get(str);
                    if (c20066Im == null) {
                        c20066Im = new C20066Im(str);
                        f149406a.put(str, c20066Im);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c20066Im;
    }
}
