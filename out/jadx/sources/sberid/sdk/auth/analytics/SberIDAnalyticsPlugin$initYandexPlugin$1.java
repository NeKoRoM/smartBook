package sberid.sdk.auth.analytics;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", "invoke"}, m150672k = 3, m150673mv = {1, 4, 0})
final class SberIDAnalyticsPlugin$initYandexPlugin$1 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ SberIDAnalyticsPlugin f194525g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Context f194526h;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168843invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168843invoke() {
        if (this.f194525g.yandexMetricPlugin == null) {
            SberIDAnalyticsPlugin sberIDAnalyticsPlugin = this.f194525g;
            YandexMetricPlugin yandexMetricPlugin = new YandexMetricPlugin();
            yandexMetricPlugin.m167319a(this.f194526h);
            Unit unit = Unit.f175455a;
            sberIDAnalyticsPlugin.yandexMetricPlugin = yandexMetricPlugin;
        }
    }
}
