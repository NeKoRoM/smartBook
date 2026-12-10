package com.yandex.mobile.ads.impl;

import android.graphics.Matrix;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class y72 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ls1 f161315a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ls1 f161316b;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 com.yandex.mobile.ads.impl.y72$a[], still in use, count: 1, list:
      (r4v2 com.yandex.mobile.ads.impl.y72$a[]) from 0x001d: INVOKE (r4v2 com.yandex.mobile.ads.impl.y72$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y72$a */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class EnumC22818a {
        f161317b,
        f161318c;

        static {
            EnumEntriesKt.m151454a(enumC22818aArr);
        }

        private EnumC22818a() {
            super(str, i);
        }

        public static EnumC22818a valueOf(String str) {
            return (EnumC22818a) Enum.valueOf(EnumC22818a.class, str);
        }

        public static EnumC22818a[] values() {
            return (EnumC22818a[]) f161319d.clone();
        }
    }

    public y72(@NotNull ls1 viewSize, @NotNull ls1 videoSize) {
        Intrinsics.m151744j(viewSize, "viewSize");
        Intrinsics.m151744j(videoSize, "videoSize");
        this.f161315a = viewSize;
        this.f161316b = videoSize;
    }

    /* JADX INFO: renamed from: a */
    private final Matrix m143102a(float f3, float f4, EnumC22818a enumC22818a) {
        int iOrdinal = enumC22818a.ordinal();
        if (iOrdinal == 0) {
            Matrix matrix = new Matrix();
            matrix.setScale(f3, f4, 0.0f, 0.0f);
            return matrix;
        }
        if (iOrdinal != 1) {
            throw new NoWhenBranchMatchedException();
        }
        float fM138650b = this.f161315a.m138650b() / 2.0f;
        float fM138649a = this.f161315a.m138649a() / 2.0f;
        Matrix matrix2 = new Matrix();
        matrix2.setScale(f3, f4, fM138650b, fM138649a);
        return matrix2;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Matrix m143103a(@NotNull z72 videoScaleType) {
        Intrinsics.m151744j(videoScaleType, "videoScaleType");
        ls1 ls1Var = this.f161316b;
        if (ls1Var.m138650b() > 0 && ls1Var.m138649a() > 0) {
            ls1 ls1Var2 = this.f161315a;
            if (ls1Var2.m138650b() > 0 && ls1Var2.m138649a() > 0) {
                int iOrdinal = videoScaleType.ordinal();
                if (iOrdinal == 0) {
                    return m143102a(1.0f, 1.0f, EnumC22818a.f161317b);
                }
                if (iOrdinal == 1) {
                    float fM138650b = this.f161315a.m138650b() / this.f161316b.m138650b();
                    float fM138649a = this.f161315a.m138649a() / this.f161316b.m138649a();
                    float fMin = Math.min(fM138650b, fM138649a);
                    return m143102a(fMin / fM138650b, fMin / fM138649a, EnumC22818a.f161318c);
                }
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                float fM138650b2 = this.f161315a.m138650b() / this.f161316b.m138650b();
                float fM138649a2 = this.f161315a.m138649a() / this.f161316b.m138649a();
                float fMax = Math.max(fM138650b2, fM138649a2);
                return m143102a(fMax / fM138650b2, fMax / fM138649a2, EnumC22818a.f161318c);
            }
        }
        return null;
    }
}
