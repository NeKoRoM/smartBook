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

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C16660e implements InterfaceC16656a {

    /* JADX INFO: renamed from: a */
    private C16727c f124295a;

    /* JADX INFO: renamed from: b */
    private C16673e f124296b;

    /* JADX INFO: renamed from: c */
    private int f124297c = 0;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.e$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124301a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124301a = iArr;
            try {
                iArr[EnumC16730f.REPORT_DOWNLOAD_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124301a[EnumC16730f.REPORT_DOWNLOAD_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m113607a(EnumC16730f enumC16730f, int i3, C16685a c16685a, MBridgeError mBridgeError) {
        C16727c c16727c = this.f124295a;
        if (c16727c == null || this.f124296b == null) {
            return;
        }
        try {
            Map mapM113995a = c16727c.m113995a("resource_type", 2, "scenes", 1, "url", c16685a.m113841c().mo113972j(), "resumed_breakpoint", "2", CampaignEx.JSON_KEY_READY_RATE, 100, "mraid_type", Integer.valueOf(c16685a.m113849j() ? 1 : 0));
            int i4 = AnonymousClass2.f124301a[enumC16730f.ordinal()];
            if (i4 == 1) {
                mapM113995a.put("cache", Integer.valueOf(this.f124297c));
                this.f124295a.m114000a(this.f124296b, enumC16730f, mapM113995a);
            } else if (i4 == 2 && this.f124297c == 2) {
                mapM113995a.put("result", Integer.valueOf(i3));
                if (i3 != 1 && mBridgeError != null) {
                    mapM113995a.put("reason", mBridgeError.getErrorMessage());
                }
                this.f124295a.m114000a(this.f124296b, enumC16730f, mapM113995a);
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
        final AbstractC16699d<?> abstractC16699dM113841c = c16685a.m113841c();
        if (c16685a.m113848i().m113859H() != null) {
            if (c16685a.m113848i().m113859H().containsKey("command_manager")) {
                this.f124295a = (C16727c) c16685a.m113848i().m113859H().get("command_manager");
            }
            if (c16685a.m113848i().m113859H().containsKey("adapter_model")) {
                this.f124296b = (C16673e) c16685a.m113848i().m113859H().get("adapter_model");
            }
        }
        if (abstractC16699dM113841c == null) {
            interfaceC16657b.reqSuccessful(c16685a);
            return;
        }
        if (abstractC16699dM113841c.m113963f() == 1) {
            this.f124297c = 1;
        } else {
            this.f124297c = 2;
        }
        m113607a(EnumC16730f.REPORT_DOWNLOAD_START, 0, c16685a, null);
        abstractC16699dM113841c.mo113973l().mo113977a(0, new InterfaceC16719x() { // from class: com.mbridge.msdk.newreward.a.b.e.1
            /* JADX INFO: renamed from: a */
            private void m113609a(C16686b c16686b, InterfaceC16657b interfaceC16657b2, C16685a c16685a2, MBridgeError mBridgeError, String str) {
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
                    if (abstractC16699dM113841c.mo113961d()) {
                        return;
                    }
                    interfaceC16657b2.reqFailed(C16308a.m111938a(mBridgeError.getErrorCode(), 880006, str + mBridgeError.getErrorMessage()));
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
                C16660e.this.m113607a(EnumC16730f.REPORT_DOWNLOAD_END, 3, c16685a2, mBridgeError);
                m113609a(c16686b, interfaceC16657b, c16685a2, mBridgeError, "errorCode: 3202 errorMessage: ");
            }

            @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
            /* JADX INFO: renamed from: b */
            public final void mo113603b(C16686b c16686b, C16685a c16685a2, AbstractC16712q abstractC16712q) {
                if (c16686b.m113918y()) {
                    interfaceC16657b.reqSuccessful(c16685a2);
                }
                if (C16660e.this.f124295a != null && c16685a2 != null && c16685a2.m113841c() != null) {
                    if (c16685a2.m113841c().mo113965g()) {
                        return;
                    } else {
                        C16660e.this.f124295a.m114019i(C16660e.this.f124295a.m113995a("web_resource_action", 1, "parent_temple", null, "adapter_model", C16660e.this.f124296b, CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, C16660e.this.f124296b.m113662G(), "bridge_ids", c16685a2.m113846g()), EnumC16730f.SHOW_OR_PRELOAD_WEB_TEMPLATE);
                    }
                }
                C16660e.this.m113607a(EnumC16730f.REPORT_DOWNLOAD_END, 1, c16685a2, null);
            }

            @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
            /* JADX INFO: renamed from: b */
            public final void mo113604b(C16686b c16686b, C16685a c16685a2, AbstractC16712q abstractC16712q, MBridgeError mBridgeError) {
                C16660e.this.m113607a(EnumC16730f.REPORT_DOWNLOAD_END, 2, c16685a2, mBridgeError);
                m113609a(c16686b, interfaceC16657b, c16685a2, mBridgeError, "errorCode: 3401 errorMessage: ");
            }
        });
    }
}
