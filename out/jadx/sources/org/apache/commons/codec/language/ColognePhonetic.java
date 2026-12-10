package org.apache.commons.codec.language;

import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes13.dex */
public class ColognePhonetic implements StringEncoder {

    /* JADX INFO: renamed from: a */
    private static final char[] f184420a = {'A', 'E', 'I', 'J', 'O', 'U', 'Y'};

    /* JADX INFO: renamed from: b */
    private static final char[] f184421b = {'C', 'S', 'Z'};

    /* JADX INFO: renamed from: c */
    private static final char[] f184422c = {'F', 'P', 'V', 'W'};

    /* JADX INFO: renamed from: d */
    private static final char[] f184423d = {'G', 'K', 'Q'};

    /* JADX INFO: renamed from: e */
    private static final char[] f184424e = {'C', 'K', 'Q'};

    /* JADX INFO: renamed from: f */
    private static final char[] f184425f = {'A', 'H', 'K', 'L', 'O', 'Q', 'R', 'U', 'X'};

    /* JADX INFO: renamed from: g */
    private static final char[] f184426g = {'S', 'Z'};

    /* JADX INFO: renamed from: h */
    private static final char[] f184427h = {'A', 'H', 'K', 'O', 'Q', 'U', 'X'};

    /* JADX INFO: renamed from: i */
    private static final char[] f184428i = {'D', 'T', 'X'};

    /* JADX INFO: loaded from: classes8.dex */
    private abstract class CologneBuffer {

        /* JADX INFO: renamed from: a */
        protected final char[] f184429a;

        /* JADX INFO: renamed from: b */
        protected int f184430b;

        public CologneBuffer(int i3) {
            this.f184430b = 0;
            this.f184429a = new char[i3];
            this.f184430b = 0;
        }

        public CologneBuffer(char[] cArr) {
            this.f184430b = 0;
            this.f184429a = cArr;
            this.f184430b = cArr.length;
        }

        /* JADX INFO: renamed from: a */
        protected abstract char[] mo162014a(int i3, int i4);

        /* JADX INFO: renamed from: b */
        public int m162015b() {
            return this.f184430b;
        }

        public String toString() {
            return new String(mo162014a(0, this.f184430b));
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private class CologneInputBuffer extends CologneBuffer {
        public CologneInputBuffer(char[] cArr) {
            super(cArr);
        }

        @Override // org.apache.commons.codec.language.ColognePhonetic.CologneBuffer
        /* JADX INFO: renamed from: a */
        protected char[] mo162014a(int i3, int i4) {
            char[] cArr = new char[i4];
            char[] cArr2 = this.f184429a;
            System.arraycopy(cArr2, (cArr2.length - this.f184430b) + i3, cArr, 0, i4);
            return cArr;
        }

        /* JADX INFO: renamed from: c */
        public char m162016c() {
            return this.f184429a[m162017d()];
        }

        /* JADX INFO: renamed from: d */
        protected int m162017d() {
            return this.f184429a.length - this.f184430b;
        }

        /* JADX INFO: renamed from: e */
        public char m162018e() {
            char cM162016c = m162016c();
            this.f184430b--;
            return cM162016c;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private class CologneOutputBuffer extends CologneBuffer {

        /* JADX INFO: renamed from: d */
        private char f184433d;

        public CologneOutputBuffer(int i3) {
            super(i3);
            this.f184433d = '/';
        }

        @Override // org.apache.commons.codec.language.ColognePhonetic.CologneBuffer
        /* JADX INFO: renamed from: a */
        protected char[] mo162014a(int i3, int i4) {
            char[] cArr = new char[i4];
            System.arraycopy(this.f184429a, i3, cArr, 0, i4);
            return cArr;
        }

        /* JADX INFO: renamed from: c */
        public void m162019c(char c3) {
            if (c3 != '-' && this.f184433d != c3 && (c3 != '0' || this.f184430b == 0)) {
                char[] cArr = this.f184429a;
                int i3 = this.f184430b;
                cArr[i3] = c3;
                this.f184430b = i3 + 1;
            }
            this.f184433d = c3;
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m162011c(char[] cArr, char c3) {
        for (char c4 : cArr) {
            if (c4 == c3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private char[] m162012e(String str) {
        char[] charArray = str.toUpperCase(Locale.GERMAN).toCharArray();
        for (int i3 = 0; i3 < charArray.length; i3++) {
            char c3 = charArray[i3];
            if (c3 == 196) {
                charArray[i3] = 'A';
            } else if (c3 == 214) {
                charArray[i3] = 'O';
            } else if (c3 == 220) {
                charArray[i3] = 'U';
            }
        }
        return charArray;
    }

    @Override // org.apache.commons.codec.Encoder
    /* JADX INFO: renamed from: a */
    public Object mo161972a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return mo161974b((String) obj);
        }
        throw new EncoderException("This method's parameter was expected to be of the type " + String.class.getName() + ". But actually it was of the type " + obj.getClass().getName() + ".");
    }

    @Override // org.apache.commons.codec.StringEncoder
    /* JADX INFO: renamed from: b */
    public String mo161974b(String str) {
        return m162013d(str);
    }

    /* JADX INFO: renamed from: d */
    public String m162013d(String str) {
        if (str == null) {
            return null;
        }
        CologneInputBuffer cologneInputBuffer = new CologneInputBuffer(m162012e(str));
        CologneOutputBuffer cologneOutputBuffer = new CologneOutputBuffer(cologneInputBuffer.m162015b() * 2);
        char c3 = '-';
        while (cologneInputBuffer.m162015b() > 0) {
            char cM162018e = cologneInputBuffer.m162018e();
            char cM162016c = cologneInputBuffer.m162015b() > 0 ? cologneInputBuffer.m162016c() : '-';
            if (cM162018e >= 'A' && cM162018e <= 'Z') {
                if (m162011c(f184420a, cM162018e)) {
                    cologneOutputBuffer.m162019c('0');
                } else if (cM162018e == 'B' || (cM162018e == 'P' && cM162016c != 'H')) {
                    cologneOutputBuffer.m162019c('1');
                } else if ((cM162018e == 'D' || cM162018e == 'T') && !m162011c(f184421b, cM162016c)) {
                    cologneOutputBuffer.m162019c('2');
                } else if (m162011c(f184422c, cM162018e)) {
                    cologneOutputBuffer.m162019c('3');
                } else if (m162011c(f184423d, cM162018e)) {
                    cologneOutputBuffer.m162019c('4');
                } else if (cM162018e == 'X' && !m162011c(f184424e, c3)) {
                    cologneOutputBuffer.m162019c('4');
                    cologneOutputBuffer.m162019c('8');
                } else if (cM162018e == 'S' || cM162018e == 'Z') {
                    cologneOutputBuffer.m162019c('8');
                } else if (cM162018e == 'C') {
                    if (cologneOutputBuffer.m162015b() == 0) {
                        if (m162011c(f184425f, cM162016c)) {
                            cologneOutputBuffer.m162019c('4');
                        } else {
                            cologneOutputBuffer.m162019c('8');
                        }
                    } else if (m162011c(f184426g, c3) || !m162011c(f184427h, cM162016c)) {
                        cologneOutputBuffer.m162019c('8');
                    } else {
                        cologneOutputBuffer.m162019c('4');
                    }
                } else if (m162011c(f184428i, cM162018e)) {
                    cologneOutputBuffer.m162019c('8');
                } else if (cM162018e == 'R') {
                    cologneOutputBuffer.m162019c('7');
                } else if (cM162018e == 'L') {
                    cologneOutputBuffer.m162019c('5');
                } else if (cM162018e == 'M' || cM162018e == 'N') {
                    cologneOutputBuffer.m162019c('6');
                } else if (cM162018e == 'H') {
                    cologneOutputBuffer.m162019c('-');
                }
                c3 = cM162018e;
            }
        }
        return cologneOutputBuffer.toString();
    }
}
