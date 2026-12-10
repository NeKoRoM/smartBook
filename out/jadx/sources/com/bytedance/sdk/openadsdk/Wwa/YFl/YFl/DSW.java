package com.bytedance.sdk.openadsdk.Wwa.YFl.YFl;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.utils.Sco;

/* JADX INFO: loaded from: classes7.dex */
public class DSW {
    public static InterfaceC6291vc YFl(Context context, Wwa wwa, String str) {
        if (C6290tN.YFl()) {
            return new C6292wN(context, wwa, str);
        }
        return Sco.qsH(context) ? new AlY(context, wwa, str) : new YFl(context, wwa, str);
    }
}
