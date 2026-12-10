package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.U4 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC23817U4 extends AbstractC24490u5 {
    public AbstractC23817U4(@NonNull BaseRequestConfig.ComponentLoader<Object, Object, C23699P5> componentLoader, @NonNull C24139gl c24139gl, @NonNull BaseRequestConfig.BaseRequestArguments<C23384C4, Object> baseRequestArguments) {
        super(componentLoader, c24139gl, baseRequestArguments);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m144634a(@NonNull C23384C4 c23384c4) {
        super.mo144288a((Object) c23384c4);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24490u5
    /* JADX INFO: renamed from: a */
    public final void mo144288a(@NonNull Object obj) {
        C23384C4 c23384c4 = (C23384C4) obj;
        synchronized (this) {
            super.mo144288a((Object) c23384c4);
        }
    }
}
