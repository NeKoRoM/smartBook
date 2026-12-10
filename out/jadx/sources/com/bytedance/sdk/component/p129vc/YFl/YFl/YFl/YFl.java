package com.bytedance.sdk.component.p129vc.YFl.YFl.YFl;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class YFl extends C6160Sg {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile YFl YFl;

    private YFl(Context context) {
        super(context);
    }

    public static YFl YFl(Context context) {
        if (YFl == null) {
            synchronized (YFl.class) {
                try {
                    if (YFl == null) {
                        YFl = new YFl(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.C6160Sg
    public /* bridge */ /* synthetic */ C6160Sg.Sg YFl() {
        return super.YFl();
    }
}
