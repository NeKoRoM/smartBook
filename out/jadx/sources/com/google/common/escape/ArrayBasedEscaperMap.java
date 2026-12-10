package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class ArrayBasedEscaperMap {

    /* JADX INFO: renamed from: b */
    private static final char[][] f87479b = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 0, 0);

    /* JADX INFO: renamed from: a */
    private final char[][] f87480a;

    private ArrayBasedEscaperMap(char[][] cArr) {
        this.f87480a = cArr;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayBasedEscaperMap m81229a(Map map) {
        return new ArrayBasedEscaperMap(m81230b(map));
    }

    /* JADX INFO: renamed from: b */
    static char[][] m81230b(Map map) {
        Preconditions.m79303q(map);
        if (map.isEmpty()) {
            return f87479b;
        }
        char[][] cArr = new char[((Character) Collections.max(map.keySet())).charValue() + 1][];
        for (Character ch : map.keySet()) {
            cArr[ch.charValue()] = ((String) map.get(ch)).toCharArray();
        }
        return cArr;
    }

    /* JADX INFO: renamed from: c */
    char[][] m81231c() {
        return this.f87480a;
    }
}
