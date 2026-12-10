package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ArrayBasedUnicodeEscaper extends UnicodeEscaper {

    /* JADX INFO: renamed from: b */
    private final char[][] f87481b;

    /* JADX INFO: renamed from: c */
    private final int f87482c;

    /* JADX INFO: renamed from: d */
    private final int f87483d;

    /* JADX INFO: renamed from: e */
    private final int f87484e;

    /* JADX INFO: renamed from: f */
    private final char f87485f;

    /* JADX INFO: renamed from: g */
    private final char f87486g;

    @Override // com.google.common.escape.UnicodeEscaper, com.google.common.escape.Escaper
    /* JADX INFO: renamed from: a */
    public final String mo81226a(String str) {
        Preconditions.m79303q(str);
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if ((cCharAt < this.f87482c && this.f87481b[cCharAt] != null) || cCharAt > this.f87486g || cCharAt < this.f87485f) {
                return m81247d(str, i3);
            }
        }
        return str;
    }

    @Override // com.google.common.escape.UnicodeEscaper
    /* JADX INFO: renamed from: c */
    protected final char[] mo81232c(int i3) {
        char[] cArr;
        if (i3 < this.f87482c && (cArr = this.f87481b[i3]) != null) {
            return cArr;
        }
        if (i3 < this.f87483d || i3 > this.f87484e) {
            return m81234g(i3);
        }
        return null;
    }

    @Override // com.google.common.escape.UnicodeEscaper
    /* JADX INFO: renamed from: f */
    protected final int mo81233f(CharSequence charSequence, int i3, int i4) {
        while (i3 < i4) {
            char cCharAt = charSequence.charAt(i3);
            if ((cCharAt < this.f87482c && this.f87481b[cCharAt] != null) || cCharAt > this.f87486g || cCharAt < this.f87485f) {
                break;
            }
            i3++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: g */
    protected abstract char[] m81234g(int i3);
}
