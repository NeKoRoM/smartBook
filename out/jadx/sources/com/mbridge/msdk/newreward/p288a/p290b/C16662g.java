package com.mbridge.msdk.newreward.p288a.p290b;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16712q;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16703h;
import com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x;
import com.mbridge.msdk.newreward.p288a.C16673e;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C16662g implements InterfaceC16656a {

    /* JADX INFO: renamed from: a */
    private C16727c f124309a;

    /* JADX INFO: renamed from: b */
    private C16673e f124310b;

    /* JADX INFO: renamed from: c */
    private int f124311c = 0;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.g$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes9.dex */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124314a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124314a = iArr;
            try {
                iArr[EnumC16730f.REPORT_DOWNLOAD_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124314a[EnumC16730f.REPORT_DOWNLOAD_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m113614a(EnumC16730f enumC16730f, int i3, C16685a c16685a, MBridgeError mBridgeError) {
        C16727c c16727c = this.f124309a;
        if (c16727c == null || this.f124310b == null) {
            return;
        }
        try {
            Map mapM113995a = c16727c.m113995a("resource_type", 6, "scenes", 1, "url", c16685a.m113838b().mo113972j(), "mraid_type", Integer.valueOf(c16685a.m113849j() ? 1 : 0));
            int i4 = AnonymousClass2.f124314a[enumC16730f.ordinal()];
            if (i4 == 1) {
                mapM113995a.put("cache", Integer.valueOf(this.f124311c));
                this.f124309a.m114000a(this.f124310b, enumC16730f, mapM113995a);
            } else if (i4 == 2 && this.f124311c == 2) {
                mapM113995a.put("result", Integer.valueOf(i3));
                if (i3 != 1 && mBridgeError != null) {
                    mapM113995a.put("reason", mBridgeError.getErrorMessage());
                }
                this.f124309a.m114000a(this.f124310b, enumC16730f, mapM113995a);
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
        if (c16685a != null && c16685a.m113847h() != null && c16685a.m113847h().isDynamicView()) {
            interfaceC16657b.reqSuccessful(c16685a);
            return;
        }
        C16703h c16703hM113838b = c16685a != null ? c16685a.m113838b() : null;
        if (c16685a != null && c16685a.m113848i().m113859H() != null) {
            if (c16685a.m113848i().m113859H().containsKey("command_manager")) {
                this.f124309a = (C16727c) c16685a.m113848i().m113859H().get("command_manager");
            }
            if (c16685a.m113848i().m113859H().containsKey("adapter_model")) {
                this.f124310b = (C16673e) c16685a.m113848i().m113859H().get("adapter_model");
            }
        }
        if (c16703hM113838b == null) {
            interfaceC16657b.reqSuccessful(c16685a);
            return;
        }
        if (c16703hM113838b.m113963f() == 1) {
            this.f124311c = 1;
        } else {
            this.f124311c = 2;
        }
        m113614a(EnumC16730f.REPORT_DOWNLOAD_START, 0, c16685a, null);
        c16703hM113838b.mo113973l().mo113977a(0, new InterfaceC16719x() { // from class: com.mbridge.msdk.newreward.a.b.g.1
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
                C16662g.this.m113614a(EnumC16730f.REPORT_DOWNLOAD_END, 3, c16685a2, mBridgeError);
            }

            @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
            /* JADX INFO: renamed from: b */
            public final void mo113603b(C16686b c16686b, C16685a c16685a2, AbstractC16712q abstractC16712q) {
                if (c16686b.m113918y()) {
                    interfaceC16657b.reqSuccessful(c16685a2);
                }
                C16662g.this.m113614a(EnumC16730f.REPORT_DOWNLOAD_END, 1, c16685a2, null);
            }

            @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16719x
            /* JADX INFO: renamed from: b */
            public final void mo113604b(C16686b c16686b, C16685a c16685a2, AbstractC16712q abstractC16712q, MBridgeError mBridgeError) {
                if (c16686b.m113918y()) {
                    interfaceC16657b.reqSuccessful(c16685a2);
                }
                C16662g.this.m113614a(EnumC16730f.REPORT_DOWNLOAD_END, 2, c16685a2, mBridgeError);
            }
        });
    }
}
