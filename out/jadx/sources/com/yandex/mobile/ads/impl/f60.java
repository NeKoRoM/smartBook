package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public abstract class f60 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f60$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C21587a extends f60 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C22224p3 f152302a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21587a(@NotNull C22224p3 adRequestError) {
            super(0);
            Intrinsics.m151744j(adRequestError, "adRequestError");
            this.f152302a = adRequestError;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22224p3 m136103a() {
            return this.f152302a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C21587a) && Intrinsics.m151739e(this.f152302a, ((C21587a) obj).f152302a);
        }

        public final int hashCode() {
            return this.f152302a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Failure(adRequestError=" + this.f152302a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f60$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C21588b extends f60 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final qn0 f152303a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21588b(@NotNull qn0 feedItem) {
            super(0);
            Intrinsics.m151744j(feedItem, "feedItem");
            this.f152303a = feedItem;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final qn0 m136104a() {
            return this.f152303a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C21588b) && Intrinsics.m151739e(this.f152303a, ((C21588b) obj).f152303a);
        }

        public final int hashCode() {
            return this.f152303a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Success(feedItem=" + this.f152303a + ")";
        }
    }

    private f60() {
    }

    public /* synthetic */ f60(int i3) {
        this();
    }
}
