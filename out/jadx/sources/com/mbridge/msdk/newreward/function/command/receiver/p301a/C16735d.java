package com.mbridge.msdk.newreward.function.command.receiver.p301a;

import android.os.SystemClock;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p303e.C16769a;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.a.d */
/* JADX INFO: loaded from: classes7.dex */
public final class C16735d {

    /* JADX INFO: renamed from: a */
    private int f124722a = 0;

    /* JADX INFO: renamed from: b */
    private long f124723b = 0;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.a.d$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes11.dex */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124727a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124727a = iArr;
            try {
                iArr[EnumC16730f.REPORT_V3_RETRY_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124727a[EnumC16730f.REPORT_V3_RETRY_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m114053a(EnumC16730f enumC16730f, C16736e c16736e, String str, boolean z2) {
        if (c16736e == null) {
            return;
        }
        C16727c c16727cM114061d = c16736e.m114061d();
        C16673e c16673eM114059b = c16736e.m114059b();
        if (c16727cM114061d == null || c16673eM114059b == null) {
            return;
        }
        try {
            Map mapM113995a = c16727cM114061d.m113995a("retry_count", Integer.valueOf(this.f124722a), "type", 3);
            int i3 = AnonymousClass2.f124727a[enumC16730f.ordinal()];
            if (i3 == 1) {
                c16727cM114061d.m114000a(c16673eM114059b, EnumC16730f.REPORT_V3_RETRY_START, mapM113995a);
                return;
            }
            if (i3 != 2) {
                return;
            }
            mapM113995a.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(System.currentTimeMillis() - this.f124723b));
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
    public final void m114055a(final C16736e c16736e, final InterfaceC16657b interfaceC16657b) {
        C16673e c16673eM114059b;
        C16686b c16686bM114137b;
        if (c16736e == null || (c16673eM114059b = c16736e.m114059b()) == null || c16673eM114059b.m113659D() == null || (c16686bM114137b = c16673eM114059b.m113659D().m114137b()) == null) {
            return;
        }
        m114053a(EnumC16730f.REPORT_V3_RETRY_START, c16736e, "", false);
        c16673eM114059b.m113748m();
        c16673eM114059b.m113661F().m114159a(c16686bM114137b, new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.function.command.receiver.a.d.1
            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqFailed(C16309b c16309b) {
                if (interfaceC16657b != null) {
                    C16735d.this.m114053a(EnumC16730f.REPORT_V3_RETRY_END, c16736e, c16309b != null ? c16309b.m111952b() : "", false);
                    interfaceC16657b.reqFailed(c16309b);
                }
            }

            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqSuccessful(Object obj) {
                if (interfaceC16657b != null) {
                    C16735d.this.m114053a(EnumC16730f.REPORT_V3_RETRY_END, c16736e, "", true);
                    interfaceC16657b.reqSuccessful(obj);
                }
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        if (((java.lang.Boolean) r2).booleanValue() == false) goto L27;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m114056a(C16736e c16736e) {
        C16769a c16769aM113659D;
        int iM112987a;
        if (c16736e == null || c16736e.m114057a() == null || c16736e.m114059b() == null || c16736e.m114057a().m111943a() == 2 || (c16769aM113659D = c16736e.m114059b().m113659D()) == null || c16769aM113659D.m114137b() == null || c16736e.m114059b().m113661F() == null || (iM112987a = C16491ah.m112977a().m112987a(MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_RETRY_STRATEGY, MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_RETRY_STRATEGY_DOWNLOAD_RETRY_MAX, 0)) == 0) {
            return false;
        }
        Object objM111944a = c16736e.m114057a().m111944a("can_retry");
        if (objM111944a != null) {
        }
        if (this.f124722a == 0) {
            this.f124723b = System.currentTimeMillis();
        }
        this.f124722a++;
        return SystemClock.elapsedRealtime() - c16736e.m114059b().m113752o() < ((long) c16736e.m114059b().m113672Q()) && this.f124722a <= iM112987a;
        return false;
    }
}
