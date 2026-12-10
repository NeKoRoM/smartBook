package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface g12 {

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 com.yandex.mobile.ads.impl.g12$a[], still in use, count: 1, list:
      (r4v2 com.yandex.mobile.ads.impl.g12$a[]) from 0x001d: INVOKE (r4v2 com.yandex.mobile.ads.impl.g12$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g12$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class EnumC21642a {
        f152606b,
        f152607c;

        static {
            EnumEntriesKt.m151454a(enumC21642aArr);
        }

        private EnumC21642a() {
            super(str, i);
        }

        public static EnumC21642a valueOf(String str) {
            return (EnumC21642a) Enum.valueOf(EnumC21642a.class, str);
        }

        public static EnumC21642a[] values() {
            return (EnumC21642a[]) f152608d.clone();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    EnumC21642a mo136529a();

    @NotNull
    /* JADX INFO: renamed from: a */
    String mo136530a(@NotNull Context context, @NotNull C21645g3 c21645g3, @NotNull rq1 rq1Var);

    @Nullable
    /* JADX INFO: renamed from: a */
    String mo136531a(@NotNull C21645g3 c21645g3);
}
