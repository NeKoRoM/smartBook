package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.tracker.interaction.model.FalseClick;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.is */
/* JADX INFO: loaded from: classes.dex */
public final class C21813is {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final FalseClick f153895a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final List<ez1> f153896b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final an0 f153897c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.is$a */
    /* JADX INFO: loaded from: classes10.dex */
    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: a */
        @Nullable
        private FalseClick f153898a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private List<ez1> f153899b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private an0 f153900c;

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21813is m137587a() {
            return new C21813is(this.f153898a, this.f153899b, this.f153900c);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m137588a(@Nullable FalseClick falseClick) {
            this.f153898a = falseClick;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m137589a(@Nullable an0 an0Var) {
            this.f153900c = an0Var;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m137590a(@Nullable List list) {
            this.f153899b = list;
        }
    }

    public C21813is(@Nullable FalseClick falseClick, @Nullable List<ez1> list, @Nullable an0 an0Var) {
        this.f153895a = falseClick;
        this.f153896b = list;
        this.f153897c = an0Var;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final FalseClick m137584a() {
        return this.f153895a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final an0 m137585b() {
        return this.f153897c;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final List<ez1> m137586c() {
        return this.f153896b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21813is)) {
            return false;
        }
        C21813is c21813is = (C21813is) obj;
        return Intrinsics.m151739e(this.f153895a, c21813is.f153895a) && Intrinsics.m151739e(this.f153896b, c21813is.f153896b) && Intrinsics.m151739e(this.f153897c, c21813is.f153897c);
    }

    public final int hashCode() {
        FalseClick falseClick = this.f153895a;
        int iHashCode = (falseClick == null ? 0 : falseClick.hashCode()) * 31;
        List<ez1> list = this.f153896b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        an0 an0Var = this.f153897c;
        return iHashCode2 + (an0Var != null ? an0Var.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "CreativeExtensions(falseClick=" + this.f153895a + ", trackingEvents=" + this.f153896b + ", linearCreativeInfo=" + this.f153897c + ")";
    }
}
