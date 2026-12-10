package com.kursx.smartbook.home.raffle;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.server.response.RaffleResponse;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ*\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J,\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\r\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/home/raffle/RafflesRepository;", "", "Lcom/kursx/smartbook/server/api/Api;", "api", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Lcom/kursx/smartbook/server/api/Api;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "", "id", "orderId", "email", "Lcom/kursx/smartbook/home/raffle/RaffleDto;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "ids", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "raffles", "", "c", "(Ljava/util/List;)V", "Lcom/kursx/smartbook/server/api/Api;", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RafflesRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Api api;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    public RafflesRepository(Api api, Preferences prefs, AnalyticsImpl analytics) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(analytics, "analytics");
        this.api = api;
        this.prefs = prefs;
        this.analytics = analytics;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: a */
    public final Object m103343a(String str, String str2, String str3, Continuation continuation) {
        RafflesRepository$participate$1 rafflesRepository$participate$1;
        if (continuation instanceof RafflesRepository$participate$1) {
            rafflesRepository$participate$1 = (RafflesRepository$participate$1) continuation;
            int i3 = rafflesRepository$participate$1.f110101n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rafflesRepository$participate$1.f110101n = i3 - Integer.MIN_VALUE;
            } else {
                rafflesRepository$participate$1 = new RafflesRepository$participate$1(this, continuation);
            }
        } else {
            rafflesRepository$participate$1 = new RafflesRepository$participate$1(this, continuation);
        }
        Object objM106206j = rafflesRepository$participate$1.f110099l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = rafflesRepository$participate$1.f110101n;
        if (i4 == 0) {
            ResultKt.m150695b(objM106206j);
            this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "raffles/participate"));
            Api api = this.api;
            rafflesRepository$participate$1.f110101n = 1;
            objM106206j = api.m106206j(str, str3, str2, rafflesRepository$participate$1);
            if (objM106206j == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM106206j);
        }
        return new RaffleMapper(ExtensionsKt.m108731c(new Date())).invoke((RaffleResponse) objM106206j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX INFO: renamed from: b */
    public final Object m103344b(List list, String str, Continuation continuation) {
        RafflesRepository$receive$1 rafflesRepository$receive$1;
        LinkedHashMap linkedHashMap;
        Map map;
        String strM108731c;
        if (continuation instanceof RafflesRepository$receive$1) {
            rafflesRepository$receive$1 = (RafflesRepository$receive$1) continuation;
            int i3 = rafflesRepository$receive$1.f110105o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rafflesRepository$receive$1.f110105o = i3 - Integer.MIN_VALUE;
            } else {
                rafflesRepository$receive$1 = new RafflesRepository$receive$1(this, continuation);
            }
        } else {
            rafflesRepository$receive$1 = new RafflesRepository$receive$1(this, continuation);
        }
        Object obj = rafflesRepository$receive$1.f110103m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = rafflesRepository$receive$1.f110105o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            List listM103346d = m103346d();
            if (listM103346d != null) {
                List<RaffleDto> list2 = listM103346d;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(list2, 10)), 16));
                for (RaffleDto raffleDto : list2) {
                    Pair pairM150704a = TuplesKt.m150704a(raffleDto.getId(), raffleDto.getReceiveDate());
                    linkedHashMap2.put(pairM150704a.m150681e(), pairM150704a.m150682f());
                }
                linkedHashMap = linkedHashMap2;
            } else {
                linkedHashMap = null;
            }
            this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "raffles"));
            Api api = this.api;
            String strE0 = CollectionsKt.m151091E0(list, StringUtils.COMMA, null, null, 0, null, null, 62, null);
            rafflesRepository$receive$1.f110102l = linkedHashMap;
            rafflesRepository$receive$1.f110105o = 1;
            Object objM106202f = api.m106202f(strE0, str, rafflesRepository$receive$1);
            if (objM106202f == objF) {
                return objF;
            }
            map = linkedHashMap;
            obj = objM106202f;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (Map) rafflesRepository$receive$1.f110102l;
            ResultKt.m150695b(obj);
        }
        Iterable<RaffleResponse> iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        for (RaffleResponse raffleResponse : iterable) {
            if (map == null || (strM108731c = (String) map.get(raffleResponse.getId())) == null) {
                strM108731c = ExtensionsKt.m108731c(new Date());
            }
            arrayList.add(new RaffleMapper(strM108731c).invoke(raffleResponse));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final void m103345c(List raffles) {
        Intrinsics.m151744j(raffles, "raffles");
        Preferences preferences = this.prefs;
        SBKey.RAFFLES raffles2 = SBKey.RAFFLES.f112648c;
        String strM87090v = new Gson().m87090v(raffles);
        Intrinsics.m151743i(strM87090v, "toJson(...)");
        preferences.m104931C(raffles2, strM87090v);
    }

    /* JADX INFO: renamed from: d */
    public final List m103346d() {
        Preferences preferences = this.prefs;
        SBKey.RAFFLES raffles = SBKey.RAFFLES.f112648c;
        Type typeM87432d = new TypeToken<List<? extends RaffleDto>>() { // from class: com.kursx.smartbook.home.raffle.RafflesRepository$saved$$inlined$getJson$1
        }.m87432d();
        String strM104958u = preferences.m104958u(raffles);
        return (List) (strM104958u != null ? new Gson().m87083n(strM104958u, typeM87432d) : null);
    }
}
