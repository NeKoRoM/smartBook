package sberid.sdk.auth.analytics;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.sberbank.mobile.clickstream.boundary.ISberbankAnalytics;
import ru.sberbank.mobile.clickstream.models.data.SberbankAnalyticsEvent;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", "invoke"}, m150672k = 3, m150673mv = {1, 4, 0})
final class SberIDAnalyticsPlugin$sberIDWrongButtonSize$1 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ SberIDAnalyticsPlugin f194535g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ SberbankAnalyticsEvent f194536h;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168848invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168848invoke() {
        ISberbankAnalytics iSberbankAnalytics = this.f194535g.sberbankAnalytics;
        if (iSberbankAnalytics != null) {
            iSberbankAnalytics.mo165598a(this.f194536h);
        }
    }
}
