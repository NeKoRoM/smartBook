package com.mbridge.msdk.newreward.function.p303e;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p302d.C16768c;
import com.mbridge.msdk.newreward.function.p302d.InterfaceC16767b;
import com.mbridge.msdk.newreward.p288a.C16672d;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.e.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C16770b {

    /* JADX INFO: renamed from: a */
    private final int f124877a;

    /* JADX INFO: renamed from: b */
    private final String f124878b;

    /* JADX INFO: renamed from: c */
    private final String f124879c;

    /* JADX INFO: renamed from: d */
    private final boolean f124880d;

    /* JADX INFO: renamed from: g */
    private Handler f124883g;

    /* JADX INFO: renamed from: i */
    private C16727c f124885i;

    /* JADX INFO: renamed from: l */
    private C16672d f124888l;

    /* JADX INFO: renamed from: j */
    private volatile boolean f124886j = false;

    /* JADX INFO: renamed from: k */
    private volatile boolean f124887k = false;

    /* JADX INFO: renamed from: e */
    private final int f124881e = C16491ah.m112977a().m112986a(MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_LOAD_CHECK_INTERVAL, UnityAdsConstants.RequestPolicy.RETRY_MAX_DURATION);

    /* JADX INFO: renamed from: h */
    private final long f124884h = C16491ah.m112977a().m112986a(MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_LOAD_TOKEN_VALIDITY_PERIOD, 1800000);

    /* JADX INFO: renamed from: f */
    private final boolean f124882f = C16491ah.m112977a().m112988a(MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_LOAD_CHECK_OPTIMIZED, false);

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.e.b$a */
    /* JADX INFO: loaded from: classes11.dex */
    private static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private final Handler f124899a;

        /* JADX INFO: renamed from: b */
        private final WeakReference<C16770b> f124900b;

        /* JADX INFO: renamed from: c */
        private final long f124901c;

        public a(Handler handler, C16770b c16770b, long j3) {
            this.f124899a = handler;
            this.f124900b = new WeakReference<>(c16770b);
            this.f124901c = j3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C16770b c16770b = this.f124900b.get();
            if (c16770b != null) {
                try {
                    C16770b.m114143a(c16770b);
                } catch (Exception e3) {
                    C16489af.m112964a("LoadCheckController", "startCheckTask error: " + e3.getMessage());
                }
            }
            Handler handler = this.f124899a;
            if (handler != null) {
                handler.postDelayed(this, this.f124901c);
            }
        }
    }

    public C16770b(int i3, String str, String str2, boolean z2) {
        this.f124877a = i3;
        this.f124878b = str;
        this.f124879c = str2;
        this.f124880d = z2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C16673e m114140a(C16686b c16686b) {
        C16673e c16673e = new C16673e(false, this.f124877a, c16686b.m113895h(), this.f124879c, c16686b.m113900i());
        c16673e.m113731f(c16686b.m113892g());
        c16673e.m113730f(30000);
        c16673e.m113736g(MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
        c16673e.m113727e(this.f124878b);
        c16673e.m113698a(true);
        c16673e.m113716b(false);
        c16673e.m113721c(false);
        return c16673e;
    }

    /* JADX INFO: renamed from: a */
    private void m114141a() {
        C16768c.m114128a().m114130b().m114121b(this.f124877a, this.f124878b, this.f124879c);
    }

    /* JADX INFO: renamed from: a */
    private void m114142a(C16673e c16673e, C16686b c16686b, InterfaceC16657b interfaceC16657b) {
        c16673e.m113661F().m114159a(c16686b, interfaceC16657b);
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114143a(C16770b c16770b) {
        if (c16770b.f124888l.mo113623a() != null) {
            Iterator<C16673e> it = c16770b.f124888l.mo113623a().iterator();
            while (it.hasNext()) {
                if (it.next().m113765y() == 1) {
                    return;
                }
            }
        }
        if (c16770b.f124886j) {
            return;
        }
        c16770b.f124886j = true;
        C16768c.m114128a().m114130b().m114119a(c16770b.f124877a, c16770b.f124878b, c16770b.f124879c, c16770b.f124880d, new InterfaceC16767b() { // from class: com.mbridge.msdk.newreward.function.e.b.1
            @Override // com.mbridge.msdk.newreward.function.p302d.InterfaceC16767b
            /* JADX INFO: renamed from: a */
            public final void mo114080a() {
                C16770b.m114144a(C16770b.this, (C16673e) null, (C16686b) null);
            }

            @Override // com.mbridge.msdk.newreward.function.p302d.InterfaceC16767b
            /* JADX INFO: renamed from: a */
            public final void mo114081a(List<C16686b> list) {
                C16770b.m114146a(C16770b.this, list);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114144a(C16770b c16770b, C16673e c16673e, C16686b c16686b) {
        c16770b.f124886j = false;
        if (c16673e == null) {
            return;
        }
        try {
            c16770b.f124885i.m114000a(c16673e, EnumC16730f.REPORT_LOAD_CHECK, c16686b == null ? c16770b.f124885i.m113995a("check_type", "check_failed") : c16770b.f124885i.m113995a("check_type", "check_failed", "campaign", c16686b));
        } catch (Exception e3) {
            C16489af.m112967b("LoadCheckController", "reportLoadCheckFailed error: " + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114145a(C16770b c16770b, C16686b c16686b, C16673e c16673e) {
        c16770b.f124886j = false;
        if (c16673e == null) {
            return;
        }
        C16727c c16727c = c16770b.f124885i;
        c16727c.m114000a(c16673e, EnumC16730f.REPORT_LOAD_CHECK, c16727c.m113995a("check_type", "check_success", "campaign", c16686b));
        c16673e.m113739h(true);
        if (!c16686b.m113900i() || c16686b.m113912s() <= 0.0d) {
            c16770b.f124888l.m113654a(c16673e);
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114146a(C16770b c16770b, List list) {
        Iterator it = list.iterator();
        final C16686b c16686b = null;
        final C16686b c16686b2 = null;
        while (it.hasNext()) {
            C16686b c16686b3 = (C16686b) it.next();
            if (c16686b3.m113900i()) {
                long jM113860I = c16686b3.m113860I();
                if (jM113860I == 0) {
                    C16768c.m114128a().m114130b().m114122b(c16686b3.m113877c(), c16686b3.m113881d(), c16686b3.m113885e(), c16686b3.m113892g(), 8);
                } else if (TextUtils.isEmpty(c16686b3.m113895h())) {
                    C16768c.m114128a().m114130b().m114122b(c16686b3.m113877c(), c16686b3.m113881d(), c16686b3.m113885e(), c16686b3.m113892g(), 8);
                } else if (System.currentTimeMillis() - jM113860I > c16770b.f124884h && c16686b3.m113914u() == null) {
                    C16768c.m114128a().m114130b().m114122b(c16686b3.m113877c(), c16686b3.m113881d(), c16686b3.m113885e(), c16686b3.m113892g(), 8);
                } else if (c16686b3.m113912s() <= 0.0d && c16686b3.m113858G() != 1) {
                    C16768c.m114128a().m114130b().m114122b(c16686b3.m113877c(), c16686b3.m113881d(), c16686b3.m113885e(), c16686b3.m113892g(), 8);
                } else if (c16686b2 == null || c16686b3.m113912s() > c16686b2.m113912s()) {
                    c16686b2 = c16686b3;
                }
            } else if (c16686b3.m113860I() == 0) {
                C16768c.m114128a().m114130b().m114122b(c16686b3.m113877c(), c16686b3.m113881d(), c16686b3.m113885e(), c16686b3.m113892g(), 8);
            } else if (c16686b3.m113856E() == null || c16686b3.m113856E().size() == 0) {
                C16768c.m114128a().m114130b().m114122b(c16686b3.m113877c(), c16686b3.m113881d(), c16686b3.m113885e(), c16686b3.m113892g(), 8);
            } else if (c16686b2 == null || c16686b3.m113860I() > c16686b2.m113860I()) {
                c16686b2 = c16686b3;
            }
        }
        if (list.size() != 0 && !c16770b.f124887k) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C16686b c16686b4 = (C16686b) it2.next();
                if (c16686b4 != c16686b2 && c16686b4.m113914u() != null && (c16686b == null || c16686b4.m113860I() > c16686b.m113860I())) {
                    c16686b = c16686b4;
                }
            }
        }
        if (!c16770b.f124887k && c16686b != null) {
            c16770b.f124887k = true;
            final C16673e c16673eM114140a = c16770b.m114140a(c16686b);
            try {
                C16727c c16727c = c16770b.f124885i;
                c16727c.m114000a(c16673eM114140a, EnumC16730f.REPORT_LOAD_CHECK, c16727c.m113995a("check_type", "download_start_resource", "campaign", c16686b));
            } catch (Exception e3) {
                C16489af.m112967b("LoadCheckController", "handlerAnthonyNeedDownloadCampaign error: " + e3.getMessage());
            }
            c16770b.m114142a(c16673eM114140a, c16686b, new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.function.e.b.3
                @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                public final void reqFailed(C16309b c16309b) {
                    C16770b.this.f124887k = false;
                    try {
                        C16770b.this.f124885i.m114000a(c16673eM114140a, EnumC16730f.REPORT_LOAD_CHECK, C16770b.this.f124885i.m113995a("check_type", "download_failed", "campaign", c16686b));
                    } catch (Exception e4) {
                        C16489af.m112967b("LoadCheckController", "handlerAnthonyNeedDownloadCampaign error: " + e4.getMessage());
                    }
                }

                @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                public final void reqSuccessful(Object obj) {
                    C16770b.this.f124887k = false;
                    try {
                        C16770b.this.f124885i.m114000a(c16673eM114140a, EnumC16730f.REPORT_LOAD_CHECK, C16770b.this.f124885i.m113995a("check_type", "download_success", "campaign", c16686b));
                    } catch (Exception e4) {
                        C16489af.m112967b("LoadCheckController", "handlerAnthonyNeedDownloadCampaign error: " + e4.getMessage());
                    }
                }
            });
        }
        if (c16686b2 == null) {
            c16770b.f124886j = false;
            return;
        }
        List<CampaignEx> listM113856E = c16686b2.m113856E();
        final C16673e c16673eM114140a2 = c16770b.m114140a(c16686b2);
        if (listM113856E != null) {
            try {
                C16727c c16727c2 = c16770b.f124885i;
                c16727c2.m114000a(c16673eM114140a2, EnumC16730f.REPORT_LOAD_CHECK, c16727c2.m113995a("check_type", "check_start_resource"));
            } catch (Exception e4) {
                C16489af.m112967b("LoadCheckController", "handlerLoadFailedCampaigns error: " + e4.getMessage());
            }
            c16770b.m114142a(c16673eM114140a2, c16686b2, new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.function.e.b.2
                @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                public final void reqFailed(C16309b c16309b) {
                    C16770b.m114144a(C16770b.this, c16673eM114140a2, c16686b2);
                }

                @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                public final void reqSuccessful(Object obj) {
                    C16770b.m114145a(C16770b.this, c16686b2, c16673eM114140a2);
                }
            });
            return;
        }
        try {
            C16727c c16727c3 = c16770b.f124885i;
            c16727c3.m114000a(c16673eM114140a2, EnumC16730f.REPORT_LOAD_CHECK, c16727c3.m113995a("check_type", "check_start_campaign"));
        } catch (Exception e5) {
            C16489af.m112967b("LoadCheckController", "handlerLoadFailedCampaigns error: " + e5.getMessage());
        }
        C16727c c16727c4 = c16770b.f124885i;
        c16727c4.m113998a(c16727c4.m113995a("command_manager", c16727c4, "adapter_model", c16673eM114140a2), new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.function.e.b.4
            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqFailed(C16309b c16309b) {
                C16770b.m114144a(C16770b.this, c16673eM114140a2, c16686b2);
            }

            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqSuccessful(Object obj) {
                C16770b.m114145a(C16770b.this, c16686b2, c16673eM114140a2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m114149a(C16727c c16727c, C16672d c16672d) {
        if (c16727c == null || c16672d == null) {
            m114141a();
            return;
        }
        if (!this.f124882f) {
            m114141a();
            return;
        }
        this.f124888l = c16672d;
        this.f124885i = c16727c;
        HandlerThread handlerThread = new HandlerThread("load_check_controller");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f124883g = handler;
        handler.postDelayed(new a(handler, this, this.f124881e), this.f124881e);
    }
}
