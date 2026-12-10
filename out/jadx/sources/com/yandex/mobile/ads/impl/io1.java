package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface io1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.io1$a */
    public static final class C21807a implements io1 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final sa2 f153877a;

        public C21807a(@NotNull sa2 error) {
            Intrinsics.m151744j(error, "error");
            this.f153877a = error;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final sa2 m137558a() {
            return this.f153877a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C21807a) && Intrinsics.m151739e(this.f153877a, ((C21807a) obj).f153877a);
        }

        public final int hashCode() {
            return this.f153877a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Failure(error=" + this.f153877a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.io1$b */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C21808b implements io1 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final un1 f153878a;

        public C21808b(@NotNull un1 sdkConfiguration) {
            Intrinsics.m151744j(sdkConfiguration, "sdkConfiguration");
            this.f153878a = sdkConfiguration;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final un1 m137559a() {
            return this.f153878a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C21808b) && Intrinsics.m151739e(this.f153878a, ((C21808b) obj).f153878a);
        }

        public final int hashCode() {
            return this.f153878a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Success(sdkConfiguration=" + this.f153878a + ")";
        }
    }
}
