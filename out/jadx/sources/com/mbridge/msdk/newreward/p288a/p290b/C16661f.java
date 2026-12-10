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
import com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16699d;
import com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16712q;
import com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x;
import com.mbridge.msdk.newreward.p288a.C16673e;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C16661f implements InterfaceC16656a {

    /* JADX INFO: renamed from: a */
    private C16727c f124302a;

    /* JADX INFO: renamed from: b */
    private C16673e f124303b;

    /* JADX INFO: renamed from: c */
    private int f124304c = 0;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.f$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124308a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124308a = iArr;
            try {
                iArr[EnumC16730f.REPORT_DOWNLOAD_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124308a[EnumC16730f.REPORT_DOWNLOAD_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m113611a(EnumC16730f enumC16730f, int i3, C16685a c16685a, MBridgeError mBridgeError) {
        if (this.f124302a == null || this.f124303b == null) {
            return;
        }
        try {
            Map mapM113995a = this.f124302a.m113995a("resource_type", 3, "scenes", 1, "url", c16685a.m113845f().mo113972j(), CampaignEx.JSON_KEY_READY_RATE, 100, "mraid_type", Integer.valueOf(c16685a.m113849j() ? 1 : 0));
            int i4 = AnonymousClass2.f124308a[enumC16730f.ordinal()];
            if (i4 == 1) {
                mapM113995a.put("cache", Integer.valueOf(this.f124304c));
                this.f124302a.m114000a(this.f124303b, enumC16730f, mapM113995a);
            } else if (i4 == 2 && this.f124304c == 2) {
                mapM113995a.put("result", Integer.valueOf(i3));
                if (i3 != 1 && mBridgeError != null) {
                    mapM113995a.put("reason", mBridgeError.getErrorMessage());
                }
                this.f124302a.m114000a(this.f124303b, enumC16730f, mapM113995a);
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
        final AbstractC16699d<?> abstractC16699dM113845f = c16685a.m113845f();
        if (c16685a.m113848i().m113859H() != null) {
            if (c16685a.m113848i().m113859H().containsKey("command_manager")) {
                this.f124302a = (C16727c) c16685a.m113848i().m113859H().get("command_manager");
            }
            if (c16685a.m113848i().m113859H().containsKey("adapter_model")) {
                this.f124303b = (C16673e) c16685a.m113848i().m113859H().get("adapter_model");
            }
        }
        if (abstractC16699dM113845f == null) {
            interfaceC16657b.reqSuccessful(c16685a);
            return;
        }
        if (abstractC16699dM113845f.m113963f() == 1) {
            this.f124304c = 1;
        } else {
            this.f124304c = 2;
        }
        m113611a(EnumC16730f.REPORT_DOWNLOAD_START, 0, c16685a, null);
        abstractC16699dM113845f.mo113973l().mo113977a(0, new InterfaceC16719x() { // from class: com.mbridge.msdk.newreward.a.b.f.1
            /* JADX INFO: renamed from: a */
            private void m113612a(C16686b c16686b, InterfaceC16657b interfaceC16657b2, C16685a c16685a2, MBridgeError mBridgeError, String str) {
                if (c16686b.m113918y()) {
                    try {
                        interfaceC16657b2.reqSuccessful(c16685a2);
                        return;
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112968b("ReqEcService", "doReq: ", e3);
                            return;
                        }
                        return;
                    }
                }
                try {
                    if (abstractC16699dM113845f.mo113961d()) {
                        return;
                    }
                    interfaceC16657b2.reqFailed(C16308a.m111938a(mBridgeError.getErrorCode(), 880007, str + mBridgeError.getErrorMessage()));
                } catch (Exception e4) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112968b("ReqEcService", "doReq: ", e4);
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
                C16661f.this.m113611a(EnumC16730f.REPORT_DOWNLOAD_END, 3, c16685a2, mBridgeError);
                m113612a(c16686b, interfaceC16657b, c16685a2, mBridgeError, "errorCode: 3202 errorMessage: ");
            }

            @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
            /* JADX INFO: renamed from: b */
            public final void mo113603b(C16686b c16686b, C16685a c16685a2, AbstractC16712q abstractC16712q) {
                C16661f.this.m113611a(EnumC16730f.REPORT_DOWNLOAD_END, 1, c16685a2, null);
                if (abstractC16699dM113845f.mo113961d()) {
                    interfaceC16657b.reqSuccessful(c16685a2);
                }
            }

            @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
            /* JADX INFO: renamed from: b */
            public final void mo113604b(C16686b c16686b, C16685a c16685a2, AbstractC16712q abstractC16712q, MBridgeError mBridgeError) {
                C16661f.this.m113611a(EnumC16730f.REPORT_DOWNLOAD_END, 2, c16685a2, mBridgeError);
                m113612a(c16686b, interfaceC16657b, c16685a2, mBridgeError, "errorCode: 3401 errorMessage: ");
            }
        });
    }
}
