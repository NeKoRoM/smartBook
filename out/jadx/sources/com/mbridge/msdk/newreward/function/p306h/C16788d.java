package com.mbridge.msdk.newreward.function.p306h;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.SameMD5;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.h.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C16788d {
    /* JADX INFO: renamed from: a */
    public static String m114224a(String str) {
        if (TextUtils.isEmpty(str)) {
            return SameMD5.getMD5(C16494ak.m113061d());
        }
        try {
            String[] strArrSplit = str.split("_");
            String str2 = (strArrSplit == null || strArrSplit.length < 3) ? "" : strArrSplit[2];
            return TextUtils.isEmpty(str2) ? SameMD5.getMD5(C16494ak.m113061d()) : str2;
        } catch (Exception unused) {
            return SameMD5.getMD5(C16494ak.m113061d());
        }
    }
}
