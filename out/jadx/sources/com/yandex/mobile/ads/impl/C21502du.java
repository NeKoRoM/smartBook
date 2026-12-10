package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.du */
/* JADX INFO: loaded from: classes2.dex */
public final class C21502du {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f151657a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f151658b;

    /* JADX INFO: renamed from: c */
    private final boolean f151659c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f151660d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final String f151661e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final String f151662f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final a f151663g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private final List<String> f151664h;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.du$a */
    /* JADX INFO: loaded from: classes7.dex */
    public interface a {

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.du$a$a, reason: collision with other inner class name */
        public static final class C28394a implements a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final C28394a f151665a = new C28394a();

            private C28394a() {
            }
        }

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.du$a$b */
        /* JADX INFO: loaded from: classes8.dex */
        public static final class b implements a {

            /* JADX INFO: renamed from: a */
            @NotNull
            private final vu0 f151666a;

            public b() {
                vu0 error = vu0.INVALID_MEDIATION_ADAPTER_VERSION;
                Intrinsics.m151744j(error, "error");
                this.f151666a = error;
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final vu0 m135570a() {
                return this.f151666a;
            }

            public final boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && this.f151666a == ((b) obj).f151666a;
            }

            public final int hashCode() {
                return this.f151666a.hashCode();
            }

            @NotNull
            public final String toString() {
                return "InvalidIntegration(error=" + this.f151666a + ")";
            }
        }

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.du$a$c */
        /* JADX INFO: loaded from: classes2.dex */
        public static final class c implements a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final c f151667a = new c();

            private c() {
            }
        }
    }

    public C21502du(@NotNull String name, @Nullable String str, boolean z2, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull a adapterStatus, @Nullable ArrayList arrayList) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(adapterStatus, "adapterStatus");
        this.f151657a = name;
        this.f151658b = str;
        this.f151659c = z2;
        this.f151660d = str2;
        this.f151661e = str3;
        this.f151662f = str4;
        this.f151663g = adapterStatus;
        this.f151664h = arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final a m135564a() {
        return this.f151663g;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m135565b() {
        return this.f151660d;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m135566c() {
        return this.f151661e;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m135567d() {
        return this.f151658b;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m135568e() {
        return this.f151657a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21502du)) {
            return false;
        }
        C21502du c21502du = (C21502du) obj;
        return Intrinsics.m151739e(this.f151657a, c21502du.f151657a) && Intrinsics.m151739e(this.f151658b, c21502du.f151658b) && this.f151659c == c21502du.f151659c && Intrinsics.m151739e(this.f151660d, c21502du.f151660d) && Intrinsics.m151739e(this.f151661e, c21502du.f151661e) && Intrinsics.m151739e(this.f151662f, c21502du.f151662f) && Intrinsics.m151739e(this.f151663g, c21502du.f151663g) && Intrinsics.m151739e(this.f151664h, c21502du.f151664h);
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final String m135569f() {
        return this.f151662f;
    }

    public final int hashCode() {
        int iHashCode = this.f151657a.hashCode() * 31;
        String str = this.f151658b;
        int iM140254a = C22357r6.m140254a(this.f151659c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.f151660d;
        int iHashCode2 = (iM140254a + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f151661e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f151662f;
        int iHashCode4 = (this.f151663g.hashCode() + ((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31;
        List<String> list = this.f151664h;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelAdapterData(name=" + this.f151657a + ", logoUrl=" + this.f151658b + ", adapterIntegrationStatus=" + this.f151659c + ", adapterVersion=" + this.f151660d + ", latestAdapterVersion=" + this.f151661e + ", sdkVersion=" + this.f151662f + ", adapterStatus=" + this.f151663g + ", formats=" + this.f151664h + ")";
    }
}
