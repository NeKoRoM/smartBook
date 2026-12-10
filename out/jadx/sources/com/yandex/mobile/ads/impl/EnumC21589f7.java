package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v0 com.yandex.mobile.ads.impl.f7[], still in use, count: 1, list:
  (r7v0 com.yandex.mobile.ads.impl.f7[]) from 0x0029: INVOKE (r7v0 com.yandex.mobile.ads.impl.f7[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f7 */
/* JADX INFO: loaded from: classes7.dex */
final class EnumC21589f7 {
    f152307d,
    f152308e,
    f152309f;


    /* JADX INFO: renamed from: b */
    @NotNull
    public static final a f152305b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Map<String, Integer> f152306c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f7$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(int i3) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public static String m136107a(@NotNull String template, @NotNull String resource) {
            Intrinsics.m151744j(template, "template");
            Intrinsics.m151744j(resource, "resource");
            StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
            String str = String.format(Locale.US, template, Arrays.copyOf(new Object[]{resource}, 1));
            Intrinsics.m151743i(str, "format(...)");
            return str;
        }
    }

    static {
        EnumC21589f7 enumC21589f7 = f152307d;
        EnumC21589f7 enumC21589f8 = f152308e;
        EnumC21589f7 enumC21589f9 = f152309f;
        EnumEntriesKt.m151454a(enumC21589f7Arr);
        f152305b = new a(0);
        Intrinsics.m151744j("values_dimen_%s", "template");
        Pair pairM150704a = TuplesKt.m150704a(a.m136107a("values_dimen_%s", enumC21589f7.name()), 48);
        Intrinsics.m151744j("values_dimen_%s_sw600dp", "template");
        Pair pairM150704a2 = TuplesKt.m150704a(a.m136107a("values_dimen_%s_sw600dp", enumC21589f7.name()), 56);
        Intrinsics.m151744j("values_dimen_%s", "template");
        Pair pairM150704a3 = TuplesKt.m150704a(a.m136107a("values_dimen_%s", enumC21589f8.name()), 15);
        Intrinsics.m151744j("values_dimen_%s_sw600dp", "template");
        Pair pairM150704a4 = TuplesKt.m150704a(a.m136107a("values_dimen_%s_sw600dp", enumC21589f8.name()), 17);
        Intrinsics.m151744j("values_dimen_%s", "template");
        Pair pairM150704a5 = TuplesKt.m150704a(a.m136107a("values_dimen_%s", enumC21589f9.name()), 19);
        Intrinsics.m151744j("values_dimen_%s_sw600dp", "template");
        f152306c = MapsKt.m151213r(pairM150704a, pairM150704a2, pairM150704a3, pairM150704a4, pairM150704a5, TuplesKt.m150704a(a.m136107a("values_dimen_%s_sw600dp", enumC21589f9.name()), 23));
    }

    private EnumC21589f7() {
        super(str, i);
    }

    public static EnumC21589f7 valueOf(String str) {
        return (EnumC21589f7) Enum.valueOf(EnumC21589f7.class, str);
    }

    public static EnumC21589f7[] values() {
        return (EnumC21589f7[]) f152310g.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m136105a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        try {
            a aVar = f152305b;
            String resourceId = m136106b(context);
            aVar.getClass();
            Intrinsics.m151744j(resourceId, "resourceId");
            Integer num = f152306c.get(a.m136107a("values_dimen_%s", resourceId));
            if (num != null) {
                return num.intValue();
            }
        } catch (Exception unused) {
        }
        try {
            a aVar2 = f152305b;
            String resourceId2 = name();
            aVar2.getClass();
            Intrinsics.m151744j(resourceId2, "resourceId");
            Integer num2 = f152306c.get(a.m136107a("values_dimen_%s", resourceId2));
            if (num2 != null) {
                return num2.intValue();
            }
            return 0;
        } catch (Exception unused2) {
            return 0;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m136106b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        StringBuilder sb = new StringBuilder(name());
        int i3 = w92.f160460b;
        Intrinsics.m151744j(context, "context");
        if (RangesKt.m151907h(w92.m142373c(context), w92.m142371b(context)) >= 600) {
            sb.append("_sw600dp");
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    @Override // java.lang.Enum
    @NotNull
    public final String toString() {
        return name();
    }
}
