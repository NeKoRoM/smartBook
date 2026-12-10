package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;
import com.yandex.mobile.ads.C21220R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class g80 {

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v2 com.yandex.mobile.ads.impl.g80$a[], still in use, count: 1, list:
      (r1v2 com.yandex.mobile.ads.impl.g80$a[]) from 0x0015: INVOKE (r1v2 com.yandex.mobile.ads.impl.g80$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g80$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class EnumC21657a {
        /* JADX INFO: Fake field, exist only in values array */
        EF10(C21220R.font.monetization_ads_internal_font_medium, C21220R.font.monetization_ads_internal_font_bold);


        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ int f152706g = 0;

        /* JADX INFO: renamed from: b */
        private final int f152707b;

        /* JADX INFO: renamed from: c */
        private final int f152708c;

        /* JADX INFO: renamed from: d */
        private final int f152709d;

        /* JADX INFO: renamed from: e */
        private final int f152710e;

        static {
            EnumEntriesKt.m151454a(enumC21657aArr);
        }

        private EnumC21657a(int i3, int i4) {
            super("YSText", 0);
            this.f152707b = i;
            this.f152708c = i;
            this.f152709d = i3;
            this.f152710e = i4;
        }

        public static EnumC21657a valueOf(String str) {
            return (EnumC21657a) Enum.valueOf(EnumC21657a.class, str);
        }

        public static EnumC21657a[] values() {
            return (EnumC21657a[]) f152705f.clone();
        }

        /* JADX INFO: renamed from: a */
        public final int m136618a() {
            return this.f152710e;
        }

        /* JADX INFO: renamed from: b */
        public final int m136619b() {
            return this.f152707b;
        }

        /* JADX INFO: renamed from: c */
        public final int m136620c() {
            return this.f152709d;
        }

        /* JADX INFO: renamed from: d */
        public final int m136621d() {
            return this.f152708c;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g80$b */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class C21658b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f152711a;

        static {
            int[] iArr = new int[EnumC21657a.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f152711a = iArr;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static f80 m136617a(@NotNull Context context) {
        Typeface typefaceM27015h;
        Typeface typefaceM27015h2;
        Typeface typefaceM27015h3;
        Typeface typefaceM27015h4;
        Intrinsics.m151744j(context, "context");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        String strM141556r = un1VarM142488a != null ? un1VarM142488a.m141556r() : null;
        if (strM141556r == null) {
            return null;
        }
        try {
            EnumC21657a enumC21657aValueOf = EnumC21657a.valueOf(strM141556r);
            if (C21658b.f152711a[enumC21657aValueOf.ordinal()] != 1) {
                throw new NoWhenBranchMatchedException();
            }
            try {
                typefaceM27015h = ResourcesCompat.m27015h(context, enumC21657aValueOf.m136619b());
            } catch (Throwable unused) {
                typefaceM27015h = null;
            }
            try {
                typefaceM27015h2 = ResourcesCompat.m27015h(context, enumC21657aValueOf.m136621d());
            } catch (Throwable unused2) {
                typefaceM27015h2 = null;
            }
            try {
                typefaceM27015h3 = ResourcesCompat.m27015h(context, enumC21657aValueOf.m136620c());
            } catch (Throwable unused3) {
                typefaceM27015h3 = null;
            }
            try {
                typefaceM27015h4 = ResourcesCompat.m27015h(context, enumC21657aValueOf.m136618a());
            } catch (Throwable unused4) {
                typefaceM27015h4 = null;
            }
            return new f80(typefaceM27015h, typefaceM27015h2, typefaceM27015h3, typefaceM27015h4);
        } catch (Throwable unused5) {
            return null;
        }
    }
}
