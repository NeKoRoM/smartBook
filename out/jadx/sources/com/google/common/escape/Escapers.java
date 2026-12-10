package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Escapers {

    /* JADX INFO: renamed from: a */
    private static final Escaper f87490a = new CharEscaper() { // from class: com.google.common.escape.Escapers.1
        @Override // com.google.common.escape.CharEscaper, com.google.common.escape.Escaper
        /* JADX INFO: renamed from: a */
        public String mo81226a(String str) {
            return (String) Preconditions.m79303q(str);
        }

        @Override // com.google.common.escape.CharEscaper
        /* JADX INFO: renamed from: b */
        protected char[] mo81227b(char c3) {
            return null;
        }
    };

    /* JADX INFO: renamed from: com.google.common.escape.Escapers$2 */
    /* JADX INFO: loaded from: classes3.dex */
    class C112702 extends UnicodeEscaper {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CharEscaper f87491b;

        @Override // com.google.common.escape.UnicodeEscaper
        /* JADX INFO: renamed from: c */
        protected char[] mo81232c(int i3) {
            if (i3 < 65536) {
                return this.f87491b.mo81227b((char) i3);
            }
            char[] cArr = new char[2];
            Character.toChars(i3, cArr, 0);
            char[] cArrMo81227b = this.f87491b.mo81227b(cArr[0]);
            char[] cArrMo81227b2 = this.f87491b.mo81227b(cArr[1]);
            if (cArrMo81227b == null && cArrMo81227b2 == null) {
                return null;
            }
            int length = cArrMo81227b != null ? cArrMo81227b.length : 1;
            char[] cArr2 = new char[(cArrMo81227b2 != null ? cArrMo81227b2.length : 1) + length];
            if (cArrMo81227b != null) {
                for (int i4 = 0; i4 < cArrMo81227b.length; i4++) {
                    cArr2[i4] = cArrMo81227b[i4];
                }
            } else {
                cArr2[0] = cArr[0];
            }
            if (cArrMo81227b2 != null) {
                for (int i5 = 0; i5 < cArrMo81227b2.length; i5++) {
                    cArr2[length + i5] = cArrMo81227b2[i5];
                }
            } else {
                cArr2[length] = cArr[1];
            }
            return cArr2;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private final Map f87492a;

        /* JADX INFO: renamed from: b */
        private char f87493b;

        /* JADX INFO: renamed from: c */
        private char f87494c;

        /* JADX INFO: renamed from: d */
        private String f87495d;

        private Builder() {
            this.f87492a = new HashMap();
            this.f87493b = (char) 0;
            this.f87494c = (char) 65535;
            this.f87495d = null;
        }

        /* JADX INFO: renamed from: b */
        public Builder m81239b(char c3, String str) {
            Preconditions.m79303q(str);
            this.f87492a.put(Character.valueOf(c3), str);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Escaper m81240c() {
            return new ArrayBasedCharEscaper(this.f87492a, this.f87493b, this.f87494c) { // from class: com.google.common.escape.Escapers.Builder.1

                /* JADX INFO: renamed from: f */
                private final char[] f87496f;

                {
                    this.f87496f = Builder.this.f87495d != null ? Builder.this.f87495d.toCharArray() : null;
                }

                @Override // com.google.common.escape.ArrayBasedCharEscaper
                /* JADX INFO: renamed from: e */
                protected char[] mo81228e(char c3) {
                    return this.f87496f;
                }
            };
        }

        /* JADX INFO: renamed from: d */
        public Builder m81241d(char c3, char c4) {
            this.f87493b = c3;
            this.f87494c = c4;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m81242e(String str) {
            this.f87495d = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Builder m81237a() {
        return new Builder();
    }
}
