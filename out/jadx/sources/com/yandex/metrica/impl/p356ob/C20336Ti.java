package com.yandex.metrica.impl.p356ob;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ti */
/* JADX INFO: loaded from: classes2.dex */
public final class C20336Ti {

    /* JADX INFO: renamed from: a */
    private final int f146368a;

    public C20336Ti(int i3) {
        this.f146368a = i3;
    }

    /* JADX INFO: renamed from: a */
    public final int m131372a() {
        return this.f146368a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            return (obj instanceof C20336Ti) && this.f146368a == ((C20336Ti) obj).f146368a;
        }
        return true;
    }

    public int hashCode() {
        return this.f146368a;
    }

    @NotNull
    public String toString() {
        return "StartupUpdateConfig(intervalSeconds=" + this.f146368a + ")";
    }
}
