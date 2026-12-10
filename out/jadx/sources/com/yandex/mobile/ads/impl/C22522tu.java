package com.yandex.mobile.ads.impl;

import androidx.compose.animation.AbstractC0536a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tu */
/* JADX INFO: loaded from: classes8.dex */
public final class C22522tu {

    /* JADX INFO: renamed from: a */
    private final boolean f158942a;

    public C22522tu(boolean z2) {
        this.f158942a = z2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m141180a() {
        return this.f158942a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C22522tu) && this.f158942a == ((C22522tu) obj).f158942a;
    }

    public final int hashCode() {
        return AbstractC0536a.m3176a(this.f158942a);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelErrorIndicatorData(isEnabled=" + this.f158942a + ")";
    }
}
