package com.bytedance.sdk.component.p129vc.YFl.p136vc;

import com.bytedance.sdk.component.p129vc.YFl.qsH;

/* JADX INFO: loaded from: classes11.dex */
public class YFl {
    private static volatile InterfaceC6174Sg YFl;

    public static InterfaceC6174Sg YFl() {
        if (YFl == null) {
            synchronized (InterfaceC6174Sg.class) {
                try {
                    if (YFl == null) {
                        YFl = new C6175tN(qsH.DSW().m57661vc(), new C6176vc(qsH.DSW().m57661vc()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }
}
