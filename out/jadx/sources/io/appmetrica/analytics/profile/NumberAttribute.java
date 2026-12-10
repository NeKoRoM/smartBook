package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.C23334A4;
import io.appmetrica.analytics.impl.C23341Ab;
import io.appmetrica.analytics.impl.C23343Ad;
import io.appmetrica.analytics.impl.C23482G4;
import io.appmetrica.analytics.impl.C23758Rh;
import io.appmetrica.analytics.impl.C23977ak;
import io.appmetrica.analytics.impl.C24236kb;
import io.appmetrica.analytics.impl.C24465t6;
import io.appmetrica.analytics.impl.InterfaceC23980an;

/* JADX INFO: loaded from: classes12.dex */
public final class NumberAttribute {

    /* JADX INFO: renamed from: a */
    private final C24465t6 f166322a;

    NumberAttribute(String str, C24236kb c24236kb, C23341Ab c23341Ab) {
        this.f166322a = new C24465t6(str, c24236kb, c23341Ab);
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC23980an> withValue(double d3) {
        return new UserProfileUpdate<>(new C23343Ad(this.f166322a.f165758c, d3, new C24236kb(), new C23482G4(new C23341Ab(new C23334A4(100)))));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC23980an> withValueIfUndefined(double d3) {
        return new UserProfileUpdate<>(new C23343Ad(this.f166322a.f165758c, d3, new C24236kb(), new C23977ak(new C23341Ab(new C23334A4(100)))));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC23980an> withValueReset() {
        return new UserProfileUpdate<>(new C23758Rh(1, this.f166322a.f165758c, new C24236kb(), new C23341Ab(new C23334A4(100))));
    }
}
