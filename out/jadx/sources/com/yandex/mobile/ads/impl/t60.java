package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class t60 implements InterfaceC22723x {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f158672a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<C22486a> f158673b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t60$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C22486a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f158674a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f158675b;

        public C22486a(@NotNull String title, @NotNull String url) {
            Intrinsics.m151744j(title, "title");
            Intrinsics.m151744j(url, "url");
            this.f158674a = title;
            this.f158675b = url;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m141018a() {
            return this.f158674a;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final String m141019b() {
            return this.f158675b;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C22486a)) {
                return false;
            }
            C22486a c22486a = (C22486a) obj;
            return Intrinsics.m151739e(this.f158674a, c22486a.f158674a) && Intrinsics.m151739e(this.f158675b, c22486a.f158675b);
        }

        public final int hashCode() {
            return this.f158675b.hashCode() + (this.f158674a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "Item(title=" + this.f158674a + ", url=" + this.f158675b + ")";
        }
    }

    public t60(@NotNull String actionType, @NotNull ArrayList items) {
        Intrinsics.m151744j(actionType, "actionType");
        Intrinsics.m151744j(items, "items");
        this.f158672a = actionType;
        this.f158673b = items;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22723x
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo134098a() {
        return this.f158672a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<C22486a> m141017c() {
        return this.f158673b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t60)) {
            return false;
        }
        t60 t60Var = (t60) obj;
        return Intrinsics.m151739e(this.f158672a, t60Var.f158672a) && Intrinsics.m151739e(this.f158673b, t60Var.f158673b);
    }

    public final int hashCode() {
        return this.f158673b.hashCode() + (this.f158672a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "FeedbackAction(actionType=" + this.f158672a + ", items=" + this.f158673b + ")";
    }
}
