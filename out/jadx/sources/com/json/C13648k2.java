package com.json;

import com.json.mediationsdk.C13770h;
import com.json.mediationsdk.model.NetworkSettings;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.k2 */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0016"}, m150671d2 = {"Lcom/ironsource/k2;", "Lcom/ironsource/mediationsdk/h;", "", "", "Lcom/ironsource/e0;", "waterfallPerformance", "", "a", "Lcom/ironsource/nu;", "waterfallInstances", "instanceName", "Lcom/ironsource/g0;", "e", "Ljava/util/Map;", "allInstancesPerformance", "", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "providers", "", "limit", "<init>", "(Ljava/util/List;I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13648k2 extends C13770h {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Map<String, C13499g0> allInstancesPerformance;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13648k2(@NotNull List<? extends NetworkSettings> providers, int i3) {
        super(providers, i3);
        Intrinsics.m151744j(providers, "providers");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(providers, 10)), 16));
        Iterator<T> it = providers.iterator();
        while (it.hasNext()) {
            Pair pairM150704a = TuplesKt.m150704a(((NetworkSettings) it.next()).getProviderName(), new C13499g0(i3));
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        this.allInstancesPerformance = linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    private final void m95612a(Map<String, AdInstancePerformance> waterfallPerformance) {
        for (Map.Entry<String, C13499g0> entry : this.allInstancesPerformance.entrySet()) {
            entry.getValue().m94765a(waterfallPerformance.get(entry.getKey()));
        }
    }

    @Override // com.json.mediationsdk.C13770h
    @NotNull
    /* JADX INFO: renamed from: a */
    public String mo95613a(@NotNull String instanceName) {
        String strM94766d;
        Intrinsics.m151744j(instanceName, "instanceName");
        C13499g0 c13499g0 = this.allInstancesPerformance.get(instanceName);
        return (c13499g0 == null || (strM94766d = c13499g0.m94766d()) == null) ? "" : strM94766d;
    }

    /* JADX INFO: renamed from: a */
    public final void m95614a(@NotNull WaterfallInstances waterfallInstances) {
        Intrinsics.m151744j(waterfallInstances, "waterfallInstances");
        List<AbstractC14235x> listM97173b = waterfallInstances.m97173b();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(listM97173b, 10)), 16));
        for (AbstractC14235x abstractC14235x : listM97173b) {
            Pair pairM150704a = TuplesKt.m150704a(abstractC14235x.getInstanceName(), abstractC14235x.getPerformance());
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        m95612a(linkedHashMap);
    }
}
