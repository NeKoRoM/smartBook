package com.yandex.metrica.impl.p356ob;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sm */
/* JADX INFO: loaded from: classes4.dex */
public final class C21004sm {

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final a f148742c = new a(null);

    /* JADX INFO: renamed from: a */
    private final long f148743a;

    /* JADX INFO: renamed from: b */
    private final int f148744b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sm$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C21004sm(long j3, int i3) {
        this.f148743a = j3;
        this.f148744b = i3;
    }

    /* JADX INFO: renamed from: a */
    public final int m132993a() {
        return this.f148744b;
    }

    /* JADX INFO: renamed from: b */
    public final long m132994b() {
        return this.f148743a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21004sm)) {
            return false;
        }
        C21004sm c21004sm = (C21004sm) obj;
        return this.f148743a == c21004sm.f148743a && this.f148744b == c21004sm.f148744b;
    }

    public int hashCode() {
        long j3 = this.f148743a;
        return (((int) (j3 ^ (j3 >>> 32))) * 31) + this.f148744b;
    }

    @NotNull
    public String toString() {
        return "DecimalProtoModel(mantissa=" + this.f148743a + ", exponent=" + this.f148744b + ")";
    }
}
