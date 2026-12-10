package dagger.internal;

import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class DaggerCollections {
    /* JADX INFO: renamed from: a */
    private static int m143792a(int i3) {
        if (i3 < 3) {
            return i3 + 1;
        }
        if (i3 < 1073741824) {
            return (int) ((i3 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: b */
    static HashSet m143793b(int i3) {
        return new HashSet(m143792a(i3));
    }

    /* JADX INFO: renamed from: c */
    public static LinkedHashMap m143794c(int i3) {
        return new LinkedHashMap(m143792a(i3));
    }
}
