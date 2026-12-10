package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationNetwork;
import com.monetization.ads.mediation.banner.MediatedBannerSize;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class ru0 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static JSONObject m140501a(@NotNull MediationNetwork mediationNetwork, @NotNull String bidderToken, @Nullable MediatedBannerSize mediatedBannerSize) {
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        Intrinsics.m151744j(bidderToken, "bidderToken");
        String adapter = mediationNetwork.getAdapter();
        Map<String, String> mapM116052f = mediationNetwork.m116052f();
        Map<String, String> mapM116055i = mediationNetwork.m116055i();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adapter", adapter);
            if (mapM116052f != null) {
                jSONObject.put("bidding_info", new JSONObject(mapM116052f));
            }
            jSONObject.put("network_data", new JSONObject(mapM116055i));
            jSONObject.put("bidder_token", bidderToken);
            if (mediatedBannerSize == null) {
                return jSONObject;
            }
            jSONObject.put("size", new JSONObject(mediatedBannerSize.toSizeData()));
            return jSONObject;
        } catch (JSONException unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }
}
