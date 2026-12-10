package com.bytedance.sdk.component.p129vc.YFl.YFl.YFl;

import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.YFl.YFl.vc */
/* JADX INFO: loaded from: classes7.dex */
public class C6166vc {
    /* JADX INFO: renamed from: Sg */
    public static String m57644Sg(String str) {
        return TextUtils.isEmpty(str) ? "" : new String(Base64.decode(str, 10));
    }

    public static String YFl(String str) {
        return TextUtils.isEmpty(str) ? "" : Base64.encodeToString(str.getBytes(), 10);
    }
}
