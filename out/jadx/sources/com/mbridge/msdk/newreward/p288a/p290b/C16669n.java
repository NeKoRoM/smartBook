package com.mbridge.msdk.newreward.p288a.p290b;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16712q;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16709n;
import com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x;
import com.mbridge.msdk.newreward.p288a.C16673e;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C16669n implements InterfaceC16656a {

    /* JADX INFO: renamed from: a */
    private C16727c f124340a;

    /* JADX INFO: renamed from: b */
    private C16673e f124341b;

    /* JADX INFO: renamed from: c */
    private int f124342c = 0;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.n$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124346a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124346a = iArr;
            try {
                iArr[EnumC16730f.REPORT_DOWNLOAD_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124346a[EnumC16730f.REPORT_DOWNLOAD_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m113621a(EnumC16730f enumC16730f, int i3, C16685a c16685a, MBridgeError mBridgeError) {
        C16727c c16727c = this.f124340a;
        if (c16727c == null || this.f124341b == null) {
            return;
        }
        try {
            Map mapM113995a = c16727c.m113995a("resource_type", 4, "scenes", 1, "url", c16685a.m113843d().mo113972j(), "resumed_breakpoint", "2", CampaignEx.JSON_KEY_READY_RATE, 100, "mraid_type", Integer.valueOf(c16685a.m113849j() ? 1 : 0));
            int i4 = AnonymousClass2.f124346a[enumC16730f.ordinal()];
            if (i4 == 1) {
                mapM113995a.put("cache", Integer.valueOf(this.f124342c));
                this.f124340a.m114000a(this.f124341b, enumC16730f, mapM113995a);
            } else if (i4 == 2 && this.f124342c == 2) {
                mapM113995a.put("result", Integer.valueOf(i3));
                if (i3 != 1 && mBridgeError != null) {
                    mapM113995a.put("reason", mBridgeError.getErrorMessage());
                }
                this.f124340a.m114000a(this.f124341b, enumC16730f, mapM113995a);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16656a
    /* JADX INFO: renamed from: a */
    public final void mo113592a(Object obj, final InterfaceC16657b interfaceC16657b) throws IOException {
        C16685a c16685a = (C16685a) obj;
        final C16709n c16709nM113843d = c16685a.m113843d();
        if (c16685a.m113848i().m113859H() != null) {
            if (c16685a.m113848i().m113859H().containsKey("command_manager")) {
                this.f124340a = (C16727c) c16685a.m113848i().m113859H().get("command_manager");
            }
            if (c16685a.m113848i().m113859H().containsKey("adapter_model")) {
                this.f124341b = (C16673e) c16685a.m113848i().m113859H().get("adapter_model");
            }
        }
        if (c16709nM113843d == null) {
            interfaceC16657b.reqSuccessful(c16685a);
            return;
        }
        if (c16709nM113843d.m113963f() == 1) {
            this.f124342c = 1;
        } else {
            this.f124342c = 2;
        }
        m113621a(EnumC16730f.REPORT_DOWNLOAD_START, 0, c16685a, null);
        c16709nM113843d.mo113973l().mo113977a(0, new InterfaceC16719x() { // from class: com.mbridge.msdk.newreward.a.b.n.1
            /* JADX INFO: renamed from: a */
            private void m113622a(C16686b c16686b, InterfaceC16657b interfaceC16657b2, C16685a c16685a2, MBridgeError mBridgeError) {
                if (c16686b.m113918y()) {
                    try {
                        interfaceC16657b2.reqSuccessful(c16685a2);
                        return;
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112968b("ReqVideoService", "doReq: ", e3);
                            return;
                        }
                        return;
                    }
                }
                try {
                    if (c16709nM113843d.mo113961d()) {
                        return;
                    }
                    interfaceC16657b2.reqFailed(C16308a.m111938a(mBridgeError.getErrorCode(), 880004, mBridgeError.getErrorMessage()));
                } catch (Exception e4) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112968b("ReqVideoService", "doReq: ", e4);
                    }
                }
            }

            @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
            /* JADX INFO: renamed from: a */
            public final void mo113601a(C16686b c16686b, C16685a c16685a2, AbstractC16712q abstractC16712q) {
            }

            @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
            /* JADX INFO: renamed from: a */
            public final void mo113602a(C16686b c16686b, C16685a c16685a2, AbstractC16712q abstractC16712q, MBridgeError mBridgeError) {
                C16669n.this.m113621a(EnumC16730f.REPORT_DOWNLOAD_END, 3, c16685a2, mBridgeError);
                m113622a(c16686b, interfaceC16657b, c16685a2, mBridgeError);
            }

            @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
            /* JADX INFO: renamed from: b */
            public final void mo113603b(C16686b c16686b, C16685a c16685a2, AbstractC16712q abstractC16712q) {
                C16669n.this.m113621a(EnumC16730f.REPORT_DOWNLOAD_END, 1, c16685a2, null);
                try {
                    if (c16686b.m113918y()) {
                        interfaceC16657b.reqSuccessful(c16685a2);
                    }
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112968b("ReqVideoService", "doReq: ", e3);
                    }
                }
            }

            @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
            /* JADX INFO: renamed from: b */
            public final void mo113604b(C16686b c16686b, C16685a c16685a2, AbstractC16712q abstractC16712q, MBridgeError mBridgeError) {
                C16669n.this.m113621a(EnumC16730f.REPORT_DOWNLOAD_END, 2, c16685a2, mBridgeError);
                m113622a(c16686b, interfaceC16657b, c16685a2, mBridgeError);
            }
        });
    }
}
