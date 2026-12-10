package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fs */
/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class C21625fs implements k82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<mr0> f152515a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<he0> f152516b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<ez1> f152517c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final C21813is f152518d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final String f152519e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final ys1 f152520f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final String f152521g;

    /* JADX INFO: renamed from: h */
    private final int f152522h;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fs$a */
    /* JADX INFO: loaded from: classes10.dex */
    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final ArrayList f152523a = new ArrayList();

        /* JADX INFO: renamed from: b */
        @NotNull
        private final ArrayList f152524b = new ArrayList();

        /* JADX INFO: renamed from: c */
        @NotNull
        private final ArrayList f152525c = new ArrayList();

        /* JADX INFO: renamed from: d */
        @Nullable
        private C21813is f152526d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private String f152527e;

        /* JADX INFO: renamed from: f */
        @Nullable
        private ys1 f152528f;

        /* JADX INFO: renamed from: g */
        @Nullable
        private String f152529g;

        /* JADX INFO: renamed from: h */
        private int f152530h;

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m136450a(int i3) {
            this.f152530h = i3;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m136451a(@Nullable ys1 ys1Var) {
            this.f152528f = ys1Var;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m136452a(@Nullable String str) {
            this.f152527e = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m136453a(@Nullable List list) {
            ArrayList arrayList = this.f152524b;
            if (list == null) {
                list = CollectionsKt.m151042n();
            }
            arrayList.addAll(list);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21625fs m136454a() {
            return new C21625fs(this.f152523a, this.f152524b, this.f152525c, this.f152526d, this.f152527e, this.f152528f, this.f152529g, this.f152530h);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m136455a(@NotNull ez1 trackingEvent) {
            Intrinsics.m151744j(trackingEvent, "trackingEvent");
            this.f152525c.add(trackingEvent);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m136456a(@NotNull C21813is creativeExtensions) {
            Intrinsics.m151744j(creativeExtensions, "creativeExtensions");
            this.f152526d = creativeExtensions;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m136457b(@Nullable String str) {
            this.f152529g = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m136458b(@Nullable List list) {
            ArrayList arrayList = this.f152523a;
            if (list == null) {
                list = CollectionsKt.m151042n();
            }
            arrayList.addAll(list);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final a m136459c(@Nullable List<ez1> list) {
            ArrayList arrayList = this.f152525c;
            if (list == null) {
                list = CollectionsKt.m151042n();
            }
            arrayList.addAll(list);
            return this;
        }
    }

    public C21625fs(@NotNull ArrayList mediaFiles, @NotNull ArrayList icons, @NotNull ArrayList trackingEventsList, @Nullable C21813is c21813is, @Nullable String str, @Nullable ys1 ys1Var, @Nullable String str2, int i3) {
        Intrinsics.m151744j(mediaFiles, "mediaFiles");
        Intrinsics.m151744j(icons, "icons");
        Intrinsics.m151744j(trackingEventsList, "trackingEventsList");
        this.f152515a = mediaFiles;
        this.f152516b = icons;
        this.f152517c = trackingEventsList;
        this.f152518d = c21813is;
        this.f152519e = str;
        this.f152520f = ys1Var;
        this.f152521g = str2;
        this.f152522h = i3;
    }

    @Override // com.yandex.mobile.ads.impl.k82
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, List<String>> mo136078a() {
        List<ez1> list = this.f152517c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ez1 ez1Var : list) {
            String strM136033a = ez1Var.m136033a();
            Object arrayList = linkedHashMap.get(strM136033a);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strM136033a, arrayList);
            }
            ((List) arrayList).add(ez1Var.m136035c());
        }
        return linkedHashMap;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m136442b() {
        return this.f152519e;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final C21813is m136443c() {
        return this.f152518d;
    }

    /* JADX INFO: renamed from: d */
    public final int m136444d() {
        return this.f152522h;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final List<he0> m136445e() {
        return this.f152516b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21625fs)) {
            return false;
        }
        C21625fs c21625fs = (C21625fs) obj;
        return Intrinsics.m151739e(this.f152515a, c21625fs.f152515a) && Intrinsics.m151739e(this.f152516b, c21625fs.f152516b) && Intrinsics.m151739e(this.f152517c, c21625fs.f152517c) && Intrinsics.m151739e(this.f152518d, c21625fs.f152518d) && Intrinsics.m151739e(this.f152519e, c21625fs.f152519e) && Intrinsics.m151739e(this.f152520f, c21625fs.f152520f) && Intrinsics.m151739e(this.f152521g, c21625fs.f152521g) && this.f152522h == c21625fs.f152522h;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final String m136446f() {
        return this.f152521g;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final List<mr0> m136447g() {
        return this.f152515a;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public final ys1 m136448h() {
        return this.f152520f;
    }

    public final int hashCode() {
        int iM142350a = C22677w8.m142350a(this.f152517c, C22677w8.m142350a(this.f152516b, this.f152515a.hashCode() * 31, 31), 31);
        C21813is c21813is = this.f152518d;
        int iHashCode = (iM142350a + (c21813is == null ? 0 : c21813is.hashCode())) * 31;
        String str = this.f152519e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ys1 ys1Var = this.f152520f;
        int iHashCode3 = (iHashCode2 + (ys1Var == null ? 0 : ys1Var.hashCode())) * 31;
        String str2 = this.f152521g;
        return this.f152522h + ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final List<ez1> m136449i() {
        return this.f152517c;
    }

    @NotNull
    public final String toString() {
        return "Creative(mediaFiles=" + this.f152515a + ", icons=" + this.f152516b + ", trackingEventsList=" + this.f152517c + ", creativeExtensions=" + this.f152518d + ", clickThroughUrl=" + this.f152519e + ", skipOffset=" + this.f152520f + ", id=" + this.f152521g + ", durationMillis=" + this.f152522h + ")";
    }
}
