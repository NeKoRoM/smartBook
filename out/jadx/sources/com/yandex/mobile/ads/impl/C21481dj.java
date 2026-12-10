package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.AdUnitIdBiddingSettings;
import com.monetization.ads.base.model.BiddingSettings;
import com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchAdUnit;
import com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchSettings;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dj */
/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class C21481dj {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final Json f151519a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f151520b = 0;

    static {
        gm0.f152852a.getClass();
        f151519a = gm0.m136760a();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static BiddingSettings m135470a(@NotNull ao0 localStorage) {
        Intrinsics.m151744j(localStorage, "localStorage");
        Set<String> setMo134046a = localStorage.mo134046a("BiddingSettingsAdUnitIdsSet", SetsKt.m151242e());
        if (setMo134046a == null) {
            setMo134046a = SetsKt.m151242e();
        }
        Set<String> setMo134046a2 = localStorage.mo134046a("MediationPrefetchSettingsAdUnitIdsSet", SetsKt.m151242e());
        if (setMo134046a2 == null) {
            setMo134046a2 = SetsKt.m151242e();
        }
        C21411cj c21411cj = new C21411cj();
        ArrayList arrayList = new ArrayList(setMo134046a.size());
        Iterator<String> it = setMo134046a.iterator();
        while (it.hasNext()) {
            String strMo134058d = localStorage.mo134058d(m135471a(it.next()));
            if (strMo134058d != null && strMo134058d.length() != 0) {
                try {
                    AdUnitIdBiddingSettings adUnitIdBiddingSettingsM134941a = c21411cj.m134941a(new JSONObject(strMo134058d));
                    if (adUnitIdBiddingSettingsM134941a != null) {
                        arrayList.add(adUnitIdBiddingSettingsM134941a);
                    }
                } catch (JSONException unused) {
                    dl0.m135497b(new Object[0]);
                }
            }
        }
        long jMo134055b = localStorage.mo134055b("MediationPrefetchLoadTimeoutMillis");
        ArrayList arrayList2 = new ArrayList(setMo134046a2.size());
        Iterator<String> it2 = setMo134046a2.iterator();
        while (it2.hasNext()) {
            String strMo134058d2 = localStorage.mo134058d(m135473b(it2.next()));
            if (strMo134058d2 != null) {
                Json json = f151519a;
                json.getSerializersModule();
                MediationPrefetchAdUnit mediationPrefetchAdUnit = (MediationPrefetchAdUnit) json.mo159885d(BuiltinSerializersKt.m159916u(MediationPrefetchAdUnit.INSTANCE.serializer()), strMo134058d2);
                if (mediationPrefetchAdUnit != null) {
                    arrayList2.add(mediationPrefetchAdUnit);
                }
            }
        }
        MediationPrefetchSettings mediationPrefetchSettings = new MediationPrefetchSettings(jMo134055b, arrayList2);
        if (arrayList.isEmpty() && setMo134046a2.isEmpty()) {
            return null;
        }
        return new BiddingSettings(arrayList, mediationPrefetchSettings);
    }

    /* JADX INFO: renamed from: a */
    private static String m135471a(String str) {
        return "BiddingSettingsAdUnitIdsInfo_" + str;
    }

    /* JADX INFO: renamed from: a */
    public static void m135472a(@NotNull ao0 localStorage, @NotNull BiddingSettings biddingSettings) {
        List<MediationPrefetchAdUnit> listN;
        Intrinsics.m151744j(localStorage, "localStorage");
        Intrinsics.m151744j(biddingSettings, "biddingSettings");
        List<AdUnitIdBiddingSettings> listM116045c = biddingSettings.m116045c();
        HashSet hashSet = new HashSet(listM116045c.size());
        for (AdUnitIdBiddingSettings adUnitIdBiddingSettings : listM116045c) {
            String adUnitId = adUnitIdBiddingSettings.getAdUnitId();
            String rawData = adUnitIdBiddingSettings.getRawData();
            hashSet.add(adUnitId);
            localStorage.mo134051a(m135471a(adUnitId), rawData);
        }
        Set<String> setMo134046a = localStorage.mo134046a("BiddingSettingsAdUnitIdsSet", SetsKt.m151242e());
        if (setMo134046a == null) {
            setMo134046a = SetsKt.m151242e();
        }
        for (String str : setMo134046a) {
            if (!hashSet.contains(str)) {
                localStorage.mo134049a(m135471a(str));
            }
        }
        localStorage.mo134052a("BiddingSettingsAdUnitIdsSet", hashSet);
        MediationPrefetchSettings mediationPrefetchSettings = biddingSettings.getMediationPrefetchSettings();
        long loadTimeoutMillis = mediationPrefetchSettings != null ? mediationPrefetchSettings.getLoadTimeoutMillis() : 0L;
        if (mediationPrefetchSettings == null || (listN = mediationPrefetchSettings.m116067e()) == null) {
            listN = CollectionsKt.m151042n();
        }
        HashSet hashSet2 = new HashSet(listN.size());
        for (MediationPrefetchAdUnit mediationPrefetchAdUnit : listN) {
            hashSet2.add(mediationPrefetchAdUnit.getAdUnitId());
            String strM135473b = m135473b(mediationPrefetchAdUnit.getAdUnitId());
            Json json = f151519a;
            json.getSerializersModule();
            localStorage.mo134051a(strM135473b, json.mo159884c(MediationPrefetchAdUnit.INSTANCE.serializer(), mediationPrefetchAdUnit));
        }
        Set<String> setMo134046a2 = localStorage.mo134046a("MediationPrefetchSettingsAdUnitIdsSet", SetsKt.m151242e());
        if (setMo134046a2 == null) {
            setMo134046a2 = SetsKt.m151242e();
        }
        for (String str2 : setMo134046a2) {
            if (!hashSet2.contains(str2)) {
                localStorage.mo134049a(m135473b(str2));
            }
        }
        localStorage.mo134052a("MediationPrefetchSettingsAdUnitIdsSet", hashSet2);
        localStorage.mo134050a("MediationPrefetchLoadTimeoutMillis", loadTimeoutMillis);
    }

    /* JADX INFO: renamed from: b */
    private static String m135473b(String str) {
        return "MediationPrefetchSettingsAdUnitIdsInfo_" + str;
    }

    /* JADX INFO: renamed from: b */
    public static void m135474b(@NotNull ao0 localStorage) {
        Intrinsics.m151744j(localStorage, "localStorage");
        Set<String> setMo134046a = localStorage.mo134046a("BiddingSettingsAdUnitIdsSet", SetsKt.m151242e());
        if (setMo134046a == null) {
            setMo134046a = SetsKt.m151242e();
        }
        Set<String> setMo134046a2 = localStorage.mo134046a("MediationPrefetchSettingsAdUnitIdsSet", SetsKt.m151242e());
        if (setMo134046a2 == null) {
            setMo134046a2 = SetsKt.m151242e();
        }
        Iterator<String> it = setMo134046a.iterator();
        while (it.hasNext()) {
            localStorage.mo134049a(m135471a(it.next()));
        }
        Iterator<String> it2 = setMo134046a2.iterator();
        while (it2.hasNext()) {
            localStorage.mo134049a(m135473b(it2.next()));
        }
        localStorage.mo134049a("BiddingSettingsAdUnitIdsSet");
        localStorage.mo134049a("MediationPrefetchSettingsAdUnitIdsSet");
    }
}
