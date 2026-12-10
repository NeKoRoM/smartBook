package com.yandex.mobile.ads.impl;

import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 com.yandex.mobile.ads.impl.re1[], still in use, count: 1, list:
  (r4v2 com.yandex.mobile.ads.impl.re1[]) from 0x001d: INVOKE (r4v2 com.yandex.mobile.ads.impl.re1[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes10.dex */
@Serializable
public final class re1 {
    f157695c,
    f157696d;


    @NotNull
    public static final C22369b Companion;

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Lazy<KSerializer<Object>> f157694b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.re1$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C22369b {
        private C22369b() {
        }

        public /* synthetic */ C22369b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<re1> serializer() {
            return (KSerializer) re1.f157694b.getValue();
        }
    }

    static {
        EnumEntriesKt.m151454a(re1VarArr);
        Companion = new C22369b(0);
        f157694b = LazyKt.m150665a(LazyThreadSafetyMode.PUBLICATION, new Function0<KSerializer<Object>>() { // from class: com.yandex.mobile.ads.impl.re1.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnumsKt.m160108a("com.monetization.ads.base.model.mediation.prefetch.PrefetchedMediationResultStatus", re1.values(), new String[]{"success", "error"}, new Annotation[][]{null, null}, null);
            }
        });
    }

    private re1() {
        super(str, i);
    }

    public static re1 valueOf(String str) {
        return (re1) Enum.valueOf(re1.class, str);
    }

    public static re1[] values() {
        return (re1[]) f157697e.clone();
    }
}
