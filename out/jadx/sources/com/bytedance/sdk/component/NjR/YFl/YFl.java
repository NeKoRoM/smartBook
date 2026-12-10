package com.bytedance.sdk.component.NjR.YFl;

/* JADX INFO: loaded from: classes5.dex */
public class YFl {

    /* JADX INFO: renamed from: Sg */
    private static volatile YFl f63935Sg;
    private volatile InterfaceC5933Sg YFl;

    private YFl() {
    }

    public static YFl YFl() {
        if (f63935Sg == null) {
            synchronized (YFl.class) {
                try {
                    if (f63935Sg == null) {
                        f63935Sg = new YFl();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f63935Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public InterfaceC5933Sg m56789Sg() {
        return this.YFl;
    }

    public void YFl(InterfaceC5933Sg interfaceC5933Sg) {
        this.YFl = interfaceC5933Sg;
    }
}
