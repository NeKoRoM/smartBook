package com.mbridge.msdk.newreward.p288a.p290b;

import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16712q;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16708m;
import com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x;
import java.io.IOException;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.k */
/* JADX INFO: loaded from: classes13.dex */
public final class C16666k implements InterfaceC16656a {
    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16656a
    /* JADX INFO: renamed from: a */
    public final void mo113592a(Object obj, final InterfaceC16657b interfaceC16657b) throws IOException {
        C16685a c16685a = (C16685a) obj;
        C16708m c16708mM113834a = c16685a.m113834a();
        if (c16685a.m113847h() != null && c16685a.m113847h().isDynamicView()) {
            if (interfaceC16657b != null) {
                interfaceC16657b.reqSuccessful(c16685a);
            }
        } else if (c16708mM113834a != null) {
            c16708mM113834a.mo113973l().mo113977a(0, new InterfaceC16719x() { // from class: com.mbridge.msdk.newreward.a.b.k.1
                @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
                /* JADX INFO: renamed from: a */
                public final void mo113601a(C16686b c16686b, C16685a c16685a2, AbstractC16712q abstractC16712q) {
                }

                @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
                /* JADX INFO: renamed from: a */
                public final void mo113602a(C16686b c16686b, C16685a c16685a2, AbstractC16712q abstractC16712q, MBridgeError mBridgeError) {
                    if (c16686b.m113918y()) {
                        interfaceC16657b.reqSuccessful(c16685a2);
                    }
                }

                @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
                /* JADX INFO: renamed from: b */
                public final void mo113603b(C16686b c16686b, C16685a c16685a2, AbstractC16712q abstractC16712q) {
                    if (c16686b.m113918y()) {
                        interfaceC16657b.reqSuccessful(c16685a2);
                    }
                }

                @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
                /* JADX INFO: renamed from: b */
                public final void mo113604b(C16686b c16686b, C16685a c16685a2, AbstractC16712q abstractC16712q, MBridgeError mBridgeError) {
                    if (c16686b.m113918y()) {
                        interfaceC16657b.reqSuccessful(c16685a2);
                    }
                }
            });
        } else if (interfaceC16657b != null) {
            interfaceC16657b.reqSuccessful(c16685a);
        }
    }
}
