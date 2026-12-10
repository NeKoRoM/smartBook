package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.tracker.interaction.model.FalseClick;
import com.monetization.ads.common.AdImpressionData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class j71<T> implements h71<T> {

    /* JADX INFO: renamed from: k */
    private static final long f154087k = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f154088a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ok1<T> f154089b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final w40 f154090c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final nu0 f154091d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final il1 f154092e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22774xp f154093f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final kc0 f154094g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final eo0 f154095h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final C22549ub f154096i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final C22045m7 f154097j;

    public j71(@NotNull C21645g3 adConfiguration, @NotNull ok1<T> responseBodyParser, @NotNull w40 falseClickParser, @NotNull nu0 mediationDataParser, @NotNull il1 rewardDataParser, @NotNull C22774xp contentTypeHeaderParser, @NotNull kc0 htmlAdImpressionDataParser, @NotNull eo0 localeParser, @NotNull C22549ub analyticsParametersParser, @NotNull C22045m7 adResponseAbExperimentDataParser) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(responseBodyParser, "responseBodyParser");
        Intrinsics.m151744j(falseClickParser, "falseClickParser");
        Intrinsics.m151744j(mediationDataParser, "mediationDataParser");
        Intrinsics.m151744j(rewardDataParser, "rewardDataParser");
        Intrinsics.m151744j(contentTypeHeaderParser, "contentTypeHeaderParser");
        Intrinsics.m151744j(htmlAdImpressionDataParser, "htmlAdImpressionDataParser");
        Intrinsics.m151744j(localeParser, "localeParser");
        Intrinsics.m151744j(analyticsParametersParser, "analyticsParametersParser");
        Intrinsics.m151744j(adResponseAbExperimentDataParser, "adResponseAbExperimentDataParser");
        this.f154088a = adConfiguration;
        this.f154089b = responseBodyParser;
        this.f154090c = falseClickParser;
        this.f154091d = mediationDataParser;
        this.f154092e = rewardDataParser;
        this.f154093f = contentTypeHeaderParser;
        this.f154094g = htmlAdImpressionDataParser;
        this.f154095h = localeParser;
        this.f154096i = analyticsParametersParser;
        this.f154097j = adResponseAbExperimentDataParser;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final Long m137696a(String value) {
        Intrinsics.m151744j(value, "value");
        long j3 = 0L;
        int i3 = C21850j9.f154107b;
        if (value == null) {
            return j3;
        }
        try {
            return Long.valueOf(value);
        } catch (NumberFormatException unused) {
            return j3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Integer m137697b(String value) {
        int i3;
        Intrinsics.m151744j(value, "value");
        int i4 = C21850j9.f154107b;
        if (value != null) {
            try {
                i3 = Integer.parseInt(value);
            } catch (NumberFormatException unused) {
                i3 = 0;
            }
        } else {
            i3 = 0;
        }
        return Integer.valueOf(Math.min(i3, 100));
    }

    @Override // com.yandex.mobile.ads.impl.h71
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21976l7<T> mo136910a(@NotNull jk1 networkResponse, @NotNull Map<String, String> responseHeaders, @NotNull EnumC21747hq responseAdType) {
        Integer numValueOf;
        Integer numValueOf2;
        Locale locale;
        Long lValueOf;
        Intrinsics.m151744j(networkResponse, "networkResponse");
        Intrinsics.m151744j(responseHeaders, "headers");
        Intrinsics.m151744j(responseAdType, "responseAdType");
        C21976l7.a aVar = new C21976l7.a();
        aVar.m138474f(this.f154088a.m136556c());
        aVar.m138446a(responseAdType);
        int iM138115b = kb0.m138115b(responseHeaders, rd0.f157667d);
        int iM138115b2 = kb0.m138115b(responseHeaders, rd0.f157668e);
        aVar.m138469e(iM138115b);
        aVar.m138456b(iM138115b2);
        String strM138112a = kb0.m138112a(responseHeaders, rd0.f157654R);
        String strM138112a2 = kb0.m138112a(responseHeaders, rd0.f157655S);
        aVar.m138470e(strM138112a);
        aVar.m138480j(strM138112a2);
        aVar.m138458b(kb0.m138112a(responseHeaders, rd0.f157671h));
        String analyticsParametersValue = kb0.m138112a(responseHeaders, rd0.f157659W);
        if (analyticsParametersValue != null) {
            this.f154096i.getClass();
            Intrinsics.m151744j(analyticsParametersValue, "analyticsParametersValue");
            HashMap map = new HashMap();
            try {
                JSONObject jSONObject = new JSONObject(analyticsParametersValue);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject.get(next);
                    Intrinsics.m151741g(next);
                    Intrinsics.m151741g(obj);
                    map.put(next, obj);
                }
            } catch (Throwable unused) {
            }
            aVar.m138453a(map);
        }
        ms1 ms1VarM136574r = this.f154088a.m136574r();
        aVar.m138447a(ms1VarM136574r != null ? ms1VarM136574r.mo138965a() : null);
        aVar.m138463c(kb0.m138116c(responseHeaders, rd0.f157672i));
        aVar.m138475f(kb0.m138116c(responseHeaders, rd0.f157681r));
        this.f154097j.getClass();
        aVar.m138445a(C22045m7.m138811a(responseHeaders));
        aVar.m138452a(kb0.m138114a(responseHeaders, rd0.f157684u, new kb0.InterfaceC21919a() { // from class: com.yandex.mobile.ads.impl.yl2
            @Override // com.yandex.mobile.ads.impl.kb0.InterfaceC21919a
            /* JADX INFO: renamed from: a */
            public final Object mo138117a(String str) {
                return j71.m137696a(str);
            }
        }));
        aVar.m138467d(kb0.m138114a(responseHeaders, rd0.f157652P, new kb0.InterfaceC21919a() { // from class: com.yandex.mobile.ads.impl.zl2
            @Override // com.yandex.mobile.ads.impl.kb0.InterfaceC21919a
            /* JADX INFO: renamed from: a */
            public final Object mo138117a(String str) {
                return j71.m137697b(str);
            }
        }));
        aVar.m138471e(kb0.m138116c(responseHeaders, rd0.f157673j));
        rd0 httpHeader = rd0.f157674k;
        Intrinsics.m151744j(responseHeaders, "responseHeaders");
        Intrinsics.m151744j(httpHeader, "httpHeader");
        String strM138112a3 = kb0.m138112a(responseHeaders, httpHeader);
        int i3 = C21850j9.f154107b;
        if (strM138112a3 != null) {
            try {
                numValueOf = Integer.valueOf(strM138112a3);
            } catch (NumberFormatException unused2) {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        aVar.m138450a(numValueOf != null ? Long.valueOf(((long) numValueOf.intValue()) * f154087k) : null);
        rd0 httpHeader2 = rd0.f157640D;
        int i4 = kb0.f154571b;
        Intrinsics.m151744j(responseHeaders, "responseHeaders");
        Intrinsics.m151744j(httpHeader2, "httpHeader");
        String strM138112a4 = kb0.m138112a(responseHeaders, httpHeader2);
        int i5 = C21850j9.f154107b;
        if (strM138112a4 != null) {
            try {
                numValueOf2 = Integer.valueOf(strM138112a4);
            } catch (NumberFormatException unused3) {
                numValueOf2 = null;
            }
        } else {
            numValueOf2 = null;
        }
        aVar.m138457b(numValueOf2 != null ? Long.valueOf(((long) numValueOf2.intValue()) * f154087k) : null);
        aVar.m138477g(kb0.m138112a(responseHeaders, rd0.f157679p));
        this.f154095h.getClass();
        Intrinsics.m151744j(responseHeaders, "headers");
        String strM138112a5 = kb0.m138112a(responseHeaders, rd0.f157680q);
        Locale[] availableLocales = Locale.getAvailableLocales();
        Intrinsics.m151741g(availableLocales);
        int length = availableLocales.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                locale = null;
                break;
            }
            if (Intrinsics.m151739e(availableLocales[i6].getLanguage(), strM138112a5)) {
                locale = new Locale(strM138112a5);
                break;
            }
            i6++;
        }
        aVar.m138454a(locale);
        aVar.m138459b(kb0.m138116c(responseHeaders, rd0.f157678o));
        aVar.m138473f(kb0.m138115b(responseHeaders, rd0.f157689z));
        aVar.m138461c(kb0.m138115b(responseHeaders, rd0.f157637A));
        aVar.m138465d(kb0.m138115b(responseHeaders, rd0.f157638B));
        aVar.m138440a(kb0.m138115b(responseHeaders, rd0.f157643G));
        aVar.m138481k(kb0.m138112a(responseHeaders, rd0.f157688y));
        rd0 httpHeader3 = rd0.f157676m;
        Intrinsics.m151744j(responseHeaders, "responseHeaders");
        Intrinsics.m151744j(httpHeader3, "httpHeader");
        String strM138112a6 = kb0.m138112a(responseHeaders, httpHeader3);
        aVar.m138472e(strM138112a6 == null ? false : Boolean.parseBoolean(strM138112a6));
        aVar.m138478h(kb0.m138112a(responseHeaders, rd0.f157662Z));
        aVar.m138479i(kb0.m138112a(responseHeaders, rd0.f157663a0));
        aVar.m138462c(kb0.m138112a(responseHeaders, rd0.f157644H));
        this.f154093f.getClass();
        aVar.m138449a(C22774xp.m142810a(responseHeaders));
        aVar.m138442a(this.f154092e.m137539a(networkResponse));
        this.f154090c.getClass();
        Intrinsics.m151744j(networkResponse, "networkResponse");
        Map<String, String> responseHeaders2 = networkResponse.m137794b();
        rd0 header = rd0.f157686w;
        Intrinsics.m151744j(responseHeaders2, "responseHeaders");
        Intrinsics.m151744j(header, "header");
        String str = (String) CollectionsKt.m151152w0(kb0.m138116c(responseHeaders2, header));
        rd0 httpHeader4 = rd0.f157687x;
        Intrinsics.m151744j(responseHeaders2, "responseHeaders");
        Intrinsics.m151744j(httpHeader4, "httpHeader");
        String strM138112a7 = kb0.m138112a(responseHeaders2, httpHeader4);
        if (strM138112a7 != null) {
            try {
                lValueOf = Long.valueOf(strM138112a7);
            } catch (NumberFormatException unused4) {
                lValueOf = null;
            }
        } else {
            lValueOf = null;
        }
        aVar.m138443a((str == null || lValueOf == null) ? null : new FalseClick(str, lValueOf.longValue()));
        this.f154094g.getClass();
        Intrinsics.m151744j(responseHeaders, "headers");
        String strM138112a8 = kb0.m138112a(responseHeaders, rd0.f157675l);
        aVar.m138444a((strM138112a8 == null || strM138112a8.length() <= 0) ? null : new AdImpressionData(strM138112a8));
        rd0 httpHeader5 = rd0.f157645I;
        Intrinsics.m151744j(responseHeaders, "responseHeaders");
        Intrinsics.m151744j(httpHeader5, "httpHeader");
        String strM138112a9 = kb0.m138112a(responseHeaders, httpHeader5);
        aVar.m138476f(strM138112a9 == null ? false : Boolean.parseBoolean(strM138112a9));
        rd0 httpHeader6 = rd0.f157653Q;
        Intrinsics.m151744j(responseHeaders, "responseHeaders");
        Intrinsics.m151744j(httpHeader6, "httpHeader");
        String strM138112a10 = kb0.m138112a(responseHeaders, httpHeader6);
        aVar.m138464c(strM138112a10 == null ? false : Boolean.parseBoolean(strM138112a10));
        rd0 httpHeader7 = rd0.f157683t;
        Intrinsics.m151744j(responseHeaders, "responseHeaders");
        Intrinsics.m151744j(httpHeader7, "httpHeader");
        String strM138112a11 = kb0.m138112a(responseHeaders, httpHeader7);
        boolean z2 = strM138112a11 == null ? false : Boolean.parseBoolean(strM138112a11);
        aVar.m138460b(z2);
        if (z2) {
            aVar.m138441a(this.f154091d.mo135094a(networkResponse));
        } else {
            aVar.m138438a(this.f154089b.mo139491a(networkResponse));
        }
        aVar.m138466d(kb0.m138112a(responseHeaders, rd0.f157656T));
        aVar.m138451a(kb0.m138112a(responseHeaders, rd0.f157670g));
        rd0 httpHeader8 = rd0.f157660X;
        Intrinsics.m151744j(responseHeaders, "responseHeaders");
        Intrinsics.m151744j(httpHeader8, "httpHeader");
        String strM138112a12 = kb0.m138112a(responseHeaders, httpHeader8);
        aVar.m138455a(strM138112a12 != null ? Boolean.parseBoolean(strM138112a12) : false);
        String strM138112a13 = kb0.m138112a(responseHeaders, rd0.f157649M);
        aVar.m138448a(strM138112a13 != null ? new p60(strM138112a13) : null);
        rd0 httpHeader9 = rd0.f157677n;
        Intrinsics.m151744j(responseHeaders, "responseHeaders");
        Intrinsics.m151744j(httpHeader9, "httpHeader");
        String strM138112a14 = kb0.m138112a(responseHeaders, httpHeader9);
        aVar.m138468d(strM138112a14 != null ? Boolean.parseBoolean(strM138112a14) : true);
        return aVar.m138439a();
    }
}
