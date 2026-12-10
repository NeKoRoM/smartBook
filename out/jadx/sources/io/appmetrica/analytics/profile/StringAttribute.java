package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.C23482G4;
import io.appmetrica.analytics.impl.C23758Rh;
import io.appmetrica.analytics.impl.C23906Xl;
import io.appmetrica.analytics.impl.C23930Yl;
import io.appmetrica.analytics.impl.C23977ak;
import io.appmetrica.analytics.impl.C24465t6;
import io.appmetrica.analytics.impl.InterfaceC23524Hm;
import io.appmetrica.analytics.impl.InterfaceC23980an;
import io.appmetrica.analytics.impl.InterfaceC24227k2;
import io.appmetrica.analytics.impl.InterfaceC24352on;

/* JADX INFO: loaded from: classes2.dex */
public class StringAttribute {

    /* JADX INFO: renamed from: a */
    private final InterfaceC23524Hm f166323a;

    /* JADX INFO: renamed from: b */
    private final C24465t6 f166324b;

    StringAttribute(String str, C23906Xl c23906Xl, InterfaceC24352on interfaceC24352on, InterfaceC24227k2 interfaceC24227k2) {
        this.f166324b = new C24465t6(str, interfaceC24352on, interfaceC24227k2);
        this.f166323a = c23906Xl;
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC23980an> withValue(@NonNull String str) {
        C24465t6 c24465t6 = this.f166324b;
        return new UserProfileUpdate<>(new C23930Yl(c24465t6.f165758c, str, this.f166323a, c24465t6.f165756a, new C23482G4(c24465t6.f165757b)));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC23980an> withValueIfUndefined(@NonNull String str) {
        C24465t6 c24465t6 = this.f166324b;
        return new UserProfileUpdate<>(new C23930Yl(c24465t6.f165758c, str, this.f166323a, c24465t6.f165756a, new C23977ak(c24465t6.f165757b)));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC23980an> withValueReset() {
        C24465t6 c24465t6 = this.f166324b;
        return new UserProfileUpdate<>(new C23758Rh(0, c24465t6.f165758c, c24465t6.f165756a, c24465t6.f165757b));
    }
}
