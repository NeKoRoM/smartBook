package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.AdUnitIdBiddingSettings;
import com.monetization.ads.base.model.BiddingSettings;
import com.monetization.ads.base.model.MediationNetwork;
import com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchSettings;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cj */
/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class C21411cj {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final xu0 f151041a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Json f151042b;

    public /* synthetic */ C21411cj() {
        xu0 xu0Var = new xu0();
        gm0.f152852a.getClass();
        this(xu0Var, gm0.m136760a());
    }

    public C21411cj(@NotNull xu0 mediationNetworkParser, @NotNull Json jsonParser) {
        Intrinsics.m151744j(mediationNetworkParser, "mediationNetworkParser");
        Intrinsics.m151744j(jsonParser, "jsonParser");
        this.f151041a = mediationNetworkParser;
        this.f151042b = jsonParser;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final AdUnitIdBiddingSettings m134941a(@NotNull JSONObject adUnitIdBiddingSettingsJson) {
        String strM136758a;
        Intrinsics.m151744j(adUnitIdBiddingSettingsJson, "adUnitIdBiddingSettingsJson");
        try {
            try {
                gm0.f152852a.getClass();
                strM136758a = gm0.m136758a("ad_unit_id", adUnitIdBiddingSettingsJson);
            } catch (JSONException unused) {
                gm0.f152852a.getClass();
                strM136758a = gm0.m136758a("block_id", adUnitIdBiddingSettingsJson);
            }
            JSONArray jSONArrayOptJSONArray = adUnitIdBiddingSettingsJson.optJSONArray("networks");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i3);
                    xu0 xu0Var = this.f151041a;
                    Intrinsics.m151741g(jSONObject);
                    MediationNetwork mediationNetworkM142833a = xu0Var.m142833a(jSONObject);
                    if (mediationNetworkM142833a != null) {
                        arrayList.add(mediationNetworkM142833a);
                    }
                }
                if (!arrayList.isEmpty()) {
                    String string = adUnitIdBiddingSettingsJson.toString();
                    Intrinsics.m151743i(string, "toString(...)");
                    return new AdUnitIdBiddingSettings(strM136758a, string, arrayList);
                }
            }
        } catch (JSONException unused2) {
            dl0.m135497b(new Object[0]);
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final BiddingSettings m134942b(@NotNull JSONObject jsonBiddingSettings) {
        JSONObject jSONObject;
        MediationPrefetchSettings mediationPrefetchSettings;
        String string;
        Intrinsics.m151744j(jsonBiddingSettings, "jsonBiddingSettings");
        try {
            jSONObject = jsonBiddingSettings.getJSONObject("mediation_prefetch_settings");
        } catch (Exception unused) {
            jSONObject = null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jsonBiddingSettings.optJSONArray("ad_unit_id_settings");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = jsonBiddingSettings.optJSONArray("block_id_settings");
            }
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i3);
                    Intrinsics.m151741g(jSONObject2);
                    AdUnitIdBiddingSettings adUnitIdBiddingSettingsM134941a = m134941a(jSONObject2);
                    if (adUnitIdBiddingSettingsM134941a != null) {
                        arrayList.add(adUnitIdBiddingSettingsM134941a);
                    }
                }
            }
            if (jSONObject == null || (string = jSONObject.toString()) == null) {
                mediationPrefetchSettings = null;
            } else {
                Json json = this.f151042b;
                json.getSerializersModule();
                mediationPrefetchSettings = (MediationPrefetchSettings) json.mo159885d(BuiltinSerializersKt.m159916u(MediationPrefetchSettings.INSTANCE.serializer()), string);
            }
            if (arrayList.isEmpty() && mediationPrefetchSettings == null) {
                return null;
            }
            return new BiddingSettings(arrayList, mediationPrefetchSettings);
        } catch (JSONException unused2) {
            dl0.m135497b(new Object[0]);
            return null;
        }
    }
}
