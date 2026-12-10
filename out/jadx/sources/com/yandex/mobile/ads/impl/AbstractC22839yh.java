package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.Uri;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yh */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22839yh<T> extends bz1<C21645g3, C21976l7<T>> {

    /* JADX INFO: renamed from: A */
    @NotNull
    private final C21645g3 f161429A;

    /* JADX INFO: renamed from: B */
    @NotNull
    private final String f161430B;

    /* JADX INFO: renamed from: C */
    @NotNull
    private final i71<T> f161431C;

    /* JADX INFO: renamed from: D */
    @NotNull
    private final yq1 f161432D;

    /* JADX INFO: renamed from: E */
    @NotNull
    private final C21769i4 f161433E;

    /* JADX INFO: renamed from: F */
    @NotNull
    private final C21313b7 f161434F;

    /* JADX INFO: renamed from: G */
    private final Context f161435G;

    /* JADX INFO: renamed from: H */
    @NotNull
    private final ak1 f161436H;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yh$a */
    /* JADX INFO: loaded from: classes4.dex */
    static final class a extends Lambda implements Function1<xg1, CharSequence> {

        /* JADX INFO: renamed from: b */
        public static final a f161437b = new a();

        a() {
            super(1);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public static String m143242a(@NotNull xg1 it) {
            Intrinsics.m151744j(it, "it");
            return it.getKey() + C14170v8.i.f104242b + it.getValue();
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m143242a((xg1) obj);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AbstractC22839yh(Context context, C21645g3 c21645g3, String str, String str2, i71 i71Var, AbstractC22190oi.a aVar, zj1 zj1Var, yq1 yq1Var, int i3) {
        yq1 yq1VarM143313a;
        if ((i3 & 128) != 0) {
            yq1.f161531a.getClass();
            yq1VarM143313a = yq1.C22855a.m143313a(context);
        } else {
            yq1VarM143313a = yq1Var;
        }
        this(context, c21645g3, str, str2, i71Var, aVar, zj1Var, yq1VarM143313a, new C21769i4(), new C21313b7());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC22839yh(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull String url, @NotNull String query, @NotNull i71<T> networkResponseParserCreator, @NotNull AbstractC22190oi.a<C21976l7<T>> listener, @NotNull zj1<C21645g3, C21976l7<T>> requestReporter, @NotNull yq1 sessionStorage, @NotNull C21769i4 adIdHeaderProvider, @NotNull C21313b7 adRequestRetryPolicyCreator) {
        super(context, adConfiguration, 1, url, listener, adConfiguration, requestReporter);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(query, "query");
        Intrinsics.m151744j(networkResponseParserCreator, "networkResponseParserCreator");
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(requestReporter, "requestReporter");
        Intrinsics.m151744j(sessionStorage, "sessionStorage");
        Intrinsics.m151744j(adIdHeaderProvider, "adIdHeaderProvider");
        Intrinsics.m151744j(adRequestRetryPolicyCreator, "adRequestRetryPolicyCreator");
        adConfiguration.m136567k().getClass();
        this.f161429A = adConfiguration;
        this.f161430B = query;
        this.f161431C = networkResponseParserCreator;
        this.f161432D = sessionStorage;
        this.f161433E = adIdHeaderProvider;
        this.f161434F = adRequestRetryPolicyCreator;
        this.f161435G = context.getApplicationContext();
        dl0.m135500e(new Object[0]);
        m143241a(context, adConfiguration.m136564h());
        this.f161436H = ak1.f149977e;
    }

    /* JADX INFO: renamed from: a */
    private final C21976l7<T> m143240a(d71 d71Var, Map<String, String> map, EnumC21747hq enumC21747hq) {
        i71<T> i71Var = this.f161431C;
        Context context = this.f161435G;
        Intrinsics.m151743i(context, "context");
        xa2 xa2VarMo137180a = i71Var.mo137180a(context, this.f161429A);
        rd0 rd0Var = rd0.f157648L;
        String strM138112a = kb0.m138112a(map, rd0Var);
        rd0Var.m140294a();
        dl0.m135500e(new Object[0]);
        this.f161432D.mo143312a(strM138112a);
        return xa2VarMo137180a.m142696a(d71Var, map, enumC21747hq);
    }

    /* JADX INFO: renamed from: a */
    private final void m143241a(Context context, int i3) {
        m138242a(this.f161434F.m134232a(context, i3));
    }

    @Override // com.yandex.mobile.ads.impl.bz1
    @NotNull
    /* JADX INFO: renamed from: a */
    protected final kk1<C21976l7<T>> mo134656a(@NotNull d71 response, int i3) {
        EnumC21747hq enumC21747hq;
        Intrinsics.m151744j(response, "response");
        m139468a(Integer.valueOf(i3));
        if (mo139725b(response, i3)) {
            Map<String, String> mapK = response.f151318c;
            if (mapK == null) {
                mapK = MapsKt.m151206k();
            }
            m139469a(mapK);
            String value = kb0.m138112a(mapK, rd0.f157669f);
            if (value == null) {
                value = "";
            }
            EnumC21747hq.f153290c.getClass();
            Intrinsics.m151744j(value, "value");
            EnumC21747hq[] enumC21747hqArrValues = EnumC21747hq.values();
            int length = enumC21747hqArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    enumC21747hq = null;
                    break;
                }
                enumC21747hq = enumC21747hqArrValues[i4];
                if (Intrinsics.m151739e(enumC21747hq.m137087a(), value)) {
                    break;
                }
                i4++;
            }
            if (enumC21747hq == this.f161429A.m136554b()) {
                C21976l7<T> c21976l7M143240a = m143240a(response, mapK, enumC21747hq);
                if (204 != i3) {
                    kk1<C21976l7<T>> kk1VarM138271a = kk1.m138271a(c21976l7M143240a, sd0.m140693a(response));
                    Intrinsics.m151743i(kk1VarM138271a, "success(...)");
                    return kk1VarM138271a;
                }
            }
        }
        int i5 = C21898k3.f154380d;
        kk1<C21976l7<T>> kk1VarM138270a = kk1.m138270a(C21898k3.a.m137915a(response));
        Intrinsics.m151743i(kk1VarM138270a, "error(...)");
        return kk1VarM138270a;
    }

    @Override // com.yandex.mobile.ads.impl.bz1, com.yandex.mobile.ads.impl.AbstractC22190oi, com.yandex.mobile.ads.impl.kj1
    @NotNull
    /* JADX INFO: renamed from: b */
    public final sa2 mo134657b(@NotNull sa2 requestError) {
        Intrinsics.m151744j(requestError, "requestError");
        dl0.m135498c(new Object[0]);
        int i3 = C21898k3.f154380d;
        d71 networkResponse = requestError.f158277b;
        Intrinsics.m151743i(networkResponse, "networkResponse");
        return super.mo134657b((sa2) C21898k3.a.m137915a(networkResponse));
    }

    /* JADX INFO: renamed from: b */
    protected boolean mo139725b(@NotNull d71 networkResponse, int i3) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        if (200 != i3) {
            return false;
        }
        Intrinsics.m151744j(networkResponse, "networkResponse");
        byte[] bArr = networkResponse.f151317b;
        if (bArr != null) {
            return (bArr.length == 0) ^ true;
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    @Nullable
    /* JADX INFO: renamed from: b */
    public final byte[] mo138247b() throws C21478dg {
        if (1 == m138251f()) {
            try {
                String str = this.f161430B;
                Charset charsetForName = Charset.forName(C16907C.UTF8_NAME);
                Intrinsics.m151743i(charsetForName, "forName(...)");
                byte[] bytes = str.getBytes(charsetForName);
                Intrinsics.m151743i(bytes, "getBytes(...)");
                return bytes;
            } catch (UnsupportedEncodingException unused) {
                dl0.m135495a(new Object[0]);
            }
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    @NotNull
    /* JADX INFO: renamed from: e */
    public Map<String, String> mo135231e() {
        Map mapD = MapsKt.m151193d();
        String strMo143311a = this.f161432D.mo143311a();
        if (strMo143311a != null) {
            dl0.m135500e(new Object[0]);
        }
        String strM140294a = rd0.f157650N.m140294a();
        C21769i4 c21769i4 = this.f161433E;
        Context context = this.f161435G;
        Intrinsics.m151743i(context, "context");
        mapD.put(strM140294a, c21769i4.m137217b(context));
        String strM140294a2 = rd0.f157651O.m140294a();
        C21769i4 c21769i5 = this.f161433E;
        Context context2 = this.f161435G;
        Intrinsics.m151743i(context2, "context");
        mapD.put(strM140294a2, c21769i5.m137216a(context2));
        mapD.putAll(this.f161429A.m136567k().m134161c());
        return MapsKt.m151192c(mapD);
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    @NotNull
    /* JADX INFO: renamed from: l */
    public final String mo138256l() {
        StringBuilder sb = new StringBuilder();
        if (m138251f() == 0) {
            sb.append(this.f161430B);
        }
        List<xg1> listM134165e = this.f161429A.m136567k().m134165e();
        if (sb.length() > 0 && !listM134165e.isEmpty()) {
            sb.append(C14170v8.i.f104244c);
        }
        sb.append(CollectionsKt.m151091E0(listM134165e, C14170v8.i.f104244c, null, null, 0, null, a.f161437b, 30, null));
        String string = Uri.parse(super.mo138256l()).buildUpon().encodedQuery(sb.toString()).build().toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22190oi
    @NotNull
    /* JADX INFO: renamed from: w */
    protected final ak1 mo135524w() {
        return this.f161436H;
    }
}
