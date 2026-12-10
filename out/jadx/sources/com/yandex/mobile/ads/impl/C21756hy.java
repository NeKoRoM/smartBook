package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hy */
/* JADX INFO: loaded from: classes3.dex */
public final class C21756hy {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f153365a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f153366b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f153367c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final List<mf0> f153368d;

    public C21756hy(@NotNull String type, @NotNull String target, @NotNull String layout, @Nullable ArrayList arrayList) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(target, "target");
        Intrinsics.m151744j(layout, "layout");
        this.f153365a = type;
        this.f153366b = target;
        this.f153367c = layout;
        this.f153368d = arrayList;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final List<mf0> m137121a() {
        return this.f153368d;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m137122b() {
        return this.f153367c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m137123c() {
        return this.f153366b;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m137124d() {
        return this.f153365a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21756hy)) {
            return false;
        }
        C21756hy c21756hy = (C21756hy) obj;
        return Intrinsics.m151739e(this.f153365a, c21756hy.f153365a) && Intrinsics.m151739e(this.f153366b, c21756hy.f153366b) && Intrinsics.m151739e(this.f153367c, c21756hy.f153367c) && Intrinsics.m151739e(this.f153368d, c21756hy.f153368d);
    }

    public final int hashCode() {
        int iM139341a = C22159o3.m139341a(this.f153367c, C22159o3.m139341a(this.f153366b, this.f153365a.hashCode() * 31, 31), 31);
        List<mf0> list = this.f153368d;
        return iM139341a + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public final String toString() {
        return "Design(type=" + this.f153365a + ", target=" + this.f153366b + ", layout=" + this.f153367c + ", images=" + this.f153368d + ")";
    }
}
