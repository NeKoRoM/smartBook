package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ec */
/* JADX INFO: loaded from: classes5.dex */
public final class C23442Ec {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f163165a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap m144101a(String str) {
        LinkedHashMap linkedHashMap = this.f163165a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.m151195f(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), ((ModuleEventServiceHandlerFactory) entry.getValue()).createEventHandler(str));
        }
        return linkedHashMap2;
    }
}
