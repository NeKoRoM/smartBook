package com.google.common.math;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;

/* JADX INFO: loaded from: classes9.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtIncompatible
public abstract class LinearTransformation {

    public static final class LinearTransformationBuilder {
    }

    private static final class NaNLinearTransformation extends LinearTransformation {

        /* JADX INFO: renamed from: a */
        static final NaNLinearTransformation f87887a = new NaNLinearTransformation();

        private NaNLinearTransformation() {
        }

        public String toString() {
            return "NaN";
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class RegularLinearTransformation extends LinearTransformation {

        /* JADX INFO: renamed from: a */
        final double f87888a;

        /* JADX INFO: renamed from: b */
        final double f87889b;

        public String toString() {
            return String.format("y = %g * x + %g", Double.valueOf(this.f87888a), Double.valueOf(this.f87889b));
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class VerticalLinearTransformation extends LinearTransformation {

        /* JADX INFO: renamed from: a */
        final double f87890a;

        public String toString() {
            return String.format("x = %g", Double.valueOf(this.f87890a));
        }
    }
}
