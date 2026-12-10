package com.mbridge.msdk.tracker.network.toolbox;

import android.text.TextUtils;
import com.mbridge.msdk.tracker.network.AbstractC17179u;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.toolbox.d */
/* JADX INFO: loaded from: classes11.dex */
public final class C17168d {
    /* JADX INFO: renamed from: a */
    public static String m114735a(String str, AbstractC17179u<?> abstractC17179u) {
        if (TextUtils.isEmpty(str) || abstractC17179u == null) {
            return "";
        }
        byte[] bArrM114782p = abstractC17179u.m114782p();
        if (bArrM114782p == null || bArrM114782p.length == 0) {
            return str;
        }
        if (str.endsWith("?")) {
            return str + new String(bArrM114782p);
        }
        return str + "?" + new String(bArrM114782p);
    }
}
