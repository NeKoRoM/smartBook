package com.bytedance.sdk.component.p138wN.p140tN.p143tN;

import java.io.Closeable;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.tN.Sg */
/* JADX INFO: loaded from: classes12.dex */
public class C6215Sg {
    public static void YFl(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception unused) {
            }
        }
    }
}
