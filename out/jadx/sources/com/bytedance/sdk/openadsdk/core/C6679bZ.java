package com.bytedance.sdk.openadsdk.core;

import androidx.annotation.MainThread;
import com.bytedance.sdk.openadsdk.YFl.AlY.InterfaceC6293Sg;
import com.bytedance.sdk.openadsdk.YFl.p154tN.InterfaceC6314Sg;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.bZ */
/* JADX INFO: loaded from: classes12.dex */
public class C6679bZ {
    private static C6679bZ YFl;
    private com.bytedance.sdk.openadsdk.YFl.p155wN.YFl AlY;

    /* JADX INFO: renamed from: Sg */
    private com.bytedance.sdk.openadsdk.core.model.YFl f66466Sg;

    /* JADX INFO: renamed from: tN */
    private com.bytedance.sdk.openadsdk.core.model.Wwa f66467tN;

    /* JADX INFO: renamed from: vc */
    private InterfaceC6293Sg f66468vc;

    /* JADX INFO: renamed from: wN */
    private InterfaceC6314Sg f66469wN;

    private C6679bZ() {
    }

    @MainThread
    public static C6679bZ YFl() {
        if (YFl == null) {
            YFl = new C6679bZ();
        }
        return YFl;
    }

    public InterfaceC6314Sg AlY() {
        return this.f66469wN;
    }

    public com.bytedance.sdk.openadsdk.core.model.YFl DSW() {
        return this.f66466Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public com.bytedance.sdk.openadsdk.core.model.Wwa m59084Sg() {
        return this.f66467tN;
    }

    public void YFl(InterfaceC6293Sg interfaceC6293Sg) {
        this.f66468vc = interfaceC6293Sg;
    }

    public void YFl(InterfaceC6314Sg interfaceC6314Sg) {
        this.f66469wN = interfaceC6314Sg;
    }

    public void YFl(com.bytedance.sdk.openadsdk.YFl.p155wN.YFl yFl) {
        this.AlY = yFl;
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        this.f66467tN = wwa;
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.model.YFl yFl) {
        this.f66466Sg = yFl;
    }

    /* JADX INFO: renamed from: tN */
    public com.bytedance.sdk.openadsdk.YFl.p155wN.YFl m59085tN() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: vc */
    public void m59086vc() {
        this.f66467tN = null;
        this.f66466Sg = null;
        this.AlY = null;
        this.f66469wN = null;
        this.f66468vc = null;
    }

    /* JADX INFO: renamed from: wN */
    public InterfaceC6293Sg m59087wN() {
        return this.f66468vc;
    }
}
