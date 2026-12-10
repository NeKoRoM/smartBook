package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.List;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public interface n82 {

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v2 com.yandex.mobile.ads.impl.n82$a[], still in use, count: 1, list:
      (r6v2 com.yandex.mobile.ads.impl.n82$a[]) from 0x0029: INVOKE (r6v2 com.yandex.mobile.ads.impl.n82$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.n82$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class EnumC22114a {
        f155834b,
        f155835c,
        f155836d;

        static {
            EnumEntriesKt.m151454a(enumC22114aArr);
        }

        private EnumC22114a() {
            super(str, i);
        }

        public static EnumC22114a valueOf(String str) {
            return (EnumC22114a) Enum.valueOf(EnumC22114a.class, str);
        }

        public static EnumC22114a[] values() {
            return (EnumC22114a[]) f155837e.clone();
        }
    }

    /* JADX INFO: renamed from: a */
    void mo137442a();

    /* JADX INFO: renamed from: a */
    void mo137443a(float f3);

    /* JADX INFO: renamed from: a */
    void mo137444a(float f3, long j3);

    /* JADX INFO: renamed from: a */
    void mo137445a(@NotNull View view, @NotNull List<g42> list);

    /* JADX INFO: renamed from: a */
    void mo137446a(@NotNull c52 c52Var);

    /* JADX INFO: renamed from: a */
    void mo137447a(@NotNull EnumC22114a enumC22114a);

    /* JADX INFO: renamed from: a */
    void mo137448a(@NotNull String str);

    /* JADX INFO: renamed from: b */
    void mo137449b();

    /* JADX INFO: renamed from: c */
    void mo137450c();

    /* JADX INFO: renamed from: d */
    void mo137451d();

    /* JADX INFO: renamed from: e */
    void mo137452e();

    /* JADX INFO: renamed from: f */
    void mo137453f();

    /* JADX INFO: renamed from: g */
    void mo137454g();

    /* JADX INFO: renamed from: h */
    void mo137455h();

    /* JADX INFO: renamed from: i */
    void mo137456i();

    /* JADX INFO: renamed from: j */
    void mo137457j();

    /* JADX INFO: renamed from: k */
    void mo137458k();

    /* JADX INFO: renamed from: l */
    void mo137459l();

    /* JADX INFO: renamed from: m */
    void mo137460m();

    /* JADX INFO: renamed from: n */
    void mo137461n();
}
