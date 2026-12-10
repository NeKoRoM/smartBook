package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.i4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C24176i4 {

    /* JADX INFO: renamed from: a */
    public final C23401Cl f165020a;

    /* JADX INFO: renamed from: b */
    public final C23764S f165021b;

    /* JADX INFO: renamed from: c */
    public final Context f165022c;

    public C24176i4(C23401Cl c23401Cl, C23764S c23764s, Context context) {
        this.f165020a = c23401Cl;
        this.f165021b = c23764s;
        this.f165022c = context;
    }

    /* JADX INFO: renamed from: a */
    public final C24149h4 m145317a(HashMap map) {
        C24139gl c24139glM144049e = this.f165020a.m144049e();
        C23764S c23764s = this.f165021b;
        Context context = this.f165022c;
        c23764s.getClass();
        AdvertisingIdsHolder advertisingIdsHolderMo144542a = c23764s.mo144542a(context, new C24446sd());
        return new C24149h4(C24149h4.m145237a(c24139glM144049e.f164900d), C24149h4.m145237a(c24139glM144049e.f164897a), C24149h4.m145237a(c24139glM144049e.f164898b), C24149h4.m145237a(c24139glM144049e.f164906j), C24149h4.m145237a(c24139glM144049e.f164905i), C24149h4.m145237a(AbstractC23995bb.m144922a(AbstractC23523Hl.m144226a(c24139glM144049e.f164907k))), C24149h4.m145237a(AbstractC23995bb.m144922a(map)), new IdentifiersResult(advertisingIdsHolderMo144542a.getGoogle().mAdTrackingInfo == null ? null : advertisingIdsHolderMo144542a.getGoogle().mAdTrackingInfo.advId, advertisingIdsHolderMo144542a.getGoogle().mStatus, advertisingIdsHolderMo144542a.getGoogle().mErrorExplanation), new IdentifiersResult(advertisingIdsHolderMo144542a.getHuawei().mAdTrackingInfo == null ? null : advertisingIdsHolderMo144542a.getHuawei().mAdTrackingInfo.advId, advertisingIdsHolderMo144542a.getHuawei().mStatus, advertisingIdsHolderMo144542a.getHuawei().mErrorExplanation), new IdentifiersResult(advertisingIdsHolderMo144542a.getYandex().mAdTrackingInfo != null ? advertisingIdsHolderMo144542a.getYandex().mAdTrackingInfo.advId : null, advertisingIdsHolderMo144542a.getYandex().mStatus, advertisingIdsHolderMo144542a.getYandex().mErrorExplanation), C24149h4.m145237a(AbstractC23995bb.m144923a(c24139glM144049e.f164904h)), AbstractC23452Em.m144147a(), c24139glM144049e.f164911o + ((long) c24139glM144049e.f164894A.f163208a), C24149h4.m145235a(c24139glM144049e.f164910n.f166055f), new Bundle());
    }
}
