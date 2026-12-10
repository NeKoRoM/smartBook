package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationData;
import com.monetization.ads.base.model.MediationNetwork;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public final class nu0 implements uk1<MediationData> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final f71 f156028a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final xu0 f156029b;

    public /* synthetic */ nu0() {
        this(new g71(), new xu0());
    }

    public nu0(@NotNull f71 networkResponseDecoder, @NotNull xu0 mediationNetworkParser) {
        Intrinsics.m151744j(networkResponseDecoder, "networkResponseDecoder");
        Intrinsics.m151744j(mediationNetworkParser, "mediationNetworkParser");
        this.f156028a = networkResponseDecoder;
        this.f156029b = mediationNetworkParser;
    }

    @Override // com.yandex.mobile.ads.impl.uk1
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final MediationData mo135094a(@NotNull jk1 networkResponse) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        String strMo136108a = this.f156028a.mo136108a(networkResponse);
        if (strMo136108a == null || strMo136108a.length() <= 0) {
            return null;
        }
        try {
            JSONObject parent = new JSONObject(strMo136108a);
            try {
                gm0 gm0Var = gm0.f152852a;
                Intrinsics.m151744j(parent, "parent");
                Intrinsics.m151744j("passback_parameters", "name");
                JSONObject jSONObject = parent.getJSONObject("passback_parameters");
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
                JSONArray jSONArray = parent.getJSONArray("networks");
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                    xu0 xu0Var = this.f156029b;
                    Intrinsics.m151741g(jSONObject2);
                    MediationNetwork mediationNetworkM142833a = xu0Var.m142833a(jSONObject2);
                    if (mediationNetworkM142833a != null) {
                        arrayList.add(mediationNetworkM142833a);
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new MediationData(arrayList, mapC);
            } catch (JSONException e3) {
                dl0.m135498c(new Object[0]);
                throw new JSONException(e3.getMessage());
            }
        } catch (JSONException unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }
}
