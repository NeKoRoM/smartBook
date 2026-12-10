package androidx.media3.common.util;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class Size {

    /* JADX INFO: renamed from: c */
    public static final Size f39927c = new Size(-1, -1);

    /* JADX INFO: renamed from: d */
    public static final Size f39928d = new Size(0, 0);

    /* JADX INFO: renamed from: a */
    private final int f39929a;

    /* JADX INFO: renamed from: b */
    private final int f39930b;

    public Size(int i3, int i4) {
        Assertions.m32640a((i3 == -1 || i3 >= 0) && (i4 == -1 || i4 >= 0));
        this.f39929a = i3;
        this.f39930b = i4;
    }

    /* JADX INFO: renamed from: a */
    public int m32882a() {
        return this.f39930b;
    }

    /* JADX INFO: renamed from: b */
    public int m32883b() {
        return this.f39929a;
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
        return this.f39929a == size.f39929a && this.f39930b == size.f39930b;
    }

    public int hashCode() {
        int i3 = this.f39930b;
        int i4 = this.f39929a;
        return i3 ^ ((i4 >>> 16) | (i4 << 16));
    }

    public String toString() {
        return this.f39929a + "x" + this.f39930b;
    }
}
