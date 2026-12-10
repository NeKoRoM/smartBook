package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.compose.animation.AbstractC0536a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class v32 implements k82 {

    /* JADX INFO: renamed from: a */
    private final boolean f159713a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<C21625fs> f159714b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Map<String, List<String>> f159715c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final d42 f159716d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final String f159717e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final String f159718f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final String f159719g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private final String f159720h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private final String f159721i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private final z92 f159722j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private final Integer f159723k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private final String f159724l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private final rc2 f159725m;

    /* JADX INFO: renamed from: n */
    @NotNull
    private final List<f32> f159726n;

    /* JADX INFO: renamed from: o */
    @NotNull
    private final Map<String, List<String>> f159727o;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v32$a */
    @SourceDebugExtension
    public static final class C22603a {

        /* JADX INFO: renamed from: a */
        private final boolean f159728a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final w52 f159729b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private rc2 f159730c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private String f159731d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private String f159732e;

        /* JADX INFO: renamed from: f */
        @Nullable
        private String f159733f;

        /* JADX INFO: renamed from: g */
        @Nullable
        private String f159734g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private String f159735h;

        /* JADX INFO: renamed from: i */
        @Nullable
        private z92 f159736i;

        /* JADX INFO: renamed from: j */
        @Nullable
        private Integer f159737j;

        /* JADX INFO: renamed from: k */
        @Nullable
        private String f159738k;

        /* JADX INFO: renamed from: l */
        @NotNull
        private final ArrayList f159739l;

        /* JADX INFO: renamed from: m */
        @NotNull
        private final ArrayList f159740m;

        /* JADX INFO: renamed from: n */
        @NotNull
        private final LinkedHashMap f159741n;

        /* JADX INFO: renamed from: o */
        @NotNull
        private d42 f159742o;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C22603a(@NotNull Context context, boolean z2) {
            this(z2, new w52(context));
            Intrinsics.m151744j(context, "context");
        }

        private C22603a(boolean z2, w52 w52Var) {
            this.f159728a = z2;
            this.f159729b = w52Var;
            this.f159739l = new ArrayList();
            this.f159740m = new ArrayList();
            MapsKt.m151206k();
            this.f159741n = new LinkedHashMap();
            this.f159742o = new d42.C21451a().m135229a();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22603a m141889a(@NotNull d42 videoAdExtensions) {
            Intrinsics.m151744j(videoAdExtensions, "videoAdExtensions");
            this.f159742o = videoAdExtensions;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22603a m141890a(@Nullable rc2 rc2Var) {
            this.f159730c = rc2Var;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22603a m141891a(@NotNull z92 viewableImpression) {
            Intrinsics.m151744j(viewableImpression, "viewableImpression");
            this.f159736i = viewableImpression;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22603a m141892a(@Nullable ArrayList arrayList) {
            this.f159739l.addAll(arrayList);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22603a m141893a(@Nullable List list) {
            ArrayList arrayList = this.f159740m;
            if (list == null) {
                list = CollectionsKt.m151042n();
            }
            arrayList.addAll(list);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22603a m141894a(@Nullable Map<String, ? extends List<String>> map) {
            if (map == null) {
                map = MapsKt.m151206k();
            }
            for (Map.Entry<String, ? extends List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (value == null) {
                    value = CollectionsKt.m151042n();
                }
                for (String str : CollectionsKt.m151142r0(value)) {
                    LinkedHashMap linkedHashMap = this.f159741n;
                    Object arrayList = linkedHashMap.get(key);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(key, arrayList);
                    }
                    ((List) arrayList).add(str);
                }
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final v32 m141895a() {
            return new v32(this.f159728a, this.f159739l, this.f159741n, this.f159742o, this.f159731d, this.f159732e, this.f159733f, this.f159734g, this.f159735h, this.f159736i, this.f159737j, this.f159738k, this.f159730c, this.f159740m, this.f159729b.m142298a(this.f159741n, this.f159736i));
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m141896a(@Nullable Integer num) {
            this.f159737j = num;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m141897a(@NotNull String error) {
            Intrinsics.m151744j(error, "error");
            LinkedHashMap linkedHashMap = this.f159741n;
            Object arrayList = linkedHashMap.get("error");
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put("error", arrayList);
            }
            ((List) arrayList).add(error);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final void m141898b(@NotNull String impression) {
            Intrinsics.m151744j(impression, "impression");
            LinkedHashMap linkedHashMap = this.f159741n;
            Object arrayList = linkedHashMap.get("impression");
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put("impression", arrayList);
            }
            ((List) arrayList).add(impression);
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C22603a m141899c(@Nullable String str) {
            this.f159731d = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final C22603a m141900d(@Nullable String str) {
            this.f159732e = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final C22603a m141901e(@Nullable String str) {
            this.f159733f = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final C22603a m141902f(@Nullable String str) {
            this.f159738k = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final C22603a m141903g(@Nullable String str) {
            this.f159734g = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final C22603a m141904h(@Nullable String str) {
            this.f159735h = str;
            return this;
        }
    }

    public v32(boolean z2, @NotNull ArrayList creatives, @NotNull LinkedHashMap rawTrackingEvents, @NotNull d42 videoAdExtensions, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable z92 z92Var, @Nullable Integer num, @Nullable String str6, @Nullable rc2 rc2Var, @NotNull ArrayList adVerifications, @NotNull Map trackingEvents) {
        Intrinsics.m151744j(creatives, "creatives");
        Intrinsics.m151744j(rawTrackingEvents, "rawTrackingEvents");
        Intrinsics.m151744j(videoAdExtensions, "videoAdExtensions");
        Intrinsics.m151744j(adVerifications, "adVerifications");
        Intrinsics.m151744j(trackingEvents, "trackingEvents");
        this.f159713a = z2;
        this.f159714b = creatives;
        this.f159715c = rawTrackingEvents;
        this.f159716d = videoAdExtensions;
        this.f159717e = str;
        this.f159718f = str2;
        this.f159719g = str3;
        this.f159720h = str4;
        this.f159721i = str5;
        this.f159722j = z92Var;
        this.f159723k = num;
        this.f159724l = str6;
        this.f159725m = rc2Var;
        this.f159726n = adVerifications;
        this.f159727o = trackingEvents;
    }

    @Override // com.yandex.mobile.ads.impl.k82
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, List<String>> mo136078a() {
        return this.f159727o;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m141875b() {
        return this.f159717e;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m141876c() {
        return this.f159718f;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final List<f32> m141877d() {
        return this.f159726n;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final List<C21625fs> m141878e() {
        return this.f159714b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v32)) {
            return false;
        }
        v32 v32Var = (v32) obj;
        return this.f159713a == v32Var.f159713a && Intrinsics.m151739e(this.f159714b, v32Var.f159714b) && Intrinsics.m151739e(this.f159715c, v32Var.f159715c) && Intrinsics.m151739e(this.f159716d, v32Var.f159716d) && Intrinsics.m151739e(this.f159717e, v32Var.f159717e) && Intrinsics.m151739e(this.f159718f, v32Var.f159718f) && Intrinsics.m151739e(this.f159719g, v32Var.f159719g) && Intrinsics.m151739e(this.f159720h, v32Var.f159720h) && Intrinsics.m151739e(this.f159721i, v32Var.f159721i) && Intrinsics.m151739e(this.f159722j, v32Var.f159722j) && Intrinsics.m151739e(this.f159723k, v32Var.f159723k) && Intrinsics.m151739e(this.f159724l, v32Var.f159724l) && Intrinsics.m151739e(this.f159725m, v32Var.f159725m) && Intrinsics.m151739e(this.f159726n, v32Var.f159726n) && Intrinsics.m151739e(this.f159727o, v32Var.f159727o);
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final String m141879f() {
        return this.f159719g;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final String m141880g() {
        return this.f159724l;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final Map<String, List<String>> m141881h() {
        return this.f159715c;
    }

    public final int hashCode() {
        int iHashCode = (this.f159716d.hashCode() + ((this.f159715c.hashCode() + C22677w8.m142350a(this.f159714b, AbstractC0536a.m3176a(this.f159713a) * 31, 31)) * 31)) * 31;
        String str = this.f159717e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f159718f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f159719g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f159720h;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f159721i;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        z92 z92Var = this.f159722j;
        int iHashCode7 = (iHashCode6 + (z92Var == null ? 0 : z92Var.hashCode())) * 31;
        Integer num = this.f159723k;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.f159724l;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        rc2 rc2Var = this.f159725m;
        return this.f159727o.hashCode() + C22677w8.m142350a(this.f159726n, (iHashCode9 + (rc2Var != null ? rc2Var.hashCode() : 0)) * 31, 31);
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final Integer m141882i() {
        return this.f159723k;
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public final String m141883j() {
        return this.f159720h;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public final String m141884k() {
        return this.f159721i;
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public final d42 m141885l() {
        return this.f159716d;
    }

    @Nullable
    /* JADX INFO: renamed from: m */
    public final z92 m141886m() {
        return this.f159722j;
    }

    @Nullable
    /* JADX INFO: renamed from: n */
    public final rc2 m141887n() {
        return this.f159725m;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m141888o() {
        return this.f159713a;
    }

    @NotNull
    public final String toString() {
        return "VideoAd(isWrapper=" + this.f159713a + ", creatives=" + this.f159714b + ", rawTrackingEvents=" + this.f159715c + ", videoAdExtensions=" + this.f159716d + ", adSystem=" + this.f159717e + ", adTitle=" + this.f159718f + ", description=" + this.f159719g + ", survey=" + this.f159720h + ", vastAdTagUri=" + this.f159721i + ", viewableImpression=" + this.f159722j + ", sequence=" + this.f159723k + ", id=" + this.f159724l + ", wrapperConfiguration=" + this.f159725m + ", adVerifications=" + this.f159726n + ", trackingEvents=" + this.f159727o + ")";
    }
}
