package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public final class QuantizerWu implements Quantizer {

    /* JADX INFO: renamed from: com.google.android.material.color.utilities.QuantizerWu$1 */
    /* JADX INFO: loaded from: classes13.dex */
    static /* synthetic */ class C105051 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f83026a;

        static {
            int[] iArr = new int[Direction.values().length];
            f83026a = iArr;
            try {
                iArr[Direction.RED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f83026a[Direction.GREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f83026a[Direction.BLUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class Box {
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class CreateBoxesResult {
    }

    /* JADX INFO: loaded from: classes13.dex */
    private enum Direction {
        RED,
        GREEN,
        BLUE
    }

    private static final class MaximizeResult {
    }
}
