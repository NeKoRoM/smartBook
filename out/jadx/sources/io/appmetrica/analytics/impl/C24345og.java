package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.IReporter;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.og */
/* JADX INFO: loaded from: classes8.dex */
public final class C24345og extends AbstractC24188ig {

    /* JADX INFO: renamed from: b */
    public final IReporter f165480b;

    public C24345og(@NonNull C24123g5 c24123g5, @NonNull IReporter iReporter) {
        super(c24123g5);
        this.f165480b = iReporter;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NonNull C23794T5 c23794t5) {
        C24419rc c24419rc = (C24419rc) C24419rc.f165640c.get(c23794t5.f163861d);
        HashMap map = new HashMap();
        map.put("type", c24419rc.f165641a);
        map.put("delivery_method", c24419rc.f165642b);
        this.f165480b.reportEvent("crash_saved", map);
        return false;
    }
}
