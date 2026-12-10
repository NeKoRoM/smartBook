package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yt */
/* JADX INFO: loaded from: classes.dex */
public final class C22858yt {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f161560a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f161561b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<C21372bv> f161562c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f161563d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final String f161564e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final a f161565f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yt$a */
    /* JADX INFO: loaded from: classes5.dex */
    public interface a {

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yt$a$a, reason: collision with other inner class name */
        public static final class C28402a implements a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final C28402a f161566a = new C28402a();

            private C28402a() {
            }
        }

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yt$a$b */
        /* JADX INFO: loaded from: classes.dex */
        public static final class b implements a {

            /* JADX INFO: renamed from: a */
            @Nullable
            private final C22784xv f161567a;

            /* JADX INFO: renamed from: b */
            @NotNull
            private final List<C22716wv> f161568b;

            public b(@Nullable C22784xv c22784xv, @NotNull List<C22716wv> cpmFloors) {
                Intrinsics.m151744j(cpmFloors, "cpmFloors");
                this.f161567a = c22784xv;
                this.f161568b = cpmFloors;
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final List<C22716wv> m143343a() {
                return this.f161568b;
            }

            public final boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.m151739e(this.f161567a, bVar.f161567a) && Intrinsics.m151739e(this.f161568b, bVar.f161568b);
            }

            public final int hashCode() {
                C22784xv c22784xv = this.f161567a;
                return this.f161568b.hashCode() + ((c22784xv == null ? 0 : c22784xv.hashCode()) * 31);
            }

            @NotNull
            public final String toString() {
                return "Waterfall(currency=" + this.f161567a + ", cpmFloors=" + this.f161568b + ")";
            }
        }
    }

    public C22858yt(@Nullable String str, @NotNull String adapterName, @NotNull ArrayList parameters, @Nullable String str2, @Nullable String str3, @NotNull a type) {
        Intrinsics.m151744j(adapterName, "adapterName");
        Intrinsics.m151744j(parameters, "parameters");
        Intrinsics.m151744j(type, "type");
        this.f161560a = str;
        this.f161561b = adapterName;
        this.f161562c = parameters;
        this.f161563d = str2;
        this.f161564e = str3;
        this.f161565f = type;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m143337a() {
        return this.f161563d;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m143338b() {
        return this.f161561b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m143339c() {
        return this.f161560a;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m143340d() {
        return this.f161564e;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final List<C21372bv> m143341e() {
        return this.f161562c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22858yt)) {
            return false;
        }
        C22858yt c22858yt = (C22858yt) obj;
        return Intrinsics.m151739e(this.f161560a, c22858yt.f161560a) && Intrinsics.m151739e(this.f161561b, c22858yt.f161561b) && Intrinsics.m151739e(this.f161562c, c22858yt.f161562c) && Intrinsics.m151739e(this.f161563d, c22858yt.f161563d) && Intrinsics.m151739e(this.f161564e, c22858yt.f161564e) && Intrinsics.m151739e(this.f161565f, c22858yt.f161565f);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final a m143342f() {
        return this.f161565f;
    }

    public final int hashCode() {
        String str = this.f161560a;
        int iM142350a = C22677w8.m142350a(this.f161562c, C22159o3.m139341a(this.f161561b, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        String str2 = this.f161563d;
        int iHashCode = (iM142350a + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f161564e;
        return this.f161565f.hashCode() + ((iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelAdUnitMediationAdapterData(logoUrl=" + this.f161560a + ", adapterName=" + this.f161561b + ", parameters=" + this.f161562c + ", adUnitId=" + this.f161563d + ", networkAdUnitIdName=" + this.f161564e + ", type=" + this.f161565f + ")";
    }
}
