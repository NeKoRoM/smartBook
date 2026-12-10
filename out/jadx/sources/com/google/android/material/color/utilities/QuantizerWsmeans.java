package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo
public final class QuantizerWsmeans {

    /* JADX INFO: loaded from: classes11.dex */
    private static final class Distance implements Comparable<Distance> {

        /* JADX INFO: renamed from: b */
        double f83025b;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Distance distance) {
            return Double.valueOf(this.f83025b).compareTo(Double.valueOf(distance.f83025b));
        }
    }
}
