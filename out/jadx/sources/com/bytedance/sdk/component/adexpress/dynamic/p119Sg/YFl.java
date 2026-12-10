package com.bytedance.sdk.component.adexpress.dynamic.p119Sg;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW;

/* JADX INFO: loaded from: classes.dex */
public class YFl {
    public static int YFl(DSW dsw) {
        if (dsw == null) {
            return 0;
        }
        String strM57113lu = dsw.m57113lu();
        String strM57103bZ = dsw.m57103bZ();
        if (TextUtils.isEmpty(strM57103bZ) || TextUtils.isEmpty(strM57113lu) || !strM57103bZ.equals("creative")) {
            return 0;
        }
        if (strM57113lu.equals("shake")) {
            return 2;
        }
        if (strM57113lu.equals("twist")) {
            return 3;
        }
        return strM57113lu.equals("slide") ? 1 : 0;
    }
}
