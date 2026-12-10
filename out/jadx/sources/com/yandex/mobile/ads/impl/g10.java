package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class g10 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g10$a */
    private static final class C21640a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f152595a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final C22645vq.a f152596b;

        /* JADX INFO: renamed from: c */
        private final long f152597c;

        public C21640a(@NotNull String adBreakType, @NotNull C22645vq.a adBreakPositionType, long j3) {
            Intrinsics.m151744j(adBreakType, "adBreakType");
            Intrinsics.m151744j(adBreakPositionType, "adBreakPositionType");
            this.f152595a = adBreakType;
            this.f152596b = adBreakPositionType;
            this.f152597c = j3;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C21640a)) {
                return false;
            }
            C21640a c21640a = (C21640a) obj;
            return Intrinsics.m151739e(this.f152595a, c21640a.f152595a) && this.f152596b == c21640a.f152596b && this.f152597c == c21640a.f152597c;
        }

        public final int hashCode() {
            return AbstractC3742q.m42684a(this.f152597c) + ((this.f152596b.hashCode() + (this.f152595a.hashCode() * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            return "AdBreakSignature(adBreakType=" + this.f152595a + ", adBreakPositionType=" + this.f152596b + ", adBreakPositionValue=" + this.f152597c + ")";
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static ArrayList m136518a(@NotNull ArrayList adBreaks) {
        Intrinsics.m151744j(adBreaks, "adBreaks");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : adBreaks) {
            C22577uq c22577uq = (C22577uq) obj;
            if (hashSet.add(new C21640a(c22577uq.m141652e(), c22577uq.m141649b().m142182a(), c22577uq.m141649b().m142183b()))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
