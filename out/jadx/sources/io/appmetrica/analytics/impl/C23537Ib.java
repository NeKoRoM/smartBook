package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ib */
/* JADX INFO: loaded from: classes9.dex */
public final class C23537Ib extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a */
    public static final C23537Ib f163376a = new C23537Ib();

    public C23537Ib() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((LocationControllerObserver) obj).startLocationTracking();
        return Unit.f175455a;
    }
}
