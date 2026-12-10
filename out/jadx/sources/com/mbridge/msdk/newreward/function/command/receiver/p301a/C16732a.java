package com.mbridge.msdk.newreward.function.command.receiver.p301a;

import android.os.SystemClock;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.newreward.function.command.C16726b;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.p300a.C16723a;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeTaskManager;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.a.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C16732a {

    /* JADX INFO: renamed from: a */
    private C16723a f124692a;

    /* JADX INFO: renamed from: c */
    private long f124694c;

    /* JADX INFO: renamed from: b */
    private volatile boolean f124693b = false;

    /* JADX INFO: renamed from: d */
    private int f124695d = 0;

    /* JADX INFO: renamed from: e */
    private long f124696e = 0;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.a.a$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124702a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124702a = iArr;
            try {
                iArr[EnumC16730f.REPORT_V3_RETRY_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124702a[EnumC16730f.REPORT_V3_RETRY_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C16732a(C16723a c16723a) {
        this.f124692a = c16723a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m114032a(EnumC16730f enumC16730f, C16736e c16736e, String str, boolean z2) {
        if (c16736e == null) {
            return;
        }
        C16727c c16727cM114061d = c16736e.m114061d();
        C16673e c16673eM114059b = c16736e.m114059b();
        if (c16727cM114061d == null || c16673eM114059b == null) {
            return;
        }
        try {
            Map mapM113995a = c16727cM114061d.m113995a("retry_count", Integer.valueOf(this.f124695d), "type", 1);
            int i3 = AnonymousClass2.f124702a[enumC16730f.ordinal()];
            if (i3 == 1) {
                c16727cM114061d.m114000a(c16673eM114059b, EnumC16730f.REPORT_V3_RETRY_START, mapM113995a);
                return;
            }
            if (i3 != 2) {
                return;
            }
            mapM113995a.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(System.currentTimeMillis() - this.f124696e));
            if (z2) {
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
    public final void m114035a(C16736e c16736e, InterfaceC16657b interfaceC16657b) {
        m114032a(EnumC16730f.REPORT_V3_RETRY_START, c16736e, "", false);
        m114038b(c16736e, interfaceC16657b);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m114036a() {
        return this.f124693b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005c, code lost:
    
        if (((java.lang.Boolean) r9).booleanValue() == false) goto L17;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final boolean m114037a(C16309b c16309b, C16736e c16736e, C16673e c16673e) {
        if (c16673e == null || c16309b == null || c16736e == null || c16309b.m111943a() == 2) {
            return false;
        }
        this.f124694c = C16491ah.m112977a().m112987a(MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_RETRY_STRATEGY, MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_RETRY_STRATEGY_CAMPAIGN_REQUEST_INTERVAL, 3000);
        int iM112987a = C16491ah.m112977a().m112987a(MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_RETRY_STRATEGY, MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_RETRY_STRATEGY_CAMPAIGN_REQUEST_MAX, 0);
        C16489af.m112964a("CampaignRetryStrategy", "campaignRequestRetryInvalidTime = " + this.f124694c);
        if (this.f124694c <= 0 || iM112987a <= 0) {
            return false;
        }
        Object objM111944a = c16309b.m111944a("can_retry");
        if (objM111944a != null) {
        }
        if (this.f124695d == 0) {
            this.f124696e = System.currentTimeMillis();
        }
        this.f124695d++;
        return SystemClock.elapsedRealtime() - c16673e.m113754p() < ((long) c16673e.m113671P()) - this.f124694c && this.f124695d <= iM112987a;
        return false;
    }

    /* JADX INFO: renamed from: b */
    final void m114038b(final C16736e c16736e, final InterfaceC16657b interfaceC16657b) {
        if (c16736e == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.newreward.function.command.receiver.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                C16726b c16726b = new C16726b();
                c16726b.m113991a(EnumC16730f.REQ_CAMPAIGN);
                HashMap map = new HashMap();
                final C16673e c16673eM114059b = c16736e.m114059b();
                map.put("adapter_model", c16673eM114059b);
                map.put("command_manager", c16736e.m114061d());
                c16726b.m113992a(map);
                c16673eM114059b.m113746l();
                C16732a.this.f124692a.mo113986a(c16726b, new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.function.command.receiver.a.a.1.1
                    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                    public final void reqFailed(C16309b c16309b) {
                        C16489af.m112964a("CampaignRetryStrategy", "reqFailed，try retry");
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        if (C16732a.this.m114037a(c16309b, c16736e, c16673eM114059b)) {
                            c16736e.m114058a(c16309b);
                            AnonymousClass1 anonymousClass2 = AnonymousClass1.this;
                            C16732a.this.m114038b(c16736e, interfaceC16657b);
                        } else {
                            C16732a.this.f124693b = true;
                            AnonymousClass1 anonymousClass3 = AnonymousClass1.this;
                            C16732a.this.m114032a(EnumC16730f.REPORT_V3_RETRY_END, c16736e, c16309b != null ? c16309b.m111952b() : "", false);
                            interfaceC16657b.reqFailed(c16309b);
                        }
                    }

                    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                    public final void reqSuccessful(Object obj) {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        C16732a.this.m114032a(EnumC16730f.REPORT_V3_RETRY_END, c16736e, "", true);
                        interfaceC16657b.reqSuccessful(obj);
                    }
                });
            }
        };
        C16489af.m112964a("CampaignRetryStrategy", "retryReqCampaign，retryReqCampaign: " + this.f124694c);
        MBridgeTaskManager.directorExecute(runnable, this.f124694c);
    }
}
