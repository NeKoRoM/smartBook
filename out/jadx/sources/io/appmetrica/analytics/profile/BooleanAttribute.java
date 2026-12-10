package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.C23482G4;
import io.appmetrica.analytics.impl.C23758Rh;
import io.appmetrica.analytics.impl.C23977ak;
import io.appmetrica.analytics.impl.C24332o3;
import io.appmetrica.analytics.impl.C24465t6;
import io.appmetrica.analytics.impl.InterfaceC23980an;
import io.appmetrica.analytics.impl.InterfaceC24227k2;
import io.appmetrica.analytics.impl.InterfaceC24352on;

/* JADX INFO: loaded from: classes3.dex */
public class BooleanAttribute {

    /* JADX INFO: renamed from: a */
    private final C24465t6 f166317a;

    BooleanAttribute(String str, InterfaceC24352on interfaceC24352on, InterfaceC24227k2 interfaceC24227k2) {
        this.f166317a = new C24465t6(str, interfaceC24352on, interfaceC24227k2);
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC23980an> withValue(boolean z2) {
        C24465t6 c24465t6 = this.f166317a;
        return new UserProfileUpdate<>(new C24332o3(c24465t6.f165758c, z2, c24465t6.f165756a, new C23482G4(c24465t6.f165757b)));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC23980an> withValueIfUndefined(boolean z2) {
        C24465t6 c24465t6 = this.f166317a;
        return new UserProfileUpdate<>(new C24332o3(c24465t6.f165758c, z2, c24465t6.f165756a, new C23977ak(c24465t6.f165757b)));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC23980an> withValueReset() {
        C24465t6 c24465t6 = this.f166317a;
        return new UserProfileUpdate<>(new C23758Rh(3, c24465t6.f165758c, c24465t6.f165756a, c24465t6.f165757b));
    }
}
