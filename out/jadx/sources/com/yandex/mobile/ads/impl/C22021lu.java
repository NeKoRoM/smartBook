package com.yandex.mobile.ads.impl;

import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lu */
/* JADX INFO: loaded from: classes10.dex */
public final class C22021lu {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f155232a;

    /* JADX INFO: renamed from: b */
    private final int f155233b;

    /* JADX INFO: renamed from: c */
    private final int f155234c;

    public C22021lu(@AttrRes int i3, @StyleRes int i4, @NotNull String text) {
        Intrinsics.m151744j(text, "text");
        this.f155232a = text;
        this.f155233b = i3;
        this.f155234c = i4;
    }

    public /* synthetic */ C22021lu(String str, int i3) {
        this(i3, C21220R.style.DebugPanelText_Body2, str);
    }

    /* JADX INFO: renamed from: a */
    public final int m138653a() {
        return this.f155233b;
    }

    /* JADX INFO: renamed from: b */
    public final int m138654b() {
        return this.f155234c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m138655c() {
        return this.f155232a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22021lu)) {
            return false;
        }
        C22021lu c22021lu = (C22021lu) obj;
        return Intrinsics.m151739e(this.f155232a, c22021lu.f155232a) && this.f155233b == c22021lu.f155233b && this.f155234c == c22021lu.f155234c;
    }

    public final int hashCode() {
        return this.f155234c + jr1.m137827a(this.f155233b, this.f155232a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelColoredText(text=" + this.f155232a + ", color=" + this.f155233b + ", style=" + this.f155234c + ")";
    }
}
