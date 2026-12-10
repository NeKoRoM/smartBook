package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Settings;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class fr1 {

    /* JADX INFO: renamed from: a */
    private int f152511a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final int[] f152512b = new int[10];

    /* JADX INFO: renamed from: a */
    public final int m136433a() {
        if ((this.f152511a & 2) != 0) {
            return this.f152512b[1];
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public final int m136434a(int i3) {
        return this.f152512b[i3];
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final void m136435a(int i3, int i4) {
        if (i3 >= 0) {
            int[] iArr = this.f152512b;
            if (i3 >= iArr.length) {
                return;
            }
            this.f152511a = (1 << i3) | this.f152511a;
            iArr[i3] = i4;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m136436a(@NotNull fr1 other) {
        Intrinsics.m151744j(other, "other");
        for (int i3 = 0; i3 < 10; i3++) {
            if (other.m136440c(i3)) {
                m136435a(i3, other.f152512b[i3]);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m136437b() {
        return (this.f152511a & 128) != 0 ? this.f152512b[7] : Settings.DEFAULT_INITIAL_WINDOW_SIZE;
    }

    /* JADX INFO: renamed from: b */
    public final int m136438b(int i3) {
        return (this.f152511a & 32) != 0 ? this.f152512b[5] : i3;
    }

    /* JADX INFO: renamed from: c */
    public final int m136439c() {
        if ((this.f152511a & 16) != 0) {
            return this.f152512b[4];
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m136440c(int i3) {
        return ((1 << i3) & this.f152511a) != 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m136441d() {
        return Integer.bitCount(this.f152511a);
    }
}
