package com.yandex.mobile.ads.impl;

import android.location.Location;
import com.json.mediationsdk.metadata.C13781a;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C22422s6 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f158202a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f158203b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f158204c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f158205d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final List<String> f158206e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final Location f158207f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final Map<String, String> f158208g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private final String f158209h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private final String f158210i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private final bk1 f158211j;

    /* JADX INFO: renamed from: k */
    private final boolean f158212k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private final String f158213l;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s6$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f158214a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private String f158215b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private String f158216c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private Location f158217d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private String f158218e;

        /* JADX INFO: renamed from: f */
        @Nullable
        private List<String> f158219f;

        /* JADX INFO: renamed from: g */
        @Nullable
        private Map<String, String> f158220g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private String f158221h;

        /* JADX INFO: renamed from: i */
        @Nullable
        private String f158222i;

        /* JADX INFO: renamed from: j */
        @Nullable
        private bk1 f158223j;

        /* JADX INFO: renamed from: k */
        private boolean f158224k;

        public a(@NotNull String adUnitId) {
            Intrinsics.m151744j(adUnitId, "adUnitId");
            this.f158214a = adUnitId;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m140635a(@Nullable Location location) {
            this.f158217d = location;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m140636a(@Nullable bk1 bk1Var) {
            this.f158223j = bk1Var;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m140637a(@Nullable String str) {
            this.f158215b = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m140638a(@Nullable List<String> list) {
            this.f158219f = list;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m140639a(@Nullable Map<String, String> map) {
            this.f158220g = map;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m140640a(boolean z2) {
            this.f158224k = z2;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22422s6 m140641a() {
            return new C22422s6(this.f158214a, this.f158215b, this.f158216c, this.f158218e, this.f158219f, this.f158217d, this.f158220g, this.f158221h, this.f158222i, this.f158223j, this.f158224k, null);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m140642b() {
            this.f158222i = null;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m140643b(@Nullable String str) {
            this.f158218e = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final a m140644c(@Nullable String str) {
            this.f158216c = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final a m140645d(@Nullable String str) {
            this.f158221h = str;
            return this;
        }
    }

    public C22422s6(@NotNull String adUnitId, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<String> list, @Nullable Location location, @Nullable Map<String, String> map, @Nullable String str4, @Nullable String str5, @Nullable bk1 bk1Var, boolean z2, @Nullable String str6) {
        Intrinsics.m151744j(adUnitId, "adUnitId");
        this.f158202a = adUnitId;
        this.f158203b = str;
        this.f158204c = str2;
        this.f158205d = str3;
        this.f158206e = list;
        this.f158207f = location;
        this.f158208g = map;
        this.f158209h = str4;
        this.f158210i = str5;
        this.f158211j = bk1Var;
        this.f158212k = z2;
        this.f158213l = str6;
    }

    /* JADX INFO: renamed from: a */
    public static C22422s6 m140622a(C22422s6 c22422s6, Map map, String str, int i3) {
        String adUnitId = c22422s6.f158202a;
        String str2 = c22422s6.f158203b;
        String str3 = c22422s6.f158204c;
        String str4 = c22422s6.f158205d;
        List<String> list = c22422s6.f158206e;
        Location location = c22422s6.f158207f;
        Map map2 = (i3 & 64) != 0 ? c22422s6.f158208g : map;
        String str5 = c22422s6.f158209h;
        String str6 = c22422s6.f158210i;
        bk1 bk1Var = c22422s6.f158211j;
        boolean z2 = c22422s6.f158212k;
        String str7 = (i3 & C13781a.f101803n) != 0 ? c22422s6.f158213l : str;
        Intrinsics.m151744j(adUnitId, "adUnitId");
        return new C22422s6(adUnitId, str2, str3, str4, list, location, map2, str5, str6, bk1Var, z2, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m140623a() {
        return this.f158202a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m140624b() {
        return this.f158203b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m140625c() {
        return this.f158205d;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final List<String> m140626d() {
        return this.f158206e;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final String m140627e() {
        return this.f158204c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22422s6)) {
            return false;
        }
        C22422s6 c22422s6 = (C22422s6) obj;
        return Intrinsics.m151739e(this.f158202a, c22422s6.f158202a) && Intrinsics.m151739e(this.f158203b, c22422s6.f158203b) && Intrinsics.m151739e(this.f158204c, c22422s6.f158204c) && Intrinsics.m151739e(this.f158205d, c22422s6.f158205d) && Intrinsics.m151739e(this.f158206e, c22422s6.f158206e) && Intrinsics.m151739e(this.f158207f, c22422s6.f158207f) && Intrinsics.m151739e(this.f158208g, c22422s6.f158208g) && Intrinsics.m151739e(this.f158209h, c22422s6.f158209h) && Intrinsics.m151739e(this.f158210i, c22422s6.f158210i) && this.f158211j == c22422s6.f158211j && this.f158212k == c22422s6.f158212k && Intrinsics.m151739e(this.f158213l, c22422s6.f158213l);
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final Location m140628f() {
        return this.f158207f;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final String m140629g() {
        return this.f158209h;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public final Map<String, String> m140630h() {
        return this.f158208g;
    }

    public final int hashCode() {
        int iHashCode = this.f158202a.hashCode() * 31;
        String str = this.f158203b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f158204c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f158205d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.f158206e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Location location = this.f158207f;
        int iHashCode6 = (iHashCode5 + (location == null ? 0 : location.hashCode())) * 31;
        Map<String, String> map = this.f158208g;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        String str4 = this.f158209h;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f158210i;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        bk1 bk1Var = this.f158211j;
        int iM140254a = C22357r6.m140254a(this.f158212k, (iHashCode9 + (bk1Var == null ? 0 : bk1Var.hashCode())) * 31, 31);
        String str6 = this.f158213l;
        return iM140254a + (str6 != null ? str6.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final bk1 m140631i() {
        return this.f158211j;
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public final String m140632j() {
        return this.f158213l;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public final String m140633k() {
        return this.f158210i;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m140634l() {
        return this.f158212k;
    }

    @NotNull
    public final String toString() {
        return "AdRequestData(adUnitId=" + this.f158202a + ", age=" + this.f158203b + ", gender=" + this.f158204c + ", contextQuery=" + this.f158205d + ", contextTags=" + this.f158206e + ", location=" + this.f158207f + ", parameters=" + this.f158208g + ", openBiddingData=" + this.f158209h + ", readyResponse=" + this.f158210i + ", preferredTheme=" + this.f158211j + ", shouldLoadImagesAutomatically=" + this.f158212k + ", preloadType=" + this.f158213l + ")";
    }
}
