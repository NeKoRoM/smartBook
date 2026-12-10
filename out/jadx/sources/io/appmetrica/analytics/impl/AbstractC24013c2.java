package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.appsetid.internal.AppSetIdRetriever;
import io.appmetrica.analytics.appsetid.internal.IAppSetIdRetriever;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.c2 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC24013c2 {
    /* JADX INFO: renamed from: a */
    public static final IAppSetIdRetriever m144961a() {
        return ReflectionUtils.detectClassExists("com.google.android.gms.appset.AppSet") ? new AppSetIdRetriever() : new C23748R7();
    }
}
