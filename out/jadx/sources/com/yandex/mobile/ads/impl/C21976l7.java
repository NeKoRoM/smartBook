package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationData;
import com.monetization.ads.base.model.reward.RewardData;
import com.monetization.ads.base.tracker.interaction.model.FalseClick;
import com.monetization.ads.common.AdImpressionData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l7 */
/* JADX INFO: loaded from: classes14.dex */
public final class C21976l7<T> {

    /* JADX INFO: renamed from: A */
    @Nullable
    private final Long f154911A;

    /* JADX INFO: renamed from: B */
    @Nullable
    private final T f154912B;

    /* JADX INFO: renamed from: C */
    @Nullable
    private final Map<String, Object> f154913C;

    /* JADX INFO: renamed from: D */
    @Nullable
    private final String f154914D;

    /* JADX INFO: renamed from: E */
    private final boolean f154915E;

    /* JADX INFO: renamed from: F */
    private final boolean f154916F;

    /* JADX INFO: renamed from: G */
    private final boolean f154917G;

    /* JADX INFO: renamed from: H */
    private final boolean f154918H;

    /* JADX INFO: renamed from: I */
    private final int f154919I;

    /* JADX INFO: renamed from: J */
    private final boolean f154920J;

    /* JADX INFO: renamed from: K */
    @Nullable
    private final FalseClick f154921K;

    /* JADX INFO: renamed from: L */
    @Nullable
    private final p60 f154922L;

    /* JADX INFO: renamed from: M */
    private final boolean f154923M;

    /* JADX INFO: renamed from: N */
    private final int f154924N;

    /* JADX INFO: renamed from: O */
    private final int f154925O;

    /* JADX INFO: renamed from: P */
    private final boolean f154926P;

    /* JADX INFO: renamed from: Q */
    private final boolean f154927Q;

    /* JADX INFO: renamed from: a */
    @Nullable
    private final EnumC21747hq f154928a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f154929b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f154930c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f154931d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final String f154932e;

    /* JADX INFO: renamed from: f */
    private final int f154933f;

    /* JADX INFO: renamed from: g */
    private final int f154934g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final ms1 f154935h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private final List<String> f154936i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private final List<String> f154937j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private final C21576f f154938k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private final List<String> f154939l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private final Long f154940m;

    /* JADX INFO: renamed from: n */
    @Nullable
    private final String f154941n;

    /* JADX INFO: renamed from: o */
    @Nullable
    private final List<String> f154942o;

    /* JADX INFO: renamed from: p */
    @Nullable
    private final AdImpressionData f154943p;

    /* JADX INFO: renamed from: q */
    @Nullable
    private final List<Long> f154944q;

    /* JADX INFO: renamed from: r */
    @Nullable
    private final List<Integer> f154945r;

    /* JADX INFO: renamed from: s */
    @Nullable
    private final String f154946s;

    /* JADX INFO: renamed from: t */
    @Nullable
    private final String f154947t;

    /* JADX INFO: renamed from: u */
    @Nullable
    private final String f154948u;

    /* JADX INFO: renamed from: v */
    @Nullable
    private final EnumC22707wp f154949v;

    /* JADX INFO: renamed from: w */
    @Nullable
    private final String f154950w;

    /* JADX INFO: renamed from: x */
    @Nullable
    private final String f154951x;

    /* JADX INFO: renamed from: y */
    @Nullable
    private final MediationData f154952y;

    /* JADX INFO: renamed from: z */
    @Nullable
    private final RewardData f154953z;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l7$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a<T> {

        /* JADX INFO: renamed from: A */
        @Nullable
        private String f154954A;

        /* JADX INFO: renamed from: B */
        @Nullable
        private String f154955B;

        /* JADX INFO: renamed from: C */
        @Nullable
        private Map<String, ? extends Object> f154956C;

        /* JADX INFO: renamed from: D */
        private int f154957D;

        /* JADX INFO: renamed from: E */
        private int f154958E;

        /* JADX INFO: renamed from: F */
        private int f154959F;

        /* JADX INFO: renamed from: G */
        private int f154960G;

        /* JADX INFO: renamed from: H */
        private int f154961H;

        /* JADX INFO: renamed from: I */
        private int f154962I;

        /* JADX INFO: renamed from: J */
        private boolean f154963J;

        /* JADX INFO: renamed from: K */
        private boolean f154964K;

        /* JADX INFO: renamed from: L */
        private boolean f154965L;

        /* JADX INFO: renamed from: M */
        private boolean f154966M;

        /* JADX INFO: renamed from: N */
        private boolean f154967N;

        /* JADX INFO: renamed from: O */
        @Nullable
        private p60 f154968O;

        /* JADX INFO: renamed from: P */
        private boolean f154969P = true;

        /* JADX INFO: renamed from: a */
        @Nullable
        private EnumC21747hq f154970a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private String f154971b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private String f154972c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private String f154973d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private String f154974e;

        /* JADX INFO: renamed from: f */
        @Nullable
        private EnumC22707wp f154975f;

        /* JADX INFO: renamed from: g */
        @Nullable
        private ms1.EnumC22089a f154976g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private List<String> f154977h;

        /* JADX INFO: renamed from: i */
        @Nullable
        private List<String> f154978i;

        /* JADX INFO: renamed from: j */
        @Nullable
        private C21576f f154979j;

        /* JADX INFO: renamed from: k */
        @Nullable
        private List<String> f154980k;

        /* JADX INFO: renamed from: l */
        @Nullable
        private Long f154981l;

        /* JADX INFO: renamed from: m */
        @Nullable
        private String f154982m;

        /* JADX INFO: renamed from: n */
        @Nullable
        private List<String> f154983n;

        /* JADX INFO: renamed from: o */
        @Nullable
        private FalseClick f154984o;

        /* JADX INFO: renamed from: p */
        @Nullable
        private AdImpressionData f154985p;

        /* JADX INFO: renamed from: q */
        @Nullable
        private List<Long> f154986q;

        /* JADX INFO: renamed from: r */
        @Nullable
        private List<Integer> f154987r;

        /* JADX INFO: renamed from: s */
        @Nullable
        private String f154988s;

        /* JADX INFO: renamed from: t */
        @Nullable
        private MediationData f154989t;

        /* JADX INFO: renamed from: u */
        @Nullable
        private RewardData f154990u;

        /* JADX INFO: renamed from: v */
        @Nullable
        private Long f154991v;

        /* JADX INFO: renamed from: w */
        @Nullable
        private T f154992w;

        /* JADX INFO: renamed from: x */
        @Nullable
        private String f154993x;

        /* JADX INFO: renamed from: y */
        @Nullable
        private String f154994y;

        /* JADX INFO: renamed from: z */
        @Nullable
        private String f154995z;

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a<T> m138438a(@Nullable T t2) {
            this.f154992w = t2;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21976l7<T> m138439a() {
            EnumC21747hq enumC21747hq = this.f154970a;
            String str = this.f154971b;
            String str2 = this.f154972c;
            String str3 = this.f154973d;
            String str4 = this.f154974e;
            int i3 = this.f154957D;
            int i4 = this.f154958E;
            ms1.EnumC22089a enumC22089a = this.f154976g;
            if (enumC22089a == null) {
                enumC22089a = ms1.EnumC22089a.f155691c;
            }
            return new C21976l7<>(enumC21747hq, str, str2, str3, str4, i3, i4, new t70(i3, i4, enumC22089a), this.f154977h, this.f154978i, this.f154979j, this.f154980k, this.f154981l, this.f154982m, this.f154983n, this.f154985p, this.f154986q, this.f154987r, this.f154993x, this.f154988s, this.f154994y, this.f154975f, this.f154995z, this.f154954A, this.f154989t, this.f154990u, this.f154991v, this.f154992w, this.f154956C, this.f154955B, this.f154963J, this.f154964K, this.f154965L, this.f154966M, this.f154959F, this.f154960G, this.f154961H, this.f154962I, this.f154967N, this.f154984o, this.f154968O, this.f154969P);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138440a(int i3) {
            this.f154962I = i3;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138441a(@Nullable MediationData mediationData) {
            this.f154989t = mediationData;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138442a(@Nullable RewardData rewardData) {
            this.f154990u = rewardData;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138443a(@Nullable FalseClick falseClick) {
            this.f154984o = falseClick;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138444a(@Nullable AdImpressionData adImpressionData) {
            this.f154985p = adImpressionData;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138445a(@Nullable C21576f c21576f) {
            this.f154979j = c21576f;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138446a(@NotNull EnumC21747hq adType) {
            Intrinsics.m151744j(adType, "adType");
            this.f154970a = adType;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138447a(@Nullable ms1.EnumC22089a enumC22089a) {
            this.f154976g = enumC22089a;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138448a(@Nullable p60 p60Var) {
            this.f154968O = p60Var;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138449a(@Nullable EnumC22707wp enumC22707wp) {
            this.f154975f = enumC22707wp;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138450a(@Nullable Long l2) {
            this.f154981l = l2;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138451a(@Nullable String str) {
            this.f154994y = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138452a(@NotNull ArrayList adNoticeDelays) {
            Intrinsics.m151744j(adNoticeDelays, "adNoticeDelays");
            this.f154986q = adNoticeDelays;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138453a(@NotNull HashMap analyticsParameters) {
            Intrinsics.m151744j(analyticsParameters, "analyticsParameters");
            this.f154956C = analyticsParameters;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138454a(@Nullable Locale locale) {
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138455a(boolean z2) {
            this.f154967N = z2;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final void m138456b(int i3) {
            this.f154958E = i3;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final void m138457b(@Nullable Long l2) {
            this.f154991v = l2;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final void m138458b(@Nullable String str) {
            this.f154972c = str;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final void m138459b(@NotNull ArrayList adRenderTrackingUrls) {
            Intrinsics.m151744j(adRenderTrackingUrls, "adRenderTrackingUrls");
            this.f154983n = adRenderTrackingUrls;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final void m138460b(boolean z2) {
            this.f154964K = z2;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final void m138461c(int i3) {
            this.f154960G = i3;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final void m138462c(@Nullable String str) {
            this.f154988s = str;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final void m138463c(@NotNull ArrayList adShowNotice) {
            Intrinsics.m151744j(adShowNotice, "adShowNotice");
            this.f154977h = adShowNotice;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final void m138464c(boolean z2) {
            this.f154966M = z2;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final void m138465d(int i3) {
            this.f154961H = i3;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final void m138466d(@Nullable String str) {
            this.f154993x = str;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final void m138467d(@NotNull ArrayList adVisibilityPercents) {
            Intrinsics.m151744j(adVisibilityPercents, "adVisibilityPercents");
            this.f154987r = adVisibilityPercents;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final void m138468d(boolean z2) {
            this.f154969P = z2;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final void m138469e(int i3) {
            this.f154957D = i3;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final void m138470e(@Nullable String str) {
            this.f154971b = str;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final void m138471e(@NotNull ArrayList clickTrackingUrls) {
            Intrinsics.m151744j(clickTrackingUrls, "clickTrackingUrls");
            this.f154980k = clickTrackingUrls;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final void m138472e(boolean z2) {
            this.f154963J = z2;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final void m138473f(int i3) {
            this.f154959F = i3;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final void m138474f(@Nullable String str) {
            this.f154974e = str;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final void m138475f(@NotNull ArrayList experiments) {
            Intrinsics.m151744j(experiments, "experiments");
            this.f154978i = experiments;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final void m138476f(boolean z2) {
            this.f154965L = z2;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final void m138477g(@Nullable String str) {
            this.f154982m = str;
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final void m138478h(@Nullable String str) {
            this.f154954A = str;
        }

        @NotNull
        /* JADX INFO: renamed from: i */
        public final void m138479i(@Nullable String str) {
            this.f154955B = str;
        }

        @NotNull
        /* JADX INFO: renamed from: j */
        public final void m138480j(@Nullable String str) {
            this.f154973d = str;
        }

        @NotNull
        /* JADX INFO: renamed from: k */
        public final void m138481k(@Nullable String str) {
            this.f154995z = str;
        }
    }

    public /* synthetic */ C21976l7(EnumC21747hq enumC21747hq, String str, String str2, String str3, String str4, int i3, int i4, t70 t70Var, List list, List list2, C21576f c21576f, List list3, Long l2, String str5, List list4, AdImpressionData adImpressionData, List list5, List list6, String str6, String str7, String str8, EnumC22707wp enumC22707wp, String str9, String str10, MediationData mediationData, RewardData rewardData, Long l3, Object obj, Map map, String str11, boolean z2, boolean z3, boolean z4, boolean z5, int i5, int i6, int i7, int i8, boolean z6, FalseClick falseClick, p60 p60Var, boolean z7) {
        this(enumC21747hq, str, str2, str3, str4, i3, i4, t70Var, list, list2, c21576f, list3, l2, str5, list4, adImpressionData, list5, list6, str6, str7, str8, enumC22707wp, str9, str10, mediationData, rewardData, l3, obj, map, str11, z2, z3, z4, z5, i6, i7, i8, z6, falseClick, p60Var, z7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private C21976l7(EnumC21747hq enumC21747hq, String str, String str2, String str3, String str4, int i3, int i4, t70 t70Var, List list, List list2, C21576f c21576f, List list3, Long l2, String str5, List list4, AdImpressionData adImpressionData, List list5, List list6, String str6, String str7, String str8, EnumC22707wp enumC22707wp, String str9, String str10, MediationData mediationData, RewardData rewardData, Long l3, Object obj, Map map, String str11, boolean z2, boolean z3, boolean z4, boolean z5, int i5, int i6, int i7, boolean z6, FalseClick falseClick, p60 p60Var, boolean z7) {
        this.f154928a = enumC21747hq;
        this.f154929b = str;
        this.f154930c = str2;
        this.f154931d = str3;
        this.f154932e = str4;
        this.f154933f = i3;
        this.f154934g = i4;
        this.f154935h = t70Var;
        this.f154936i = list;
        this.f154937j = list2;
        this.f154938k = c21576f;
        this.f154939l = list3;
        this.f154940m = l2;
        this.f154941n = str5;
        this.f154942o = list4;
        this.f154943p = adImpressionData;
        this.f154944q = list5;
        this.f154945r = list6;
        this.f154946s = str6;
        this.f154947t = str7;
        this.f154948u = str8;
        this.f154949v = enumC22707wp;
        this.f154950w = str9;
        this.f154951x = str10;
        this.f154952y = mediationData;
        this.f154953z = rewardData;
        this.f154911A = l3;
        this.f154912B = obj;
        this.f154913C = map;
        this.f154914D = str11;
        this.f154915E = z2;
        this.f154916F = z3;
        this.f154917G = z4;
        this.f154918H = z5;
        this.f154919I = i5;
        this.f154920J = z6;
        this.f154921K = falseClick;
        this.f154922L = p60Var;
        this.f154923M = z7;
        this.f154924N = i5 * 1000;
        this.f154925O = i6 * 1000;
        this.f154926P = i4 == 0;
        this.f154927Q = i5 > 0;
    }

    @Nullable
    /* JADX INFO: renamed from: A */
    public final AdImpressionData m138395A() {
        return this.f154943p;
    }

    @Nullable
    /* JADX INFO: renamed from: B */
    public final MediationData m138396B() {
        return this.f154952y;
    }

    @Nullable
    /* JADX INFO: renamed from: C */
    public final String m138397C() {
        return this.f154914D;
    }

    @Nullable
    /* JADX INFO: renamed from: D */
    public final String m138398D() {
        return this.f154931d;
    }

    @Nullable
    /* JADX INFO: renamed from: E */
    public final T m138399E() {
        return this.f154912B;
    }

    @Nullable
    /* JADX INFO: renamed from: F */
    public final RewardData m138400F() {
        return this.f154953z;
    }

    @Nullable
    /* JADX INFO: renamed from: G */
    public final Long m138401G() {
        return this.f154911A;
    }

    @Nullable
    /* JADX INFO: renamed from: H */
    public final String m138402H() {
        return this.f154950w;
    }

    @NotNull
    /* JADX INFO: renamed from: I */
    public final ms1 m138403I() {
        return this.f154935h;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m138404J() {
        return this.f154920J;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m138405K() {
        return this.f154916F;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m138406L() {
        return this.f154918H;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m138407M() {
        return this.f154923M;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m138408N() {
        return this.f154915E;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m138409O() {
        return this.f154917G;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m138410P() {
        return this.f154927Q;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m138411Q() {
        return this.f154926P;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C21576f m138412a() {
        return this.f154938k;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final List<String> m138413b() {
        return this.f154937j;
    }

    /* JADX INFO: renamed from: c */
    public final int m138414c() {
        return this.f154934g;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m138415d() {
        return this.f154948u;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final String m138416e() {
        return this.f154930c;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final List<Long> m138417f() {
        return this.f154944q;
    }

    /* JADX INFO: renamed from: g */
    public final int m138418g() {
        return this.f154924N;
    }

    /* JADX INFO: renamed from: h */
    public final int m138419h() {
        return this.f154919I;
    }

    /* JADX INFO: renamed from: i */
    public final int m138420i() {
        return this.f154925O;
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public final List<String> m138421j() {
        return this.f154942o;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public final String m138422k() {
        return this.f154947t;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public final List<String> m138423l() {
        return this.f154936i;
    }

    @Nullable
    /* JADX INFO: renamed from: m */
    public final String m138424m() {
        return this.f154946s;
    }

    @Nullable
    /* JADX INFO: renamed from: n */
    public final EnumC21747hq m138425n() {
        return this.f154928a;
    }

    @Nullable
    /* JADX INFO: renamed from: o */
    public final String m138426o() {
        return this.f154929b;
    }

    @Nullable
    /* JADX INFO: renamed from: p */
    public final String m138427p() {
        return this.f154932e;
    }

    @Nullable
    /* JADX INFO: renamed from: q */
    public final List<Integer> m138428q() {
        return this.f154945r;
    }

    /* JADX INFO: renamed from: r */
    public final int m138429r() {
        return this.f154933f;
    }

    @Nullable
    /* JADX INFO: renamed from: s */
    public final Map<String, Object> m138430s() {
        return this.f154913C;
    }

    @Nullable
    /* JADX INFO: renamed from: t */
    public final List<String> m138431t() {
        return this.f154939l;
    }

    @Nullable
    /* JADX INFO: renamed from: u */
    public final Long m138432u() {
        return this.f154940m;
    }

    @Nullable
    /* JADX INFO: renamed from: v */
    public final EnumC22707wp m138433v() {
        return this.f154949v;
    }

    @Nullable
    /* JADX INFO: renamed from: w */
    public final String m138434w() {
        return this.f154941n;
    }

    @Nullable
    /* JADX INFO: renamed from: x */
    public final String m138435x() {
        return this.f154951x;
    }

    @Nullable
    /* JADX INFO: renamed from: y */
    public final FalseClick m138436y() {
        return this.f154921K;
    }

    @Nullable
    /* JADX INFO: renamed from: z */
    public final p60 m138437z() {
        return this.f154922L;
    }
}
