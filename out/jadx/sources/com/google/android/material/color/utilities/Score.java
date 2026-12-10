package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public final class Score {

    /* JADX INFO: loaded from: classes13.dex */
    private static class ScoredComparator implements Comparator<ScoredHCT> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ScoredHCT scoredHCT, ScoredHCT scoredHCT2) {
            return Double.compare(scoredHCT2.f83066a, scoredHCT.f83066a);
        }
    }

    private static class ScoredHCT {

        /* JADX INFO: renamed from: a */
        public final double f83066a;
    }
}
