package com.mbridge.msdk.reward.p309b;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.C16379c;
import com.mbridge.msdk.foundation.entity.C16382f;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p248b.C16304a;
import com.mbridge.msdk.foundation.p248b.C16306c;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.p252db.C16324b;
import com.mbridge.msdk.foundation.p252db.C16327e;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16330h;
import com.mbridge.msdk.foundation.p252db.C16331i;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.same.report.p270d.p271a.InterfaceC16454a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16497an;
import com.mbridge.msdk.foundation.tools.C16499ap;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p234d.C16207b;
import com.mbridge.msdk.reward.adapter.C17046b;
import com.mbridge.msdk.reward.adapter.C17047c;
import com.mbridge.msdk.reward.adapter.InterfaceC17045a;
import com.mbridge.msdk.reward.p308a.C17042a;
import com.mbridge.msdk.reward.p310c.p311a.C17052a;
import com.mbridge.msdk.system.AbstractC17065a;
import com.mbridge.msdk.video.p315bt.module.p318b.C17240b;
import com.mbridge.msdk.videocommon.C17509a;
import com.mbridge.msdk.videocommon.download.C17521b;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import com.mbridge.msdk.videocommon.p339a.C17510a;
import com.mbridge.msdk.videocommon.p340b.C17513c;
import com.mbridge.msdk.videocommon.p341c.InterfaceC17516c;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.reward.b.a */
/* JADX INFO: loaded from: classes2.dex */
public class C17049a {

    /* JADX INFO: renamed from: b */
    public static String f125275b = "";

    /* JADX INFO: renamed from: d */
    public static String f125276d = null;

    /* JADX INFO: renamed from: e */
    public static String f125277e = "";

    /* JADX INFO: renamed from: A */
    private int f125279A;

    /* JADX INFO: renamed from: B */
    private int f125280B;

    /* JADX INFO: renamed from: C */
    private int f125281C;

    /* JADX INFO: renamed from: H */
    private boolean f125286H;

    /* JADX INFO: renamed from: P */
    private Queue<Integer> f125292P;

    /* JADX INFO: renamed from: Q */
    private String f125293Q;

    /* JADX INFO: renamed from: Z */
    private CopyOnWriteArrayList<CampaignEx> f125302Z;

    /* JADX INFO: renamed from: a */
    b f125303a;

    /* JADX INFO: renamed from: aa */
    private List<CampaignEx> f125304aa;

    /* JADX INFO: renamed from: l */
    private Context f125311l;

    /* JADX INFO: renamed from: m */
    private C17047c f125312m;

    /* JADX INFO: renamed from: n */
    private C17519c f125313n;

    /* JADX INFO: renamed from: o */
    private C17517a f125314o;

    /* JADX INFO: renamed from: p */
    private volatile InterVideoOutListener f125315p;

    /* JADX INFO: renamed from: q */
    private volatile c f125316q;

    /* JADX INFO: renamed from: r */
    private String f125317r;

    /* JADX INFO: renamed from: s */
    private String f125318s;

    /* JADX INFO: renamed from: t */
    private MBridgeIds f125319t;

    /* JADX INFO: renamed from: u */
    private String f125320u;

    /* JADX INFO: renamed from: v */
    private volatile String f125321v;

    /* JADX INFO: renamed from: w */
    private String f125322w;

    /* JADX INFO: renamed from: N */
    private static ConcurrentHashMap<String, Integer> f125273N = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: O */
    private static ConcurrentHashMap<String, String> f125274O = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f */
    public static ConcurrentHashMap<String, d> f125278f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: x */
    private int f125323x = 0;

    /* JADX INFO: renamed from: z */
    private int f125325z = 2;

    /* JADX INFO: renamed from: D */
    private boolean f125282D = false;

    /* JADX INFO: renamed from: E */
    private boolean f125283E = false;

    /* JADX INFO: renamed from: F */
    private boolean f125284F = false;

    /* JADX INFO: renamed from: G */
    private boolean f125285G = false;

    /* JADX INFO: renamed from: I */
    private boolean f125287I = false;

    /* JADX INFO: renamed from: J */
    private ArrayList<Integer> f125288J = new ArrayList<>(7);

    /* JADX INFO: renamed from: K */
    private boolean f125289K = false;

    /* JADX INFO: renamed from: L */
    private final Object f125290L = new Object();

    /* JADX INFO: renamed from: c */
    public boolean f125305c = false;

    /* JADX INFO: renamed from: M */
    private List<CampaignEx> f125291M = new ArrayList();

    /* JADX INFO: renamed from: R */
    private C16329g f125294R = null;

    /* JADX INFO: renamed from: S */
    private volatile boolean f125295S = true;

    /* JADX INFO: renamed from: T */
    private volatile boolean f125296T = false;

    /* JADX INFO: renamed from: U */
    private volatile boolean f125297U = false;

    /* JADX INFO: renamed from: V */
    private volatile boolean f125298V = false;

    /* JADX INFO: renamed from: W */
    private volatile boolean f125299W = false;

    /* JADX INFO: renamed from: X */
    private volatile boolean f125300X = false;

    /* JADX INFO: renamed from: Y */
    private volatile boolean f125301Y = false;

    /* JADX INFO: renamed from: g */
    volatile boolean f125306g = false;

    /* JADX INFO: renamed from: h */
    volatile boolean f125307h = false;

    /* JADX INFO: renamed from: i */
    volatile boolean f125308i = false;

    /* JADX INFO: renamed from: j */
    volatile boolean f125309j = false;

    /* JADX INFO: renamed from: k */
    volatile boolean f125310k = false;

    /* JADX INFO: renamed from: y */
    private Handler f125324y = new HandlerC17050b(this);

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.b.a$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes13.dex */
    final class AnonymousClass2 implements C17046b.c {

        /* JADX INFO: renamed from: a */
        C16456c f125327a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CampaignEx f125328b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f125329c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C17047c f125330d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ int f125331e;

        AnonymousClass2(CampaignEx campaignEx, boolean z2, C17047c c17047c, int i3) {
            this.f125328b = campaignEx;
            this.f125329c = z2;
            this.f125330d = c17047c;
            this.f125331e = i3;
            this.f125327a = C16457d.m112733a().m112750b().get(campaignEx.getLocalRequestId());
        }

        @Override // com.mbridge.msdk.reward.adapter.C17046b.c
        /* JADX INFO: renamed from: a */
        public final void mo114265a(final String str, final String str2, final String str3, final CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            C17049a.this.f125306g = true;
            if (this.f125329c) {
                if (!C17049a.this.f125307h || C17049a.this.f125308i || C17049a.this.f125324y == null) {
                    return;
                }
                C17049a.this.f125308i = true;
                C17049a.this.f125324y.post(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.2.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C17046b.m114250a().m114264a(C17049a.this.f125287I, C17049a.this.f125324y, C17049a.this.f125282D, C17049a.this.f125283E, str3, AnonymousClass2.this.f125328b.getRequestIdNotice(), str, str2, AnonymousClass2.this.f125328b.getCMPTEntryUrl(), C17049a.this.f125325z, AnonymousClass2.this.f125328b, copyOnWriteArrayList, H5DownLoadManager.getInstance().getH5ResAddress(AnonymousClass2.this.f125328b.getCMPTEntryUrl()), str2, C17049a.this.f125313n, new C17046b.j() { // from class: com.mbridge.msdk.reward.b.a.2.2.1
                            @Override // com.mbridge.msdk.reward.adapter.C17046b.j
                            /* JADX INFO: renamed from: a */
                            public final void mo114286a(String str4, String str5, String str6, C17509a.a aVar, C16309b c16309b) {
                                RunnableC283672 runnableC283672 = RunnableC283672.this;
                                C17049a c17049a = C17049a.this;
                                C17049a.m114391a(c17049a, str2, c17049a.f125304aa);
                                if (C17049a.this.f125316q == null || C17049a.this.f125309j) {
                                    return;
                                }
                                C17049a.this.f125309j = true;
                                if (c16309b != null) {
                                    c16309b.m111949a("errorCode: 3302 errorMessage: tpl preload failed");
                                }
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                if (anonymousClass2.f125327a == null) {
                                    anonymousClass2.f125327a = new C16456c();
                                }
                                RunnableC283672 runnableC283673 = RunnableC283672.this;
                                AnonymousClass2.this.f125327a.m112694b(copyOnWriteArrayList);
                                AnonymousClass2.this.f125327a.m112683a(c16309b);
                                c.m114475a(C17049a.this.f125316q, c16309b, AnonymousClass2.this.f125327a);
                            }

                            @Override // com.mbridge.msdk.reward.adapter.C17046b.j
                            /* JADX INFO: renamed from: a */
                            public final void mo114287a(String str4, String str5, String str6, String str7, String str8, C17509a.a aVar) {
                                RunnableC283672 runnableC283672 = RunnableC283672.this;
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                C17047c c17047c = anonymousClass2.f125330d;
                                if (c17047c != null && c17047c.m114363a(copyOnWriteArrayList, anonymousClass2.f125329c, anonymousClass2.f125331e)) {
                                    if (C17049a.this.f125316q == null || C17049a.this.f125310k) {
                                        return;
                                    }
                                    C17049a.this.f125310k = true;
                                    C16489af.m112964a("RewardVideoController", "Cache onVideoLoadSuccessForCache");
                                    RunnableC283672 runnableC283673 = RunnableC283672.this;
                                    C17049a.this.m114446a(copyOnWriteArrayList);
                                    RunnableC283672 runnableC283674 = RunnableC283672.this;
                                    C16456c c16456c = AnonymousClass2.this.f125327a;
                                    if (c16456c != null) {
                                        c16456c.m112694b(copyOnWriteArrayList);
                                    }
                                    C17049a.this.f125316q.m114484b(str5, str6, AnonymousClass2.this.f125327a);
                                    return;
                                }
                                C17049a c17049a = C17049a.this;
                                C17049a.m114391a(c17049a, str6, c17049a.f125304aa);
                                if (C17049a.this.f125316q == null || C17049a.this.f125309j) {
                                    return;
                                }
                                C17049a.this.f125309j = true;
                                C16309b c16309bM111942b = C16308a.m111942b(880015, "errorCode: 3504 errorMessage: tpl temp preload success but isReady false");
                                AnonymousClass2 anonymousClass3 = AnonymousClass2.this;
                                if (anonymousClass3.f125327a == null) {
                                    anonymousClass3.f125327a = new C16456c();
                                }
                                AnonymousClass2.this.f125327a.m112683a(c16309bM111942b);
                                RunnableC283672 runnableC283675 = RunnableC283672.this;
                                AnonymousClass2.this.f125327a.m112694b(copyOnWriteArrayList);
                                c.m114475a(C17049a.this.f125316q, c16309bM111942b, AnonymousClass2.this.f125327a);
                            }
                        }, true);
                    }
                });
                return;
            }
            for (final CampaignEx campaignEx : copyOnWriteArrayList) {
                if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty(campaignEx.getRewardTemplateMode().m112255e()) || campaignEx.getRewardTemplateMode().m112255e().contains(CampaignEx.KEY_IS_CMPT_ENTRY) || C17049a.this.f125324y == null) {
                    C17047c c17047c = this.f125330d;
                    if (c17047c == null || !c17047c.m114363a(copyOnWriteArrayList, this.f125329c, this.f125331e)) {
                        C17049a c17049a = C17049a.this;
                        C17049a.m114391a(c17049a, str2, c17049a.f125304aa);
                        if (C17049a.this.f125316q != null && !C17049a.this.f125309j) {
                            C17049a.this.f125309j = true;
                            C16309b c16309bM111942b = C16308a.m111942b(880015, "errorCode: 3503 errorMessage: have no temp but isReady false");
                            if (this.f125327a == null) {
                                this.f125327a = new C16456c();
                            }
                            this.f125327a.m112694b(C17049a.this.f125302Z);
                            this.f125327a.m112683a(c16309bM111942b);
                            c.m114475a(C17049a.this.f125316q, c16309bM111942b, this.f125327a);
                        }
                    } else if (C17049a.this.f125316q != null && !C17049a.this.f125310k) {
                        C17049a.this.f125310k = true;
                        C16489af.m112964a("RewardVideoController", "Cache onVideoLoadSuccessForCache");
                        C17049a.this.m114446a(copyOnWriteArrayList);
                        C16456c c16456c = this.f125327a;
                        if (c16456c != null) {
                            c16456c.m112694b(copyOnWriteArrayList);
                        }
                        C17049a.this.f125316q.m114484b(str, str2, this.f125327a);
                    }
                } else {
                    C17049a.this.f125324y.post(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C17046b.m114250a().m114263a(C17049a.this.f125287I, C17049a.this.f125324y, C17049a.this.f125282D, C17049a.this.f125283E, null, campaignEx.getRewardTemplateMode().m112255e(), C17049a.this.f125325z, AnonymousClass2.this.f125328b, copyOnWriteArrayList, H5DownLoadManager.getInstance().getH5ResAddress(campaignEx.getRewardTemplateMode().m112255e()), str, str2, str3, campaignEx.getRequestIdNotice(), C17049a.this.f125313n, new C17046b.j() { // from class: com.mbridge.msdk.reward.b.a.2.1.1
                                @Override // com.mbridge.msdk.reward.adapter.C17046b.j
                                /* JADX INFO: renamed from: a */
                                public final void mo114286a(String str4, String str5, String str6, C17509a.a aVar, C16309b c16309b) {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    C17049a c17049a2 = C17049a.this;
                                    C17049a.m114391a(c17049a2, str2, c17049a2.f125304aa);
                                    if (C17049a.this.f125316q == null || C17049a.this.f125309j) {
                                        return;
                                    }
                                    C17049a.this.f125309j = true;
                                    c16309b.m111949a("errorCode: 3301 errorMessage: temp preload failed");
                                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                    if (anonymousClass2.f125327a == null) {
                                        anonymousClass2.f125327a = new C16456c();
                                    }
                                    AnonymousClass2 anonymousClass3 = AnonymousClass2.this;
                                    anonymousClass3.f125327a.m112694b(C17049a.this.f125302Z);
                                    AnonymousClass2.this.f125327a.m112683a(c16309b);
                                    c.m114475a(C17049a.this.f125316q, c16309b, AnonymousClass2.this.f125327a);
                                }

                                @Override // com.mbridge.msdk.reward.adapter.C17046b.j
                                /* JADX INFO: renamed from: a */
                                public final void mo114287a(String str4, String str5, String str6, String str7, String str8, C17509a.a aVar) {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                    C17047c c17047c2 = anonymousClass2.f125330d;
                                    if (c17047c2 != null && c17047c2.m114363a(copyOnWriteArrayList, anonymousClass2.f125329c, anonymousClass2.f125331e)) {
                                        if (C17049a.this.f125316q == null || C17049a.this.f125310k) {
                                            return;
                                        }
                                        C17049a.this.f125310k = true;
                                        AnonymousClass1 anonymousClass3 = AnonymousClass1.this;
                                        C17049a.this.m114446a(copyOnWriteArrayList);
                                        C17049a.this.f125316q.m114484b(str5, str6, AnonymousClass2.this.f125327a);
                                        return;
                                    }
                                    C17049a c17049a2 = C17049a.this;
                                    C17049a.m114391a(c17049a2, str6, c17049a2.f125304aa);
                                    if (C17049a.this.f125316q == null || C17049a.this.f125309j) {
                                        return;
                                    }
                                    C17049a.this.f125309j = true;
                                    C16309b c16309bM111942b2 = C16308a.m111942b(880015, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                                    AnonymousClass2 anonymousClass4 = AnonymousClass2.this;
                                    if (anonymousClass4.f125327a == null) {
                                        anonymousClass4.f125327a = new C16456c();
                                    }
                                    AnonymousClass1 anonymousClass5 = AnonymousClass1.this;
                                    AnonymousClass2.this.f125327a.m112694b(copyOnWriteArrayList);
                                    AnonymousClass2.this.f125327a.m112683a(c16309bM111942b2);
                                    c.m114475a(C17049a.this.f125316q, c16309bM111942b2, AnonymousClass2.this.f125327a);
                                }
                            });
                        }
                    });
                }
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.C17046b.c
        /* JADX INFO: renamed from: a */
        public final void mo114266a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, C16309b c16309b) {
            C17049a.this.f125306g = false;
            C17049a c17049a = C17049a.this;
            C17049a.m114391a(c17049a, c17049a.f125318s, C17049a.this.f125304aa);
            if (C17049a.this.f125316q == null || C17049a.this.f125309j) {
                return;
            }
            C17049a.this.f125309j = true;
            if (this.f125327a == null) {
                this.f125327a = new C16456c();
            }
            this.f125327a.m112694b(copyOnWriteArrayList);
            if (c16309b != null) {
                c16309b.m111949a("errorCode: 3201 errorMessage: campaign resource download failed");
            }
            this.f125327a.m112683a(c16309b);
            c.m114475a(C17049a.this.f125316q, c16309b, this.f125327a);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.b.a$4, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    final class AnonymousClass4 implements C17046b.i {

        /* JADX INFO: renamed from: a */
        C16456c f125352a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CampaignEx f125353b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ CopyOnWriteArrayList f125354c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C17047c f125355d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ boolean f125356e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ int f125357f;

        AnonymousClass4(CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, C17047c c17047c, boolean z2, int i3) {
            this.f125353b = campaignEx;
            this.f125354c = copyOnWriteArrayList;
            this.f125355d = c17047c;
            this.f125356e = z2;
            this.f125357f = i3;
            this.f125352a = C16457d.m112733a().m112750b().get(campaignEx.getLocalRequestId());
        }

        @Override // com.mbridge.msdk.reward.adapter.C17046b.i
        /* JADX INFO: renamed from: a */
        public final void mo114284a(String str, String str2, C16309b c16309b) {
            String unitId;
            if (c16309b != null) {
                unitId = c16309b.m111957d().getUnitId();
                c16309b.m111949a("errorCode: 3203 errorMessage: tpl temp resource download failed");
            } else {
                unitId = "";
            }
            C17049a c17049a = C17049a.this;
            C17049a.m114391a(c17049a, unitId, c17049a.f125304aa);
            if (this.f125352a == null) {
                this.f125352a = new C16456c();
            }
            this.f125352a.m112683a(c16309b);
            this.f125352a.m112694b(this.f125354c);
            C17049a.this.f125307h = false;
            if (C17049a.this.f125316q == null || C17049a.this.f125309j) {
                return;
            }
            C17049a.this.f125309j = true;
            c.m114475a(C17049a.this.f125316q, c16309b, this.f125352a);
        }

        @Override // com.mbridge.msdk.reward.adapter.C17046b.i
        /* JADX INFO: renamed from: a */
        public final void mo114285a(final String str, final String str2, final String str3, String str4) {
            C17049a.this.f125307h = true;
            if (!C17049a.this.f125306g || C17049a.this.f125308i || C17049a.this.f125324y == null) {
                return;
            }
            C17049a.this.f125308i = true;
            C17049a.this.f125324y.post(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.4.1
                @Override // java.lang.Runnable
                public final void run() {
                    C17046b c17046bM114250a = C17046b.m114250a();
                    boolean z2 = C17049a.this.f125287I;
                    Handler handler = C17049a.this.f125324y;
                    boolean z3 = C17049a.this.f125282D;
                    boolean z4 = C17049a.this.f125283E;
                    String str5 = str3;
                    String requestIdNotice = AnonymousClass4.this.f125353b.getRequestIdNotice();
                    String str6 = str;
                    String str7 = str2;
                    String cMPTEntryUrl = AnonymousClass4.this.f125353b.getCMPTEntryUrl();
                    int i3 = C17049a.this.f125325z;
                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                    c17046bM114250a.m114264a(z2, handler, z3, z4, str5, requestIdNotice, str6, str7, cMPTEntryUrl, i3, anonymousClass4.f125353b, anonymousClass4.f125354c, H5DownLoadManager.getInstance().getH5ResAddress(AnonymousClass4.this.f125353b.getCMPTEntryUrl()), str2, C17049a.this.f125313n, new C17046b.j() { // from class: com.mbridge.msdk.reward.b.a.4.1.1
                        @Override // com.mbridge.msdk.reward.adapter.C17046b.j
                        /* JADX INFO: renamed from: a */
                        public final void mo114286a(String str8, String str9, String str10, C17509a.a aVar, C16309b c16309b) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            C17049a c17049a = C17049a.this;
                            C17049a.m114391a(c17049a, str2, c17049a.f125304aa);
                            if (C17049a.this.f125316q == null || C17049a.this.f125309j) {
                                return;
                            }
                            C17049a.this.f125309j = true;
                            if (c16309b != null) {
                                c16309b.m111949a("errorCode: 3303 errorMessage: tpl temp preload failed");
                            }
                            AnonymousClass4 anonymousClass5 = AnonymousClass4.this;
                            if (anonymousClass5.f125352a == null) {
                                anonymousClass5.f125352a = new C16456c();
                            }
                            AnonymousClass4 anonymousClass6 = AnonymousClass4.this;
                            anonymousClass6.f125352a.m112694b(anonymousClass6.f125354c);
                            AnonymousClass4.this.f125352a.m112683a(c16309b);
                            c.m114475a(C17049a.this.f125316q, c16309b, AnonymousClass4.this.f125352a);
                        }

                        @Override // com.mbridge.msdk.reward.adapter.C17046b.j
                        /* JADX INFO: renamed from: a */
                        public final void mo114287a(String str8, String str9, String str10, String str11, String str12, C17509a.a aVar) {
                            AnonymousClass4 anonymousClass5 = AnonymousClass4.this;
                            C17047c c17047c = anonymousClass5.f125355d;
                            if (c17047c != null && c17047c.m114363a(anonymousClass5.f125354c, anonymousClass5.f125356e, anonymousClass5.f125357f)) {
                                if (C17049a.this.f125316q == null || C17049a.this.f125310k) {
                                    return;
                                }
                                C17049a.this.f125310k = true;
                                C16489af.m112964a("RewardVideoController", "Cache onVideoLoadSuccess");
                                AnonymousClass4 anonymousClass6 = AnonymousClass4.this;
                                C17049a.this.m114446a(anonymousClass6.f125354c);
                                AnonymousClass4 anonymousClass7 = AnonymousClass4.this;
                                C16456c c16456c = anonymousClass7.f125352a;
                                if (c16456c != null) {
                                    c16456c.m112694b(anonymousClass7.f125354c);
                                }
                                C17049a.this.f125316q.m114484b(str9, str10, AnonymousClass4.this.f125352a);
                                return;
                            }
                            C17049a c17049a = C17049a.this;
                            C17049a.m114391a(c17049a, str10, c17049a.f125304aa);
                            if (C17049a.this.f125316q == null || C17049a.this.f125309j) {
                                return;
                            }
                            C17049a.this.f125309j = true;
                            C16309b c16309bM111942b = C16308a.m111942b(880015, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                            AnonymousClass4 anonymousClass8 = AnonymousClass4.this;
                            if (anonymousClass8.f125352a == null) {
                                anonymousClass8.f125352a = new C16456c();
                            }
                            AnonymousClass4 anonymousClass9 = AnonymousClass4.this;
                            anonymousClass9.f125352a.m112694b(anonymousClass9.f125354c);
                            AnonymousClass4.this.f125352a.m112683a(c16309bM111942b);
                            c.m114475a(C17049a.this.f125316q, c16309bM111942b, AnonymousClass4.this.f125352a);
                        }
                    }, true);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.b.a$a */
    /* JADX INFO: loaded from: classes3.dex */
    public class a implements Runnable {

        /* JADX INFO: renamed from: b */
        private final C17047c f125366b;

        /* JADX INFO: renamed from: c */
        private final int f125367c;

        /* JADX INFO: renamed from: d */
        private final boolean f125368d;

        /* JADX INFO: renamed from: e */
        private boolean f125369e = false;

        /* JADX INFO: renamed from: f */
        private int f125370f;

        /* JADX INFO: renamed from: g */
        private String f125371g;

        /* JADX INFO: renamed from: h */
        private C16456c f125372h;

        public a(C17047c c17047c, int i3, boolean z2, String str, C16456c c16456c) {
            this.f125366b = c17047c;
            this.f125367c = i3;
            this.f125368d = z2;
            if (c17047c != null) {
                c17047c.m114372e(false);
            }
            this.f125371g = str;
            this.f125372h = c16456c;
        }

        /* JADX INFO: renamed from: a */
        public final void m114470a() {
            this.f125369e = true;
        }

        /* JADX INFO: renamed from: a */
        public final void m114471a(int i3) {
            this.f125370f = i3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f125369e) {
                return;
            }
            C17047c c17047c = this.f125366b;
            if (c17047c != null) {
                c17047c.m114372e(true);
            }
            C16489af.m112967b("RewardVideoController", "adSource=" + this.f125367c + " CommonCancelTimeTask mIsDevCall：" + this.f125368d);
            C17049a.this.m114386a(C16308a.m111942b(880023, "v3 is timeout"), this.f125372h);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.b.a$b */
    /* JADX INFO: loaded from: classes9.dex */
    public class b implements InterfaceC17045a {

        /* JADX INFO: renamed from: b */
        private C17047c f125374b;

        /* JADX INFO: renamed from: c */
        private boolean f125375c;

        /* JADX INFO: renamed from: d */
        private a f125376d;

        public b(C17047c c17047c, boolean z2) {
            this.f125374b = c17047c;
            this.f125375c = z2;
        }

        /* JADX INFO: renamed from: a */
        public final void m114472a(a aVar) {
            this.f125376d = aVar;
        }

        @Override // com.mbridge.msdk.reward.adapter.InterfaceC17045a
        /* JADX INFO: renamed from: a */
        public final void mo111707a(String str, C16456c c16456c) {
            a aVar = this.f125376d;
            if (aVar != null) {
                aVar.m114470a();
                C17049a.this.f125324y.removeCallbacks(this.f125376d);
            }
            if (C17049a.this.f125316q != null) {
                c.m114480b(C17049a.this.f125316q, C17049a.this.f125321v, C17049a.this.f125318s, c16456c);
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.InterfaceC17045a
        /* JADX INFO: renamed from: a */
        public final void mo111708a(List<CampaignEx> list, C16309b c16309b, C16456c c16456c) {
            a aVar = this.f125376d;
            if (aVar != null) {
                aVar.m114470a();
                C17049a.this.f125324y.removeCallbacks(this.f125376d);
            }
            C17047c c17047c = this.f125374b;
            if (c17047c != null) {
                c17047c.m114354a((InterfaceC17045a) null);
                this.f125374b = null;
            }
            C17049a.this.m114446a(list);
            if (C17049a.this.f125316q != null) {
                C17049a.this.f125316q.m114481a(c16309b, c16456c);
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.InterfaceC17045a
        /* JADX INFO: renamed from: a */
        public final void mo111709a(List<CampaignEx> list, C16456c c16456c) {
            a aVar = this.f125376d;
            if (aVar != null) {
                aVar.m114470a();
                C17049a.this.f125324y.removeCallbacks(this.f125376d);
            }
            C17049a.this.m114446a(list);
            if (C17049a.this.f125316q != null) {
                C17049a.this.f125316q.m114482a(C17049a.this.f125321v, C17049a.this.f125318s, c16456c);
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.b.a$c */
    /* JADX INFO: loaded from: classes8.dex */
    public final class c {

        /* JADX INFO: renamed from: b */
        private WeakReference<InterVideoOutListener> f125378b;

        /* JADX INFO: renamed from: c */
        private volatile AtomicInteger f125379c;

        /* JADX INFO: renamed from: d */
        private Handler f125380d;

        /* JADX INFO: renamed from: e */
        private String f125381e;

        /* JADX INFO: renamed from: f */
        private boolean f125382f;

        private c(InterVideoOutListener interVideoOutListener, Handler handler, String str) {
            this.f125378b = new WeakReference<>(interVideoOutListener);
            this.f125379c = new AtomicInteger(0);
            this.f125380d = handler;
            this.f125381e = str;
        }

        /* JADX INFO: renamed from: a */
        static /* synthetic */ int m114473a(c cVar) {
            return cVar.f125379c.get();
        }

        /* JADX INFO: renamed from: a */
        static /* synthetic */ void m114474a(c cVar, int i3) {
            cVar.f125379c.set(i3);
        }

        /* JADX INFO: renamed from: a */
        static /* synthetic */ void m114475a(c cVar, C16309b c16309b, C16456c c16456c) {
            WeakReference<InterVideoOutListener> weakReference = cVar.f125378b;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (cVar.f125379c.get() == 2 || cVar.f125380d == null) {
                return;
            }
            C17049a.this.f125300X = true;
            String strM111952b = c16309b != null ? c16309b.m111952b() : "";
            if (strM111952b.contains("resource load timeout")) {
                C17049a.this.f125299W = true;
            }
            if (C17049a.this.f125300X && C17049a.this.f125299W && !C17049a.this.f125298V) {
                cVar.f125379c.set(2);
                if (interVideoOutListener != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.obj = strM111952b;
                    messageObtain.what = 16;
                    if (c16456c != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("metrics_data_lrid", c16456c.m112707f());
                        messageObtain.setData(bundle);
                    }
                    cVar.f125380d.sendMessage(messageObtain);
                }
                if (c16456c == null) {
                    c16456c = new C16456c();
                }
                c16456c.m112689a(true);
                C17049a.m114389a(C17049a.this, "2000047", c16456c, interVideoOutListener);
            }
        }

        /* JADX INFO: renamed from: a */
        static /* synthetic */ void m114476a(c cVar, String str, C16456c c16456c) {
            cVar.f125379c.set(2);
            cVar.m114478a(str, c16456c);
        }

        /* JADX INFO: renamed from: a */
        static /* synthetic */ void m114477a(c cVar, String str, String str2, C16456c c16456c) {
            WeakReference<InterVideoOutListener> weakReference = cVar.f125378b;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (cVar.f125380d == null || C17049a.this.f125297U) {
                return;
            }
            C17049a.this.f125297U = true;
            C17049a.m114389a(C17049a.this, "2000127", c16456c, interVideoOutListener);
            if (interVideoOutListener != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                bundle.putBoolean(MBridgeConstans.PROPERTIES_IS_CACHED_CAMPAIGN, true);
                if (c16456c != null) {
                    bundle.putString("metrics_data_lrid", c16456c.m112707f());
                }
                messageObtain.setData(bundle);
                messageObtain.obj = str2;
                messageObtain.what = 17;
                cVar.f125380d.sendMessage(messageObtain);
                if (C16491ah.m112977a().m112988a("l_s_i_l_v_s", false)) {
                    cVar.m114484b(str, str2, c16456c);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m114478a(String str, C16456c c16456c) {
            WeakReference<InterVideoOutListener> weakReference = this.f125378b;
            C17049a.m114389a(C17049a.this, "2000047", c16456c, weakReference != null ? weakReference.get() : null);
            if (this.f125380d != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = str;
                messageObtain.what = 18;
                if (c16456c != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("metrics_data_lrid", c16456c.m112707f());
                    messageObtain.setData(bundle);
                }
                this.f125380d.sendMessage(messageObtain);
            }
        }

        /* JADX INFO: renamed from: b */
        static /* synthetic */ void m114480b(c cVar, String str, String str2, C16456c c16456c) {
            WeakReference<InterVideoOutListener> weakReference = cVar.f125378b;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if ((cVar.f125379c.get() != 1 && cVar.f125379c.get() != 3) || cVar.f125380d == null || C17049a.this.f125297U) {
                return;
            }
            C17049a.this.f125297U = true;
            C17049a.m114389a(C17049a.this, "2000127", c16456c, interVideoOutListener);
            if (interVideoOutListener != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                bundle.putBoolean(MBridgeConstans.PROPERTIES_IS_CACHED_CAMPAIGN, false);
                if (c16456c != null) {
                    bundle.putString("metrics_data_lrid", c16456c.m112707f());
                }
                messageObtain.setData(bundle);
                messageObtain.obj = str2;
                messageObtain.what = 17;
                cVar.f125380d.sendMessage(messageObtain);
                if (C16491ah.m112977a().m112988a("l_s_i_l_v_s", false)) {
                    cVar.m114482a(str, str2, c16456c);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m114481a(C16309b c16309b, C16456c c16456c) {
            String strM111952b;
            if (c16309b == null || c16456c == null) {
                strM111952b = "";
            } else {
                strM111952b = c16309b.m111952b();
                c16456c.m112683a(c16309b);
            }
            if (C17049a.this.f125312m != null) {
                C17049a.this.f125312m.m114354a(C17049a.this.f125303a);
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM114371e = C17049a.this.f125312m.m114371e();
                CampaignEx campaignEx = (C17049a.this.f125291M == null || C17049a.this.f125291M.size() == 0) ? null : (CampaignEx) C17049a.this.f125291M.get(0);
                if (campaignEx == null) {
                    campaignEx = (copyOnWriteArrayListM114371e == null || copyOnWriteArrayListM114371e.size() == 0) ? null : copyOnWriteArrayListM114371e.get(0);
                }
                CampaignEx campaignEx2 = campaignEx;
                if (C17049a.this.f125283E && ((campaignEx2 == null || TextUtils.isEmpty(campaignEx2.getNLRid())) && ((copyOnWriteArrayListM114371e == null || copyOnWriteArrayListM114371e.size() == 0) && C17049a.this.f125312m.m114361a(campaignEx2, true, c16309b, 2, c16456c)))) {
                    return;
                } else {
                    C17049a.this.f125312m.m114354a((InterfaceC17045a) null);
                }
            }
            Handler handler = this.f125380d;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            WeakReference<InterVideoOutListener> weakReference = this.f125378b;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (this.f125379c.get() == 2 || this.f125380d == null) {
                return;
            }
            C17049a.this.f125299W = true;
            if (!C17049a.this.f125301Y || strM111952b.contains("resource load timeout")) {
                C17049a.this.f125300X = true;
            }
            if (C17049a.this.f125298V) {
                this.f125379c.set(2);
            }
            if (C17049a.this.f125299W && C17049a.this.f125300X && !C17049a.this.f125298V) {
                this.f125379c.set(2);
                C17049a.m114389a(C17049a.this, "2000047", c16456c, interVideoOutListener);
                if (interVideoOutListener != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.obj = strM111952b;
                    messageObtain.what = 16;
                    if (c16456c != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("metrics_data_lrid", c16456c.m112707f());
                        messageObtain.setData(bundle);
                    }
                    this.f125380d.sendMessage(messageObtain);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m114482a(String str, String str2, C16456c c16456c) {
            Handler handler = this.f125380d;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            WeakReference<InterVideoOutListener> weakReference = this.f125378b;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (this.f125379c.get() == 2 || this.f125380d == null) {
                return;
            }
            this.f125379c.set(2);
            if (C17049a.this.f125298V) {
                return;
            }
            C17049a.this.f125298V = true;
            if (c16456c == null) {
                c16456c = new C16456c();
            }
            c16456c.m112694b(C17049a.this.f125291M);
            C17049a.m114389a(C17049a.this, "2000048", c16456c, interVideoOutListener);
            if (interVideoOutListener != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                bundle.putString("metrics_data_lrid", c16456c.m112707f());
                messageObtain.setData(bundle);
                messageObtain.obj = str2;
                messageObtain.what = 9;
                this.f125380d.sendMessage(messageObtain);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m114483a(boolean z2) {
            this.f125382f = z2;
        }

        /* JADX INFO: renamed from: b */
        public final void m114484b(String str, String str2, C16456c c16456c) {
            Handler handler = this.f125380d;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            WeakReference<InterVideoOutListener> weakReference = this.f125378b;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (this.f125379c.get() == 2 || this.f125380d == null) {
                return;
            }
            if (this.f125379c.get() == 1) {
                this.f125379c.set(3);
            }
            if (C17049a.this.f125298V) {
                return;
            }
            C17049a.this.f125298V = true;
            if (c16456c == null) {
                c16456c = new C16456c();
            }
            c16456c.m112689a(true);
            c16456c.m112694b(C17049a.this.f125291M);
            C17049a.m114389a(C17049a.this, "2000048", c16456c, interVideoOutListener);
            if (interVideoOutListener != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                bundle.putSerializable("metrics_data_lrid", c16456c.m112707f());
                messageObtain.setData(bundle);
                messageObtain.obj = str2;
                messageObtain.what = 9;
                this.f125380d.sendMessage(messageObtain);
            }
            if (C17049a.this.f125299W) {
                this.f125379c.set(2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.mbridge.msdk.reward.b.a$d */
    /* JADX INFO: loaded from: classes.dex */
    public final class d extends C17240b {

        /* JADX INFO: renamed from: d */
        private C17049a f125384d;

        /* JADX INFO: renamed from: e */
        private Handler f125385e;

        /* JADX INFO: renamed from: f */
        private int f125386f;

        private d(C17049a c17049a, Handler handler) {
            this.f125386f = 0;
            this.f125384d = c17049a;
            this.f125385e = handler;
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: a */
        public final void mo114082a(int i3, String str, String str2) {
            this.f125386f = i3;
            C17049a c17049a = this.f125384d;
            if (c17049a == null || c17049a.f125283E || this.f125384d.f125282D || this.f125384d.f125313n == null || !this.f125384d.f125313n.m115859s(this.f125386f) || this.f125384d.f125316q == null || c.m114473a(this.f125384d.f125316q) == 1 || c.m114473a(this.f125384d.f125316q) == 3 || C17049a.this.f125288J.contains(Integer.valueOf(this.f125386f))) {
                return;
            }
            C17049a.this.f125288J.add(Integer.valueOf(this.f125386f));
            int iM115811A = this.f125384d.f125313n.m115811A() * 1000;
            if (this.f125386f == 4) {
                iM115811A = 3000;
            }
            Handler handler = this.f125385e;
            if (handler == null) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.d.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (d.this.f125384d != null) {
                            d.this.f125384d.m114448a(false, C16457d.m112733a().m112737a(0, C17049a.this.f125282D ? 287 : 94, C17049a.this.f125318s, true, 1));
                        }
                    }
                }, iM115811A);
            } else {
                handler.removeMessages(1001001);
                this.f125385e.sendEmptyMessageDelayed(1001001, iM115811A);
            }
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: a */
        public final void mo114083a(C16456c c16456c) {
            C17049a.this.f125305c = false;
            try {
                C17042a c17042a = new C17042a(C17049a.this.f125318s, C17049a.this.f125282D);
                C17049a c17049a = this.f125384d;
                c17042a.m114241a(c16456c.m112707f(), (c17049a == null || c17049a.f125312m == null) ? "" : this.f125384d.f125312m.f125191c, 3, C17049a.f125275b);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardVideoController", e3.getMessage());
                }
            }
            try {
                C17049a c17049a2 = this.f125384d;
                if (c17049a2 != null) {
                    c17049a2.f125289K = true;
                    if (this.f125384d.f125312m != null) {
                        this.f125384d.f125312m.f125191c = "";
                    }
                    final C17049a c17049a3 = this.f125384d;
                    C16416a.m112553b().execute(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (C17049a.this.f125294R == null) {
                                    C17049a.this.f125294R = C16329g.m112189a(C16315c.m112030m().m111984c());
                                }
                                C16330h c16330hM112192a = C16330h.m112192a(C17049a.this.f125294R);
                                if (c16330hM112192a != null) {
                                    c16330hM112192a.m112195a(C17049a.this.f125318s);
                                }
                            } catch (Throwable unused) {
                                C16489af.m112967b("RewardVideoController", "can't find DailyPlayCapDao");
                            }
                        }
                    });
                    if (C17049a.this.f125283E) {
                        C17049a.this.m114453c();
                    }
                    C17049a c17049a4 = C17049a.this;
                    c17049a4.m114394a("2000130", c16456c, c17049a4.f125315p, "");
                    this.f126014b = true;
                    if (this.f125384d.f125315p != null) {
                        this.f125384d.f125315p.onAdShow(C17049a.this.f125319t);
                        this.f125386f = 2;
                    }
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardVideoController", th.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: a */
        public final void mo114084a(C16456c c16456c, String str) {
            try {
                C17049a c17049a = C17049a.this;
                c17049a.f125305c = false;
                if (this.f125384d != null) {
                    if (c17049a.f125283E) {
                        C17049a.this.m114453c();
                    }
                    this.f125384d.f125289K = false;
                    C17049a.this.m114394a("2000131", c16456c, this.f125384d.f125315p, str);
                    this.f126015c = true;
                    if (this.f125384d.f125315p != null) {
                        try {
                            this.f125384d.f125315p.onShowFail(c16456c, C17049a.this.f125319t, str);
                        } catch (Exception e3) {
                            if (MBridgeConstans.DEBUG) {
                                C16489af.m112967b("RewardVideoController", e3.getMessage());
                            }
                        }
                        this.f125386f = 4;
                    }
                }
            } catch (Exception e4) {
                this.f125386f = 0;
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardVideoController", e4.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: a */
        public final void mo114085a(C16456c c16456c, boolean z2, C17513c c17513c) {
            try {
                C17049a c17049a = this.f125384d;
                if (c17049a != null && c17049a.f125315p != null) {
                    if (c17513c == null) {
                        c17513c = C17513c.m115749b(this.f125384d.f125322w);
                    }
                    if (C17049a.this.f125283E) {
                        C17049a.this.m114453c();
                        C17049a.this.m114450b();
                        C16395b.m112486d(C17049a.this.f125318s, C17049a.this.m114440a());
                    }
                    this.f125384d.f125315p.onAdClose(C17049a.this.f125319t, new RewardInfo(z2, c17513c.m115751a(), String.valueOf(c17513c.m115754b())));
                    this.f125386f = 7;
                    this.f125384d.f125289K = false;
                    C17049a.this.f125288J.clear();
                    this.f125384d = null;
                }
                C16457d.m112733a().m112745a("2000152", c16456c, (InterfaceC16454a) null);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardVideoController", e3.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: a */
        public final void mo114086a(String str, String str2) {
            try {
                C17049a c17049a = this.f125384d;
                if (c17049a == null || c17049a.f125315p == null) {
                    return;
                }
                try {
                    this.f125384d.f125315p.onVideoComplete(C17049a.this.f125319t);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("RewardVideoController", e3.getMessage());
                    }
                }
                this.f125386f = 5;
            } catch (Exception e4) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardVideoController", e4.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: a */
        public final void mo114087a(boolean z2, int i3) {
            try {
                C17049a c17049a = this.f125384d;
                if (c17049a != null && c17049a.f125315p != null) {
                    try {
                        this.f125384d.f125315p.onAdCloseWithIVReward(C17049a.this.f125319t, new RewardInfo(z2, i3));
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("RewardVideoController", e3.getMessage());
                        }
                    }
                }
            } catch (Exception e4) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardVideoController", e4.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: a */
        public final void mo114088a(boolean z2, String str, String str2) {
            try {
                C17049a c17049a = this.f125384d;
                if (c17049a == null || c17049a.f125315p == null) {
                    return;
                }
                if (C17049a.this.f125283E) {
                    C17049a.this.m114453c();
                }
                this.f125384d.f125289K = false;
                try {
                    this.f125384d.f125315p.onVideoAdClicked(z2, C17049a.this.f125319t);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("RewardVideoController", e3.getMessage());
                    }
                }
            } catch (Exception e4) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardVideoController", e4.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
        /* JADX INFO: renamed from: b */
        public final void mo114089b(String str, String str2) {
            try {
                C17049a c17049a = this.f125384d;
                if (c17049a == null || c17049a.f125315p == null) {
                    return;
                }
                try {
                    this.f125384d.f125315p.onEndcardShow(C17049a.this.f125319t);
                    C16320b.m112084a().m112089a(str2 + "_2", 2);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("RewardVideoController", e3.getMessage());
                    }
                }
                this.f125386f = 6;
            } catch (Exception e4) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardVideoController", e4.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private C16456c m114381a(C16458e c16458e) {
        CampaignEx campaignEx;
        C16456c c16456c = null;
        try {
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM115947a = C17521b.getInstance().m115947a(this.f125318s);
            String currentLocalRid = "";
            if (copyOnWriteArrayListM115947a != null && copyOnWriteArrayListM115947a.size() > 0 && (campaignEx = copyOnWriteArrayListM115947a.get(0)) != null) {
                currentLocalRid = campaignEx.getCurrentLocalRid();
            }
            c16456c = TextUtils.isEmpty(currentLocalRid) ? null : C16457d.m112733a().m112750b().get(currentLocalRid);
            if (c16456c != null) {
                c16456c.m112694b(copyOnWriteArrayListM115947a);
                c16456c.m112686a("2000128", c16458e);
                c16456c.m112698c(currentLocalRid);
                c16456c.m112702d(this.f125318s);
                C17052a.m114486a().m114487a("2000128", c16456c);
                return c16456c;
            }
            C16456c c16456c2 = new C16456c();
            try {
                c16456c2.m112702d(this.f125318s);
                c16458e.m112758a("metrics_data_reason", "未获取到待展示的campaign信息 本地new metricsData");
                c16456c2.m112686a("2000128", c16458e);
                if (TextUtils.isEmpty(currentLocalRid)) {
                    c16456c2.m112698c(SameMD5.getMD5(C16494ak.m113061d()));
                } else {
                    c16456c2.m112698c(currentLocalRid);
                    c16456c2.m112694b(copyOnWriteArrayListM115947a);
                    C16457d.m112733a().m112750b().put(currentLocalRid, c16456c2);
                }
                C17052a.m114486a().m114487a("2000128", c16456c2);
                return c16456c2;
            } catch (Exception e3) {
                e = e3;
                c16456c = c16456c2;
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardVideoController", e.getMessage());
                }
                return c16456c;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m114382a(String str) {
        try {
            String md5 = TextUtils.isEmpty(str) ? SameMD5.getMD5(C16494ak.m113061d()) : "";
            String[] strArrSplit = str.split("_");
            if (strArrSplit != null && strArrSplit.length >= 3) {
                md5 = strArrSplit[2];
            }
            return TextUtils.isEmpty(md5) ? SameMD5.getMD5(C16494ak.m113061d()) : md5;
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return "";
            }
            e3.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private CopyOnWriteArrayList<CampaignEx> m114384a(String str, List<CampaignEx> list) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (list != null) {
            try {
                if (list.size() > 0) {
                    int vcn = 1;
                    for (CampaignEx campaignEx : list) {
                        if (campaignEx != null) {
                            if (campaignEx.getVcn() > vcn) {
                                vcn = campaignEx.getVcn();
                            }
                            if (campaignEx.getTokenRule() == 1) {
                                String requestId = campaignEx.getRequestId();
                                if (!TextUtils.isEmpty(requestId)) {
                                    if (linkedHashMap.containsKey(requestId)) {
                                        List list2 = (List) linkedHashMap.get(requestId);
                                        if (list2 != null) {
                                            list2.add(campaignEx);
                                        }
                                    } else {
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(campaignEx);
                                        linkedHashMap.put(requestId, arrayList);
                                    }
                                }
                            } else {
                                String requestId2 = campaignEx.getRequestId();
                                if (!TextUtils.isEmpty(requestId2)) {
                                    if (linkedHashMap2.containsKey(requestId2)) {
                                        List list3 = (List) linkedHashMap2.get(requestId2);
                                        if (list3 != null) {
                                            list3.add(campaignEx);
                                        }
                                    } else {
                                        ArrayList arrayList2 = new ArrayList();
                                        arrayList2.add(campaignEx);
                                        linkedHashMap2.put(requestId2, arrayList2);
                                    }
                                }
                            }
                        }
                    }
                    if (linkedHashMap2.size() + linkedHashMap.size() >= vcn && linkedHashMap.size() > 0 && linkedHashMap.entrySet() != null && linkedHashMap.entrySet().iterator() != null && linkedHashMap.entrySet().iterator().next() != null && ((Map.Entry) linkedHashMap.entrySet().iterator().next()).getValue() != null) {
                        copyOnWriteArrayList.addAll((Collection) ((Map.Entry) linkedHashMap.entrySet().iterator().next()).getValue());
                        C16395b.m112478a(this.f125318s, str, vcn);
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardVideoController", e3.getMessage());
                }
            }
        }
        return copyOnWriteArrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m114385a(int i3, int i4, boolean z2, String str, C16456c c16456c) {
        try {
            C17047c c17047c = this.f125312m;
            if (c17047c == null || !this.f125318s.equals(c17047c.m114348a())) {
                C17047c c17047c2 = new C17047c(this.f125311l, this.f125321v, this.f125318s);
                this.f125312m = c17047c2;
                c17047c2.m114365b(this.f125282D);
                this.f125312m.m114367c(this.f125283E);
            }
            if (this.f125282D) {
                this.f125312m.m114351a(this.f125279A, this.f125280B, this.f125281C);
            }
            this.f125312m.m114350a(this.f125325z);
            this.f125312m.m114356a(this.f125313n);
            a aVar = new a(this.f125312m, i3, z2, str, c16456c);
            aVar.m114471a(i4);
            b bVar = new b(this.f125312m, z2);
            this.f125303a = bVar;
            bVar.m114472a(aVar);
            this.f125312m.m114354a(this.f125303a);
            this.f125312m.m114353a(i3, i4, z2, str, this.f125287I, c16456c);
            this.f125324y.postDelayed(aVar, i4 * 1000);
        } catch (Exception e3) {
            C16309b c16309bM111942b = C16308a.m111942b(880020, e3.getMessage());
            if (c16456c != null) {
                c16456c.m112683a(c16309bM111942b);
                c16456c.m112699c(true);
            }
            m114386a(c16309bM111942b, c16456c);
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardVideoController", e3.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m114386a(C16309b c16309b, C16456c c16456c) {
        if (this.f125316q != null) {
            this.f125300X = true;
            this.f125316q.m114481a(c16309b, c16456c);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m114387a(C16456c c16456c) {
        if (this.f125316q != null) {
            String strM111940a = C16308a.m111940a(880001, "");
            C16309b c16309bM111942b = C16308a.m111942b(880001, "");
            if (c16456c != null) {
                c16456c.m112683a(c16309bM111942b);
                c16456c.m112699c(true);
            }
            c.m114476a(this.f125316q, strM111940a, c16456c);
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114389a(C17049a c17049a, String str, C16456c c16456c, InterVideoOutListener interVideoOutListener) {
        if (c17049a.f125286H) {
            if (c16456c == null) {
                c16456c = new C16456c();
                c16456c.m112694b(c17049a.f125291M);
            }
            try {
                C16458e c16458e = new C16458e();
                if (interVideoOutListener != null) {
                    c16458e.m112758a("listener_state", 1);
                } else {
                    c16458e.m112758a("listener_state", 2);
                }
                c16456c.m112686a(str, c16458e);
                C17052a.m114486a().m114487a(str, c16456c);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114391a(C17049a c17049a, String str, List list) {
        if (list != null) {
            try {
                if (list.size() <= 0 || c17049a.f125298V) {
                    return;
                }
                C16327e.m112141a(C16329g.m112189a(C16315c.m112030m().m111984c())).m112164a((List<CampaignEx>) list, str);
            } catch (Throwable th) {
                C16489af.m112967b("RewardVideoController", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m114392a(String str, int i3) {
        try {
            if (f125273N == null || !C16499ap.m113096b(str)) {
                return;
            }
            f125273N.put(str, Integer.valueOf(i3));
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardVideoController", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m114393a(String str, C16456c c16456c) {
        C17519c c17519c;
        C17519c c17519c2;
        boolean zM114368c;
        try {
            if (this.f125312m == null) {
                m114431r();
            }
            if (this.f125312m != null) {
                C16489af.m112967b("RewardVideoController", "controller 819");
                if (this.f125283E ? m114415e(false) : this.f125312m.m114366b()) {
                    C16489af.m112969c("RewardVideoController", "invoke adapter show isReady");
                    d dVar = new d(this, this.f125324y);
                    f125278f.put(this.f125318s, dVar);
                    this.f125312m.m114355a(dVar, str, this.f125317r, this.f125325z, this.f125320u, c16456c);
                    this.f125305c = false;
                    return;
                }
                if (this.f125283E) {
                    if (this.f125312m == null) {
                        m114431r();
                    }
                    List<C16379c> listM115722a = C17510a.m115721a().m115722a(this.f125318s);
                    if (listM115722a != null && listM115722a.size() > 0) {
                        Iterator<C16379c> it = listM115722a.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                zM114368c = false;
                                break;
                            }
                            C16379c next = it.next();
                            if (next != null) {
                                this.f125312m.m114357a(next.m112259a());
                                this.f125312m.f125192d = next.m112272d();
                                if (this.f125312m.m114368c()) {
                                    zM114368c = true;
                                    break;
                                }
                                C17510a.m115721a().m115742c(this.f125318s, next.m112259a());
                            }
                        }
                    } else {
                        zM114368c = false;
                        break;
                    }
                } else {
                    zM114368c = this.f125312m.m114368c();
                }
                if (zM114368c) {
                    C16489af.m112969c("RewardVideoController", "invoke adapter show isSpareOfferReady");
                    d dVar2 = new d(this, this.f125324y);
                    f125278f.put(this.f125318s, dVar2);
                    this.f125312m.m114355a(dVar2, str, this.f125317r, this.f125325z, this.f125320u, c16456c);
                    this.f125305c = false;
                    return;
                }
            }
            this.f125305c = false;
            m114394a("2000131", c16456c, this.f125315p, "can't show because load is failed");
            if (this.f125315p != null) {
                try {
                    this.f125315p.onShowFail(c16456c, this.f125319t, "can't show because load is failed");
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("RewardVideoController", e3.getMessage());
                    }
                }
            }
            if (this.f125282D || this.f125283E || (c17519c2 = this.f125313n) == null || !c17519c2.m115859s(4) || this.f125316q == null || c.m114473a(this.f125316q) == 1 || c.m114473a(this.f125316q) == 3) {
                return;
            }
            m114448a(false, C16457d.m112733a().m112737a(0, 94, this.f125318s, true, 1));
        } catch (Exception e4) {
            this.f125305c = false;
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardVideoController", e4.getLocalizedMessage());
            }
            m114394a("2000131", c16456c, this.f125315p, "show exception");
            if (this.f125315p != null) {
                try {
                    this.f125315p.onShowFail(c16456c, this.f125319t, "show exception");
                } catch (Exception unused) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("RewardVideoController", e4.getMessage());
                    }
                }
            }
            if (this.f125282D || this.f125283E || (c17519c = this.f125313n) == null || !c17519c.m115859s(4) || this.f125316q == null || c.m114473a(this.f125316q) == 1 || c.m114473a(this.f125316q) == 3) {
                return;
            }
            m114448a(false, C16457d.m112733a().m112737a(0, 94, this.f125318s, true, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m114394a(String str, C16456c c16456c, InterVideoOutListener interVideoOutListener, String str2) {
        if (c16456c == null) {
            try {
                c16456c = new C16456c();
                c16456c.m112694b(this.f125291M);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                    return;
                }
                return;
            }
        }
        C16458e c16458e = new C16458e();
        if (!TextUtils.isEmpty(str2)) {
            c16458e.m112758a("reason", str2);
        }
        if (interVideoOutListener != null) {
            c16458e.m112758a("listener_state", 1);
        } else {
            c16458e.m112758a("listener_state", 2);
        }
        c16456c.m112686a(str, c16458e);
        C17052a.m114486a().m114487a(str, c16456c);
    }

    /* JADX INFO: renamed from: a */
    public static void m114395a(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (concurrentHashMap = f125274O) == null || concurrentHashMap.containsKey(str)) {
            return;
        }
        f125274O.put(str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    /* JADX INFO: renamed from: a */
    private void m114396a(Queue<Integer> queue, boolean z2, String str, C16456c c16456c) {
        Integer numPoll;
        int iIntValue;
        if (queue != null) {
            try {
                if (queue.size() <= 0 || (numPoll = queue.poll()) == null) {
                    iIntValue = 25;
                } else {
                    iIntValue = numPoll.intValue();
                }
            } catch (Exception e3) {
                C16309b c16309bM111942b = C16308a.m111942b(880020, "load mv api error:" + e3.getMessage());
                if (c16456c != null) {
                    c16456c.m112683a(c16309bM111942b);
                    c16456c.m112699c(true);
                }
                m114386a(c16309bM111942b, c16456c);
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardVideoController", e3.getMessage());
                    return;
                }
                return;
            }
        } else {
            iIntValue = 25;
        }
        try {
            m114385a(1, iIntValue, z2, str, c16456c);
        } catch (Exception e4) {
            C16309b c16309bM111942b2 = C16308a.m111942b(880020, "load mv api error:" + e4.getMessage());
            if (c16456c != null) {
                c16456c.m112683a(c16309bM111942b2);
                c16456c.m112699c(true);
            }
            m114386a(c16309bM111942b2, c16456c);
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardVideoController", e4.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m114397a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, C17047c c17047c) {
        CampaignEx campaignEx = copyOnWriteArrayList.get(0);
        boolean zIsEmpty = TextUtils.isEmpty(campaignEx.getCMPTEntryUrl());
        boolean z2 = !zIsEmpty;
        int nscpt = campaignEx.getNscpt();
        this.f125306g = false;
        this.f125307h = false;
        this.f125308i = false;
        this.f125309j = false;
        this.f125310k = false;
        C17046b.m114250a().m114262a(this.f125311l, z2, nscpt, this.f125283E, this.f125282D ? 287 : 94, this.f125321v, this.f125318s, campaignEx.getRequestId(), copyOnWriteArrayList, new AnonymousClass2(campaignEx, z2, c17047c, nscpt), new C17046b.i(campaignEx, copyOnWriteArrayList, z2, nscpt) { // from class: com.mbridge.msdk.reward.b.a.3

            /* JADX INFO: renamed from: a */
            C16456c f125346a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ CampaignEx f125347b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ CopyOnWriteArrayList f125348c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ boolean f125349d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ int f125350e;

            {
                this.f125347b = campaignEx;
                this.f125348c = copyOnWriteArrayList;
                this.f125349d = z2;
                this.f125350e = nscpt;
                this.f125346a = C16457d.m112733a().m112750b().get(campaignEx.getLocalRequestId());
            }

            @Override // com.mbridge.msdk.reward.adapter.C17046b.i
            /* JADX INFO: renamed from: a */
            public final void mo114284a(String str, String str2, C16309b c16309b) {
                String unitId = c16309b == null ? "" : c16309b.m111957d().getUnitId();
                C17049a c17049a = C17049a.this;
                C17049a.m114391a(c17049a, unitId, c17049a.f125304aa);
                if (c16309b != null) {
                    c16309b.m111949a("errorCode: 3202 errorMessage: temp resource download failed");
                }
                if (this.f125346a == null) {
                    this.f125346a = new C16456c();
                }
                this.f125346a.m112694b(this.f125348c);
                this.f125346a.m112683a(c16309b);
                if (!this.f125349d && C17049a.this.f125316q != null) {
                    if (C17049a.this.f125309j) {
                        return;
                    }
                    C17049a.this.f125309j = true;
                    c.m114475a(C17049a.this.f125316q, c16309b, this.f125346a);
                    return;
                }
                if (this.f125350e != 1 || C17049a.this.f125309j || C17049a.this.f125316q == null) {
                    return;
                }
                C17049a.this.f125309j = true;
                c.m114475a(C17049a.this.f125316q, c16309b, this.f125346a);
            }

            @Override // com.mbridge.msdk.reward.adapter.C17046b.i
            /* JADX INFO: renamed from: a */
            public final void mo114285a(String str, String str2, String str3, String str4) {
            }
        });
        if (zIsEmpty) {
            return;
        }
        C17046b.m114250a().m114261a(this.f125311l, campaignEx, this.f125321v, this.f125318s, campaignEx.getRequestId(), new AnonymousClass4(campaignEx, copyOnWriteArrayList, c17047c, z2, nscpt));
    }

    /* JADX INFO: renamed from: a */
    private void m114398a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str, C16456c c16456c) {
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        try {
            C16458e c16458e = new C16458e();
            c16458e.m112758a("cache", 1);
            c16456c.m112686a("2000127", c16458e);
            c16456c.m112686a("2000048", c16458e);
            c16456c.m112688a(copyOnWriteArrayList);
        } catch (Exception e3) {
            C16489af.m112967b("RewardVideoController", e3.getMessage());
        }
        this.f125301Y = true;
        this.f125316q.m114483a(this.f125283E);
        c.m114477a(this.f125316q, this.f125321v, this.f125318s, c16456c);
        CampaignEx campaignEx = copyOnWriteArrayList.get(0);
        m114395a(campaignEx.getRequestId(), str);
        C17047c c17047c = this.f125312m;
        if (c17047c == null || !c17047c.m114363a(copyOnWriteArrayList, true ^ TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt())) {
            m114397a(copyOnWriteArrayList, this.f125312m);
        } else {
            m114446a(copyOnWriteArrayList);
            this.f125316q.m114484b(this.f125321v, this.f125318s, c16456c);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m114399a(boolean z2, C16456c c16456c) {
        if (!this.f125286H) {
            if (z2) {
                this.f125286H = z2;
            }
        } else if (z2) {
            String strM111940a = C16308a.m111940a(880016, "errorCode: 3501 errorMessage: current unit is loading");
            C16309b c16309bM111942b = C16308a.m111942b(880016, "errorCode: 3501 errorMessage: current unit is loading");
            if (c16456c != null) {
                c16456c.m112683a(c16309bM111942b);
                c16456c.m112699c(true);
            }
            this.f125316q.m114478a(strM111940a, c16456c);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m114400a(boolean z2, String str, C16456c c16456c) {
        C17042a c17042a;
        C17042a c17042a2;
        if (this.f125316q != null) {
            if (!this.f125283E) {
                this.f125301Y = m114409c(this.f125318s, c16456c.m112707f());
                if (!this.f125301Y) {
                    if (!m114432s()) {
                        this.f125301Y = false;
                        C17047c c17047c = this.f125312m;
                        if (c17047c != null) {
                            c17047c.m114359a(this.f125302Z);
                        }
                        this.f125316q.m114483a(this.f125283E);
                        m114396a(this.f125292P, z2, str, c16456c);
                        return;
                    }
                    if (z2) {
                        if (this.f125316q != null) {
                            String strM111940a = C16308a.m111940a(880019, "");
                            c16456c.m112683a(C16308a.m111942b(880019, ""));
                            c16456c.m112699c(true);
                            c.m114476a(this.f125316q, strM111940a, c16456c);
                            return;
                        }
                        return;
                    }
                    this.f125301Y = false;
                    C17047c c17047c2 = this.f125312m;
                    if (c17047c2 != null) {
                        c17047c2.m114359a(this.f125302Z);
                    }
                    this.f125316q.m114483a(this.f125283E);
                    m114396a(this.f125292P, z2, str, c16456c);
                    return;
                }
                if (m114432s()) {
                    C16489af.m112964a("RewardVideoController", "非BID，本地存在可用的缓存，超过上限");
                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f125302Z;
                    if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                        Iterator<CampaignEx> it = this.f125302Z.iterator();
                        while (it.hasNext()) {
                            C17510a.m115721a().m115729a(it.next(), this.f125318s);
                        }
                    }
                    C17047c c17047c3 = this.f125312m;
                    if (c17047c3 != null) {
                        c17047c3.m114359a(this.f125302Z);
                    }
                    if (!z2) {
                        this.f125301Y = false;
                        this.f125316q.m114483a(this.f125283E);
                        m114396a(this.f125292P, z2, str, c16456c);
                        return;
                    } else {
                        if (this.f125316q != null) {
                            String strM111940a2 = C16308a.m111940a(880019, "");
                            c16456c.m112683a(C16308a.m111942b(880019, ""));
                            c16456c.m112699c(true);
                            c.m114476a(this.f125316q, strM111940a2, c16456c);
                            return;
                        }
                        return;
                    }
                }
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.f125302Z;
                if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.size() <= 0) {
                    return;
                }
                try {
                    C16458e c16458e = new C16458e();
                    c16458e.m112758a("cache", 1);
                    c16456c.m112686a("2000127", c16458e);
                    c16456c.m112686a("2000048", c16458e);
                    c16456c.m112688a(copyOnWriteArrayList2);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("RewardVideoController", e3.getMessage());
                    }
                }
                c.m114477a(this.f125316q, this.f125321v, this.f125318s, c16456c);
                CampaignEx campaignEx = copyOnWriteArrayList2.get(0);
                this.f125316q.m114483a(this.f125283E);
                C17047c c17047c4 = this.f125312m;
                if (c17047c4 == null || !c17047c4.m114363a(copyOnWriteArrayList2, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt())) {
                    m114397a(copyOnWriteArrayList2, this.f125312m);
                } else {
                    m114446a(copyOnWriteArrayList2);
                    this.f125316q.m114484b(this.f125321v, this.f125318s, c16456c);
                }
                if (this.f125295S) {
                    C17047c c17047c5 = this.f125312m;
                    if (c17047c5 != null) {
                        c17047c5.m114359a(this.f125302Z);
                    }
                    m114396a(this.f125292P, z2, str, c16456c);
                    return;
                }
                return;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM115726a = C17510a.m115721a().m115726a(this.f125318s, 1, this.f125283E, "");
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM114384a = null;
            if (copyOnWriteArrayListM115726a == null || copyOnWriteArrayListM115726a.size() <= 0) {
                if (m114432s()) {
                    C17510a.m115721a().m115730a(this.f125318s, str);
                    if (!z2 || this.f125316q == null) {
                        return;
                    }
                    String strM111940a3 = C16308a.m111940a(880019, "");
                    C16309b c16309bM111942b = C16308a.m111942b(880019, "");
                    if (c16456c != null) {
                        c16456c.m112683a(c16309bM111942b);
                        c16456c.m112699c(true);
                    }
                    c.m114476a(this.f125316q, strM111940a3, c16456c);
                    return;
                }
                try {
                    C17042a c17042a3 = new C17042a(this.f125318s, this.f125282D);
                    C16306c c16306c = new C16306c();
                    if (c17042a3.m114243a(str)) {
                        if (this.f125312m == null) {
                            C17047c c17047c6 = new C17047c(this.f125311l, this.f125321v, this.f125318s);
                            this.f125312m = c17047c6;
                            c17047c6.m114365b(this.f125282D);
                            this.f125312m.m114367c(this.f125283E);
                            if (this.f125282D) {
                                this.f125312m.m114351a(this.f125279A, this.f125280B, this.f125281C);
                            }
                            this.f125312m.m114350a(this.f125325z);
                            this.f125312m.m114356a(this.f125313n);
                        }
                        c17042a = c17042a3;
                        c16306c = c17042a3.m114239a(str, c16456c, (CampaignEx) null, new C16309b(880038), 1, this.f125312m);
                        if (c16306c != null && c16306c.m111937g() == C16306c.f122682d && c16306c.m111925a() != null && c16306c.m111925a().size() > 0 && this.f125312m != null) {
                            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM111925a = c16306c.m111925a();
                            if (copyOnWriteArrayListM115726a != null) {
                                ArrayList arrayList = new ArrayList();
                                for (CampaignEx campaignEx2 : copyOnWriteArrayListM115726a) {
                                    if (campaignEx2 != null) {
                                        String requestId = campaignEx2.getRequestId();
                                        if (!TextUtils.isEmpty(requestId)) {
                                            for (int i3 = 0; i3 < copyOnWriteArrayListM111925a.size(); i3++) {
                                                CampaignEx campaignEx3 = copyOnWriteArrayListM111925a.get(i3);
                                                if (campaignEx3 != null) {
                                                    if (requestId.equals(campaignEx3.getRequestId())) {
                                                        break;
                                                    } else if (i3 == copyOnWriteArrayListM111925a.size() - 1) {
                                                        arrayList.add(campaignEx2);
                                                    }
                                                }
                                            }
                                            if (copyOnWriteArrayListM111925a.size() != 0) {
                                                break;
                                            }
                                            arrayList.add(campaignEx2);
                                            break;
                                        }
                                    }
                                }
                                this.f125312m.m114359a(arrayList);
                            }
                            this.f125312m.m114360a(c16306c.m111925a(), false, true);
                            copyOnWriteArrayListM114384a = new CopyOnWriteArrayList<>(c16306c.m111925a());
                        }
                    } else {
                        c17042a = c17042a3;
                        copyOnWriteArrayListM114384a = m114384a(str, copyOnWriteArrayListM115726a);
                        if (copyOnWriteArrayListM114384a.size() > 0) {
                            C16324b.m112119a(C16315c.m112030m().m111984c()).m112124a(str, copyOnWriteArrayListM114384a);
                        }
                        c16306c.m111934d("cb is closed 2");
                        c16306c.m111926a(C16306c.f122681c);
                    }
                    c17042a.m114240a(c16456c, str, c16306c, (List<C16304a.a>) null, (JSONObject) null, 1);
                    if (copyOnWriteArrayListM114384a != null && copyOnWriteArrayListM114384a.size() > 0) {
                        m114398a(copyOnWriteArrayListM114384a, str, c16456c);
                        if (this.f125312m != null && !c17042a.m114243a(str)) {
                            this.f125312m.m114359a(copyOnWriteArrayListM114384a);
                        }
                    }
                } catch (Exception e4) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("RewardVideoController", e4.getMessage());
                    }
                }
                this.f125301Y = false;
                this.f125316q.m114483a(this.f125283E);
                m114396a(this.f125292P, z2, str, c16456c);
                return;
            }
            if (m114432s()) {
                C17510a.m115721a().m115730a(this.f125318s, str);
                if (!z2 || this.f125316q == null) {
                    return;
                }
                String strM111940a4 = C16308a.m111940a(880019, "");
                C16309b c16309bM111942b2 = C16308a.m111942b(880019, "");
                if (c16456c != null) {
                    c16456c.m112683a(c16309bM111942b2);
                    c16456c.m112699c(true);
                }
                c.m114476a(this.f125316q, strM111940a4, c16456c);
                return;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList3 = new CopyOnWriteArrayList<>();
            if (copyOnWriteArrayListM115726a.size() > 0 && !TextUtils.isEmpty(str)) {
                for (CampaignEx campaignEx4 : copyOnWriteArrayListM115726a) {
                    if (campaignEx4 != null && str.equals(campaignEx4.getBidToken())) {
                        copyOnWriteArrayList3.add(campaignEx4);
                    }
                }
            }
            if (copyOnWriteArrayList3.size() > 0) {
                m114398a(copyOnWriteArrayList3, str, c16456c);
                return;
            }
            try {
                C17042a c17042a4 = new C17042a(this.f125318s, this.f125282D);
                C16306c c16306c2 = new C16306c();
                if (c17042a4.m114243a(str)) {
                    if (this.f125312m == null) {
                        C17047c c17047c7 = new C17047c(this.f125311l, this.f125321v, this.f125318s);
                        this.f125312m = c17047c7;
                        c17047c7.m114365b(this.f125282D);
                        this.f125312m.m114367c(this.f125283E);
                        if (this.f125282D) {
                            this.f125312m.m114351a(this.f125279A, this.f125280B, this.f125281C);
                        }
                        this.f125312m.m114350a(this.f125325z);
                        this.f125312m.m114356a(this.f125313n);
                    }
                    c17042a2 = c17042a4;
                    c16306c2 = c17042a4.m114239a(str, c16456c, (CampaignEx) null, new C16309b(880038), 1, this.f125312m);
                    if (c16306c2 != null && c16306c2.m111937g() == C16306c.f122682d && c16306c2.m111925a() != null && c16306c2.m111925a().size() > 0 && this.f125312m != null) {
                        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM111925a2 = c16306c2.m111925a();
                        ArrayList arrayList2 = new ArrayList();
                        for (CampaignEx campaignEx5 : copyOnWriteArrayListM115726a) {
                            if (campaignEx5 != null) {
                                String requestId2 = campaignEx5.getRequestId();
                                if (!TextUtils.isEmpty(requestId2)) {
                                    for (int i4 = 0; i4 < copyOnWriteArrayListM111925a2.size(); i4++) {
                                        CampaignEx campaignEx6 = copyOnWriteArrayListM111925a2.get(i4);
                                        if (campaignEx6 != null) {
                                            if (requestId2.equals(campaignEx6.getRequestId())) {
                                                break;
                                            } else if (i4 == copyOnWriteArrayListM111925a2.size() - 1) {
                                                arrayList2.add(campaignEx5);
                                            }
                                        }
                                    }
                                    if (copyOnWriteArrayListM111925a2.size() != 0) {
                                        break;
                                    }
                                    arrayList2.add(campaignEx5);
                                    break;
                                }
                            }
                        }
                        this.f125312m.m114359a(arrayList2);
                        this.f125312m.m114360a(c16306c2.m111925a(), false, true);
                        copyOnWriteArrayListM114384a = new CopyOnWriteArrayList<>(c16306c2.m111925a());
                    }
                } else {
                    c17042a2 = c17042a4;
                    copyOnWriteArrayListM114384a = m114384a(str, copyOnWriteArrayListM115726a);
                    if (copyOnWriteArrayListM114384a.size() > 0) {
                        C16324b.m112119a(C16315c.m112030m().m111984c()).m112124a(str, copyOnWriteArrayListM114384a);
                    }
                    c16306c2.m111934d("cb is closed");
                    c16306c2.m111926a(C16306c.f122681c);
                }
                c17042a2.m114240a(c16456c, str, c16306c2, (List<C16304a.a>) null, (JSONObject) null, 1);
                if (copyOnWriteArrayListM114384a != null && copyOnWriteArrayListM114384a.size() > 0) {
                    m114398a(copyOnWriteArrayListM114384a, str, c16456c);
                    if (this.f125312m != null && !c17042a2.m114243a(str)) {
                        this.f125312m.m114359a(copyOnWriteArrayListM114384a);
                    }
                }
            } catch (Exception e5) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardVideoController", e5.getMessage());
                }
            }
            this.f125301Y = false;
            this.f125316q.m114483a(this.f125283E);
            m114396a(this.f125292P, z2, str, c16456c);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m114402a(List<C16379c> list, String str) {
        if (list == null) {
            return false;
        }
        for (C16379c c16379c : list) {
            if (c16379c != null && str.equals(c16379c.m112264b())) {
                this.f125312m.m114357a(c16379c.m112259a());
                this.f125312m.f125192d = c16379c.m112272d();
                if (this.f125312m.m114366b()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0080 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:34:0x0080, B:36:0x0086, B:38:0x0093, B:40:0x009f, B:45:0x00b8, B:48:0x00c4, B:50:0x00ca, B:51:0x00d7, B:53:0x00dd, B:55:0x00ec, B:58:0x00f3, B:60:0x00f8, B:37:0x008f, B:29:0x0075, B:31:0x0079, B:4:0x000b, B:6:0x0017, B:8:0x001f, B:10:0x0025, B:11:0x0029, B:13:0x002f, B:16:0x003f, B:18:0x0049, B:20:0x004f, B:21:0x0057, B:23:0x005d, B:25:0x0065, B:27:0x0071), top: B:66:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0086 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:34:0x0080, B:36:0x0086, B:38:0x0093, B:40:0x009f, B:45:0x00b8, B:48:0x00c4, B:50:0x00ca, B:51:0x00d7, B:53:0x00dd, B:55:0x00ec, B:58:0x00f3, B:60:0x00f8, B:37:0x008f, B:29:0x0075, B:31:0x0079, B:4:0x000b, B:6:0x0017, B:8:0x001f, B:10:0x0025, B:11:0x0029, B:13:0x002f, B:16:0x003f, B:18:0x0049, B:20:0x004f, B:21:0x0057, B:23:0x005d, B:25:0x0065, B:27:0x0071), top: B:66:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008f A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:34:0x0080, B:36:0x0086, B:38:0x0093, B:40:0x009f, B:45:0x00b8, B:48:0x00c4, B:50:0x00ca, B:51:0x00d7, B:53:0x00dd, B:55:0x00ec, B:58:0x00f3, B:60:0x00f8, B:37:0x008f, B:29:0x0075, B:31:0x0079, B:4:0x000b, B:6:0x0017, B:8:0x001f, B:10:0x0025, B:11:0x0029, B:13:0x002f, B:16:0x003f, B:18:0x0049, B:20:0x004f, B:21:0x0057, B:23:0x005d, B:25:0x0065, B:27:0x0071), top: B:66:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009f A[Catch: Exception -> 0x007d, TRY_LEAVE, TryCatch #0 {Exception -> 0x007d, blocks: (B:34:0x0080, B:36:0x0086, B:38:0x0093, B:40:0x009f, B:45:0x00b8, B:48:0x00c4, B:50:0x00ca, B:51:0x00d7, B:53:0x00dd, B:55:0x00ec, B:58:0x00f3, B:60:0x00f8, B:37:0x008f, B:29:0x0075, B:31:0x0079, B:4:0x000b, B:6:0x0017, B:8:0x001f, B:10:0x0025, B:11:0x0029, B:13:0x002f, B:16:0x003f, B:18:0x0049, B:20:0x004f, B:21:0x0057, B:23:0x005d, B:25:0x0065, B:27:0x0071), top: B:66:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c4 A[Catch: Exception -> 0x007d, TRY_ENTER, TryCatch #0 {Exception -> 0x007d, blocks: (B:34:0x0080, B:36:0x0086, B:38:0x0093, B:40:0x009f, B:45:0x00b8, B:48:0x00c4, B:50:0x00ca, B:51:0x00d7, B:53:0x00dd, B:55:0x00ec, B:58:0x00f3, B:60:0x00f8, B:37:0x008f, B:29:0x0075, B:31:0x0079, B:4:0x000b, B:6:0x0017, B:8:0x001f, B:10:0x0025, B:11:0x0029, B:13:0x002f, B:16:0x003f, B:18:0x0049, B:20:0x004f, B:21:0x0057, B:23:0x005d, B:25:0x0065, B:27:0x0071), top: B:66:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:34:0x0080, B:36:0x0086, B:38:0x0093, B:40:0x009f, B:45:0x00b8, B:48:0x00c4, B:50:0x00ca, B:51:0x00d7, B:53:0x00dd, B:55:0x00ec, B:58:0x00f3, B:60:0x00f8, B:37:0x008f, B:29:0x0075, B:31:0x0079, B:4:0x000b, B:6:0x0017, B:8:0x001f, B:10:0x0025, B:11:0x0029, B:13:0x002f, B:16:0x003f, B:18:0x0049, B:20:0x004f, B:21:0x0057, B:23:0x005d, B:25:0x0065, B:27:0x0071), top: B:66:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00dd A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:34:0x0080, B:36:0x0086, B:38:0x0093, B:40:0x009f, B:45:0x00b8, B:48:0x00c4, B:50:0x00ca, B:51:0x00d7, B:53:0x00dd, B:55:0x00ec, B:58:0x00f3, B:60:0x00f8, B:37:0x008f, B:29:0x0075, B:31:0x0079, B:4:0x000b, B:6:0x0017, B:8:0x001f, B:10:0x0025, B:11:0x0029, B:13:0x002f, B:16:0x003f, B:18:0x0049, B:20:0x004f, B:21:0x0057, B:23:0x005d, B:25:0x0065, B:27:0x0071), top: B:66:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ec A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:34:0x0080, B:36:0x0086, B:38:0x0093, B:40:0x009f, B:45:0x00b8, B:48:0x00c4, B:50:0x00ca, B:51:0x00d7, B:53:0x00dd, B:55:0x00ec, B:58:0x00f3, B:60:0x00f8, B:37:0x008f, B:29:0x0075, B:31:0x0079, B:4:0x000b, B:6:0x0017, B:8:0x001f, B:10:0x0025, B:11:0x0029, B:13:0x002f, B:16:0x003f, B:18:0x0049, B:20:0x004f, B:21:0x0057, B:23:0x005d, B:25:0x0065, B:27:0x0071), top: B:66:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f8 A[Catch: Exception -> 0x007d, TRY_LEAVE, TryCatch #0 {Exception -> 0x007d, blocks: (B:34:0x0080, B:36:0x0086, B:38:0x0093, B:40:0x009f, B:45:0x00b8, B:48:0x00c4, B:50:0x00ca, B:51:0x00d7, B:53:0x00dd, B:55:0x00ec, B:58:0x00f3, B:60:0x00f8, B:37:0x008f, B:29:0x0075, B:31:0x0079, B:4:0x000b, B:6:0x0017, B:8:0x001f, B:10:0x0025, B:11:0x0029, B:13:0x002f, B:16:0x003f, B:18:0x0049, B:20:0x004f, B:21:0x0057, B:23:0x005d, B:25:0x0065, B:27:0x0071), top: B:66:0x0009, inners: #1 }] */
    /* JADX INFO: renamed from: b */
    private C16456c m114403b(boolean z2, String str, C16458e c16458e) {
        List<String> listM112178e;
        String strM114382a;
        String str2;
        C16456c c16456c;
        C16456c c16456c2 = new C16456c();
        try {
            if (z2) {
                try {
                    C16327e c16327eM112141a = C16327e.m112141a(C16329g.m112189a(this.f125311l));
                    if (c16327eM112141a != null && (listM112178e = c16327eM112141a.m112178e(this.f125318s)) != null && listM112178e.size() > 0) {
                        Iterator<String> it = listM112178e.iterator();
                        while (it.hasNext()) {
                            C16457d.m112733a().m112751b(it.next());
                        }
                    }
                    LinkedHashMap<String, C16456c> linkedHashMapM112750b = C16457d.m112733a().m112750b();
                    if (linkedHashMapM112750b == null || linkedHashMapM112750b.size() <= 0) {
                        if (TextUtils.isEmpty(str)) {
                            strM114382a = SameMD5.getMD5(C16494ak.m113061d());
                        } else {
                            strM114382a = m114382a(str);
                        }
                        c16456c2 = C16457d.m112733a().m112736a(strM114382a, "");
                        if (c16456c2 == null) {
                            c16456c = new C16456c();
                            try {
                                C16457d.m112733a().m112750b().put(strM114382a, c16456c);
                                c16456c.m112703d(true);
                                c16456c2 = c16456c;
                            } catch (Exception e3) {
                                e = e3;
                                c16456c2 = c16456c;
                                if (MBridgeConstans.DEBUG) {
                                    C16489af.m112967b("RewardVideoController", e.getMessage());
                                }
                            }
                        }
                        c16456c2.m112698c(strM114382a);
                        c16456c2.m112702d(this.f125318s);
                        if (c16458e != null) {
                            if (c16458e.m112760a("adtp")) {
                                c16456c2.m112692b(Integer.parseInt((String) c16458e.m112761b("adtp")));
                            }
                            if (c16458e.m112760a(CampaignEx.JSON_KEY_HB)) {
                                str2 = (String) c16458e.m112761b(CampaignEx.JSON_KEY_HB);
                                c16456c2.m112716i(str2);
                                if (str2.equals("1")) {
                                    c16456c2.m112706e(str);
                                }
                            }
                        }
                        c16456c2.m112693b(z2 ? "2" : "1");
                        if (z2) {
                            C17052a.m114486a().m114487a("2000123", c16456c2);
                        }
                    } else {
                        Iterator<Map.Entry<String, C16456c>> it2 = linkedHashMapM112750b.entrySet().iterator();
                        while (it2.hasNext()) {
                            Map.Entry<String, C16456c> next = it2.next();
                            if (next != null && next.getValue().m112731s()) {
                                it2.remove();
                            }
                        }
                        if (TextUtils.isEmpty(str)) {
                            strM114382a = SameMD5.getMD5(C16494ak.m113061d());
                        } else {
                            strM114382a = m114382a(str);
                        }
                        c16456c2 = C16457d.m112733a().m112736a(strM114382a, "");
                        if (c16456c2 == null) {
                            c16456c = new C16456c();
                            C16457d.m112733a().m112750b().put(strM114382a, c16456c);
                            c16456c.m112703d(true);
                            c16456c2 = c16456c;
                        }
                        c16456c2.m112698c(strM114382a);
                        c16456c2.m112702d(this.f125318s);
                        if (c16458e != null) {
                            if (c16458e.m112760a("adtp")) {
                                c16456c2.m112692b(Integer.parseInt((String) c16458e.m112761b("adtp")));
                            }
                            if (c16458e.m112760a(CampaignEx.JSON_KEY_HB)) {
                                str2 = (String) c16458e.m112761b(CampaignEx.JSON_KEY_HB);
                                c16456c2.m112716i(str2);
                                if (str2.equals("1")) {
                                    c16456c2.m112706e(str);
                                }
                            }
                        }
                        c16456c2.m112693b(z2 ? "2" : "1");
                        if (z2) {
                            C17052a.m114486a().m114487a("2000123", c16456c2);
                        }
                    }
                } catch (Exception e4) {
                    if (MBridgeConstans.DEBUG) {
                        e4.printStackTrace();
                    }
                }
            } else {
                if (TextUtils.isEmpty(str)) {
                    strM114382a = SameMD5.getMD5(C16494ak.m113061d());
                } else {
                    strM114382a = m114382a(str);
                }
                c16456c2 = C16457d.m112733a().m112736a(strM114382a, "");
                if (c16456c2 == null) {
                    c16456c = new C16456c();
                    C16457d.m112733a().m112750b().put(strM114382a, c16456c);
                    c16456c.m112703d(true);
                    c16456c2 = c16456c;
                }
                c16456c2.m112698c(strM114382a);
                c16456c2.m112702d(this.f125318s);
                if (c16458e != null) {
                    if (c16458e.m112760a("adtp")) {
                        c16456c2.m112692b(Integer.parseInt((String) c16458e.m112761b("adtp")));
                    }
                    if (c16458e.m112760a(CampaignEx.JSON_KEY_HB)) {
                        str2 = (String) c16458e.m112761b(CampaignEx.JSON_KEY_HB);
                        c16456c2.m112716i(str2);
                        if (str2.equals("1")) {
                            c16456c2.m112706e(str);
                        }
                    }
                }
                c16456c2.m112693b(z2 ? "2" : "1");
                if (z2) {
                    C17052a.m114486a().m114487a("2000123", c16456c2);
                }
            }
        } catch (Exception e5) {
            e = e5;
        }
        return c16456c2;
    }

    /* JADX INFO: renamed from: b */
    private void m114405b(C16456c c16456c) {
        if (this.f125316q != null) {
            C16309b c16309bM111942b = C16308a.m111942b(880035, "");
            if (c16456c != null) {
                c16456c.m112683a(c16309bM111942b);
                c16456c.m112699c(true);
            }
            c.m114476a(this.f125316q, "bidToken is empty", c16456c);
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m114409c(String str, String str2) {
        try {
            C17047c c17047c = this.f125312m;
            if (c17047c == null || !str.equals(c17047c.m114348a())) {
                C17047c c17047c2 = new C17047c(this.f125311l, this.f125321v, str);
                this.f125312m = c17047c2;
                c17047c2.m114365b(this.f125282D);
                this.f125312m.m114367c(this.f125283E);
            }
            this.f125312m.m114350a(this.f125325z);
            this.f125312m.m114356a(this.f125313n);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardVideoController", e3.getMessage());
            }
        }
        List<CampaignEx> listM115723a = C17510a.m115721a().m115723a(str, 1, this.f125283E);
        this.f125304aa = C17510a.m115721a().m115736b(str, 1, this.f125283E);
        if (listM115723a == null || listM115723a.size() <= 0) {
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f125302Z;
            if (copyOnWriteArrayList == null) {
                return false;
            }
            copyOnWriteArrayList.clear();
            return false;
        }
        C17510a.m115721a().m115733a(str, listM115723a, str2);
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.f125302Z;
        if (copyOnWriteArrayList2 == null) {
            this.f125302Z = new CopyOnWriteArrayList<>();
        } else {
            copyOnWriteArrayList2.clear();
        }
        for (CampaignEx campaignEx : listM115723a) {
            campaignEx.setLocalRequestId(str2);
            this.f125302Z.add(campaignEx);
        }
        m114446a(this.f125302Z);
        return true;
    }

    /* JADX INFO: renamed from: d */
    private void m114411d(String str, String str2) {
        try {
            C16456c c16456c = new C16456c();
            c16456c.m112702d(this.f125318s);
            c16456c.m112692b(this.f125282D ? 287 : 94);
            C16458e c16458e = new C16458e();
            c16458e.m112758a("event_name", str);
            c16458e.m112758a("reason", str2);
            c16456c.m112686a("m_temp_is_ready_check", c16458e);
            C17052a.m114486a().m114487a("m_temp_is_ready_check", c16456c);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m114415e(boolean z2) {
        if (z2) {
            m114411d("is_ready_start", "");
        }
        if (this.f125312m == null) {
            m114431r();
        }
        List<C16379c> listM115722a = C17510a.m115721a().m115722a(this.f125318s);
        if (listM115722a == null || listM115722a.size() <= 0) {
            if (!z2) {
                return false;
            }
            m114411d("is_ready_ctir_false", "no effective campaign list");
            return false;
        }
        String strM112482b = C16395b.m112482b(this.f125318s);
        boolean zM114402a = TextUtils.isEmpty(strM112482b) ? false : m114402a(listM115722a, strM112482b);
        if (z2) {
            m114411d("is_ready_ctir_" + zM114402a, "");
        }
        if (zM114402a) {
            return zM114402a;
        }
        for (C16379c c16379c : listM115722a) {
            if (c16379c != null) {
                this.f125312m.m114357a(c16379c.m112259a());
                this.f125312m.f125192d = c16379c.m112272d();
                if (this.f125312m.m114370d(z2)) {
                    return true;
                }
            }
        }
        return zM114402a;
    }

    public static void insertExcludeId(String str, CampaignEx campaignEx) {
        if (TextUtils.isEmpty(str) || campaignEx == null || C16315c.m112030m().m111984c() == null) {
            return;
        }
        C16331i c16331iM112197a = C16331i.m112197a(C16329g.m112189a(C16315c.m112030m().m111984c()));
        C16382f c16382f = new C16382f();
        c16382f.m112307a(System.currentTimeMillis());
        c16382f.m112310b(str);
        c16382f.m112308a(campaignEx.getId());
        c16331iM112197a.m112199a(c16382f);
    }

    /* JADX INFO: renamed from: p */
    private void m114426p() {
        C16327e.m112141a(C16329g.m112189a(this.f125311l)).m112151a(this.f125318s);
    }

    /* JADX INFO: renamed from: q */
    private void m114428q() {
        try {
            List<CampaignEx> listM112167b = C16327e.m112141a(C16329g.m112189a(this.f125311l)).m112167b(this.f125318s);
            if (listM112167b == null || listM112167b.size() <= 0) {
                return;
            }
            for (CampaignEx campaignEx : listM112167b) {
                if (TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
                    C17509a.m115709b(campaignEx.getAdType(), campaignEx);
                } else {
                    C17509a.m115711b(this.f125318s + "_" + campaignEx.getRequestId() + "_" + campaignEx.getCMPTEntryUrl());
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().m112255e())) {
                        C17509a.m115711b(this.f125318s + "_" + campaignEx.getId() + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().m112255e());
                    }
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardVideoController", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private void m114431r() {
        C17047c c17047c = new C17047c(this.f125311l, this.f125321v, this.f125318s);
        this.f125312m = c17047c;
        c17047c.m114365b(this.f125282D);
        this.f125312m.m114367c(this.f125283E);
        if (this.f125282D) {
            this.f125312m.m114351a(this.f125279A, this.f125280B, this.f125281C);
        }
        this.f125312m.m114356a(this.f125313n);
    }

    /* JADX INFO: renamed from: s */
    private boolean m114432s() {
        try {
            if (this.f125294R == null) {
                this.f125294R = C16329g.m112189a(C16315c.m112030m().m111984c());
            }
            C16330h c16330hM112192a = C16330h.m112192a(this.f125294R);
            if (this.f125313n == null) {
                this.f125313n = C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), this.f125318s, this.f125282D);
            }
            return c16330hM112192a != null && c16330hM112192a.m112196a(this.f125318s, this.f125313n.m115828d());
        } catch (Throwable unused) {
            C16489af.m112967b("RewardVideoController", "cap check error");
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C16456c m114438a(Message message) {
        C16456c c16456cM112736a = null;
        if (message != null) {
            try {
                Bundle data = message.getData();
                if (data != null) {
                    c16456cM112736a = C16457d.m112733a().m112736a(data.getString("metrics_data_lrid"), "");
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
        return c16456cM112736a == null ? new C16456c() : c16456cM112736a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0040 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:4:0x0009, B:6:0x000f, B:8:0x0016, B:12:0x002f, B:14:0x0039, B:17:0x0040, B:21:0x0075, B:23:0x0088, B:25:0x0096), top: B:31:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    /* JADX WARN: Code duplicated, block: B:20:0x0073  */
    /* JADX INFO: renamed from: a */
    public final C16456c m114439a(List<CampaignEx> list, C16456c c16456c) {
        String nLRid;
        String str;
        int i3;
        C16456c c16456c2 = new C16456c();
        String localRequestId = "";
        if (list != null) {
            try {
                if (list.size() > 0) {
                    if (list.get(0) != null) {
                        localRequestId = list.get(0).getLocalRequestId();
                        nLRid = list.get(0).getNLRid();
                    } else {
                        nLRid = "";
                    }
                    c16456c2.m112698c(localRequestId);
                    c16456c2.m112694b(list);
                    str = localRequestId;
                    localRequestId = nLRid;
                } else {
                    str = "";
                }
                if (TextUtils.isEmpty(localRequestId)) {
                    return c16456c;
                }
                C16458e c16458e = new C16458e();
                c16458e.m112758a("cache", 1);
                c16458e.m112758a(CampaignEx.JSON_KEY_HB, 1);
                c16458e.m112758a("auto_load", 2);
                c16456c2.m112686a("2000127", c16458e);
                c16456c2.m112686a("2000048", c16458e);
                if (this.f125282D) {
                    i3 = 287;
                } else {
                    i3 = 94;
                }
                c16456c2.m112692b(i3);
                c16456c2.m112716i("1");
                c16456c2.m112693b("2");
                if (!TextUtils.isEmpty(str) && !C16457d.m112733a().m112750b().containsKey(str)) {
                    C16457d.m112733a().m112750b().put(str, c16456c2);
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        } else {
            str = "";
            if (TextUtils.isEmpty(localRequestId)) {
                return c16456c;
            }
            C16458e c16458e2 = new C16458e();
            c16458e2.m112758a("cache", 1);
            c16458e2.m112758a(CampaignEx.JSON_KEY_HB, 1);
            c16458e2.m112758a("auto_load", 2);
            c16456c2.m112686a("2000127", c16458e2);
            c16456c2.m112686a("2000048", c16458e2);
            if (this.f125282D) {
                i3 = 287;
            } else {
                i3 = 94;
            }
            c16456c2.m112692b(i3);
            c16456c2.m112716i("1");
            c16456c2.m112693b("2");
            if (!TextUtils.isEmpty(str)) {
                C16457d.m112733a().m112750b().put(str, c16456c2);
            }
        }
        return c16456c2;
    }

    /* JADX INFO: renamed from: a */
    public final String m114440a() {
        C17047c c17047c = this.f125312m;
        return c17047c != null ? c17047c.m114349a(this.f125289K) : "";
    }

    /* JADX INFO: renamed from: a */
    public final void m114441a(int i3) {
        this.f125325z = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m114442a(int i3, int i4, int i5) {
        this.f125279A = i3;
        this.f125280B = i4;
        if (i4 == C16393a.f123063K) {
            this.f125281C = i5 < 0 ? 5 : i5;
        }
        if (i4 == C16393a.f123062J) {
            this.f125281C = i5 < 0 ? 80 : i5;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ivRewardEnable", 1);
            jSONObject.put("ivRewardMode", i3 == C16393a.f123060H ? 0 : 1);
            jSONObject.put("ivRewardPlayValueMode", i4 == C16393a.f123062J ? 0 : 1);
            jSONObject.put("ivRewardPlayValue", i5);
            C16181h.m111482a().m111499f(this.f125318s, jSONObject.toString());
        } catch (Exception unused) {
            C16489af.m112967b("RewardVideoController", "setIVRewardEnable to SP was ERROR");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114443a(InterVideoOutListener interVideoOutListener) {
        this.f125315p = interVideoOutListener;
        this.f125316q = new c(interVideoOutListener, this.f125324y, this.f125318s);
    }

    /* JADX WARN: Code duplicated, block: B:129:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:164:0x01fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final void m114444a(String str, String str2, String str3, C16458e c16458e) {
        C17519c c17519c;
        C17519c c17519c2;
        C17519c c17519c3;
        C17519c c17519c4;
        C16456c c16456cM114381a = m114381a(c16458e);
        try {
            this.f125322w = str;
            this.f125317r = str2;
            this.f125320u = str3;
            synchronized (this.f125290L) {
                if (this.f125305c) {
                    m114394a("2000131", c16456cM114381a, this.f125315p, "campaing is show progressing ");
                    if (this.f125315p != null) {
                        try {
                            this.f125315p.onShowFail(c16456cM114381a, this.f125319t, "campaing is show progressing ");
                        } catch (Exception e3) {
                            if (MBridgeConstans.DEBUG) {
                                C16489af.m112967b("RewardVideoController", e3.getMessage());
                            }
                        }
                    }
                    return;
                }
                this.f125305c = true;
                Context context = this.f125311l;
                if (context == null) {
                    m114394a("2000131", c16456cM114381a, this.f125315p, "context is null");
                    if (this.f125315p != null) {
                        try {
                            this.f125315p.onShowFail(c16456cM114381a, this.f125319t, "context is null");
                        } catch (Exception e4) {
                            if (MBridgeConstans.DEBUG) {
                                C16489af.m112967b("RewardVideoController", e4.getMessage());
                            }
                        }
                    }
                    if (!this.f125282D && !this.f125283E && (c17519c4 = this.f125313n) != null && c17519c4.m115859s(4) && this.f125316q != null && c.m114473a(this.f125316q) != 1 && c.m114473a(this.f125316q) != 3) {
                        m114448a(false, C16457d.m112733a().m112737a(0, 94, this.f125318s, true, 1));
                    }
                    this.f125305c = false;
                    return;
                }
                if (this.f125282D && !C16494ak.m113083l(context) && C16491ah.m112977a().m112988a("s_a_w_n_c", true)) {
                    m114394a("2000131", c16456cM114381a, this.f125315p, "network exception");
                    if (this.f125315p != null) {
                        try {
                            this.f125315p.onShowFail(c16456cM114381a, this.f125319t, "network exception");
                        } catch (Exception e5) {
                            if (MBridgeConstans.DEBUG) {
                                C16489af.m112967b("RewardVideoController", e5.getMessage());
                            }
                        }
                    }
                    if (!this.f125282D && !this.f125283E && (c17519c3 = this.f125313n) != null && c17519c3.m115859s(4) && this.f125316q != null && c.m114473a(this.f125316q) != 1 && c.m114473a(this.f125316q) != 3) {
                        m114448a(false, C16457d.m112733a().m112737a(0, 94, this.f125318s, true, 1));
                    }
                    this.f125305c = false;
                    return;
                }
                if (!m114432s()) {
                    if (TextUtils.isEmpty(this.f125317r)) {
                        this.f125317r = C16508f.m113135c();
                    }
                    try {
                        String str4 = new SimpleDateFormat("dd").format(new Date());
                        String str5 = (String) C16497an.m113093a(this.f125311l, "reward_date", "0");
                        if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str4) && !str5.equals(str4)) {
                            C16497an.m113094b(this.f125311l, "reward_date", str4);
                        }
                    } catch (Exception e6) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("RewardVideoController", e6.getMessage());
                        }
                    }
                    m114393a(str, c16456cM114381a);
                    return;
                }
                m114394a("2000131", c16456cM114381a, this.f125315p, "Play more than limit");
                if (this.f125315p != null) {
                    try {
                        this.f125315p.onShowFail(c16456cM114381a, this.f125319t, "Play more than limit");
                    } catch (Exception e7) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("RewardVideoController", e7.getMessage());
                        }
                    }
                }
                if (!this.f125282D && !this.f125283E && (c17519c2 = this.f125313n) != null && c17519c2.m115859s(4) && this.f125316q != null && c.m114473a(this.f125316q) != 1 && c.m114473a(this.f125316q) != 3) {
                    m114448a(false, C16457d.m112733a().m112737a(0, 94, this.f125318s, true, 1));
                }
                this.f125305c = false;
                return;
                this.f125305c = false;
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardVideoController", e.getLocalizedMessage());
                }
                m114394a("2000131", c16456cM114381a, this.f125315p, "show exception");
                if (this.f125315p != null) {
                    try {
                        this.f125315p.onShowFail(c16456cM114381a, this.f125319t, "show exception");
                    } catch (Exception unused) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("RewardVideoController", e.getMessage());
                        }
                    }
                }
                if (!this.f125282D || this.f125283E || (c17519c = this.f125313n) == null || !c17519c.m115859s(4) || this.f125316q == null || c.m114473a(this.f125316q) == 1 || c.m114473a(this.f125316q) == 3) {
                    return;
                }
                m114448a(false, C16457d.m112733a().m112737a(0, 94, this.f125318s, true, 1));
            }
        } catch (Exception e8) {
            this.f125305c = false;
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardVideoController", e8.getLocalizedMessage());
            }
            m114394a("2000131", c16456cM114381a, this.f125315p, "show exception");
            if (this.f125315p != null) {
                this.f125315p.onShowFail(c16456cM114381a, this.f125319t, "show exception");
            }
            if (this.f125282D) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114445a(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str)) {
            C16497an.m113094b(this.f125311l, "MBridge_ConfirmTitle" + this.f125318s, str.trim());
        }
        if (!TextUtils.isEmpty(str2)) {
            C16497an.m113094b(this.f125311l, "MBridge_ConfirmContent" + this.f125318s, str2.trim());
        }
        if (!TextUtils.isEmpty(str4)) {
            C16497an.m113094b(this.f125311l, "MBridge_CancelText" + this.f125318s, str4.trim());
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        C16497an.m113094b(this.f125311l, "MBridge_ConfirmText" + this.f125318s, str3.trim());
    }

    /* JADX INFO: renamed from: a */
    public final void m114446a(List<CampaignEx> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f125291M = list;
    }

    /* JADX INFO: renamed from: a */
    public final void m114447a(boolean z2) {
        this.f125282D = z2;
        if (z2) {
            this.f125325z = C16393a.f123076X;
        } else {
            this.f125325z = C16393a.f123075W;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114448a(boolean z2, C16458e c16458e) {
        m114449a(z2, "", c16458e);
    }

    /* JADX INFO: renamed from: a */
    public final void m114449a(boolean z2, String str, C16458e c16458e) {
        C16456c c16456cM114403b = m114403b(z2, str, c16458e);
        if (this.f125316q == null) {
            this.f125316q = new c(null, this.f125324y, this.f125318s);
        }
        if (this.f125316q != null && c.m114473a(this.f125316q) == 1) {
            m114399a(z2, c16456cM114403b);
            return;
        }
        if (this.f125316q == null || c.m114473a(this.f125316q) != 3) {
            this.f125295S = true;
            if (this.f125316q != null) {
                c.m114474a(this.f125316q, 1);
            }
        } else {
            this.f125295S = false;
        }
        this.f125286H = z2;
        this.f125324y.removeMessages(1001001);
        this.f125298V = false;
        this.f125297U = false;
        this.f125299W = false;
        this.f125300X = false;
        m114428q();
        m114426p();
        C17046b.m114250a();
        try {
            if (TextUtils.isEmpty(str)) {
                if (this.f125282D) {
                    C16207b.getInstance().addInterstitialList(this.f125321v, this.f125318s);
                } else {
                    C16207b.getInstance().addRewardList(this.f125321v, this.f125318s);
                }
            }
            if (this.f125283E && TextUtils.isEmpty(str)) {
                m114405b(c16456cM114403b);
                return;
            }
            if (AbstractC17065a.map == null) {
                m114387a(c16456cM114403b);
                return;
            }
            C17519c c17519cM115785a = C17518b.m115780a().m115785a(C16315c.m112030m().m111997k(), this.f125318s);
            this.f125313n = c17519cM115785a;
            if (c17519cM115785a == null) {
                this.f125293Q = C16315c.m112030m().m111997k();
                C17518b.m115780a().m115789a(this.f125293Q, C16315c.m112030m().m111980b(), this.f125318s, new InterfaceC17516c() { // from class: com.mbridge.msdk.reward.b.a.1
                    @Override // com.mbridge.msdk.videocommon.p341c.InterfaceC17516c
                    /* JADX INFO: renamed from: a */
                    public final void mo114468a(String str2) {
                    }

                    @Override // com.mbridge.msdk.videocommon.p341c.InterfaceC17516c
                    /* JADX INFO: renamed from: b */
                    public final void mo114469b(String str2) {
                    }
                });
                this.f125313n = C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), this.f125318s, this.f125282D);
            }
            if (!TextUtils.isEmpty(this.f125321v)) {
                this.f125313n.m115825b(this.f125321v);
            }
            int iM115816F = this.f125313n.m115816F() * 1000;
            if (this.f125324y != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1001002;
                if (c16456cM114403b != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("metrics_data_lrid", c16456cM114403b.m112707f());
                    messageObtain.setData(bundle);
                }
                this.f125324y.sendMessageDelayed(messageObtain, iM115816F);
            }
            this.f125292P = this.f125313n.m115812B();
            try {
                m114400a(z2, str, c16456cM114403b);
            } catch (Exception e3) {
                if (this.f125316q != null) {
                    C16309b c16309bM111942b = C16308a.m111942b(880020, "load exception");
                    if (c16456cM114403b != null) {
                        c16456cM114403b.m112683a(c16309bM111942b);
                        c16456cM114403b.m112699c(true);
                    }
                    this.f125316q.m114481a(c16309bM111942b, c16456cM114403b);
                }
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardVideoController", e3.getMessage());
                }
            }
        } catch (Exception e4) {
            if (this.f125316q != null) {
                C16309b c16309bM111942b2 = C16308a.m111942b(880001, "");
                if (c16456cM114403b != null) {
                    c16456cM114403b.m112683a(c16309bM111942b2);
                    c16456cM114403b.m112699c(true);
                }
                this.f125316q.m114481a(c16309bM111942b2, c16456cM114403b);
            }
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardVideoController", e4.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m114450b() {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (!this.f125289K || (concurrentHashMap = f125274O) == null || concurrentHashMap.containsKey(m114440a())) {
            return;
        }
        f125274O.remove(m114440a());
    }

    /* JADX INFO: renamed from: b */
    public final void m114451b(String str, String str2) {
        try {
            this.f125311l = C16315c.m112030m().m111984c();
            this.f125318s = str2;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            this.f125321v = str;
            this.f125319t = new MBridgeIds(this.f125321v, this.f125318s);
            this.f125314o = C17518b.m115780a().m115791b();
            C16416a.m112553b().execute(new RunnableC17051c(this.f125311l, this.f125318s));
            if (this.f125294R == null) {
                this.f125294R = C16329g.m112189a(C16315c.m112030m().m111984c());
            }
        } catch (Throwable th) {
            C16489af.m112968b("RewardVideoController", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m114452b(boolean z2) {
        this.f125283E = z2;
    }

    /* JADX INFO: renamed from: c */
    public final void m114453c() {
        try {
            String str = "";
            MBridgeIds mBridgeIds = this.f125319t;
            if (mBridgeIds != null) {
                if (!this.f125289K) {
                    mBridgeIds.setBidToken("");
                    return;
                }
                String strM114440a = m114440a();
                if (TextUtils.isEmpty(strM114440a)) {
                    return;
                }
                ConcurrentHashMap<String, String> concurrentHashMap = f125274O;
                if (concurrentHashMap != null && concurrentHashMap.containsKey(strM114440a) && !TextUtils.isEmpty(f125274O.get(strM114440a))) {
                    str = f125274O.get(strM114440a);
                }
                this.f125319t.setBidToken(str);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m114454c(boolean z2) {
        this.f125287I = z2;
    }

    /* JADX INFO: renamed from: d */
    public final String m114455d() {
        C17047c c17047c = this.f125312m;
        return c17047c != null ? c17047c.m114373f() : "";
    }

    /* JADX INFO: renamed from: d */
    public final boolean m114456d(boolean z2) {
        try {
            if (m114432s()) {
                if (!z2) {
                    return false;
                }
                m114411d("is_ready_start", "over cap check error");
                return false;
            }
            if (this.f125283E) {
                try {
                    return m114415e(z2);
                } catch (Exception e3) {
                    if (!MBridgeConstans.DEBUG) {
                        return false;
                    }
                    C16489af.m112967b("RewardVideoController", e3.getMessage());
                    return false;
                }
            }
            if (this.f125312m == null) {
                m114431r();
            }
            C17047c c17047c = this.f125312m;
            if (c17047c != null) {
                return c17047c.m114366b();
            }
            return false;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            C16489af.m112967b("RewardVideoController", th.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public final CopyOnWriteArrayList<CampaignEx> m114457e() {
        return this.f125302Z;
    }

    /* JADX INFO: renamed from: f */
    public final List<CampaignEx> m114458f() {
        return this.f125304aa;
    }

    /* JADX INFO: renamed from: g */
    public final C17047c m114459g() {
        return this.f125312m;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m114460h() {
        return this.f125286H;
    }

    /* JADX INFO: renamed from: i */
    public final String m114461i() {
        return this.f125318s;
    }

    /* JADX INFO: renamed from: j */
    public final String m114462j() {
        return this.f125321v;
    }

    /* JADX INFO: renamed from: k */
    public final c m114463k() {
        return this.f125316q;
    }

    /* JADX INFO: renamed from: l */
    public final InterVideoOutListener m114464l() {
        return this.f125315p;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m114465m() {
        return this.f125283E;
    }

    /* JADX INFO: renamed from: n */
    public final MBridgeIds m114466n() {
        return this.f125319t;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m114467o() {
        return this.f125282D;
    }
}
