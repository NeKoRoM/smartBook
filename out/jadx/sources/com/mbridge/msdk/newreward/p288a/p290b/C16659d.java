package com.mbridge.msdk.newreward.p288a.p290b;

import com.mbridge.msdk.MBridgeConstans;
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

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C16659d implements InterfaceC16656a {

    /* JADX INFO: renamed from: a */
    private C16727c f124288a;

    /* JADX INFO: renamed from: b */
    private C16673e f124289b;

    /* JADX INFO: renamed from: c */
    private int f124290c = 0;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.d$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124294a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124294a = iArr;
            try {
                iArr[EnumC16730f.REPORT_DOWNLOAD_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124294a[EnumC16730f.REPORT_DOWNLOAD_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m113599a(EnumC16730f enumC16730f, C16686b c16686b, int i3, String str) {
        C16727c c16727c = this.f124288a;
        if (c16727c == null || this.f124289b == null) {
            return;
        }
        try {
            Map mapM113995a = c16727c.m113995a("resource_type", 1, "url", c16686b.m113916w().mo113972j());
            int i4 = AnonymousClass2.f124294a[enumC16730f.ordinal()];
            if (i4 == 1) {
                mapM113995a.put("cache", Integer.valueOf(this.f124290c));
                this.f124288a.m114000a(this.f124289b, enumC16730f, mapM113995a);
            } else if (i4 == 2 && this.f124290c == 2) {
                mapM113995a.put("result", Integer.valueOf(i3));
                if (i3 != 1) {
                    mapM113995a.put("reason", str);
                }
                this.f124288a.m114000a(this.f124289b, enumC16730f, mapM113995a);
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
        C16686b c16686b = (C16686b) obj;
        final AbstractC16699d<?> abstractC16699dM113916w = c16686b.m113916w();
        if (c16686b.m113859H() != null) {
            if (c16686b.m113859H().containsKey("command_manager")) {
                this.f124288a = (C16727c) c16686b.m113859H().get("command_manager");
            }
            if (c16686b.m113859H().containsKey("adapter_model")) {
                this.f124289b = (C16673e) c16686b.m113859H().get("adapter_model");
            }
        }
        if (abstractC16699dM113916w == null) {
            interfaceC16657b.reqSuccessful(c16686b);
            return;
        }
        if (abstractC16699dM113916w.m113963f() == 1) {
            this.f124290c = 1;
        } else {
            this.f124290c = 2;
        }
        m113599a(EnumC16730f.REPORT_DOWNLOAD_START, c16686b, 0, "");
        abstractC16699dM113916w.mo113973l().mo113977a(0, new InterfaceC16719x() { // from class: com.mbridge.msdk.newreward.a.b.d.1
            /* JADX INFO: renamed from: a */
            private void m113600a(C16686b c16686b2, InterfaceC16657b interfaceC16657b2, MBridgeError mBridgeError, String str) {
                int errorCode;
                String errorMessage;
                if (c16686b2.m113918y()) {
                    try {
                        interfaceC16657b2.reqSuccessful(c16686b2);
                        return;
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112968b("ReqDownBigTempleService", "doReq: ", e3);
                            return;
                        }
                        return;
                    }
                }
                if (mBridgeError != null) {
                    try {
                        errorCode = mBridgeError.getErrorCode();
                        errorMessage = mBridgeError.getErrorMessage();
                    } catch (Exception e4) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112968b("ReqDownBigTempleService", "doReq: ", e4);
                            return;
                        }
                        return;
                    }
                } else {
                    errorMessage = "big temp load fail ";
                    errorCode = -1;
                }
                if (abstractC16699dM113916w.mo113961d()) {
                    return;
                }
                interfaceC16657b2.reqFailed(C16308a.m111938a(errorCode, 880005, str + errorMessage));
            }

            @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
            /* JADX INFO: renamed from: a */
            public final void mo113601a(C16686b c16686b2, C16685a c16685a, AbstractC16712q abstractC16712q) {
            }

            @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
            /* JADX INFO: renamed from: a */
            public final void mo113602a(C16686b c16686b2, C16685a c16685a, AbstractC16712q abstractC16712q, MBridgeError mBridgeError) {
                C16659d.this.m113599a(EnumC16730f.REPORT_DOWNLOAD_END, c16686b2, 3, mBridgeError != null ? mBridgeError.getErrorMessage() : "");
                m113600a(c16686b2, interfaceC16657b, mBridgeError, "errorCode: 3203 errorMessage:");
            }

            @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
            /* JADX INFO: renamed from: b */
            public final void mo113603b(C16686b c16686b2, C16685a c16685a, AbstractC16712q abstractC16712q) {
                if (c16686b2.m113918y()) {
                    interfaceC16657b.reqSuccessful(c16686b2);
                }
                C16659d.this.m113599a(EnumC16730f.REPORT_DOWNLOAD_END, c16686b2, 1, "");
            }

            @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
            /* JADX INFO: renamed from: b */
            public final void mo113604b(C16686b c16686b2, C16685a c16685a, AbstractC16712q abstractC16712q, MBridgeError mBridgeError) {
                C16659d.this.m113599a(EnumC16730f.REPORT_DOWNLOAD_END, c16686b2, 2, mBridgeError != null ? mBridgeError.getErrorMessage() : "");
                m113600a(c16686b2, interfaceC16657b, mBridgeError, "errorCode: 3401 errorMessage: ");
            }
        });
    }
}
