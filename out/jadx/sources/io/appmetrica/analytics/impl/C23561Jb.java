package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Jb */
/* JADX INFO: loaded from: classes3.dex */
public final class C23561Jb extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a */
    public static final C23561Jb f163456a = new C23561Jb();

    public C23561Jb() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((LocationControllerObserver) obj).stopLocationTracking();
        return Unit.f175455a;
    }
}
