package com.bytedance.sdk.openadsdk.p188tN;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AlY.YFl;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.InterfaceC6741qO;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.tN.Sg */
/* JADX INFO: loaded from: classes10.dex */
public class C6938Sg {
    private static volatile C6938Sg YFl;

    /* JADX INFO: renamed from: Sg */
    private final InterfaceC6741qO<YFl> f67397Sg = C6707lG.m59192tN();

    private C6938Sg() {
    }

    public static C6938Sg YFl() {
        if (YFl == null) {
            synchronized (C6938Sg.class) {
                try {
                    if (YFl == null) {
                        YFl = new C6938Sg();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    public void YFl(@NonNull String str, List<FilterWord> list, String str2) {
        YFl(str, list, null, null, str2);
    }

    public void YFl(@NonNull String str, List<FilterWord> list, String str2, String str3, String str4) {
        this.f67397Sg.YFl(str, list, str2, str3, str4);
    }
}
