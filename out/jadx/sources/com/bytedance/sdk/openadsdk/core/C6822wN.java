package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.wN */
/* JADX INFO: loaded from: classes6.dex */
public class C6822wN extends C6821vc {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile C6822wN YFl;

    private C6822wN(Context context) {
        super(context);
    }

    public static C6822wN YFl(Context context) {
        if (YFl == null) {
            synchronized (C6822wN.class) {
                try {
                    if (YFl == null) {
                        YFl = new C6822wN(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.C6821vc
    public /* bridge */ /* synthetic */ C6821vc.tN YFl() {
        return super.YFl();
    }
}
