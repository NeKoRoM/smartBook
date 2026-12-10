package com.bytedance.adsdk.YFl;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes8.dex */
public class DSW {
    public static InterfaceC5829wN YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.hashCode();
        switch (str) {
            case "find":
                return new C5827tN();
            case "exist":
                return new C5796Sg();
            case "translate":
                return new C5828vc();
            case "isDigit":
                return new AlY();
            default:
                return null;
        }
    }

    public static Object YFl(com.bytedance.adsdk.YFl.p093Sg.YFl.YFl yFl) {
        InterfaceC5829wN interfaceC5829wNYFl;
        if (yFl == null || (interfaceC5829wNYFl = YFl(yFl.YFl())) == null) {
            return null;
        }
        return interfaceC5829wNYFl.YFl(null, yFl.m56453Sg());
    }
}
