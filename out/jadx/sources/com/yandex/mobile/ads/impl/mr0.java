package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class mr0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f155663a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f155664b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final EnumC22087b f155665c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f155666d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final String f155667e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final Float f155668f;

    /* JADX INFO: renamed from: g */
    private final int f155669g;

    /* JADX INFO: renamed from: h */
    private final int f155670h;

    /* JADX INFO: renamed from: i */
    private final int f155671i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private final String f155672j;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mr0$a */
    /* JADX INFO: loaded from: classes11.dex */
    @SourceDebugExtension
    public static final class C22086a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f155673a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private String f155674b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private EnumC22087b f155675c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private String f155676d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private String f155677e;

        /* JADX INFO: renamed from: f */
        @Nullable
        private Float f155678f;

        /* JADX INFO: renamed from: g */
        private int f155679g;

        /* JADX INFO: renamed from: h */
        private int f155680h;

        /* JADX INFO: renamed from: i */
        private int f155681i;

        /* JADX INFO: renamed from: j */
        @Nullable
        private String f155682j;

        public C22086a(@NotNull String uri) {
            Intrinsics.m151744j(uri, "uri");
            this.f155673a = uri;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22086a m138950a(@Nullable String str) {
            this.f155682j = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final mr0 m138951a() {
            return new mr0(this.f155673a, this.f155674b, this.f155675c, this.f155676d, this.f155677e, this.f155678f, this.f155679g, this.f155680h, this.f155681i, this.f155682j);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C22086a m138952b(@Nullable String str) {
            Integer numN;
            if (str != null && (numN = StringsKt.m157950n(str)) != null) {
                this.f155681i = numN.intValue();
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C22086a m138953c(@Nullable String str) {
            this.f155677e = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final C22086a m138954d(@Nullable String str) {
            for (EnumC22087b enumC22087b : EnumC22087b.values()) {
                if (Intrinsics.m151739e(enumC22087b.m138960a(), str)) {
                    this.f155675c = enumC22087b;
                    return this;
                }
            }
            enumC22087b = null;
            this.f155675c = enumC22087b;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final C22086a m138955e(@Nullable String str) {
            Integer numN;
            if (str != null && (numN = StringsKt.m157950n(str)) != null) {
                this.f155679g = numN.intValue();
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final C22086a m138956f(@Nullable String str) {
            this.f155674b = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final C22086a m138957g(@Nullable String str) {
            this.f155676d = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final C22086a m138958h(@Nullable String str) {
            this.f155678f = str != null ? StringsKt.m157948l(str) : null;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: i */
        public final C22086a m138959i(@Nullable String str) {
            Integer numN;
            if (str != null && (numN = StringsKt.m157950n(str)) != null) {
                this.f155680h = numN.intValue();
            }
            return this;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 com.yandex.mobile.ads.impl.mr0$b[], still in use, count: 1, list:
      (r2v3 com.yandex.mobile.ads.impl.mr0$b[]) from 0x001d: INVOKE (r2v3 com.yandex.mobile.ads.impl.mr0$b[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mr0$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class EnumC22087b {
        /* JADX INFO: Fake field, exist only in values array */
        EF7("streaming"),
        /* JADX INFO: Fake field, exist only in values array */
        EF17("progressive");


        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f155684b;

        static {
            EnumEntriesKt.m151454a(enumC22087bArr);
        }

        private EnumC22087b(String str) {
            super(str, i);
            this.f155684b = str;
        }

        public static EnumC22087b valueOf(String str) {
            return (EnumC22087b) Enum.valueOf(EnumC22087b.class, str);
        }

        public static EnumC22087b[] values() {
            return (EnumC22087b[]) f155683c.clone();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m138960a() {
            return this.f155684b;
        }
    }

    public mr0(@NotNull String uri, @Nullable String str, @Nullable EnumC22087b enumC22087b, @Nullable String str2, @Nullable String str3, @Nullable Float f3, int i3, int i4, int i5, @Nullable String str4) {
        Intrinsics.m151744j(uri, "uri");
        this.f155663a = uri;
        this.f155664b = str;
        this.f155665c = enumC22087b;
        this.f155666d = str2;
        this.f155667e = str3;
        this.f155668f = f3;
        this.f155669g = i3;
        this.f155670h = i4;
        this.f155671i = i5;
        this.f155672j = str4;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m138942a() {
        return this.f155672j;
    }

    /* JADX INFO: renamed from: b */
    public final int m138943b() {
        return this.f155671i;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m138944c() {
        return this.f155667e;
    }

    /* JADX INFO: renamed from: d */
    public final int m138945d() {
        return this.f155669g;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final String m138946e() {
        return this.f155666d;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mr0)) {
            return false;
        }
        mr0 mr0Var = (mr0) obj;
        return Intrinsics.m151739e(this.f155663a, mr0Var.f155663a) && Intrinsics.m151739e(this.f155664b, mr0Var.f155664b) && this.f155665c == mr0Var.f155665c && Intrinsics.m151739e(this.f155666d, mr0Var.f155666d) && Intrinsics.m151739e(this.f155667e, mr0Var.f155667e) && Intrinsics.m151739e(this.f155668f, mr0Var.f155668f) && this.f155669g == mr0Var.f155669g && this.f155670h == mr0Var.f155670h && this.f155671i == mr0Var.f155671i && Intrinsics.m151739e(this.f155672j, mr0Var.f155672j);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final String m138947f() {
        return this.f155663a;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final Float m138948g() {
        return this.f155668f;
    }

    /* JADX INFO: renamed from: h */
    public final int m138949h() {
        return this.f155670h;
    }

    public final int hashCode() {
        int iHashCode = this.f155663a.hashCode() * 31;
        String str = this.f155664b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        EnumC22087b enumC22087b = this.f155665c;
        int iHashCode3 = (iHashCode2 + (enumC22087b == null ? 0 : enumC22087b.hashCode())) * 31;
        String str2 = this.f155666d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f155667e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f3 = this.f155668f;
        int iM137827a = jr1.m137827a(this.f155671i, jr1.m137827a(this.f155670h, jr1.m137827a(this.f155669g, (iHashCode5 + (f3 == null ? 0 : f3.hashCode())) * 31, 31), 31), 31);
        String str4 = this.f155672j;
        return iM137827a + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "MediaFile(uri=" + this.f155663a + ", id=" + this.f155664b + ", deliveryMethod=" + this.f155665c + ", mimeType=" + this.f155666d + ", codec=" + this.f155667e + ", vmafMetric=" + this.f155668f + ", height=" + this.f155669g + ", width=" + this.f155670h + ", bitrate=" + this.f155671i + ", apiFramework=" + this.f155672j + ")";
    }
}
