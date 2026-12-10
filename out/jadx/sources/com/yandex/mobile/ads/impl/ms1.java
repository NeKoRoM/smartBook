package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public interface ms1 {

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v3 com.yandex.mobile.ads.impl.ms1$a[], still in use, count: 1, list:
      (r6v3 com.yandex.mobile.ads.impl.ms1$a[]) from 0x003b: INVOKE (r6v3 com.yandex.mobile.ads.impl.ms1$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ms1$a */
    public static final class EnumC22089a {
        f155691c("fixed"),
        f155692d("flexible"),
        /* JADX INFO: Fake field, exist only in values array */
        EF2("screen"),
        f155693e("sticky");


        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f155695b;

        static {
            EnumEntriesKt.m151454a(enumC22089aArr);
        }

        private EnumC22089a(String str) {
            super(str, i);
            this.f155695b = str;
        }

        public static EnumC22089a valueOf(String str) {
            return (EnumC22089a) Enum.valueOf(EnumC22089a.class, str);
        }

        public static EnumC22089a[] values() {
            return (EnumC22089a[]) f155694f.clone();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m138969a() {
            return this.f155695b;
        }
    }

    /* JADX INFO: renamed from: a */
    int mo138964a(@NotNull Context context);

    @NotNull
    /* JADX INFO: renamed from: a */
    EnumC22089a mo138965a();

    /* JADX INFO: renamed from: b */
    int mo138966b(@NotNull Context context);

    /* JADX INFO: renamed from: c */
    int mo138967c(@NotNull Context context);

    /* JADX INFO: renamed from: d */
    int mo138968d(@NotNull Context context);

    int getHeight();

    int getWidth();
}
