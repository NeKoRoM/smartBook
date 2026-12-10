package spay.sdk;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0245y;

/* JADX INFO: renamed from: spay.sdk.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C27904a {

    /* JADX INFO: renamed from: a */
    @SerializedName("version")
    @Nullable
    private final String f194706a;

    /* JADX INFO: renamed from: b */
    @SerializedName("localization")
    @Nullable
    private final c f194707b;

    /* JADX INFO: renamed from: c */
    @SerializedName("schemas")
    @Nullable
    private final d f194708c;

    /* JADX INFO: renamed from: d */
    @SerializedName("apiKey")
    @Nullable
    private final ArrayList<String> f194709d;

    /* JADX INFO: renamed from: e */
    @SerializedName("featuresToggle")
    @Nullable
    private final ArrayList<a> f194710e;

    /* JADX INFO: renamed from: f */
    @SerializedName("images")
    @Nullable
    private final b f194711f;

    /* JADX INFO: renamed from: spay.sdk.a$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        @SerializedName("name")
        @Nullable
        private final String f194712a;

        /* JADX INFO: renamed from: b */
        @SerializedName("value")
        @Nullable
        private final Boolean f194713b;

        @Nullable
        /* JADX INFO: renamed from: a */
        public final String m167466a() {
            return this.f194712a;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final Boolean m167467b() {
            return this.f194713b;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f194712a, aVar.f194712a) && Intrinsics.m151739e(this.f194713b, aVar.f194713b);
        }

        public final int hashCode() {
            String str = this.f194712a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Boolean bool = this.f194713b;
            return iHashCode + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            return "FeatureToggle(name=" + this.f194712a + ", value=" + this.f194713b + ')';
        }
    }

    /* JADX INFO: renamed from: spay.sdk.a$b */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        @SerializedName("logoIcon")
        @Nullable
        private final String f194714a;

        /* JADX INFO: renamed from: b */
        @SerializedName("logoClear")
        @Nullable
        private final String f194715b;

        @Nullable
        /* JADX INFO: renamed from: a */
        public final String m167468a() {
            return this.f194715b;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final String m167469b() {
            return this.f194714a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m151739e(this.f194714a, bVar.f194714a) && Intrinsics.m151739e(this.f194715b, bVar.f194715b);
        }

        public final int hashCode() {
            String str = this.f194714a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f194715b;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("Images(logoIcon=");
            sb.append(this.f194714a);
            sb.append(", logoClear=");
            return C0245y.m153a(sb, this.f194715b, ')');
        }
    }

    /* JADX INFO: renamed from: spay.sdk.a$c */
    /* JADX INFO: loaded from: classes.dex */
    public static final class c {

        /* JADX INFO: renamed from: a */
        @SerializedName("bankApp")
        @Nullable
        private final String f194716a;

        /* JADX INFO: renamed from: b */
        @SerializedName("bankAppLoading")
        @Nullable
        private final String f194717b;

        /* JADX INFO: renamed from: c */
        @SerializedName("payLoading")
        @Nullable
        private final String f194718c;

        @Nullable
        /* JADX INFO: renamed from: a */
        public final String m167470a() {
            return this.f194717b;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final String m167471b() {
            return this.f194718c;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.m151739e(this.f194716a, cVar.f194716a) && Intrinsics.m151739e(this.f194717b, cVar.f194717b) && Intrinsics.m151739e(this.f194718c, cVar.f194718c);
        }

        public final int hashCode() {
            String str = this.f194716a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f194717b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f194718c;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("Localization(bankApp=");
            sb.append(this.f194716a);
            sb.append(", bankAppLoading=");
            sb.append(this.f194717b);
            sb.append(", payLoading=");
            return C0245y.m153a(sb, this.f194718c, ')');
        }
    }

    /* JADX INFO: renamed from: spay.sdk.a$d */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class d {

        /* JADX INFO: renamed from: a */
        @SerializedName("bankAppAuthUri")
        @Nullable
        private final String f194719a;

        /* JADX INFO: renamed from: b */
        @SerializedName("dynatraceBeaconUri")
        @Nullable
        private final String f194720b;

        /* JADX INFO: renamed from: c */
        @SerializedName("dynatraceApplicationId")
        @Nullable
        private final String f194721c;

        @Nullable
        /* JADX INFO: renamed from: a */
        public final String m167472a() {
            return this.f194719a;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final String m167473b() {
            return this.f194721c;
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final String m167474c() {
            return this.f194720b;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.m151739e(this.f194719a, dVar.f194719a) && Intrinsics.m151739e(this.f194720b, dVar.f194720b) && Intrinsics.m151739e(this.f194721c, dVar.f194721c);
        }

        public final int hashCode() {
            String str = this.f194719a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f194720b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f194721c;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("Schemas(bankAppAuthUri=");
            sb.append(this.f194719a);
            sb.append(", dynatraceBeaconUri=");
            sb.append(this.f194720b);
            sb.append(", dynatraceApplicationId=");
            return C0245y.m153a(sb, this.f194721c, ')');
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final ArrayList<a> m167461a() {
        return this.f194710e;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final b m167462b() {
        return this.f194711f;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final c m167463c() {
        return this.f194707b;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final d m167464d() {
        return this.f194708c;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final String m167465e() {
        return this.f194706a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27904a)) {
            return false;
        }
        C27904a c27904a = (C27904a) obj;
        return Intrinsics.m151739e(this.f194706a, c27904a.f194706a) && Intrinsics.m151739e(this.f194707b, c27904a.f194707b) && Intrinsics.m151739e(this.f194708c, c27904a.f194708c) && Intrinsics.m151739e(this.f194709d, c27904a.f194709d) && Intrinsics.m151739e(this.f194710e, c27904a.f194710e) && Intrinsics.m151739e(this.f194711f, c27904a.f194711f);
    }

    public final int hashCode() {
        String str = this.f194706a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        c cVar = this.f194707b;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        d dVar = this.f194708c;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        ArrayList<String> arrayList = this.f194709d;
        int iHashCode4 = (iHashCode3 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<a> arrayList2 = this.f194710e;
        int iHashCode5 = (iHashCode4 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        b bVar = this.f194711f;
        return iHashCode5 + (bVar != null ? bVar.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "SPaySdkConfig(version=" + this.f194706a + ", localization=" + this.f194707b + ", schemas=" + this.f194708c + ", apiKey=" + this.f194709d + ", featuresToggle=" + this.f194710e + ", images=" + this.f194711f + ')';
    }
}
