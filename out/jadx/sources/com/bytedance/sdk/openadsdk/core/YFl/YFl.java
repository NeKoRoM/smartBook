package com.bytedance.sdk.openadsdk.core.YFl;

import com.bytedance.sdk.openadsdk.core.InterfaceC6741qO;
import com.bytedance.sdk.openadsdk.core.model.C6712Sg;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: loaded from: classes4.dex */
public class YFl implements InterfaceC6741qO.YFl {
    private final InterfaceC6741qO.YFl YFl;

    public YFl(InterfaceC6741qO.YFl yFl) {
        this.YFl = yFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
    public void YFl(final int i3, final String str) {
        if (this.YFl != null) {
            if (C6979mn.m60185wN()) {
                this.YFl.YFl(i3, str);
            } else {
                C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.YFl.YFl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        YFl.this.YFl.YFl(i3, str);
                    }
                });
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
    public void YFl(final com.bytedance.sdk.openadsdk.core.model.YFl yFl, final C6712Sg c6712Sg) {
        if (this.YFl != null) {
            if (C6979mn.m60185wN()) {
                this.YFl.YFl(yFl, c6712Sg);
            } else {
                C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.YFl.YFl.2
                    @Override // java.lang.Runnable
                    public void run() {
                        YFl.this.YFl.YFl(yFl, c6712Sg);
                    }
                });
            }
        }
    }
}
