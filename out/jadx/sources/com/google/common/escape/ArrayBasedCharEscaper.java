package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ArrayBasedCharEscaper extends CharEscaper {

    /* JADX INFO: renamed from: b */
    private final char[][] f87475b;

    /* JADX INFO: renamed from: c */
    private final int f87476c;

    /* JADX INFO: renamed from: d */
    private final char f87477d;

    /* JADX INFO: renamed from: e */
    private final char f87478e;

    protected ArrayBasedCharEscaper(ArrayBasedEscaperMap arrayBasedEscaperMap, char c3, char c4) {
        Preconditions.m79303q(arrayBasedEscaperMap);
        char[][] cArrM81231c = arrayBasedEscaperMap.m81231c();
        this.f87475b = cArrM81231c;
        this.f87476c = cArrM81231c.length;
        if (c4 < c3) {
            c4 = 0;
            c3 = 65535;
        }
        this.f87477d = c3;
        this.f87478e = c4;
    }

    protected ArrayBasedCharEscaper(Map map, char c3, char c4) {
        this(ArrayBasedEscaperMap.m81229a(map), c3, c4);
    }

    @Override // com.google.common.escape.CharEscaper, com.google.common.escape.Escaper
    /* JADX INFO: renamed from: a */
    public final String mo81226a(String str) {
        Preconditions.m79303q(str);
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if ((cCharAt < this.f87476c && this.f87475b[cCharAt] != null) || cCharAt > this.f87478e || cCharAt < this.f87477d) {
                return m81236c(str, i3);
            }
        }
        return str;
    }

    @Override // com.google.common.escape.CharEscaper
    /* JADX INFO: renamed from: b */
    protected final char[] mo81227b(char c3) {
        char[] cArr;
        if (c3 < this.f87476c && (cArr = this.f87475b[c3]) != null) {
            return cArr;
        }
        if (c3 < this.f87477d || c3 > this.f87478e) {
            return mo81228e(c3);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    protected abstract char[] mo81228e(char c3);
}
