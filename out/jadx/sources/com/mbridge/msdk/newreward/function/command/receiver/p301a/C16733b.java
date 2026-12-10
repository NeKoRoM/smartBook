package com.mbridge.msdk.newreward.function.command.receiver.p301a;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.newreward.function.command.C16726b;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.p300a.C16723a;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.a.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C16733b {

    /* JADX INFO: renamed from: a */
    private C16723a f124703a;

    /* JADX INFO: renamed from: b */
    private volatile boolean f124704b = false;

    /* JADX INFO: renamed from: c */
    private int f124705c = 0;

    /* JADX INFO: renamed from: d */
    private long f124706d = 0;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.a.b$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124710a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124710a = iArr;
            try {
                iArr[EnumC16730f.REPORT_V3_RETRY_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124710a[EnumC16730f.REPORT_V3_RETRY_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C16733b(C16723a c16723a) {
        this.f124703a = c16723a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m114039a(EnumC16730f enumC16730f, C16736e c16736e, String str, boolean z2) {
        if (c16736e == null) {
            return;
        }
        if (this.f124706d == 0) {
            this.f124706d = System.currentTimeMillis();
        }
        C16727c c16727cM114061d = c16736e.m114061d();
        C16673e c16673eM114059b = c16736e.m114059b();
        if (c16727cM114061d == null || c16673eM114059b == null) {
            return;
        }
        try {
            Map mapM113995a = c16727cM114061d.m113995a("retry_count", 1, "type", 2);
            int i3 = AnonymousClass2.f124710a[enumC16730f.ordinal()];
            if (i3 == 1) {
                c16727cM114061d.m114000a(c16673eM114059b, EnumC16730f.REPORT_V3_RETRY_START, mapM113995a);
                return;
            }
            if (i3 != 2) {
                return;
            }
            mapM113995a.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(System.currentTimeMillis() - this.f124706d));
            if (!z2) {
                mapM113995a.put("reason", str);
            }
            mapM113995a.put("result", Integer.valueOf(z2 ? 1 : 2));
            c16727cM114061d.m114000a(c16673eM114059b, EnumC16730f.REPORT_V3_RETRY_END, mapM113995a);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114042a(final C16736e c16736e, final InterfaceC16657b interfaceC16657b) {
        m114039a(EnumC16730f.REPORT_V3_RETRY_START, c16736e, null, false);
        if (c16736e == null) {
            return;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113991a(EnumC16730f.REQ_CAMPAIGN);
        HashMap map = new HashMap();
        C16673e c16673eM114059b = c16736e.m114059b();
        map.put("adapter_model", c16673eM114059b);
        map.put("command_manager", c16736e.m114061d());
        c16726b.m113992a(map);
        c16673eM114059b.m113746l();
        this.f124703a.mo113986a(c16726b, new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.function.command.receiver.a.b.1
            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqFailed(C16309b c16309b) {
                C16733b.this.m114039a(EnumC16730f.REPORT_V3_RETRY_END, c16736e, c16309b != null ? c16309b.m111952b() : "", false);
                C16733b.this.f124704b = true;
                interfaceC16657b.reqFailed(c16309b);
            }

            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqSuccessful(Object obj) {
                C16733b.this.m114039a(EnumC16730f.REPORT_V3_RETRY_END, c16736e, "", true);
                interfaceC16657b.reqSuccessful(obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final boolean m114043a() {
        return this.f124704b;
    }
}
