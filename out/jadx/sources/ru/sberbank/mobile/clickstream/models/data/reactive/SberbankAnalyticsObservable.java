package ru.sberbank.mobile.clickstream.models.data.reactive;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class SberbankAnalyticsObservable {

    /* JADX INFO: renamed from: a */
    private final List f187990a;

    /* JADX INFO: renamed from: b */
    private Map f187991b;

    public SberbankAnalyticsObservable() {
        this(null);
    }

    public SberbankAnalyticsObservable(Map map) {
        this.f187991b = map;
        this.f187990a = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public SberbankAnalyticsSubscription m165850a(final SberbankAnalyticsObservableSubscribeCallback sberbankAnalyticsObservableSubscribeCallback) {
        this.f187990a.add(Preconditions.m165884a(sberbankAnalyticsObservableSubscribeCallback));
        return new SberbankAnalyticsSubscription() { // from class: k2.a
        };
    }

    /* JADX INFO: renamed from: b */
    public void m165851b(Map map) {
        this.f187991b = map;
        Iterator it = this.f187990a.iterator();
        while (it.hasNext()) {
            ((SberbankAnalyticsObservableSubscribeCallback) it.next()).mo150651a(map);
        }
    }
}
