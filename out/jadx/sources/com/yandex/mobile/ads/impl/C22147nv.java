package com.yandex.mobile.ads.impl;

import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StyleRes;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nv */
/* JADX INFO: loaded from: classes.dex */
public final class C22147nv {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f156031a;

    /* JADX INFO: renamed from: b */
    private final int f156032b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final Integer f156033c;

    /* JADX INFO: renamed from: d */
    private final int f156034d;

    public C22147nv(@NotNull String text, @AttrRes int i3, @DrawableRes @Nullable Integer num, @StyleRes int i4) {
        Intrinsics.m151744j(text, "text");
        this.f156031a = text;
        this.f156032b = i3;
        this.f156033c = num;
        this.f156034d = i4;
    }

    public /* synthetic */ C22147nv(String str, int i3, Integer num, int i4, int i5) {
        this(str, (i5 & 2) != 0 ? C21220R.attr.debug_panel_label_primary : i3, (i5 & 4) != 0 ? null : num, (i5 & 8) != 0 ? C21220R.style.DebugPanelText_Body1 : i4);
    }

    /* JADX INFO: renamed from: a */
    public final int m139240a() {
        return this.f156032b;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Integer m139241b() {
        return this.f156033c;
    }

    /* JADX INFO: renamed from: c */
    public final int m139242c() {
        return this.f156034d;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m139243d() {
        return this.f156031a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22147nv)) {
            return false;
        }
        C22147nv c22147nv = (C22147nv) obj;
        return Intrinsics.m151739e(this.f156031a, c22147nv.f156031a) && this.f156032b == c22147nv.f156032b && Intrinsics.m151739e(this.f156033c, c22147nv.f156033c) && this.f156034d == c22147nv.f156034d;
    }

    public final int hashCode() {
        int iM137827a = jr1.m137827a(this.f156032b, this.f156031a.hashCode() * 31, 31);
        Integer num = this.f156033c;
        return this.f156034d + ((iM137827a + (num == null ? 0 : num.hashCode())) * 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelTextWithIcon(text=" + this.f156031a + ", color=" + this.f156032b + ", icon=" + this.f156033c + ", style=" + this.f156034d + ")";
    }
}
