package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.common.Sg */
/* JADX INFO: loaded from: classes12.dex */
public class C6450Sg extends C6453eT {
    public C6450Sg(@NonNull Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.common.C6453eT
    public void YFl() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.Sg.1
            @Override // java.lang.Runnable
            public void run() {
                C6450Sg c6450Sg = C6450Sg.this;
                if (c6450Sg.YFl != null) {
                    c6450Sg.setVisibility(0);
                }
            }
        });
    }

    public void YFl(Wwa wwa, String str, int i3, String str2, long j3, boolean z2, int i4, long j4) {
        if (getVisibility() != 8) {
            C6247tN.YFl(wwa, str, i3, str2, SystemClock.elapsedRealtime() - j3, z2, i4, j4);
            super.m58262Sg();
        }
    }
}
