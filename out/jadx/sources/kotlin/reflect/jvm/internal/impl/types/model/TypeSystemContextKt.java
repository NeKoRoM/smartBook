package kotlin.reflect.jvm.internal.impl.types.model;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes4.dex */
public final class TypeSystemContextKt {

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f180090a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f180090a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final TypeVariance m157598a(Variance variance) {
        Intrinsics.m151744j(variance, "<this>");
        int i3 = WhenMappings.f180090a[variance.ordinal()];
        if (i3 == 1) {
            return TypeVariance.INV;
        }
        if (i3 == 2) {
            return TypeVariance.IN;
        }
        if (i3 == 3) {
            return TypeVariance.OUT;
        }
        throw new NoWhenBranchMatchedException();
    }
}
