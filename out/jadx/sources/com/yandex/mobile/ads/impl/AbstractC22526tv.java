package com.yandex.mobile.ads.impl;

import androidx.compose.animation.AbstractC0536a;
import java.util.List;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tv */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC22526tv {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tv$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class a extends AbstractC22526tv {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f158957a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f158958b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final String f158959c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String name, @NotNull String format, @NotNull String id) {
            super(0);
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(format, "format");
            Intrinsics.m151744j(id, "id");
            this.f158957a = name;
            this.f158958b = format;
            this.f158959c = id;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m141197a() {
            return this.f158958b;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final String m141198b() {
            return this.f158959c;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final String m141199c() {
            return this.f158957a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f158957a, aVar.f158957a) && Intrinsics.m151739e(this.f158958b, aVar.f158958b) && Intrinsics.m151739e(this.f158959c, aVar.f158959c);
        }

        public final int hashCode() {
            return this.f158959c.hashCode() + C22159o3.m139341a(this.f158958b, this.f158957a.hashCode() * 31, 31);
        }

        @NotNull
        public final String toString() {
            return "AdUnit(name=" + this.f158957a + ", format=" + this.f158958b + ", id=" + this.f158959c + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tv$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b extends AbstractC22526tv {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final b f158960a = new b();

        private b() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tv$c */
    public static final class c extends AbstractC22526tv {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f158961a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final a f158962b;

        /* JADX WARN: Enum visitor error
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 com.yandex.mobile.ads.impl.tv$c$a[], still in use, count: 1, list:
          (r1v1 com.yandex.mobile.ads.impl.tv$c$a[]) from 0x000f: INVOKE (r1v1 com.yandex.mobile.ads.impl.tv$c$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tv$c$a */
        /* JADX INFO: loaded from: classes12.dex */
        public static final class a {
            TEST_MODE;

            static {
                EnumEntriesKt.m151454a(aVarArr);
            }

            private a() {
                super("TEST_MODE", 0);
            }

            public static a valueOf(String str) {
                return (a) Enum.valueOf(a.class, str);
            }

            public static a[] values() {
                return (a[]) f158964c.clone();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c() {
            super(0);
            a actionType = a.TEST_MODE;
            Intrinsics.m151744j("Enable Test mode", "text");
            Intrinsics.m151744j(actionType, "actionType");
            this.f158961a = "Enable Test mode";
            this.f158962b = actionType;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m141200a() {
            return this.f158962b;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final String m141201b() {
            return this.f158961a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.m151739e(this.f158961a, cVar.f158961a) && this.f158962b == cVar.f158962b;
        }

        public final int hashCode() {
            return this.f158962b.hashCode() + (this.f158961a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "Button(text=" + this.f158961a + ", actionType=" + this.f158962b + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tv$d */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class d extends AbstractC22526tv {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final d f158965a = new d();

        private d() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tv$e */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class e extends AbstractC22526tv {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f158966a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull String text) {
            super(0);
            Intrinsics.m151744j(text, "text");
            this.f158966a = text;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m141202a() {
            return this.f158966a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.m151739e(this.f158966a, ((e) obj).f158966a);
        }

        public final int hashCode() {
            return this.f158966a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Header(text=" + this.f158966a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tv$f */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class f extends AbstractC22526tv {

        /* JADX INFO: renamed from: a */
        @Nullable
        private final String f158967a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private final C22147nv f158968b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private final C22021lu f158969c;

        public /* synthetic */ f(String str, C22147nv c22147nv) {
            this(str, c22147nv, null);
        }

        public f(@Nullable String str, @Nullable C22147nv c22147nv, @Nullable C22021lu c22021lu) {
            super(0);
            this.f158967a = str;
            this.f158968b = c22147nv;
            this.f158969c = c22021lu;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public f(@NotNull String title, @NotNull String text) {
            this(title, new C22147nv(text, 0, null, 0, 14));
            Intrinsics.m151744j(title, "title");
            Intrinsics.m151744j(text, "text");
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final String m141203a() {
            return this.f158967a;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final C22147nv m141204b() {
            return this.f158968b;
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final C22021lu m141205c() {
            return this.f158969c;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.m151739e(this.f158967a, fVar.f158967a) && Intrinsics.m151739e(this.f158968b, fVar.f158968b) && Intrinsics.m151739e(this.f158969c, fVar.f158969c);
        }

        public final int hashCode() {
            String str = this.f158967a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            C22147nv c22147nv = this.f158968b;
            int iHashCode2 = (iHashCode + (c22147nv == null ? 0 : c22147nv.hashCode())) * 31;
            C22021lu c22021lu = this.f158969c;
            return iHashCode2 + (c22021lu != null ? c22021lu.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            return "KeyValue(title=" + this.f158967a + ", subtitle=" + this.f158968b + ", text=" + this.f158969c + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tv$g */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class g extends AbstractC22526tv {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f158970a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private final String f158971b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private final C22147nv f158972c;

        /* JADX INFO: renamed from: d */
        @NotNull
        private final C22021lu f158973d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private final String f158974e;

        /* JADX INFO: renamed from: f */
        @Nullable
        private final String f158975f;

        /* JADX INFO: renamed from: g */
        @Nullable
        private final String f158976g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private final List<C21372bv> f158977h;

        /* JADX INFO: renamed from: i */
        @Nullable
        private final List<C22716wv> f158978i;

        /* JADX INFO: renamed from: j */
        @NotNull
        private final EnumC21569eu f158979j;

        /* JADX INFO: renamed from: k */
        @Nullable
        private final String f158980k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull String name, @Nullable String str, @Nullable C22147nv c22147nv, @NotNull C22021lu infoSecond, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<C21372bv> list, @Nullable List<C22716wv> list2, @NotNull EnumC21569eu type, @Nullable String str5) {
            super(0);
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(infoSecond, "infoSecond");
            Intrinsics.m151744j(type, "type");
            this.f158970a = name;
            this.f158971b = str;
            this.f158972c = c22147nv;
            this.f158973d = infoSecond;
            this.f158974e = str2;
            this.f158975f = str3;
            this.f158976g = str4;
            this.f158977h = list;
            this.f158978i = list2;
            this.f158979j = type;
            this.f158980k = str5;
        }

        public /* synthetic */ g(String str, String str2, C22147nv c22147nv, C22021lu c22021lu, String str3, String str4, String str5, List list, List list2, EnumC21569eu enumC21569eu, String str6, int i3) {
            this(str, str2, c22147nv, c22021lu, str3, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? null : list, (i3 & 256) != 0 ? null : list2, (i3 & 512) != 0 ? EnumC21569eu.f152128e : enumC21569eu, (i3 & 1024) != 0 ? null : str6);
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final String m141206a() {
            return this.f158975f;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final List<C22716wv> m141207b() {
            return this.f158978i;
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final C22147nv m141208c() {
            return this.f158972c;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final C22021lu m141209d() {
            return this.f158973d;
        }

        @Nullable
        /* JADX INFO: renamed from: e */
        public final String m141210e() {
            return this.f158971b;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Intrinsics.m151739e(this.f158970a, gVar.f158970a) && Intrinsics.m151739e(this.f158971b, gVar.f158971b) && Intrinsics.m151739e(this.f158972c, gVar.f158972c) && Intrinsics.m151739e(this.f158973d, gVar.f158973d) && Intrinsics.m151739e(this.f158974e, gVar.f158974e) && Intrinsics.m151739e(this.f158975f, gVar.f158975f) && Intrinsics.m151739e(this.f158976g, gVar.f158976g) && Intrinsics.m151739e(this.f158977h, gVar.f158977h) && Intrinsics.m151739e(this.f158978i, gVar.f158978i) && this.f158979j == gVar.f158979j && Intrinsics.m151739e(this.f158980k, gVar.f158980k);
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final String m141211f() {
            return this.f158970a;
        }

        @Nullable
        /* JADX INFO: renamed from: g */
        public final String m141212g() {
            return this.f158976g;
        }

        @Nullable
        /* JADX INFO: renamed from: h */
        public final List<C21372bv> m141213h() {
            return this.f158977h;
        }

        public final int hashCode() {
            int iHashCode = this.f158970a.hashCode() * 31;
            String str = this.f158971b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            C22147nv c22147nv = this.f158972c;
            int iHashCode3 = (this.f158973d.hashCode() + ((iHashCode2 + (c22147nv == null ? 0 : c22147nv.hashCode())) * 31)) * 31;
            String str2 = this.f158974e;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f158975f;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f158976g;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            List<C21372bv> list = this.f158977h;
            int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
            List<C22716wv> list2 = this.f158978i;
            int iHashCode8 = (this.f158979j.hashCode() + ((iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31)) * 31;
            String str5 = this.f158980k;
            return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        /* JADX INFO: renamed from: i */
        public final EnumC21569eu m141214i() {
            return this.f158979j;
        }

        @Nullable
        /* JADX INFO: renamed from: j */
        public final String m141215j() {
            return this.f158974e;
        }

        @NotNull
        public final String toString() {
            return "MediationAdapter(name=" + this.f158970a + ", logoUrl=" + this.f158971b + ", infoFirst=" + this.f158972c + ", infoSecond=" + this.f158973d + ", waringMessage=" + this.f158974e + ", adUnitId=" + this.f158975f + ", networkAdUnitIdName=" + this.f158976g + ", parameters=" + this.f158977h + ", cpmFloors=" + this.f158978i + ", type=" + this.f158979j + ", sdk=" + this.f158980k + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tv$h */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class h extends AbstractC22526tv {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f158981a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final a f158982b;

        /* JADX INFO: renamed from: c */
        private final boolean f158983c;

        /* JADX WARN: Enum visitor error
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 com.yandex.mobile.ads.impl.tv$h$a[], still in use, count: 1, list:
          (r1v1 com.yandex.mobile.ads.impl.tv$h$a[]) from 0x000f: INVOKE (r1v1 com.yandex.mobile.ads.impl.tv$h$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tv$h$a */
        /* JADX INFO: loaded from: classes11.dex */
        public static final class a {
            DEBUG_ERROR_INDICATOR;

            static {
                EnumEntriesKt.m151454a(aVarArr);
            }

            private a() {
                super("DEBUG_ERROR_INDICATOR", 0);
            }

            public static a valueOf(String str) {
                return (a) Enum.valueOf(a.class, str);
            }

            public static a[] values() {
                return (a[]) f158985c.clone();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z2) {
            super(0);
            a switchType = a.DEBUG_ERROR_INDICATOR;
            Intrinsics.m151744j("Debug Error Indicator", "text");
            Intrinsics.m151744j(switchType, "switchType");
            this.f158981a = "Debug Error Indicator";
            this.f158982b = switchType;
            this.f158983c = z2;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m141216a() {
            return this.f158983c;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22526tv
        /* JADX INFO: renamed from: a */
        public final boolean mo141196a(@Nullable Object obj) {
            if (obj instanceof h) {
                h hVar = (h) obj;
                if (Intrinsics.m151739e(this.f158981a, hVar.f158981a) && this.f158982b == hVar.f158982b) {
                    return true;
                }
            }
            return false;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m141217b() {
            return this.f158982b;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final String m141218c() {
            return this.f158981a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Intrinsics.m151739e(this.f158981a, hVar.f158981a) && this.f158982b == hVar.f158982b && this.f158983c == hVar.f158983c;
        }

        public final int hashCode() {
            return AbstractC0536a.m3176a(this.f158983c) + ((this.f158982b.hashCode() + (this.f158981a.hashCode() * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            return "Switch(text=" + this.f158981a + ", switchType=" + this.f158982b + ", initialState=" + this.f158983c + ")";
        }
    }

    private AbstractC22526tv() {
    }

    public /* synthetic */ AbstractC22526tv(int i3) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public boolean mo141196a(@Nullable Object obj) {
        return equals(obj);
    }
}
