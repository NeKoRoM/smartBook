package io.appmetrica.analytics.impl;

import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.n5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C24308n5 implements InterfaceC24586xn {

    /* JADX INFO: renamed from: a */
    public final List f165372a;

    public C24308n5(@NotNull List<? extends Pair<String, ? extends InterfaceC24586xn>> list) {
        this.f165372a = list;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24586xn
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo144782a() {
        Iterator it = this.f165372a.iterator();
        while (it.hasNext()) {
            String strMo144782a = ((InterfaceC24586xn) ((Pair) it.next()).m150682f()).mo144782a();
            if (strMo144782a != null && strMo144782a.length() > 0) {
                return strMo144782a;
            }
        }
        return null;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24586xn
    /* JADX INFO: renamed from: a */
    public final void mo144783a(@NotNull String str) {
        Iterator it = this.f165372a.iterator();
        while (it.hasNext()) {
            ((InterfaceC24586xn) ((Pair) it.next()).m150682f()).mo144783a(str);
        }
    }
}
