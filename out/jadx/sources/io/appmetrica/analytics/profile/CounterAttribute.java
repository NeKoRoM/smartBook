package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.C23341Ab;
import io.appmetrica.analytics.impl.C23818U5;
import io.appmetrica.analytics.impl.C24236kb;
import io.appmetrica.analytics.impl.C24465t6;
import io.appmetrica.analytics.impl.InterfaceC23980an;

/* JADX INFO: loaded from: classes12.dex */
public final class CounterAttribute {

    /* JADX INFO: renamed from: a */
    private final C24465t6 f166318a;

    CounterAttribute(String str, C24236kb c24236kb, C23341Ab c23341Ab) {
        this.f166318a = new C24465t6(str, c24236kb, c23341Ab);
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC23980an> withDelta(double d3) {
        return new UserProfileUpdate<>(new C23818U5(this.f166318a.f165758c, d3));
    }
}
