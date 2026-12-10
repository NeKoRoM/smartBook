package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rv */
/* JADX INFO: loaded from: classes.dex */
public final class C22408rv {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final C22408rv f158008a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final AbstractC22407ru f158009b;

    /* JADX INFO: renamed from: c */
    private final boolean f158010c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final List<AbstractC22526tv> f158011d;

    /* JADX WARN: Multi-variable type inference failed */
    public C22408rv(@Nullable C22408rv c22408rv, @NotNull AbstractC22407ru destination, boolean z2, @NotNull List<? extends AbstractC22526tv> uiData) {
        Intrinsics.m151744j(destination, "destination");
        Intrinsics.m151744j(uiData, "uiData");
        this.f158008a = c22408rv;
        this.f158009b = destination;
        this.f158010c = z2;
        this.f158011d = uiData;
    }

    /* JADX INFO: renamed from: a */
    public static C22408rv m140505a(C22408rv c22408rv, C22408rv c22408rv2, AbstractC22407ru destination, boolean z2, List uiData, int i3) {
        if ((i3 & 1) != 0) {
            c22408rv2 = c22408rv.f158008a;
        }
        if ((i3 & 2) != 0) {
            destination = c22408rv.f158009b;
        }
        if ((i3 & 4) != 0) {
            z2 = c22408rv.f158010c;
        }
        if ((i3 & 8) != 0) {
            uiData = c22408rv.f158011d;
        }
        c22408rv.getClass();
        Intrinsics.m151744j(destination, "destination");
        Intrinsics.m151744j(uiData, "uiData");
        return new C22408rv(c22408rv2, destination, z2, uiData);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AbstractC22407ru m140506a() {
        return this.f158009b;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final C22408rv m140507b() {
        return this.f158008a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<AbstractC22526tv> m140508c() {
        return this.f158011d;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m140509d() {
        return this.f158010c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22408rv)) {
            return false;
        }
        C22408rv c22408rv = (C22408rv) obj;
        return Intrinsics.m151739e(this.f158008a, c22408rv.f158008a) && Intrinsics.m151739e(this.f158009b, c22408rv.f158009b) && this.f158010c == c22408rv.f158010c && Intrinsics.m151739e(this.f158011d, c22408rv.f158011d);
    }

    public final int hashCode() {
        C22408rv c22408rv = this.f158008a;
        return this.f158011d.hashCode() + C22357r6.m140254a(this.f158010c, (this.f158009b.hashCode() + ((c22408rv == null ? 0 : c22408rv.hashCode()) * 31)) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelUiState(prevState=" + this.f158008a + ", destination=" + this.f158009b + ", isLoading=" + this.f158010c + ", uiData=" + this.f158011d + ")";
    }
}
