package com.google.android.exoplayer2.util;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class Size {

    /* JADX INFO: renamed from: c */
    public static final Size f80586c = new Size(-1, -1);

    /* JADX INFO: renamed from: d */
    public static final Size f80587d = new Size(0, 0);

    /* JADX INFO: renamed from: a */
    private final int f80588a;

    /* JADX INFO: renamed from: b */
    private final int f80589b;

    public Size(int i3, int i4) {
        Assertions.m73582a((i3 == -1 || i3 >= 0) && (i4 == -1 || i4 >= 0));
        this.f80588a = i3;
        this.f80589b = i4;
    }

    /* JADX INFO: renamed from: a */
    public int m73899a() {
        return this.f80589b;
    }

    /* JADX INFO: renamed from: b */
    public int m73900b() {
        return this.f80588a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Size)) {
            return false;
        }
        Size size = (Size) obj;
        return this.f80588a == size.f80588a && this.f80589b == size.f80589b;
    }

    public int hashCode() {
        int i3 = this.f80589b;
        int i4 = this.f80588a;
        return i3 ^ ((i4 >>> 16) | (i4 << 16));
    }

    public String toString() {
        return this.f80588a + "x" + this.f80589b;
    }
}
