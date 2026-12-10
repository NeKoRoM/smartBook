package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class CharEscaperBuilder {

    /* JADX INFO: loaded from: classes6.dex */
    private static class CharArrayDecorator extends CharEscaper {

        /* JADX INFO: renamed from: b */
        private final char[][] f87487b;

        /* JADX INFO: renamed from: c */
        private final int f87488c;

        @Override // com.google.common.escape.CharEscaper, com.google.common.escape.Escaper
        /* JADX INFO: renamed from: a */
        public String mo81226a(String str) {
            int length = str.length();
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = str.charAt(i3);
                char[][] cArr = this.f87487b;
                if (cCharAt < cArr.length && cArr[cCharAt] != null) {
                    return m81236c(str, i3);
                }
            }
            return str;
        }

        @Override // com.google.common.escape.CharEscaper
        /* JADX INFO: renamed from: b */
        protected char[] mo81227b(char c3) {
            if (c3 < this.f87488c) {
                return this.f87487b[c3];
            }
            return null;
        }
    }
}
