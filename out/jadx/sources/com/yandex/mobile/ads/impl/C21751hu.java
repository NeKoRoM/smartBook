package com.yandex.mobile.ads.impl;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hu */
/* JADX INFO: loaded from: classes12.dex */
public final class C21751hu {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f153319a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f153320b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final a f153321c;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 com.yandex.mobile.ads.impl.hu$a[], still in use, count: 1, list:
      (r2v3 com.yandex.mobile.ads.impl.hu$a[]) from 0x001f: INVOKE (r2v3 com.yandex.mobile.ads.impl.hu$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hu$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class a {
        /* JADX INFO: Fake field, exist only in values array */
        EF0("error"),
        f153322c(PglCryptUtils.KEY_MESSAGE);


        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f153324b;

        static {
            EnumEntriesKt.m151454a(aVarArr);
        }

        private a(String str) {
            super(str, i);
            this.f153324b = str;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f153323d.clone();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m137091a() {
            return this.f153324b;
        }
    }

    public C21751hu(@Nullable String str, @Nullable String str2, @NotNull a type) {
        Intrinsics.m151744j(type, "type");
        this.f153319a = str;
        this.f153320b = str2;
        this.f153321c = type;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21751hu)) {
            return false;
        }
        C21751hu c21751hu = (C21751hu) obj;
        return Intrinsics.m151739e(this.f153319a, c21751hu.f153319a) && Intrinsics.m151739e(this.f153320b, c21751hu.f153320b) && this.f153321c == c21751hu.f153321c;
    }

    public final int hashCode() {
        String str = this.f153319a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f153320b;
        return this.f153321c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelAlertData(title=" + this.f153319a + ", message=" + this.f153320b + ", type=" + this.f153321c + ")";
    }
}
