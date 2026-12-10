package androidx.core.graphics;

import android.graphics.Rect;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class Insets {

    /* JADX INFO: renamed from: e */
    public static final Insets f35483e = new Insets(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f35484a;

    /* JADX INFO: renamed from: b */
    public final int f35485b;

    /* JADX INFO: renamed from: c */
    public final int f35486c;

    /* JADX INFO: renamed from: d */
    public final int f35487d;

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static android.graphics.Insets m27095a(int i3, int i4, int i5, int i6) {
            return android.graphics.Insets.of(i3, i4, i5, i6);
        }
    }

    private Insets(int i3, int i4, int i5, int i6) {
        this.f35484a = i3;
        this.f35485b = i4;
        this.f35486c = i5;
        this.f35487d = i6;
    }

    /* JADX INFO: renamed from: a */
    public static Insets m27090a(Insets insets, Insets insets2) {
        return m27091b(Math.max(insets.f35484a, insets2.f35484a), Math.max(insets.f35485b, insets2.f35485b), Math.max(insets.f35486c, insets2.f35486c), Math.max(insets.f35487d, insets2.f35487d));
    }

    /* JADX INFO: renamed from: b */
    public static Insets m27091b(int i3, int i4, int i5, int i6) {
        return (i3 == 0 && i4 == 0 && i5 == 0 && i6 == 0) ? f35483e : new Insets(i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: c */
    public static Insets m27092c(Rect rect) {
        return m27091b(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: d */
    public static Insets m27093d(android.graphics.Insets insets) {
        return m27091b(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* JADX INFO: renamed from: e */
    public android.graphics.Insets m27094e() {
        return Api29Impl.m27095a(this.f35484a, this.f35485b, this.f35486c, this.f35487d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Insets.class != obj.getClass()) {
            return false;
        }
        Insets insets = (Insets) obj;
        return this.f35487d == insets.f35487d && this.f35484a == insets.f35484a && this.f35486c == insets.f35486c && this.f35485b == insets.f35485b;
    }

    public int hashCode() {
        return (((((this.f35484a * 31) + this.f35485b) * 31) + this.f35486c) * 31) + this.f35487d;
    }

    public String toString() {
        return "Insets{left=" + this.f35484a + ", top=" + this.f35485b + ", right=" + this.f35486c + ", bottom=" + this.f35487d + '}';
    }
}
