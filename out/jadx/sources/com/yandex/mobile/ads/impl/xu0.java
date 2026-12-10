package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationNetwork;
import com.monetization.ads.common.AdImpressionData;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class xu0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ou0 f161057a;

    public /* synthetic */ xu0() {
        this(new ou0());
    }

    public xu0(@NotNull ou0 impressionDataParser) {
        Intrinsics.m151744j(impressionDataParser, "impressionDataParser");
        this.f161057a = impressionDataParser;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final MediationNetwork m142833a(@NotNull JSONObject jsonAsset) {
        AdImpressionData adImpressionData;
        Intrinsics.m151744j(jsonAsset, "jsonMediationNetwork");
        try {
            gm0.f152852a.getClass();
            String strM136758a = gm0.m136758a("adapter", jsonAsset);
            Intrinsics.m151744j(jsonAsset, "parent");
            Intrinsics.m151744j("network_data", "name");
            JSONObject jSONObject = jsonAsset.getJSONObject("network_data");
            Map mapD = MapsKt.m151193d();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.m151743i(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.m151741g(next);
                String string = jSONObject.getString(next);
                Intrinsics.m151743i(string, "getString(...)");
                mapD.put(next, string);
            }
            Map mapC = MapsKt.m151192c(mapD);
            if (mapC.isEmpty()) {
                return null;
            }
            List listM136763c = gm0.m136763c("click_tracking_urls", jsonAsset);
            List listM136763c2 = gm0.m136763c("impression_tracking_urls", jsonAsset);
            List listM136763c3 = gm0.m136763c("ad_response_tracking_urls", jsonAsset);
            Map mapM136759a = gm0.m136759a(jsonAsset);
            if (jsonAsset.has("impression_data")) {
                this.f161057a.getClass();
                Intrinsics.m151744j(jsonAsset, "jsonObject");
                Intrinsics.m151744j("impression_data", "attributeName");
                try {
                    Intrinsics.m151744j(jsonAsset, "jsonAsset");
                    Intrinsics.m151744j("impression_data", "jsonAttribute");
                    String string2 = jsonAsset.getString("impression_data");
                    Intrinsics.m151741g(string2);
                    if (string2.length() == 0 || Intrinsics.m151739e("null", string2)) {
                        throw new JSONException("Json has not required attributes");
                    }
                    adImpressionData = new AdImpressionData(string2);
                } catch (Exception unused) {
                    dl0.m135497b(new Object[0]);
                    adImpressionData = null;
                }
            } else {
                adImpressionData = null;
            }
            return new MediationNetwork(strM136758a, mapC, listM136763c2, listM136763c, listM136763c3, adImpressionData, mapM136759a);
        } catch (JSONException unused2) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }
}
