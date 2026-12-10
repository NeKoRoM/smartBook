package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.c0 */
/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class C21380c0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hj1 f150695a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final h12 f150696b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final rz1 f150697c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22098my f150698d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final i00 f150699e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private Map<String, ? extends InterfaceC21304b0<?>> f150700f;

    public /* synthetic */ C21380c0(hj1 hj1Var) {
        this(hj1Var, new h12(), new rz1(), new C22098my(), new i00(hj1Var));
    }

    public C21380c0(@NotNull hj1 reporter, @NotNull h12 urlJsonParser, @NotNull rz1 trackingUrlsParser, @NotNull C22098my designJsonParser, @NotNull i00 divKitDesignParser) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(urlJsonParser, "urlJsonParser");
        Intrinsics.m151744j(trackingUrlsParser, "trackingUrlsParser");
        Intrinsics.m151744j(designJsonParser, "designJsonParser");
        Intrinsics.m151744j(divKitDesignParser, "divKitDesignParser");
        this.f150695a = reporter;
        this.f150696b = urlJsonParser;
        this.f150697c = trackingUrlsParser;
        this.f150698d = designJsonParser;
        this.f150699e = divKitDesignParser;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final InterfaceC21304b0<?> m134660a(@NotNull JSONObject jsonObject) throws JSONException, n11 {
        Intrinsics.m151744j(jsonObject, "jsonObject");
        String strM136244a = fm0.m136244a(jsonObject, "jsonAsset", "type", "jsonAttribute", "type");
        if (strM136244a == null || strM136244a.length() == 0 || Intrinsics.m151739e(strM136244a, "null")) {
            throw new n11("Native Ad json has not required attributes");
        }
        Intrinsics.m151741g(strM136244a);
        Map<String, ? extends InterfaceC21304b0<?>> mapO = this.f150700f;
        if (mapO == null) {
            Pair pairM150704a = TuplesKt.m150704a("adtune", new C21660ga(this.f150696b, this.f150697c));
            Pair pairM150704a2 = TuplesKt.m150704a("divkit_adtune", new C22664vz(this.f150698d, this.f150699e, this.f150697c));
            Pair pairM150704a3 = TuplesKt.m150704a(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, new C21489dn());
            h12 h12Var = this.f150696b;
            Pair pairM150704a4 = TuplesKt.m150704a("deeplink", new C21753hw(h12Var, new be1(h12Var)));
            Pair pairM150704a5 = TuplesKt.m150704a("feedback", new v60(this.f150696b));
            h12 h12Var2 = this.f150696b;
            hj1 hj1Var = this.f150695a;
            mapO = MapsKt.m151210o(pairM150704a, pairM150704a2, pairM150704a3, pairM150704a4, pairM150704a5, TuplesKt.m150704a("social_action", new hu1(h12Var2, hj1Var, new eu1(new gn0(hj1Var), h12Var2))));
            this.f150700f = mapO;
        }
        return mapO.get(strM136244a);
    }
}
