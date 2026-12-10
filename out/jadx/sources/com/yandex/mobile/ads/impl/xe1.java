package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class xe1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xe1$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C22747a extends xe1 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C22224p3 f160862a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22747a(@NotNull C22224p3 adRequestError) {
            super(0);
            Intrinsics.m151744j(adRequestError, "adRequestError");
            this.f160862a = adRequestError;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22224p3 m142718a() {
            return this.f160862a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C22747a) && Intrinsics.m151739e(this.f160862a, ((C22747a) obj).f160862a);
        }

        public final int hashCode() {
            return this.f160862a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Failure(adRequestError=" + this.f160862a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xe1$b */
    public static final class C22748b extends xe1 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final s50 f160863a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22748b(@NotNull s50 feedItem) {
            super(0);
            Intrinsics.m151744j(feedItem, "feedItem");
            this.f160863a = feedItem;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C22748b) && Intrinsics.m151739e(this.f160863a, ((C22748b) obj).f160863a);
        }

        public final int hashCode() {
            return this.f160863a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Success(feedItem=" + this.f160863a + ")";
        }
    }

    private xe1() {
    }

    public /* synthetic */ xe1(int i3) {
        this();
    }
}
