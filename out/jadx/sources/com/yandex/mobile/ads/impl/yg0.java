package com.yandex.mobile.ads.impl;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public interface yg0 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yg0$a */
    public static final class C22836a implements yg0 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f161424a;

        public C22836a(@NotNull String message) {
            Intrinsics.m151744j(message, "message");
            this.f161424a = message;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m143238a() {
            return this.f161424a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C22836a) && Intrinsics.m151739e(this.f161424a, ((C22836a) obj).f161424a);
        }

        public final int hashCode() {
            return this.f161424a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Failure(message=" + this.f161424a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yg0$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C22837b implements yg0 {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C22837b f161425a = new C22837b();

        private C22837b() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yg0$c */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C22838c implements yg0 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final Uri f161426a;

        public C22838c(@NotNull Uri reportUri) {
            Intrinsics.m151744j(reportUri, "reportUri");
            this.f161426a = reportUri;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Uri m143239a() {
            return this.f161426a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C22838c) && Intrinsics.m151739e(this.f161426a, ((C22838c) obj).f161426a);
        }

        public final int hashCode() {
            return this.f161426a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Success(reportUri=" + this.f161426a + ")";
        }
    }
}
