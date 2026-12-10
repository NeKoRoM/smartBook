package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ab */
/* JADX INFO: loaded from: classes11.dex */
public final class C23341Ab implements InterfaceC24227k2 {

    /* JADX INFO: renamed from: a */
    public final C23334A4 f162948a;

    public C23341Ab(@NonNull C23334A4 c23334a4) {
        this.f162948a = c23334a4;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24227k2
    @Nullable
    /* JADX INFO: renamed from: a */
    public final C24007bn mo143938a(@NonNull C23955Zm c23955Zm, @NonNull C24007bn c24007bn) {
        int i3 = c23955Zm.f164328b;
        int i4 = this.f162948a.f162941a;
        if (i3 == i4) {
            if (((C24007bn) ((HashMap) c23955Zm.f164327a.get(c24007bn.f164447b)).get(new String(c24007bn.f164446a))) != null) {
                ((HashMap) c23955Zm.f164327a.get(c24007bn.f164447b)).put(new String(c24007bn.f164446a), c24007bn);
            }
        } else if (i3 < i4) {
            ((HashMap) c23955Zm.f164327a.get(c24007bn.f164447b)).put(new String(c24007bn.f164446a), c24007bn);
            c23955Zm.f164328b++;
        }
        return c24007bn;
    }
}
