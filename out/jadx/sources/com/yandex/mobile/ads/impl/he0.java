package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class he0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f153178a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.he0$a */
    /* JADX INFO: loaded from: classes2.dex */
    @SourceDebugExtension
    public static final class C21728a {

        /* JADX INFO: renamed from: a */
        @Nullable
        private String f153179a;

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21728a m136972a(@Nullable String str) {
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final he0 m136973a() {
            return new he0(this.f153179a, 0);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C21728a m136974b(@Nullable String str) {
            e62.m135704a(str);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C21728a m136975c(@Nullable String str) {
            e62.m135707b(str);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final C21728a m136976d(@Nullable String str) {
            EnumC21729b enumC21729b;
            EnumC21729b[] enumC21729bArrValues = EnumC21729b.values();
            int length = enumC21729bArrValues.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    enumC21729b = null;
                    break;
                }
                enumC21729b = enumC21729bArrValues[i3];
                if (Intrinsics.m151739e(enumC21729b.m136983a(), str)) {
                    break;
                }
                i3++;
            }
            if (enumC21729b == null) {
                enumC21729b = EnumC21729b.f153180c;
            }
            if (enumC21729b == EnumC21729b.f153180c) {
                e62.m135707b(str);
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final C21728a m136977e(@Nullable String str) {
            e62.m135704a(str);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final C21728a m136978f(@Nullable String str) {
            this.f153179a = str;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final C21728a m136979g(@Nullable String str) {
            EnumC21730c[] enumC21730cArrValues = EnumC21730c.values();
            int length = enumC21730cArrValues.length;
            for (int i3 = 0; i3 < length && !Intrinsics.m151739e(enumC21730cArrValues[i3].m136984a(), str); i3++) {
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final void m136980h(@Nullable String str) {
        }

        @NotNull
        /* JADX INFO: renamed from: i */
        public final C21728a m136981i(@Nullable String str) {
            EnumC21731d enumC21731d;
            EnumC21731d[] enumC21731dArrValues = EnumC21731d.values();
            int length = enumC21731dArrValues.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    enumC21731d = null;
                    break;
                }
                enumC21731d = enumC21731dArrValues[i3];
                if (Intrinsics.m151739e(enumC21731d.m136985a(), str)) {
                    break;
                }
                i3++;
            }
            if (enumC21731d == null) {
                enumC21731d = EnumC21731d.f153186c;
            }
            if (enumC21731d == EnumC21731d.f153186c) {
                e62.m135707b(str);
            }
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: j */
        public final C21728a m136982j(@Nullable String str) {
            e62.m135707b(str);
            return this;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v3 com.yandex.mobile.ads.impl.he0$b[], still in use, count: 1, list:
      (r4v3 com.yandex.mobile.ads.impl.he0$b[]) from 0x002b: INVOKE (r4v3 com.yandex.mobile.ads.impl.he0$b[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.he0$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class EnumC21729b {
        /* JADX INFO: Fake field, exist only in values array */
        EF0(TtmlNode.LEFT),
        /* JADX INFO: Fake field, exist only in values array */
        EF1(TtmlNode.RIGHT),
        f153180c("leftOffset");


        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f153182b;

        static {
            EnumEntriesKt.m151454a(enumC21729bArr);
        }

        private EnumC21729b(String str) {
            super(str, i);
            this.f153182b = str;
        }

        public static EnumC21729b valueOf(String str) {
            return (EnumC21729b) Enum.valueOf(EnumC21729b.class, str);
        }

        public static EnumC21729b[] values() {
            return (EnumC21729b[]) f153181d.clone();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m136983a() {
            return this.f153182b;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v3 com.yandex.mobile.ads.impl.he0$c[], still in use, count: 1, list:
      (r4v3 com.yandex.mobile.ads.impl.he0$c[]) from 0x0029: INVOKE (r4v3 com.yandex.mobile.ads.impl.he0$c[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.he0$c */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class EnumC21730c {
        /* JADX INFO: Fake field, exist only in values array */
        EF7("StaticResource"),
        /* JADX INFO: Fake field, exist only in values array */
        EF17("IFrameResource"),
        /* JADX INFO: Fake field, exist only in values array */
        EF27("HTMLResource");


        /* JADX INFO: renamed from: c */
        @NotNull
        public static final a f153183c;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f153185b;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.he0$c$a */
        /* JADX INFO: loaded from: classes3.dex */
        @SourceDebugExtension
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(int i3) {
                this();
            }
        }

        static {
            EnumEntriesKt.m151454a(enumC21730cArr);
            f153183c = new a(0);
        }

        private EnumC21730c(String str) {
            super(str, i);
            this.f153185b = str;
        }

        public static EnumC21730c valueOf(String str) {
            return (EnumC21730c) Enum.valueOf(EnumC21730c.class, str);
        }

        public static EnumC21730c[] values() {
            return (EnumC21730c[]) f153184d.clone();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m136984a() {
            return this.f153185b;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v3 com.yandex.mobile.ads.impl.he0$d[], still in use, count: 1, list:
      (r4v3 com.yandex.mobile.ads.impl.he0$d[]) from 0x002b: INVOKE (r4v3 com.yandex.mobile.ads.impl.he0$d[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.he0$d */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class EnumC21731d {
        /* JADX INFO: Fake field, exist only in values array */
        EF0("top"),
        /* JADX INFO: Fake field, exist only in values array */
        EF1("bottom"),
        f153186c("topOffset");


        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f153188b;

        static {
            EnumEntriesKt.m151454a(enumC21731dArr);
        }

        private EnumC21731d(String str) {
            super(str, i);
            this.f153188b = str;
        }

        public static EnumC21731d valueOf(String str) {
            return (EnumC21731d) Enum.valueOf(EnumC21731d.class, str);
        }

        public static EnumC21731d[] values() {
            return (EnumC21731d[]) f153187d.clone();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m136985a() {
            return this.f153188b;
        }
    }

    private he0(String str) {
        this.f153178a = str;
    }

    public /* synthetic */ he0(String str, int i3) {
        this(str);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m136971a() {
        return this.f153178a;
    }
}
