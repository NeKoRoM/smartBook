package com.bytedance.sdk.component.p129vc.YFl.p135tN;

import com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN;
import com.bytedance.sdk.component.p129vc.YFl.qsH;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.tN.Sg */
/* JADX INFO: loaded from: classes5.dex */
public class C6172Sg {
    public static void YFl(AtomicLong atomicLong, int i3) {
        InterfaceC6178wN interfaceC6178wNRkt = qsH.DSW().rkt();
        if (interfaceC6178wNRkt == null || !interfaceC6178wNRkt.DSW() || atomicLong == null) {
            return;
        }
        atomicLong.getAndAdd(i3);
    }
}
