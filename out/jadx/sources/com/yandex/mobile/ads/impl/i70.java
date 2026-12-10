package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Location;
import android.net.Uri;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;
import com.applovin.sdk.AppLovinEventTypes;
import com.json.C12918ad;
import com.json.C13832nb;
import com.json.C13977r8;
import com.json.C14170v8;
import com.json.mediationsdk.IronSourceSegment;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Settings;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class i70 {

    /* JADX INFO: renamed from: A */
    @Nullable
    private final Boolean f153491A;

    /* JADX INFO: renamed from: A0 */
    @Nullable
    private final String f153492A0;

    /* JADX INFO: renamed from: B */
    @Nullable
    private final String f153493B;

    /* JADX INFO: renamed from: B0 */
    @Nullable
    private StringBuilder f153494B0;

    /* JADX INFO: renamed from: C */
    @Nullable
    private final Integer f153495C;

    /* JADX INFO: renamed from: D */
    @Nullable
    private final Boolean f153496D;

    /* JADX INFO: renamed from: E */
    @Nullable
    private final String f153497E;

    /* JADX INFO: renamed from: F */
    @Nullable
    private final String f153498F;

    /* JADX INFO: renamed from: G */
    @Nullable
    private final String f153499G;

    /* JADX INFO: renamed from: H */
    @Nullable
    private final String f153500H;

    /* JADX INFO: renamed from: I */
    @Nullable
    private final String f153501I;

    /* JADX INFO: renamed from: J */
    @NotNull
    private final HashMap f153502J;

    /* JADX INFO: renamed from: K */
    @Nullable
    private final Long f153503K;

    /* JADX INFO: renamed from: L */
    @Nullable
    private final String f153504L;

    /* JADX INFO: renamed from: M */
    @Nullable
    private final String f153505M;

    /* JADX INFO: renamed from: N */
    @Nullable
    private final String f153506N;

    /* JADX INFO: renamed from: O */
    @Nullable
    private final String f153507O;

    /* JADX INFO: renamed from: P */
    @Nullable
    private final String f153508P;

    /* JADX INFO: renamed from: Q */
    @Nullable
    private final String f153509Q;

    /* JADX INFO: renamed from: R */
    @Nullable
    private final String f153510R;

    /* JADX INFO: renamed from: S */
    @Nullable
    private final String f153511S;

    /* JADX INFO: renamed from: T */
    @Nullable
    private final String f153512T;

    /* JADX INFO: renamed from: U */
    @Nullable
    private final String f153513U;

    /* JADX INFO: renamed from: V */
    @Nullable
    private final String f153514V;

    /* JADX INFO: renamed from: W */
    @Nullable
    private final String f153515W;

    /* JADX INFO: renamed from: X */
    @Nullable
    private final String f153516X;

    /* JADX INFO: renamed from: Y */
    @Nullable
    private final String f153517Y;

    /* JADX INFO: renamed from: Z */
    @Nullable
    private final String f153518Z;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22674w6 f153519a;

    /* JADX INFO: renamed from: a0 */
    @Nullable
    private final String f153520a0;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final h20 f153521b;

    /* JADX INFO: renamed from: b0 */
    @Nullable
    private final String f153522b0;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f153523c;

    /* JADX INFO: renamed from: c0 */
    private final int f153524c0;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final Integer f153525d;

    /* JADX INFO: renamed from: d0 */
    @Nullable
    private final String f153526d0;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final String f153527e;

    /* JADX INFO: renamed from: e0 */
    @Nullable
    private final String f153528e0;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final String f153529f;

    /* JADX INFO: renamed from: f0 */
    @Nullable
    private final Boolean f153530f0;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final String f153531g;

    /* JADX INFO: renamed from: g0 */
    @Nullable
    private final Boolean f153532g0;

    /* JADX INFO: renamed from: h */
    @Nullable
    private final Integer f153533h;

    /* JADX INFO: renamed from: h0 */
    private final boolean f153534h0;

    /* JADX INFO: renamed from: i */
    @Nullable
    private final Integer f153535i;

    /* JADX INFO: renamed from: i0 */
    @Nullable
    private final String f153536i0;

    /* JADX INFO: renamed from: j */
    @Nullable
    private final String f153537j;

    /* JADX INFO: renamed from: j0 */
    @Nullable
    private final String f153538j0;

    /* JADX INFO: renamed from: k */
    @Nullable
    private final String f153539k;

    /* JADX INFO: renamed from: k0 */
    private final boolean f153540k0;

    /* JADX INFO: renamed from: l */
    @Nullable
    private final Integer f153541l;

    /* JADX INFO: renamed from: l0 */
    @Nullable
    private final String f153542l0;

    /* JADX INFO: renamed from: m */
    @Nullable
    private final Integer f153543m;

    /* JADX INFO: renamed from: m0 */
    @Nullable
    private final String f153544m0;

    /* JADX INFO: renamed from: n */
    @Nullable
    private final Float f153545n;

    /* JADX INFO: renamed from: n0 */
    @Nullable
    private final String f153546n0;

    /* JADX INFO: renamed from: o */
    @Nullable
    private final Location f153547o;

    /* JADX INFO: renamed from: o0 */
    @Nullable
    private final String f153548o0;

    /* JADX INFO: renamed from: p */
    @Nullable
    private final Integer f153549p;

    /* JADX INFO: renamed from: p0 */
    @Nullable
    private final String f153550p0;

    /* JADX INFO: renamed from: q */
    @Nullable
    private final Integer f153551q;

    /* JADX INFO: renamed from: q0 */
    @Nullable
    private final String f153552q0;

    /* JADX INFO: renamed from: r */
    @Nullable
    private final String f153553r;

    /* JADX INFO: renamed from: r0 */
    @Nullable
    private final String f153554r0;

    /* JADX INFO: renamed from: s */
    @Nullable
    private final String f153555s;

    /* JADX INFO: renamed from: s0 */
    @Nullable
    private final String f153556s0;

    /* JADX INFO: renamed from: t */
    @Nullable
    private final C22422s6 f153557t;

    /* JADX INFO: renamed from: t0 */
    @Nullable
    private final String f153558t0;

    /* JADX INFO: renamed from: u */
    @Nullable
    private final Integer f153559u;

    /* JADX INFO: renamed from: u0 */
    @Nullable
    private final Boolean f153560u0;

    /* JADX INFO: renamed from: v */
    @Nullable
    private final Integer f153561v;

    /* JADX INFO: renamed from: v0 */
    @Nullable
    private final String f153562v0;

    /* JADX INFO: renamed from: w */
    @Nullable
    private final String f153563w;

    /* JADX INFO: renamed from: w0 */
    @Nullable
    private final String f153564w0;

    /* JADX INFO: renamed from: x */
    @Nullable
    private final Boolean f153565x;

    /* JADX INFO: renamed from: x0 */
    @Nullable
    private final String f153566x0;

    /* JADX INFO: renamed from: y */
    @Nullable
    private final Boolean f153567y;

    /* JADX INFO: renamed from: y0 */
    @Nullable
    private final String f153568y0;

    /* JADX INFO: renamed from: z */
    @Nullable
    private final String f153569z;

    /* JADX INFO: renamed from: z0 */
    @Nullable
    private final String f153570z0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i70$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C21775a<T> {

        /* JADX INFO: renamed from: A */
        @Nullable
        private Integer f153571A;

        /* JADX INFO: renamed from: A0 */
        @Nullable
        private String f153572A0;

        /* JADX INFO: renamed from: B */
        @Nullable
        private Float f153573B;

        /* JADX INFO: renamed from: B0 */
        @Nullable
        private String f153574B0;

        /* JADX INFO: renamed from: C */
        @Nullable
        private Integer f153575C;

        /* JADX INFO: renamed from: C0 */
        @Nullable
        private String f153576C0;

        /* JADX INFO: renamed from: D */
        @Nullable
        private Integer f153577D;

        /* JADX INFO: renamed from: D0 */
        @Nullable
        private String f153578D0;

        /* JADX INFO: renamed from: E */
        @Nullable
        private String f153579E;

        /* JADX INFO: renamed from: F */
        @Nullable
        private String f153580F;

        /* JADX INFO: renamed from: G */
        @Nullable
        private C22422s6 f153581G;

        /* JADX INFO: renamed from: H */
        @Nullable
        private Integer f153582H;

        /* JADX INFO: renamed from: I */
        @Nullable
        private Integer f153583I;

        /* JADX INFO: renamed from: J */
        @Nullable
        private String f153584J;

        /* JADX INFO: renamed from: K */
        @Nullable
        private Boolean f153585K;

        /* JADX INFO: renamed from: L */
        @Nullable
        private Boolean f153586L;

        /* JADX INFO: renamed from: M */
        @Nullable
        private String f153587M;

        /* JADX INFO: renamed from: N */
        @Nullable
        private Boolean f153588N;

        /* JADX INFO: renamed from: O */
        @Nullable
        private String f153589O;

        /* JADX INFO: renamed from: P */
        @Nullable
        private Integer f153590P;

        /* JADX INFO: renamed from: Q */
        @Nullable
        private Boolean f153591Q;

        /* JADX INFO: renamed from: R */
        @Nullable
        private String f153592R;

        /* JADX INFO: renamed from: S */
        @Nullable
        private String f153593S;

        /* JADX INFO: renamed from: T */
        @Nullable
        private String f153594T;

        /* JADX INFO: renamed from: U */
        @Nullable
        private String f153595U;

        /* JADX INFO: renamed from: V */
        @Nullable
        private String f153596V;

        /* JADX INFO: renamed from: W */
        @Nullable
        private Long f153597W;

        /* JADX INFO: renamed from: X */
        @Nullable
        private String f153598X;

        /* JADX INFO: renamed from: Y */
        @Nullable
        private String f153599Y;

        /* JADX INFO: renamed from: Z */
        @Nullable
        private String f153600Z;

        /* JADX INFO: renamed from: a */
        private final boolean f153601a;

        /* JADX INFO: renamed from: a0 */
        @Nullable
        private String f153602a0;

        /* JADX INFO: renamed from: b0 */
        @Nullable
        private String f153604b0;

        /* JADX INFO: renamed from: c0 */
        @Nullable
        private String f153606c0;

        /* JADX INFO: renamed from: d0 */
        @Nullable
        private String f153608d0;

        /* JADX INFO: renamed from: e0 */
        @Nullable
        private String f153610e0;

        /* JADX INFO: renamed from: f */
        private boolean f153611f;

        /* JADX INFO: renamed from: f0 */
        @Nullable
        private String f153612f0;

        /* JADX INFO: renamed from: g0 */
        @Nullable
        private String f153614g0;

        /* JADX INFO: renamed from: h */
        @Nullable
        private Boolean f153615h;

        /* JADX INFO: renamed from: h0 */
        @Nullable
        private String f153616h0;

        /* JADX INFO: renamed from: i */
        @Nullable
        private Boolean f153617i;

        /* JADX INFO: renamed from: i0 */
        @Nullable
        private String f153618i0;

        /* JADX INFO: renamed from: j */
        @Nullable
        private String f153619j;

        /* JADX INFO: renamed from: j0 */
        @Nullable
        private String f153620j0;

        /* JADX INFO: renamed from: k */
        @Nullable
        private Integer f153621k;

        /* JADX INFO: renamed from: k0 */
        @Nullable
        private String f153622k0;

        /* JADX INFO: renamed from: l */
        private boolean f153623l;

        /* JADX INFO: renamed from: l0 */
        @Nullable
        private String f153624l0;

        /* JADX INFO: renamed from: m */
        @Nullable
        private String f153625m;

        /* JADX INFO: renamed from: m0 */
        @Nullable
        private String f153626m0;

        /* JADX INFO: renamed from: n */
        @Nullable
        private String f153627n;

        /* JADX INFO: renamed from: n0 */
        @Nullable
        private String f153628n0;

        /* JADX INFO: renamed from: o */
        @Nullable
        private String f153629o;

        /* JADX INFO: renamed from: o0 */
        private int f153630o0;

        /* JADX INFO: renamed from: p */
        @Nullable
        private String f153631p;

        /* JADX INFO: renamed from: p0 */
        @Nullable
        private String f153632p0;

        /* JADX INFO: renamed from: q */
        @Nullable
        private String f153633q;

        /* JADX INFO: renamed from: q0 */
        @Nullable
        private String f153634q0;

        /* JADX INFO: renamed from: r */
        @Nullable
        private String f153635r;

        /* JADX INFO: renamed from: r0 */
        @Nullable
        private String f153636r0;

        /* JADX INFO: renamed from: s */
        @Nullable
        private String f153637s;

        /* JADX INFO: renamed from: s0 */
        @Nullable
        private String f153638s0;

        /* JADX INFO: renamed from: t */
        @Nullable
        private String f153639t;

        /* JADX INFO: renamed from: t0 */
        @Nullable
        private String f153640t0;

        /* JADX INFO: renamed from: u */
        @Nullable
        private Integer f153641u;

        /* JADX INFO: renamed from: u0 */
        @Nullable
        private String f153642u0;

        /* JADX INFO: renamed from: v */
        @Nullable
        private Integer f153643v;

        /* JADX INFO: renamed from: v0 */
        @Nullable
        private String f153644v0;

        /* JADX INFO: renamed from: w */
        @Nullable
        private String f153645w;

        /* JADX INFO: renamed from: w0 */
        @Nullable
        private String f153646w0;

        /* JADX INFO: renamed from: x */
        @Nullable
        private String f153647x;

        /* JADX INFO: renamed from: x0 */
        @Nullable
        private Boolean f153648x0;

        /* JADX INFO: renamed from: y */
        @Nullable
        private Location f153649y;

        /* JADX INFO: renamed from: y0 */
        @Nullable
        private String f153650y0;

        /* JADX INFO: renamed from: z */
        @Nullable
        private Integer f153651z;

        /* JADX INFO: renamed from: z0 */
        @Nullable
        private String f153652z0;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final C22344qy f153603b = new C22344qy(0);

        /* JADX INFO: renamed from: c */
        @NotNull
        private final C22740xd f153605c = new C22740xd();

        /* JADX INFO: renamed from: d */
        @NotNull
        private final dq1 f153607d = new dq1();

        /* JADX INFO: renamed from: e */
        @NotNull
        private final C22822ya f153609e = new C22822ya();

        /* JADX INFO: renamed from: g */
        @NotNull
        private final HashMap f153613g = new HashMap();

        public C21775a(boolean z2) {
            this.f153601a = z2;
        }

        @Nullable
        /* JADX INFO: renamed from: A */
        public final String m137241A() {
            return this.f153625m;
        }

        @NotNull
        /* JADX INFO: renamed from: A0 */
        public final C21775a<T> m137242A0() {
            this.f153640t0 = this.f153605c.m142709a();
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: B */
        public final String m137243B() {
            return this.f153627n;
        }

        @NotNull
        /* JADX INFO: renamed from: B0 */
        public final C21775a m137244B0() {
            this.f153598X = C16907C.UTF8_NAME;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: C */
        public final String m137245C() {
            return this.f153634q0;
        }

        @NotNull
        /* JADX INFO: renamed from: C0 */
        public final C21775a m137246C0() {
            this.f153599Y = null;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: D */
        public final String m137247D() {
            return this.f153587M;
        }

        @NotNull
        /* JADX INFO: renamed from: D0 */
        public final C21775a<T> m137248D0() {
            this.f153636r0 = this.f153607d.m135535a();
            this.f153638s0 = this.f153607d.m135536b();
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: E */
        public final Boolean m137249E() {
            return this.f153585K;
        }

        @NotNull
        /* JADX INFO: renamed from: E0 */
        public final C21775a<T> m137250E0() {
            int i3 = wp1.f160607l;
            this.f153615h = wp1.C22708a.m142505a().m142503j();
            return this;
        }

        /* JADX INFO: renamed from: F */
        public final boolean m137251F() {
            return this.f153611f;
        }

        @NotNull
        /* JADX INFO: renamed from: F0 */
        public final C21775a m137252F0() {
            this.f153600Z = null;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: G */
        public final String m137253G() {
            return this.f153606c0;
        }

        @Nullable
        /* JADX INFO: renamed from: H */
        public final Integer m137254H() {
            return this.f153643v;
        }

        @Nullable
        /* JADX INFO: renamed from: I */
        public final String m137255I() {
            return this.f153589O;
        }

        @Nullable
        /* JADX INFO: renamed from: J */
        public final Boolean m137256J() {
            return this.f153588N;
        }

        @Nullable
        /* JADX INFO: renamed from: K */
        public final String m137257K() {
            return this.f153594T;
        }

        @Nullable
        /* JADX INFO: renamed from: L */
        public final String m137258L() {
            return this.f153576C0;
        }

        @Nullable
        /* JADX INFO: renamed from: M */
        public final Integer m137259M() {
            return this.f153583I;
        }

        @Nullable
        /* JADX INFO: renamed from: N */
        public final String m137260N() {
            return this.f153620j0;
        }

        @Nullable
        /* JADX INFO: renamed from: O */
        public final Location m137261O() {
            return this.f153649y;
        }

        @Nullable
        /* JADX INFO: renamed from: P */
        public final String m137262P() {
            return this.f153616h0;
        }

        @Nullable
        /* JADX INFO: renamed from: Q */
        public final String m137263Q() {
            return this.f153619j;
        }

        @Nullable
        /* JADX INFO: renamed from: R */
        public final Integer m137264R() {
            return this.f153575C;
        }

        @Nullable
        /* JADX INFO: renamed from: S */
        public final Integer m137265S() {
            return this.f153577D;
        }

        @Nullable
        /* JADX INFO: renamed from: T */
        public final String m137266T() {
            return this.f153618i0;
        }

        @Nullable
        /* JADX INFO: renamed from: U */
        public final String m137267U() {
            return this.f153579E;
        }

        @Nullable
        /* JADX INFO: renamed from: V */
        public final String m137268V() {
            return this.f153602a0;
        }

        @Nullable
        /* JADX INFO: renamed from: W */
        public final String m137269W() {
            return this.f153647x;
        }

        @Nullable
        /* JADX INFO: renamed from: X */
        public final String m137270X() {
            return this.f153612f0;
        }

        @Nullable
        /* JADX INFO: renamed from: Y */
        public final String m137271Y() {
            return this.f153614g0;
        }

        @Nullable
        /* JADX INFO: renamed from: Z */
        public final String m137272Z() {
            return this.f153642u0;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137273a(int i3) {
            this.f153647x = 1 == i3 ? C14170v8.h.f104131D : C14170v8.h.f104129C;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137274a(long j3) {
            this.f153597W = Long.valueOf(j3);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137275a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            InterfaceC22848yn.f161488a.getClass();
            this.f153633q = ((C21287ao) InterfaceC22848yn.a.m143275a(context)).m134042d();
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137276a(@NotNull Context context, @NotNull C21645g3 adConfiguration) {
            String strM140007a;
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(adConfiguration, "adConfiguration");
            String strM136556c = adConfiguration.m136556c();
            int iM136571o = adConfiguration.m136571o();
            if (strM136556c != null && (strM140007a = new q92(context).m140007a(new s92(iM136571o, strM136556c))) != null) {
                this.f153646w0 = strM140007a;
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137277a(@NotNull Context context, @Nullable ms1 ms1Var) {
            Intrinsics.m151744j(context, "context");
            if (ms1Var != null) {
                this.f153645w = ms1Var.mo138965a().m138969a();
                this.f153641u = Integer.valueOf(ms1Var.mo138967c(context));
                this.f153643v = Integer.valueOf(ms1Var.mo138964a(context));
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137278a(@NotNull Context context, @Nullable String str) {
            Intrinsics.m151744j(context, "context");
            this.f153610e0 = this.f153603b.m140200a(context);
            this.f153603b.getClass();
            this.f153612f0 = "android";
            this.f153603b.getClass();
            this.f153614g0 = Build.VERSION.RELEASE;
            this.f153603b.getClass();
            this.f153616h0 = C22344qy.m140198a();
            this.f153603b.getClass();
            this.f153618i0 = Build.MODEL;
            this.f153620j0 = this.f153603b.m140201b(context);
            if (this.f153601a) {
                str = null;
            }
            this.f153628n0 = str;
            this.f153591Q = Boolean.valueOf(this.f153603b.m140202c());
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137279a(@Nullable EnumC21747hq enumC21747hq) {
            if (enumC21747hq != null) {
                this.f153639t = enumC21747hq.m137087a();
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137280a(@Nullable p41 p41Var) {
            if (p41Var != null) {
                this.f153595U = p41Var.m139742a();
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137281a(@Nullable s41 s41Var) {
            if (s41Var != null && s41.f158194d == s41Var) {
                this.f153596V = s41Var.m140617a();
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137282a(@Nullable C22422s6 c22422s6) {
            String strDecode;
            if (c22422s6 != null) {
                String strDecode2 = null;
                this.f153581G = this.f153601a ? null : c22422s6;
                String strM140625c = c22422s6.m140625c();
                if (strM140625c == null || strM140625c.length() == 0) {
                    strDecode = null;
                } else {
                    String strEncode = Uri.encode(strM140625c);
                    if (strEncode != null && strEncode.length() > 1024) {
                        int i3 = tg1.f158773b;
                        tg1.m141079a("Exceeded the length of the parameter! The maximum size of the parameter is %s bytes. First %s bytes of the parameter will be used", 1024, 1024);
                        String strEncode2 = Uri.encode(" ");
                        String strSubstring = strEncode.substring(0, 1024);
                        Intrinsics.m151743i(strSubstring, "substring(...)");
                        Intrinsics.m151741g(strEncode2);
                        if (StringsKt.m157970Q(strEncode, strEncode2, 1024, false, 4, null)) {
                            strEncode = strSubstring;
                        } else {
                            strEncode = strSubstring.substring(0, StringsKt.m158051s0(strSubstring, strEncode2, 0, false, 6, null));
                            Intrinsics.m151743i(strEncode, "substring(...)");
                        }
                    }
                    strDecode = Uri.decode(strEncode);
                }
                this.f153592R = strDecode;
                List<String> listM140626d = c22422s6.m140626d();
                String string = "";
                if (listM140626d != null) {
                    StringBuilder sb = new StringBuilder();
                    for (String str : listM140626d) {
                        sb.append(string);
                        sb.append(str);
                        sb.append("\n");
                        string = "3";
                    }
                    string = sb.toString();
                    Intrinsics.m151743i(string, "toString(...)");
                }
                if (string.length() != 0) {
                    String strEncode3 = Uri.encode(string);
                    if (strEncode3 != null && strEncode3.length() > 2048) {
                        int i4 = tg1.f158773b;
                        tg1.m141079a("Exceeded the length of the parameter! The maximum size of the parameter is %s bytes. First %s bytes of the parameter will be used", Integer.valueOf(C13781a.f101803n), Integer.valueOf(C13781a.f101803n));
                        String strEncode4 = Uri.encode("\n");
                        strEncode3 = strEncode3.substring(0, C13781a.f101803n);
                        Intrinsics.m151743i(strEncode3, "substring(...)");
                        Intrinsics.m151741g(strEncode4);
                        if (!StringsKt.m157980z(strEncode3, strEncode4, false, 2, null)) {
                            strEncode3 = strEncode3.substring(0, StringsKt.m158051s0(strEncode3, strEncode4, 0, false, 6, null));
                            Intrinsics.m151743i(strEncode3, "substring(...)");
                        }
                    }
                    strDecode2 = Uri.decode(strEncode3);
                }
                this.f153593S = strDecode2;
                this.f153632p0 = C22816y6.m143097a(c22422s6.m140624b());
                this.f153634q0 = C22816y6.m143097a(c22422s6.m140627e());
                this.f153602a0 = c22422s6.m140629g();
                bk1 bk1VarM140631i = c22422s6.m140631i();
                if (bk1VarM140631i != null) {
                    this.f153642u0 = C22816y6.m143097a(bk1VarM140631i.m134527a());
                }
                m137289a(C22816y6.m143098a(c22422s6.m140630h()));
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137283a(@Nullable sn1 sn1Var) {
            this.f153578D0 = sn1Var != null ? sn1Var.m140788a() : null;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137284a(@Nullable C22881za c22881za) {
            if (c22881za != null) {
                this.f153588N = Boolean.valueOf(c22881za.m143531b());
                String strM143530a = c22881za.m143530a();
                this.f153609e.getClass();
                boolean z2 = (strM143530a == null || strM143530a.length() == 0 || Intrinsics.m151739e("00000000-0000-0000-0000-000000000000", strM143530a)) ? false : true;
                if (!this.f153601a && Intrinsics.m151739e(this.f153588N, Boolean.FALSE) && z2) {
                    this.f153589O = strM143530a;
                }
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137285a(@Nullable C22881za c22881za, boolean z2) {
            if (c22881za != null) {
                this.f153585K = Boolean.valueOf(c22881za.m143531b());
                this.f153586L = Boolean.valueOf(z2);
                String strM143530a = c22881za.m143530a();
                this.f153609e.getClass();
                boolean z3 = (strM143530a == null || strM143530a.length() == 0 || Intrinsics.m151739e("00000000-0000-0000-0000-000000000000", strM143530a)) ? false : true;
                if (!this.f153601a && Intrinsics.m151739e(this.f153585K, Boolean.FALSE) && z3) {
                    this.f153587M = strM143530a;
                }
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137286a(@Nullable Integer num) {
            this.f153621k = num;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137287a(@Nullable String str) {
            this.f153637s = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137288a(@Nullable List<String> list) {
            this.f153594T = list != null ? CollectionsKt.m151091E0(list, StringUtils.COMMA, null, null, 0, null, null, 62, null) : null;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137289a(@Nullable Map<String, String> map) {
            if (map != null) {
                this.f153613g.putAll(map);
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21775a<T> m137290a(boolean z2) {
            this.f153611f = z2;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final C22422s6 m137291a() {
            return this.f153581G;
        }

        @Nullable
        /* JADX INFO: renamed from: a0 */
        public final String m137292a0() {
            return this.f153608d0;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C21775a<T> m137293b(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(context, "context");
            String packageName = context.getPackageName();
            Intrinsics.m151743i(packageName, "getPackageName(...)");
            this.f153622k0 = packageName;
            this.f153624l0 = C22825yc.m143173a(context);
            this.f153626m0 = C22825yc.m143174b(context);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C21775a<T> m137294b(@Nullable Integer num) {
            this.f153590P = num;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C21775a<T> m137295b(@Nullable String str) {
            this.f153604b0 = str;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final String m137296b() {
            return this.f153645w;
        }

        @Nullable
        /* JADX INFO: renamed from: b0 */
        public final String m137297b0() {
            return this.f153629o;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C21775a<T> m137298c(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            InterfaceC22848yn.f161488a.getClass();
            this.f153623l = ((C21287ao) InterfaceC22848yn.a.m143275a(context)).m134043e();
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C21775a<T> m137299c(@Nullable String str) {
            this.f153606c0 = str;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final String m137300c() {
            return this.f153639t;
        }

        @Nullable
        /* JADX INFO: renamed from: c0 */
        public final String m137301c0() {
            return this.f153595U;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final C21775a<T> m137302d(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            this.f153644v0 = (new C21294at(context).m134088a() ? bk1.f150462d : bk1.f150461c).m134527a();
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final C21775a<T> m137303d(@Nullable String str) {
            this.f153576C0 = str;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: d */
        public final String m137304d() {
            return this.f153637s;
        }

        @Nullable
        /* JADX INFO: renamed from: d0 */
        public final Float m137305d0() {
            return this.f153573B;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final C21775a<T> m137306e(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            InterfaceC22848yn.f161488a.getClass();
            this.f153625m = ((C21287ao) InterfaceC22848yn.a.m143275a(context)).mo134038a();
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final C21775a<T> m137307e(@Nullable String str) {
            this.f153619j = str;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: e */
        public final String m137308e() {
            return this.f153633q;
        }

        /* JADX INFO: renamed from: e0 */
        public final int m137309e0() {
            return this.f153630o0;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final C21775a<T> m137310f(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            InterfaceC22848yn.f161488a.getClass();
            this.f153627n = ((C21287ao) InterfaceC22848yn.a.m143275a(context)).mo134040b();
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final C21775a<T> m137311f(@Nullable String str) {
            this.f153608d0 = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final HashMap m137312f() {
            return this.f153613g;
        }

        @Nullable
        /* JADX INFO: renamed from: f0 */
        public final Integer m137313f0() {
            return this.f153571A;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final C21775a<T> m137314g(@NotNull Context context) {
            Integer numValueOf;
            Integer numValueOf2;
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(context, "context");
            String string = null;
            try {
                Object systemService = context.getSystemService("phone");
                Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                CellLocation cellLocation = ((TelephonyManager) systemService).getCellLocation();
                Intrinsics.m151742h(cellLocation, "null cannot be cast to non-null type android.telephony.gsm.GsmCellLocation");
                int cid = ((GsmCellLocation) cellLocation).getCid();
                numValueOf = -1 != cid ? Integer.valueOf(cid & Settings.DEFAULT_INITIAL_WINDOW_SIZE) : null;
            } catch (Exception unused) {
            }
            this.f153582H = numValueOf;
            Intrinsics.m151744j(context, "context");
            try {
                Object systemService2 = context.getSystemService("phone");
                Intrinsics.m151742h(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                CellLocation cellLocation2 = ((TelephonyManager) systemService2).getCellLocation();
                Intrinsics.m151742h(cellLocation2, "null cannot be cast to non-null type android.telephony.gsm.GsmCellLocation");
                int lac = ((GsmCellLocation) cellLocation2).getLac();
                numValueOf2 = -1 != lac ? Integer.valueOf(lac & Settings.DEFAULT_INITIAL_WINDOW_SIZE) : null;
            } catch (Exception unused2) {
            }
            this.f153583I = numValueOf2;
            Intrinsics.m151744j(context, "context");
            try {
                Object systemService3 = context.getApplicationContext().getSystemService(C13977r8.f102826b);
                Intrinsics.m151742h(systemService3, "null cannot be cast to non-null type android.net.wifi.WifiManager");
                WifiManager wifiManager = (WifiManager) systemService3;
                if (wifiManager.isWifiEnabled()) {
                    List<ScanResult> scanResults = wifiManager.getScanResults();
                    if (scanResults == null) {
                        scanResults = CollectionsKt.m151042n();
                    }
                    List listD1 = CollectionsKt.m151116d1(scanResults, new jb1());
                    if (!listD1.isEmpty()) {
                        StringBuilder sb = new StringBuilder();
                        int iMin = Math.min(3, listD1.size());
                        int i3 = 0;
                        while (i3 < iMin) {
                            sb.append(((ScanResult) listD1.get(i3)).BSSID);
                            sb.append(StringUtils.COMMA);
                            sb.append(((ScanResult) listD1.get(i3)).level);
                            i3++;
                            sb.append(i3 < iMin ? Word.TAGS_SPLITTER : "");
                        }
                        string = sb.toString();
                    }
                }
            } catch (Exception unused3) {
            }
            this.f153584J = string;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final C21775a<T> m137315g(@Nullable String str) {
            this.f153574B0 = str;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: g */
        public final Integer m137316g() {
            return this.f153621k;
        }

        @Nullable
        /* JADX INFO: renamed from: g0 */
        public final Integer m137317g0() {
            return this.f153651z;
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final C21775a<T> m137318h(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            int i3 = ho0.f153276h;
            this.f153649y = this.f153601a ? null : ho0.C21745a.m137076a(context).m137075c();
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final C21775a<T> m137319h(@Nullable String str) {
            this.f153572A0 = str;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: h */
        public final String m137320h() {
            return this.f153632p0;
        }

        @Nullable
        /* JADX INFO: renamed from: h0 */
        public final String m137321h0() {
            return this.f153636r0;
        }

        @NotNull
        /* JADX INFO: renamed from: i */
        public final C21775a<T> m137322i(@NotNull Context context) {
            Integer numN;
            Integer numN2;
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(context, "context");
            String str = null;
            try {
                Object systemService = context.getSystemService("phone");
                Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                String networkOperator = ((TelephonyManager) systemService).getNetworkOperator();
                Intrinsics.m151743i(networkOperator, "getNetworkOperator(...)");
                String strSubstring = networkOperator.substring(0, 3);
                Intrinsics.m151743i(strSubstring, "substring(...)");
                numN = StringsKt.m157950n(strSubstring);
            } catch (Exception unused) {
                numN = null;
            }
            this.f153575C = numN;
            Intrinsics.m151744j(context, "context");
            try {
                Object systemService2 = context.getSystemService("phone");
                Intrinsics.m151742h(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                String networkOperator2 = ((TelephonyManager) systemService2).getNetworkOperator();
                Intrinsics.m151743i(networkOperator2, "getNetworkOperator(...)");
                String strSubstring2 = networkOperator2.substring(3);
                Intrinsics.m151743i(strSubstring2, "substring(...)");
                numN2 = StringsKt.m157950n(strSubstring2);
            } catch (Exception unused2) {
                numN2 = null;
            }
            this.f153577D = numN2;
            this.f153579E = kb1.m138118a(context);
            Intrinsics.m151744j(context, "context");
            try {
                Object systemService3 = context.getSystemService("phone");
                Intrinsics.m151742h(systemService3, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                String networkOperatorName = ((TelephonyManager) systemService3).getNetworkOperatorName();
                if (networkOperatorName.length() != 0) {
                    str = networkOperatorName;
                }
            } catch (Exception unused3) {
            }
            this.f153580F = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: i */
        public final C21775a<T> m137323i(@Nullable String str) {
            this.f153652z0 = str;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: i */
        public final Boolean m137324i() {
            return this.f153617i;
        }

        @Nullable
        /* JADX INFO: renamed from: i0 */
        public final String m137325i0() {
            return this.f153638s0;
        }

        @NotNull
        /* JADX INFO: renamed from: j */
        public final C21775a<T> m137326j(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            InterfaceC22848yn.f161488a.getClass();
            this.f153629o = ((C21287ao) InterfaceC22848yn.a.m143275a(context)).mo134041c();
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: j */
        public final C21775a<T> m137327j(@Nullable String str) {
            this.f153635r = str;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: j */
        public final String m137328j() {
            return this.f153622k0;
        }

        @Nullable
        /* JADX INFO: renamed from: j0 */
        public final String m137329j0() {
            return this.f153574B0;
        }

        @NotNull
        /* JADX INFO: renamed from: k */
        public final C21775a<T> m137330k(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            this.f153651z = Integer.valueOf(w92.m142373c(context));
            this.f153571A = Integer.valueOf(w92.m142371b(context));
            Intrinsics.m151744j(context, "context");
            this.f153573B = Float.valueOf(context.getResources().getDisplayMetrics().density);
            this.f153630o0 = w92.m142363a(context);
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: k */
        public final String m137331k() {
            return this.f153640t0;
        }

        @Nullable
        /* JADX INFO: renamed from: k0 */
        public final String m137332k0() {
            return this.f153572A0;
        }

        @NotNull
        /* JADX INFO: renamed from: l */
        public final C21775a<T> m137333l(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            int i3 = wp1.f160607l;
            un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
            if (un1VarM142488a != null) {
                this.f153650y0 = un1VarM142488a.m141501F();
            }
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: l */
        public final String m137334l() {
            return this.f153624l0;
        }

        @Nullable
        /* JADX INFO: renamed from: l0 */
        public final Long m137335l0() {
            return this.f153597W;
        }

        @NotNull
        /* JADX INFO: renamed from: m */
        public final C21775a<T> m137336m(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            InterfaceC22848yn.f161488a.getClass();
            this.f153631p = ((C21287ao) InterfaceC22848yn.a.m143275a(context)).m134044f();
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: m */
        public final String m137337m() {
            return this.f153626m0;
        }

        @Nullable
        /* JADX INFO: renamed from: m0 */
        public final String m137338m0() {
            return this.f153596V;
        }

        @NotNull
        /* JADX INFO: renamed from: n */
        public final C21775a<T> m137339n(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            this.f153648x0 = Boolean.valueOf(C21850j9.m137714a(context));
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: n */
        public final String m137340n() {
            return this.f153604b0;
        }

        @Nullable
        /* JADX INFO: renamed from: n0 */
        public final String m137341n0() {
            return this.f153650y0;
        }

        @Nullable
        /* JADX INFO: renamed from: o */
        public final Integer m137342o() {
            return this.f153590P;
        }

        @Nullable
        /* JADX INFO: renamed from: o0 */
        public final String m137343o0() {
            return this.f153578D0;
        }

        @Nullable
        /* JADX INFO: renamed from: p */
        public final String m137344p() {
            return this.f153580F;
        }

        @Nullable
        /* JADX INFO: renamed from: p0 */
        public final String m137345p0() {
            return this.f153652z0;
        }

        @Nullable
        /* JADX INFO: renamed from: q */
        public final Integer m137346q() {
            return this.f153582H;
        }

        @Nullable
        /* JADX INFO: renamed from: q0 */
        public final Boolean m137347q0() {
            return this.f153615h;
        }

        @Nullable
        /* JADX INFO: renamed from: r */
        public final String m137348r() {
            return this.f153598X;
        }

        @Nullable
        /* JADX INFO: renamed from: r0 */
        public final String m137349r0() {
            return this.f153600Z;
        }

        /* JADX INFO: renamed from: s */
        public final boolean m137350s() {
            return this.f153623l;
        }

        @Nullable
        /* JADX INFO: renamed from: s0 */
        public final String m137351s0() {
            return this.f153635r;
        }

        @Nullable
        /* JADX INFO: renamed from: t */
        public final String m137352t() {
            return this.f153592R;
        }

        @Nullable
        /* JADX INFO: renamed from: t0 */
        public final String m137353t0() {
            return this.f153631p;
        }

        @Nullable
        /* JADX INFO: renamed from: u */
        public final String m137354u() {
            return this.f153593S;
        }

        @Nullable
        /* JADX INFO: renamed from: u0 */
        public final String m137355u0() {
            return this.f153646w0;
        }

        @Nullable
        /* JADX INFO: renamed from: v */
        public final String m137356v() {
            return this.f153599Y;
        }

        @Nullable
        /* JADX INFO: renamed from: v0 */
        public final Boolean m137357v0() {
            return this.f153648x0;
        }

        @Nullable
        /* JADX INFO: renamed from: w */
        public final String m137358w() {
            return this.f153628n0;
        }

        @Nullable
        /* JADX INFO: renamed from: w0 */
        public final Integer m137359w0() {
            return this.f153641u;
        }

        @Nullable
        /* JADX INFO: renamed from: x */
        public final String m137360x() {
            return this.f153644v0;
        }

        @Nullable
        /* JADX INFO: renamed from: x0 */
        public final String m137361x0() {
            return this.f153584J;
        }

        @Nullable
        /* JADX INFO: renamed from: y */
        public final String m137362y() {
            return this.f153610e0;
        }

        @Nullable
        /* JADX INFO: renamed from: y0 */
        public final Boolean m137363y0() {
            return this.f153591Q;
        }

        @Nullable
        /* JADX INFO: renamed from: z */
        public final Boolean m137364z() {
            return this.f153586L;
        }

        @NotNull
        /* JADX INFO: renamed from: z0 */
        public final C21775a<T> m137365z0() {
            int i3 = wp1.f160607l;
            this.f153617i = wp1.C22708a.m142505a().m142498f();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i70$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C21776b {
        private C21776b() {
        }

        public /* synthetic */ C21776b(int i3) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static C21775a m137366a(Context context, C21645g3 adConfiguration, rq1 sensitiveModeChecker) {
            hk1 resourceUtils = new hk1();
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(adConfiguration, "adConfiguration");
            Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
            Intrinsics.m151744j(resourceUtils, "resourceUtils");
            return m137367a(context, sensitiveModeChecker, adConfiguration.m136563g(), resourceUtils).m137282a(adConfiguration.m136541a()).m137279a(adConfiguration.m136554b()).m137286a(adConfiguration.m136558d()).m137287a(adConfiguration.m136556c()).m137280a(adConfiguration.m136572p()).m137277a(context, adConfiguration.m136574r()).m137281a(adConfiguration.m136575s()).m137252F0().m137295b(adConfiguration.m136562f()).m137299c(adConfiguration.m136568l()).m137311f(adConfiguration.m136570n()).m137273a(adConfiguration.m136571o()).m137276a(context, adConfiguration);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static C21775a m137367a(@NotNull Context context, @NotNull rq1 sensitiveModeChecker, @NotNull C21879jo configuration, @NotNull hk1 resourceUtils) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
            Intrinsics.m151744j(configuration, "configuration");
            Intrinsics.m151744j(resourceUtils, "resourceUtils");
            b20 b20VarM137811b = configuration.m137811b();
            C22737xa c22737xaM137808a = configuration.m137808a();
            sensitiveModeChecker.getClass();
            C21775a c21775aM137284a = new C21775a(rq1.m140443b(context)).m137293b(context).m137242A0().m137285a(c22737xaM137808a.m142688a(), c22737xaM137808a.m142692b()).m137284a(c22737xaM137808a.m142693c());
            Intrinsics.m151744j(context, "context");
            Integer numValueOf = null;
            try {
                Intent intentRegisterReceiver = context.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (intentRegisterReceiver != null) {
                    int intExtra = intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
                    int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
                    if (intExtra > -1 && intExtra2 > 0) {
                        numValueOf = Integer.valueOf(MathKt.m151831d((intExtra / intExtra2) * 100));
                    }
                }
            } catch (Exception unused) {
                dl0.m135498c(new Object[0]);
            }
            C21775a c21775aM137274a = c21775aM137284a.m137294b(numValueOf).m137244B0().m137314g(context).m137318h(context).m137322i(context).m137330k(context).m137248D0().m137290a(rq1.m140442a(context)).m137274a(C21850j9.m137709a());
            b20VarM137811b.getClass();
            C21775a c21775aM137250E0 = c21775aM137274a.m137246C0().m137278a(context, b20VarM137811b.m134159b()).m137327j(b20VarM137811b.m134166f()).m137307e(b20VarM137811b.m134163d()).m137288a(configuration.m137812c()).m137302d(context).m137250E0();
            resourceUtils.getClass();
            Intrinsics.m151744j(context, "context");
            return c21775aM137250E0.m137273a(context.getResources().getConfiguration().orientation).m137365z0().m137306e(context).m137310f(context).m137298c(context).m137326j(context).m137336m(context).m137275a(context).m137339n(context).m137333l(context);
        }
    }

    private i70(C21775a<?> c21775a) {
        this.f153519a = new C22674w6();
        this.f153521b = new h20();
        this.f153523c = c21775a.m137263Q();
        this.f153525d = c21775a.m137316g();
        this.f153527e = c21775a.m137351s0();
        this.f153529f = c21775a.m137304d();
        this.f153531g = c21775a.m137300c();
        this.f153533h = c21775a.m137359w0();
        this.f153535i = c21775a.m137254H();
        this.f153537j = c21775a.m137296b();
        this.f153539k = c21775a.m137269W();
        this.f153541l = c21775a.m137317g0();
        this.f153543m = c21775a.m137313f0();
        this.f153545n = c21775a.m137305d0();
        this.f153547o = c21775a.m137261O();
        this.f153549p = c21775a.m137264R();
        this.f153551q = c21775a.m137265S();
        this.f153553r = c21775a.m137267U();
        this.f153555s = c21775a.m137344p();
        this.f153557t = c21775a.m137291a();
        this.f153559u = c21775a.m137346q();
        this.f153561v = c21775a.m137259M();
        this.f153563w = c21775a.m137361x0();
        this.f153565x = c21775a.m137249E();
        this.f153567y = c21775a.m137364z();
        this.f153569z = c21775a.m137247D();
        this.f153491A = c21775a.m137256J();
        this.f153493B = c21775a.m137255I();
        this.f153495C = c21775a.m137342o();
        this.f153496D = c21775a.m137363y0();
        this.f153497E = c21775a.m137352t();
        this.f153498F = c21775a.m137354u();
        this.f153499G = c21775a.m137257K();
        this.f153500H = c21775a.m137301c0();
        this.f153501I = c21775a.m137338m0();
        this.f153502J = c21775a.m137312f();
        this.f153503K = c21775a.m137335l0();
        this.f153504L = c21775a.m137348r();
        this.f153505M = c21775a.m137356v();
        this.f153506N = c21775a.m137349r0();
        this.f153507O = c21775a.m137268V();
        this.f153508P = c21775a.m137340n();
        this.f153509Q = c21775a.m137253G();
        this.f153510R = c21775a.m137292a0();
        this.f153511S = c21775a.m137362y();
        this.f153512T = c21775a.m137270X();
        this.f153513U = c21775a.m137271Y();
        this.f153514V = c21775a.m137262P();
        this.f153515W = c21775a.m137266T();
        this.f153516X = c21775a.m137260N();
        this.f153517Y = c21775a.m137328j();
        this.f153518Z = c21775a.m137334l();
        this.f153520a0 = c21775a.m137337m();
        this.f153522b0 = c21775a.m137358w();
        this.f153524c0 = c21775a.m137309e0();
        this.f153526d0 = c21775a.m137320h();
        this.f153528e0 = c21775a.m137245C();
        this.f153530f0 = c21775a.m137347q0();
        this.f153532g0 = c21775a.m137324i();
        this.f153534h0 = c21775a.m137251F();
        this.f153536i0 = c21775a.m137321h0();
        this.f153538j0 = c21775a.m137325i0();
        this.f153540k0 = c21775a.m137350s();
        this.f153542l0 = c21775a.m137241A();
        this.f153544m0 = c21775a.m137243B();
        this.f153546n0 = c21775a.m137297b0();
        this.f153548o0 = c21775a.m137353t0();
        this.f153550p0 = c21775a.m137308e();
        this.f153552q0 = c21775a.m137331k();
        this.f153554r0 = c21775a.m137272Z();
        this.f153556s0 = c21775a.m137360x();
        this.f153558t0 = c21775a.m137355u0();
        this.f153560u0 = c21775a.m137357v0();
        this.f153562v0 = c21775a.m137341n0();
        this.f153564w0 = c21775a.m137332k0();
        this.f153566x0 = c21775a.m137345p0();
        this.f153568y0 = c21775a.m137329j0();
        this.f153570z0 = c21775a.m137258L();
        this.f153492A0 = c21775a.m137343o0();
    }

    public /* synthetic */ i70(C21775a c21775a, int i3) {
        this(c21775a);
    }

    /* JADX INFO: renamed from: a */
    private final void m137239a(StringBuilder sb, String str, Boolean bool) {
        if (bool != null) {
            m137240a(sb, str, Integer.valueOf(bool.booleanValue() ? 1 : 0));
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m137240a(StringBuilder sb, String str, Object obj) {
        if (obj != null) {
            StringBuilder sb2 = this.f153494B0;
            sb.append((sb2 == null || sb2.length() == 0) ? "" : C14170v8.i.f104244c);
            sb.append(Uri.encode(str));
            sb.append(C14170v8.i.f104242b);
            if (this.f153521b.m136876a(str)) {
                sb.append(Uri.encode(obj.toString()));
            } else {
                sb.append(Uri.encode(obj.toString(), StringUtils.PROCESS_POSTFIX_DELIMITER));
            }
        }
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = this.f153494B0;
        if (sb != null) {
            String string = sb.toString();
            Intrinsics.m151743i(string, "toString(...)");
            return string;
        }
        StringBuilder sb2 = new StringBuilder();
        this.f153494B0 = sb2;
        m137240a(sb2, "ad_unit_id", this.f153529f);
        m137240a(sb2, "width", this.f153533h);
        m137240a(sb2, "height", this.f153535i);
        m137240a(sb2, "ad_size_type", this.f153537j);
        m137240a(sb2, "orientation", this.f153539k);
        m137240a(sb2, "ads_count", this.f153525d);
        m137240a(sb2, CommonUrlParts.SCREEN_WIDTH, this.f153541l);
        m137240a(sb2, CommonUrlParts.SCREEN_HEIGHT, this.f153543m);
        m137240a(sb2, CommonUrlParts.SCALE_FACTOR, this.f153545n);
        m137240a(sb2, "ad_type", this.f153531g);
        m137240a(sb2, "network_type", this.f153553r);
        m137240a(sb2, C12918ad.f95496y0, this.f153555s);
        m137239a(sb2, "dnt", this.f153565x);
        m137239a(sb2, "gaid_reset", this.f153567y);
        m137239a(sb2, "huawei_dnt", this.f153491A);
        m137240a(sb2, "battery_charge", this.f153495C);
        m137240a(sb2, "image_sizes", this.f153499G);
        m137240a(sb2, "response_ad_format", this.f153500H);
        m137240a(sb2, "ad_source", this.f153501I);
        m137240a(sb2, "debug_uid", this.f153505M);
        m137240a(sb2, "user_id", this.f153506N);
        m137240a(sb2, "open_bidding_data", this.f153507O);
        m137240a(sb2, "session_random", this.f153503K);
        m137240a(sb2, C13832nb.f102271M, this.f153504L);
        m137240a(sb2, this.f153519a.m142300b(), this.f153511S);
        m137240a(sb2, this.f153519a.m142304f(), this.f153512T);
        m137240a(sb2, this.f153519a.m142305g(), this.f153513U);
        m137240a(sb2, this.f153519a.m142302d(), this.f153514V);
        m137240a(sb2, this.f153519a.m142303e(), this.f153515W);
        m137239a(sb2, this.f153519a.m142301c(), this.f153496D);
        m137240a(sb2, CommonUrlParts.LOCALE, this.f153516X);
        m137240a(sb2, "app_id", this.f153517Y);
        m137240a(sb2, "app_version_code", this.f153518Z);
        m137240a(sb2, CommonUrlParts.APP_VERSION, this.f153520a0);
        m137240a(sb2, "appmetrica_version", this.f153552q0);
        m137240a(sb2, CommonUrlParts.SCREEN_DPI, Integer.valueOf(this.f153524c0));
        m137239a(sb2, "user_consent", this.f153530f0);
        m137240a(sb2, "gdpr", this.f153542l0);
        m137240a(sb2, "gdpr_consent", this.f153544m0);
        m137240a(sb2, "cmp_present", Integer.valueOf(this.f153540k0 ? 1 : 0));
        m137240a(sb2, "parsed_purpose_consents", this.f153546n0);
        m137240a(sb2, "parsed_vendor_consents", this.f153548o0);
        m137240a(sb2, "addtl_consent", this.f153550p0);
        m137240a(sb2, "bidding_data", this.f153509Q);
        m137240a(sb2, "prefetched_mediation_data", this.f153510R);
        m137240a(sb2, "sdk_version", this.f153536i0);
        m137240a(sb2, "sdk_version_name", this.f153538j0);
        m137240a(sb2, "sdk_vendor", "yandex");
        m137240a(sb2, "preferred_theme", this.f153554r0);
        m137240a(sb2, "device_theme", this.f153556s0);
        m137239a(sb2, "age_restricted_user", this.f153532g0);
        m137240a(sb2, "view_size_info", this.f153558t0);
        m137239a(sb2, "web_view_available", this.f153560u0);
        m137240a(sb2, "startup_version", this.f153562v0);
        m137240a(sb2, "session-data", this.f153564w0);
        m137240a(sb2, "user-agent", this.f153566x0);
        m137240a(sb2, "server_side_client_ip", this.f153568y0);
        m137240a(sb2, "ipv6", this.f153570z0);
        m137240a(sb2, "stub_reason", this.f153492A0);
        HashMap map = this.f153502J;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                m137240a(sb2, (String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (!this.f153534h0) {
            m137240a(sb2, IronSourceSegment.AGE, this.f153526d0);
            m137240a(sb2, "gender", this.f153528e0);
            m137240a(sb2, "context_query", this.f153497E);
            m137240a(sb2, "context_taglist", this.f153498F);
            m137240a(sb2, "google_aid", this.f153569z);
            m137240a(sb2, "huawei_oaid", this.f153493B);
            m137240a(sb2, CommonUrlParts.UUID, this.f153527e);
            m137240a(sb2, "mauid", this.f153523c);
            m137240a(sb2, "autograb", this.f153508P);
            m137240a(sb2, this.f153519a.m142299a(), this.f153522b0);
            m137240a(sb2, "mcc", this.f153549p);
            m137240a(sb2, "mnc", this.f153551q);
            m137240a(sb2, "cellid", this.f153559u);
            m137240a(sb2, "lac", this.f153561v);
            m137240a(sb2, C13977r8.f102826b, this.f153563w);
            C22422s6 c22422s6 = this.f153557t;
            if (c22422s6 == null || c22422s6.m140628f() == null) {
                Location location = this.f153547o;
                if (location != null) {
                    int i3 = wp1.f160607l;
                    if (wp1.C22708a.m142505a().m142495d()) {
                        m137240a(sb2, C12918ad.f95479q, String.valueOf(location.getLatitude()));
                        m137240a(sb2, "lon", String.valueOf(location.getLongitude()));
                        m137240a(sb2, "location_timestamp", String.valueOf(location.getTime()));
                        m137240a(sb2, ImpressionData.IMPRESSION_DATA_KEY_PRECISION, String.valueOf((int) location.getAccuracy()));
                    }
                }
            } else {
                Location locationM140628f = this.f153557t.m140628f();
                if (locationM140628f != null) {
                    int i4 = wp1.f160607l;
                    if (wp1.C22708a.m142505a().m142495d()) {
                        m137240a(sb2, C12918ad.f95479q, String.valueOf(locationM140628f.getLatitude()));
                        m137240a(sb2, "lon", String.valueOf(locationM140628f.getLongitude()));
                        m137240a(sb2, "location_timestamp", String.valueOf(locationM140628f.getTime()));
                        m137240a(sb2, ImpressionData.IMPRESSION_DATA_KEY_PRECISION, String.valueOf((int) locationM140628f.getAccuracy()));
                    }
                }
            }
        }
        String string2 = sb2.toString();
        Intrinsics.m151743i(string2, "toString(...)");
        return string2;
    }
}
