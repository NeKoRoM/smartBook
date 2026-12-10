package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.p195io.NumberInput;
import com.unity3d.services.UnityAdsConstants;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
public final class TextBuffer {

    /* JADX INFO: renamed from: l */
    static final char[] f69960l = new char[0];

    /* JADX INFO: renamed from: a */
    private final BufferRecycler f69961a;

    /* JADX INFO: renamed from: b */
    private char[] f69962b;

    /* JADX INFO: renamed from: c */
    private int f69963c;

    /* JADX INFO: renamed from: d */
    private int f69964d;

    /* JADX INFO: renamed from: e */
    private ArrayList f69965e;

    /* JADX INFO: renamed from: f */
    private boolean f69966f;

    /* JADX INFO: renamed from: g */
    private int f69967g;

    /* JADX INFO: renamed from: h */
    private char[] f69968h;

    /* JADX INFO: renamed from: i */
    private int f69969i;

    /* JADX INFO: renamed from: j */
    private String f69970j;

    /* JADX INFO: renamed from: k */
    private char[] f69971k;

    public TextBuffer(BufferRecycler bufferRecycler) {
        this.f69961a = bufferRecycler;
    }

    protected TextBuffer(BufferRecycler bufferRecycler, char[] cArr) {
        this.f69961a = bufferRecycler;
        this.f69968h = cArr;
        this.f69969i = cArr.length;
        this.f69963c = -1;
    }

    /* JADX INFO: renamed from: C */
    private char[] m62817C() {
        int i3;
        String str = this.f69970j;
        if (str != null) {
            return str.toCharArray();
        }
        int i4 = this.f69963c;
        if (i4 >= 0) {
            int i5 = this.f69964d;
            if (i5 < 1) {
                return f69960l;
            }
            return i4 == 0 ? Arrays.copyOf(this.f69962b, i5) : Arrays.copyOfRange(this.f69962b, i4, i5 + i4);
        }
        int iM62828F = m62828F();
        if (iM62828F < 1) {
            return f69960l;
        }
        char[] cArrM62820e = m62820e(iM62828F);
        ArrayList arrayList = this.f69965e;
        if (arrayList != null) {
            int size = arrayList.size();
            i3 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                char[] cArr = (char[]) this.f69965e.get(i6);
                int length = cArr.length;
                System.arraycopy(cArr, 0, cArrM62820e, i3, length);
                i3 += length;
            }
        } else {
            i3 = 0;
        }
        System.arraycopy(this.f69968h, 0, cArrM62820e, i3, this.f69969i);
        return cArrM62820e;
    }

    /* JADX INFO: renamed from: G */
    private void m62818G(int i3) {
        int i4 = this.f69964d;
        this.f69964d = 0;
        char[] cArr = this.f69962b;
        this.f69962b = null;
        int i5 = this.f69963c;
        this.f69963c = -1;
        int i6 = i3 + i4;
        char[] cArr2 = this.f69968h;
        if (cArr2 == null || i6 > cArr2.length) {
            this.f69968h = m62819d(i6);
        }
        if (i4 > 0) {
            System.arraycopy(cArr, i5, this.f69968h, 0, i4);
        }
        this.f69967g = 0;
        this.f69969i = i4;
    }

    /* JADX INFO: renamed from: d */
    private char[] m62819d(int i3) {
        BufferRecycler bufferRecycler = this.f69961a;
        return bufferRecycler != null ? bufferRecycler.m62780d(2, i3) : new char[Math.max(i3, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE)];
    }

    /* JADX INFO: renamed from: e */
    private char[] m62820e(int i3) {
        return new char[i3];
    }

    /* JADX INFO: renamed from: f */
    private void m62821f() {
        this.f69966f = false;
        this.f69965e.clear();
        this.f69967g = 0;
        this.f69969i = 0;
    }

    /* JADX INFO: renamed from: n */
    private void m62822n(int i3) {
        if (this.f69965e == null) {
            this.f69965e = new ArrayList();
        }
        char[] cArr = this.f69968h;
        this.f69966f = true;
        this.f69965e.add(cArr);
        this.f69967g += cArr.length;
        this.f69969i = 0;
        int length = cArr.length;
        int i4 = length + (length >> 1);
        if (i4 < 500) {
            i4 = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
        } else if (i4 > 65536) {
            i4 = 65536;
        }
        this.f69968h = m62820e(i4);
    }

    /* JADX INFO: renamed from: q */
    public static TextBuffer m62823q(char[] cArr) {
        return new TextBuffer(null, cArr);
    }

    /* JADX INFO: renamed from: A */
    public void m62824A(char[] cArr, int i3, int i4) {
        this.f69970j = null;
        this.f69971k = null;
        this.f69962b = cArr;
        this.f69963c = i3;
        this.f69964d = i4;
        if (this.f69966f) {
            m62821f();
        }
    }

    /* JADX INFO: renamed from: B */
    public void m62825B(String str) {
        this.f69962b = null;
        this.f69963c = -1;
        this.f69964d = 0;
        this.f69970j = str;
        this.f69971k = null;
        if (this.f69966f) {
            m62821f();
        }
        this.f69969i = 0;
    }

    /* JADX INFO: renamed from: D */
    public String m62826D(int i3) {
        this.f69969i = i3;
        if (this.f69967g > 0) {
            return m62837l();
        }
        String str = i3 == 0 ? "" : new String(this.f69968h, 0, i3);
        this.f69970j = str;
        return str;
    }

    /* JADX INFO: renamed from: E */
    public void m62827E(int i3) {
        this.f69969i = i3;
    }

    /* JADX INFO: renamed from: F */
    public int m62828F() {
        if (this.f69963c >= 0) {
            return this.f69964d;
        }
        char[] cArr = this.f69971k;
        if (cArr != null) {
            return cArr.length;
        }
        String str = this.f69970j;
        return str != null ? str.length() : this.f69967g + this.f69969i;
    }

    /* JADX INFO: renamed from: a */
    public void m62829a(char c3) {
        if (this.f69963c >= 0) {
            m62818G(16);
        }
        this.f69970j = null;
        this.f69971k = null;
        char[] cArr = this.f69968h;
        if (this.f69969i >= cArr.length) {
            m62822n(1);
            cArr = this.f69968h;
        }
        int i3 = this.f69969i;
        this.f69969i = i3 + 1;
        cArr[i3] = c3;
    }

    /* JADX INFO: renamed from: b */
    public void m62830b(String str, int i3, int i4) {
        if (this.f69963c >= 0) {
            m62818G(i4);
        }
        this.f69970j = null;
        this.f69971k = null;
        char[] cArr = this.f69968h;
        int length = cArr.length;
        int i5 = this.f69969i;
        int i6 = length - i5;
        if (i6 >= i4) {
            str.getChars(i3, i3 + i4, cArr, i5);
            this.f69969i += i4;
            return;
        }
        if (i6 > 0) {
            int i7 = i3 + i6;
            str.getChars(i3, i7, cArr, i5);
            i4 -= i6;
            i3 = i7;
        }
        while (true) {
            m62822n(i4);
            int iMin = Math.min(this.f69968h.length, i4);
            int i8 = i3 + iMin;
            str.getChars(i3, i8, this.f69968h, 0);
            this.f69969i += iMin;
            i4 -= iMin;
            if (i4 <= 0) {
                return;
            } else {
                i3 = i8;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m62831c(char[] cArr, int i3, int i4) {
        if (this.f69963c >= 0) {
            m62818G(i4);
        }
        this.f69970j = null;
        this.f69971k = null;
        char[] cArr2 = this.f69968h;
        int length = cArr2.length;
        int i5 = this.f69969i;
        int i6 = length - i5;
        if (i6 >= i4) {
            System.arraycopy(cArr, i3, cArr2, i5, i4);
            this.f69969i += i4;
            return;
        }
        if (i6 > 0) {
            System.arraycopy(cArr, i3, cArr2, i5, i6);
            i3 += i6;
            i4 -= i6;
        }
        do {
            m62822n(i4);
            int iMin = Math.min(this.f69968h.length, i4);
            System.arraycopy(cArr, i3, this.f69968h, 0, iMin);
            this.f69969i += iMin;
            i3 += iMin;
            i4 -= iMin;
        } while (i4 > 0);
    }

    /* JADX INFO: renamed from: g */
    public char[] m62832g() {
        char[] cArr = this.f69971k;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrM62817C = m62817C();
        this.f69971k = cArrM62817C;
        return cArrM62817C;
    }

    /* JADX INFO: renamed from: h */
    public BigDecimal m62833h() {
        char[] cArr;
        char[] cArr2;
        char[] cArr3 = this.f69971k;
        if (cArr3 != null) {
            return NumberInput.m62295f(cArr3);
        }
        int i3 = this.f69963c;
        if (i3 < 0 || (cArr2 = this.f69962b) == null) {
            return (this.f69967g != 0 || (cArr = this.f69968h) == null) ? NumberInput.m62295f(m62832g()) : NumberInput.m62296g(cArr, 0, this.f69969i);
        }
        return NumberInput.m62296g(cArr2, i3, this.f69964d);
    }

    /* JADX INFO: renamed from: i */
    public double m62834i() {
        return NumberInput.m62297h(m62837l());
    }

    /* JADX INFO: renamed from: j */
    public int m62835j(boolean z2) {
        char[] cArr;
        int i3 = this.f69963c;
        if (i3 < 0 || (cArr = this.f69962b) == null) {
            return z2 ? -NumberInput.m62299j(this.f69968h, 1, this.f69969i - 1) : NumberInput.m62299j(this.f69968h, 0, this.f69969i);
        }
        return z2 ? -NumberInput.m62299j(cArr, i3 + 1, this.f69964d - 1) : NumberInput.m62299j(cArr, i3, this.f69964d);
    }

    /* JADX INFO: renamed from: k */
    public long m62836k(boolean z2) {
        char[] cArr;
        int i3 = this.f69963c;
        if (i3 < 0 || (cArr = this.f69962b) == null) {
            return z2 ? -NumberInput.m62301l(this.f69968h, 1, this.f69969i - 1) : NumberInput.m62301l(this.f69968h, 0, this.f69969i);
        }
        return z2 ? -NumberInput.m62301l(cArr, i3 + 1, this.f69964d - 1) : NumberInput.m62301l(cArr, i3, this.f69964d);
    }

    /* JADX INFO: renamed from: l */
    public String m62837l() {
        if (this.f69970j == null) {
            char[] cArr = this.f69971k;
            if (cArr != null) {
                this.f69970j = new String(cArr);
            } else {
                int i3 = this.f69963c;
                if (i3 >= 0) {
                    int i4 = this.f69964d;
                    if (i4 < 1) {
                        this.f69970j = "";
                        return "";
                    }
                    this.f69970j = new String(this.f69962b, i3, i4);
                } else {
                    int i5 = this.f69967g;
                    int i6 = this.f69969i;
                    if (i5 == 0) {
                        this.f69970j = i6 != 0 ? new String(this.f69968h, 0, i6) : "";
                    } else {
                        StringBuilder sb = new StringBuilder(i5 + i6);
                        ArrayList arrayList = this.f69965e;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            for (int i7 = 0; i7 < size; i7++) {
                                char[] cArr2 = (char[]) this.f69965e.get(i7);
                                sb.append(cArr2, 0, cArr2.length);
                            }
                        }
                        sb.append(this.f69968h, 0, this.f69969i);
                        this.f69970j = sb.toString();
                    }
                }
            }
        }
        return this.f69970j;
    }

    /* JADX INFO: renamed from: m */
    public char[] m62838m() {
        this.f69963c = -1;
        this.f69969i = 0;
        this.f69964d = 0;
        this.f69962b = null;
        this.f69970j = null;
        this.f69971k = null;
        if (this.f69966f) {
            m62821f();
        }
        char[] cArr = this.f69968h;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrM62819d = m62819d(0);
        this.f69968h = cArrM62819d;
        return cArrM62819d;
    }

    /* JADX INFO: renamed from: o */
    public char[] m62839o() {
        char[] cArr = this.f69968h;
        int length = cArr.length;
        int i3 = (length >> 1) + length;
        if (i3 > 65536) {
            i3 = (length >> 2) + length;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, i3);
        this.f69968h = cArrCopyOf;
        return cArrCopyOf;
    }

    /* JADX INFO: renamed from: p */
    public char[] m62840p() {
        if (this.f69965e == null) {
            this.f69965e = new ArrayList();
        }
        this.f69966f = true;
        this.f69965e.add(this.f69968h);
        int length = this.f69968h.length;
        this.f69967g += length;
        this.f69969i = 0;
        int i3 = length + (length >> 1);
        if (i3 < 500) {
            i3 = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
        } else if (i3 > 65536) {
            i3 = 65536;
        }
        char[] cArrM62820e = m62820e(i3);
        this.f69968h = cArrM62820e;
        return cArrM62820e;
    }

    /* JADX INFO: renamed from: r */
    public char[] m62841r() {
        return this.f69968h;
    }

    /* JADX INFO: renamed from: s */
    public char[] m62842s() {
        if (this.f69963c >= 0) {
            m62818G(1);
        } else {
            char[] cArr = this.f69968h;
            if (cArr == null) {
                this.f69968h = m62819d(0);
            } else if (this.f69969i >= cArr.length) {
                m62822n(1);
            }
        }
        return this.f69968h;
    }

    /* JADX INFO: renamed from: t */
    public int m62843t() {
        return this.f69969i;
    }

    public String toString() {
        return m62837l();
    }

    /* JADX INFO: renamed from: u */
    public char[] m62844u() {
        if (this.f69963c >= 0) {
            return this.f69962b;
        }
        char[] cArr = this.f69971k;
        if (cArr != null) {
            return cArr;
        }
        String str = this.f69970j;
        if (str != null) {
            char[] charArray = str.toCharArray();
            this.f69971k = charArray;
            return charArray;
        }
        if (this.f69966f) {
            return m62832g();
        }
        char[] cArr2 = this.f69968h;
        return cArr2 == null ? f69960l : cArr2;
    }

    /* JADX INFO: renamed from: v */
    public int m62845v() {
        int i3 = this.f69963c;
        if (i3 >= 0) {
            return i3;
        }
        return 0;
    }

    /* JADX INFO: renamed from: w */
    public boolean m62846w() {
        return this.f69963c >= 0 || this.f69971k != null || this.f69970j == null;
    }

    /* JADX INFO: renamed from: x */
    public void m62847x() {
        char[] cArr;
        this.f69963c = -1;
        this.f69969i = 0;
        this.f69964d = 0;
        this.f69962b = null;
        this.f69971k = null;
        if (this.f69966f) {
            m62821f();
        }
        BufferRecycler bufferRecycler = this.f69961a;
        if (bufferRecycler == null || (cArr = this.f69968h) == null) {
            return;
        }
        this.f69968h = null;
        bufferRecycler.m62786j(2, cArr);
    }

    /* JADX INFO: renamed from: y */
    public void m62848y(String str, int i3, int i4) {
        this.f69962b = null;
        this.f69963c = -1;
        this.f69964d = 0;
        this.f69970j = null;
        this.f69971k = null;
        if (this.f69966f) {
            m62821f();
        } else if (this.f69968h == null) {
            this.f69968h = m62819d(i4);
        }
        this.f69967g = 0;
        this.f69969i = 0;
        m62830b(str, i3, i4);
    }

    /* JADX INFO: renamed from: z */
    public void m62849z(char[] cArr, int i3, int i4) {
        this.f69962b = null;
        this.f69963c = -1;
        this.f69964d = 0;
        this.f69970j = null;
        this.f69971k = null;
        if (this.f69966f) {
            m62821f();
        } else if (this.f69968h == null) {
            this.f69968h = m62819d(i4);
        }
        this.f69967g = 0;
        this.f69969i = 0;
        m62831c(cArr, i3, i4);
    }
}
