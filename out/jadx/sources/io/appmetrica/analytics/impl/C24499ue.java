package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ue */
/* JADX INFO: loaded from: classes11.dex */
public final class C24499ue implements InterfaceC23653N7 {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C23516He f165828a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final List<C24473te> f165829b;

    public C24499ue(@NonNull C23516He c23516He, @NonNull List<C24473te> list) {
        this.f165828a = c23516He;
        this.f165829b = list;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23653N7
    @NonNull
    /* JADX INFO: renamed from: a */
    public final List<C24473te> mo144273a() {
        return this.f165829b;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23653N7
    @Nullable
    /* JADX INFO: renamed from: b */
    public final Object mo144274b() {
        return this.f165828a;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final C23516He m145886c() {
        return this.f165828a;
    }

    public final String toString() {
        return "PreloadInfoData{chosenPreloadInfo=" + this.f165828a + ", candidates=" + this.f165829b + '}';
    }
}
