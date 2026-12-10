package ru.yoomoney.sdk.kassa.payments.metrics;

import com.yandex.metrica.IReporter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.metrics.g1 */
/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class C27317g1 implements InterfaceC27313f0 {

    /* JADX INFO: renamed from: a */
    public final IReporter f192655a;

    public C27317g1(IReporter metrica) {
        Intrinsics.m151744j(metrica, "metrica");
        this.f192655a = metrica;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0
    /* JADX INFO: renamed from: a */
    public final void mo167018a(String name, String arg) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(arg, "arg");
        this.f192655a.reportEvent(name, MapsKt.m151216u(MapsKt.m151196g(TuplesKt.m150704a(arg, "")), MapsKt.m151196g(TuplesKt.m150704a("msdkVersion", "6.9.4"))));
    }

    @Override // ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0
    /* JADX INFO: renamed from: a */
    public final void mo167019a(boolean z2) {
        Intrinsics.m151744j("close3dsScreen", "name");
        this.f192655a.reportEvent("close3dsScreen", MapsKt.m151216u(MapsKt.m151196g(TuplesKt.m150704a(String.valueOf(z2), "")), MapsKt.m151196g(TuplesKt.m150704a("msdkVersion", "6.9.4"))));
    }

    @Override // ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0
    /* JADX INFO: renamed from: c */
    public final void mo167020c(String name, List list) {
        Map mapK;
        Intrinsics.m151744j(name, "name");
        IReporter iReporter = this.f192655a;
        if (list != null) {
            List<AbstractC27310e0> list2 = list;
            mapK = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(list2, 10)), 16));
            for (AbstractC27310e0 abstractC27310e0 : list2) {
                Pair pairM150704a = TuplesKt.m150704a(abstractC27310e0.mo167024a(), abstractC27310e0.mo167023b());
                mapK.put(pairM150704a.m150681e(), pairM150704a.m150682f());
            }
        } else {
            mapK = MapsKt.m151206k();
        }
        iReporter.reportEvent(name, MapsKt.m151216u(mapK, MapsKt.m151196g(TuplesKt.m150704a("msdkVersion", "6.9.4"))));
    }
}
