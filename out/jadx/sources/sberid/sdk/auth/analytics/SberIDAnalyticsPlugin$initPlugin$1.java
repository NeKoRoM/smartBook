package sberid.sdk.auth.analytics;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.sberbank.mobile.clickstream.boundary.SberbankAnalytics;
import ru.sberbank.mobile.clickstream.factory.CustomClientNetworkFactory;
import ru.sberbank.mobile.clickstream.meta.AnalyticsMetaCollector;
import ru.sberbank.mobile.clickstream.meta.AnalyticsProfileCollector;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", "invoke"}, m150672k = 3, m150673mv = {1, 4, 0})
final class SberIDAnalyticsPlugin$initPlugin$1 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ SberIDAnalyticsPlugin f194523g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Context f194524h;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168842invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168842invoke() {
        if (this.f194523g.sberbankAnalytics == null) {
            AnalyticsMetaCollector analyticsMetaCollector = new AnalyticsMetaCollector();
            AnalyticsProfileCollector analyticsProfileCollector = new AnalyticsProfileCollector();
            this.f194523g.sberbankAnalytics = new SberbankAnalytics.Builder(this.f194524h).m165604e(new CustomClientNetworkFactory(this.f194523g.okHttpClient)).m165602c(analyticsMetaCollector, analyticsProfileCollector).m165603d(AnalyticsConstantProvider.f194513a.m167301a()).m165601b(false).m165600a();
            analyticsMetaCollector.m165797a(this.f194523g.m167311k());
        }
    }
}
