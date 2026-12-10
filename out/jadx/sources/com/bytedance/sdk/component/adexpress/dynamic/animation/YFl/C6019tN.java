package com.bytedance.sdk.component.adexpress.dynamic.animation.YFl;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.tN */
/* JADX INFO: loaded from: classes2.dex */
public class C6019tN {
    private static volatile C6019tN YFl;

    private C6019tN() {
    }

    public static C6019tN YFl() {
        if (YFl == null) {
            synchronized (C6019tN.class) {
                try {
                    if (YFl == null) {
                        YFl = new C6019tN();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    public AlY YFl(View view, com.bytedance.sdk.component.adexpress.dynamic.AlY.YFl yFl) {
        if (yFl == null) {
            return null;
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).setClipChildren(false);
        }
        if (view.getParent().getParent() != null) {
            ((ViewGroup) view.getParent().getParent()).setClipChildren(false);
        }
        if ("scale".equals(yFl.NjR())) {
            return new C6017eT(view, yFl);
        }
        if ("translate".equals(yFl.NjR())) {
            return new C6014EH(view, yFl);
        }
        if ("ripple".equals(yFl.NjR())) {
            return new qsH(view, yFl);
        }
        if ("marquee".equals(yFl.NjR())) {
            return new DSW(view, yFl);
        }
        if ("waggle".equals(yFl.NjR())) {
            return new rkt(view, yFl);
        }
        if ("shine".equals(yFl.NjR())) {
            return new YoT(view, yFl);
        }
        if ("swing".equals(yFl.NjR())) {
            return new pDU(view, yFl);
        }
        if ("fade".equals(yFl.NjR())) {
            return new YFl(view, yFl);
        }
        if ("rubIn".equals(yFl.NjR())) {
            return new C6018nc(view, yFl);
        }
        if ("rotate".equals(yFl.NjR())) {
            return new NjR(view, yFl);
        }
        if ("cutIn".equals(yFl.NjR())) {
            return new C6020vc(view, yFl);
        }
        if ("stretch".equals(yFl.NjR())) {
            return new C6015GA(view, yFl);
        }
        if ("bounce".equals(yFl.NjR())) {
            return new C6021wN(view, yFl);
        }
        return null;
    }
}
