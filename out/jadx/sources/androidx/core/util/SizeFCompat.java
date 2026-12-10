package androidx.core.util;

import android.util.SizeF;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes14.dex */
public final class SizeFCompat {

    /* JADX INFO: renamed from: a */
    private final float f35885a;

    /* JADX INFO: renamed from: b */
    private final float f35886b;

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    private static final class Api21Impl {
        @NonNull
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static SizeF m27678a(@NonNull SizeFCompat sizeFCompat) {
            Preconditions.m27670h(sizeFCompat);
            return new SizeF(sizeFCompat.m27677b(), sizeFCompat.m27676a());
        }

        @NonNull
        @DoNotInline
        /* JADX INFO: renamed from: b */
        static SizeFCompat m27679b(@NonNull SizeF sizeF) {
            Preconditions.m27670h(sizeF);
            return new SizeFCompat(sizeF.getWidth(), sizeF.getHeight());
        }
    }

    public SizeFCompat(float f3, float f4) {
        this.f35885a = Preconditions.m27665c(f3, "width");
        this.f35886b = Preconditions.m27665c(f4, "height");
    }

    /* JADX INFO: renamed from: a */
    public float m27676a() {
        return this.f35886b;
    }

    /* JADX INFO: renamed from: b */
    public float m27677b() {
        return this.f35885a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeFCompat)) {
            return false;
        }
        SizeFCompat sizeFCompat = (SizeFCompat) obj;
        return sizeFCompat.f35885a == this.f35885a && sizeFCompat.f35886b == this.f35886b;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f35885a) ^ Float.floatToIntBits(this.f35886b);
    }

    public String toString() {
        return this.f35885a + "x" + this.f35886b;
    }
}
