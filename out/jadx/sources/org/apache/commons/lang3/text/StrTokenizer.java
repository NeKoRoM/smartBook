package org.apache.commons.lang3.text;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class StrTokenizer implements ListIterator<String>, Cloneable {

    /* JADX INFO: renamed from: l */
    private static final StrTokenizer f185748l;

    /* JADX INFO: renamed from: m */
    private static final StrTokenizer f185749m;

    /* JADX INFO: renamed from: c */
    private String[] f185751c;

    /* JADX INFO: renamed from: d */
    private int f185752d;

    /* JADX INFO: renamed from: j */
    private boolean f185757j;

    /* JADX INFO: renamed from: f */
    private StrMatcher f185753f = StrMatcher.m163456f();

    /* JADX INFO: renamed from: g */
    private StrMatcher f185754g = StrMatcher.m163455e();

    /* JADX INFO: renamed from: h */
    private StrMatcher f185755h = StrMatcher.m163455e();

    /* JADX INFO: renamed from: i */
    private StrMatcher f185756i = StrMatcher.m163455e();

    /* JADX INFO: renamed from: k */
    private boolean f185758k = true;

    /* JADX INFO: renamed from: b */
    private char[] f185750b = null;

    static {
        StrTokenizer strTokenizer = new StrTokenizer();
        f185748l = strTokenizer;
        strTokenizer.m163481v(StrMatcher.m163453a());
        strTokenizer.m163485z(StrMatcher.m163454b());
        strTokenizer.m163484y(StrMatcher.m163455e());
        strTokenizer.m163467A(StrMatcher.m163459i());
        strTokenizer.m163482w(false);
        strTokenizer.m163483x(false);
        StrTokenizer strTokenizer2 = new StrTokenizer();
        f185749m = strTokenizer2;
        strTokenizer2.m163481v(StrMatcher.m163458h());
        strTokenizer2.m163485z(StrMatcher.m163454b());
        strTokenizer2.m163484y(StrMatcher.m163455e());
        strTokenizer2.m163467A(StrMatcher.m163459i());
        strTokenizer2.m163482w(false);
        strTokenizer2.m163483x(false);
    }

    /* JADX INFO: renamed from: b */
    private void m163462b(List list, String str) {
        if (StringUtils.m163097g(str)) {
            if (m163476n()) {
                return;
            }
            if (m163475m()) {
                str = null;
            }
        }
        list.add(str);
    }

    /* JADX INFO: renamed from: c */
    private void m163463c() {
        if (this.f185751c == null) {
            char[] cArr = this.f185750b;
            if (cArr == null) {
                this.f185751c = (String[]) mo163452B(null, 0, 0).toArray(ArrayUtils.f185292u);
            } else {
                this.f185751c = (String[]) mo163452B(cArr, 0, cArr.length).toArray(ArrayUtils.f185292u);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private boolean m163464o(char[] cArr, int i3, int i4, int i5, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i3 + i7;
            if (i8 >= i4 || cArr[i8] != cArr[i5 + i7]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    private int m163465r(char[] cArr, int i3, int i4, StrBuilder strBuilder, List list) {
        while (i3 < i4) {
            int iMax = Math.max(m163471f().mo163461d(cArr, i3, i3, i4), m163474l().mo163461d(cArr, i3, i3, i4));
            if (iMax == 0 || m163470e().mo163461d(cArr, i3, i3, i4) > 0 || m163472h().mo163461d(cArr, i3, i3, i4) > 0) {
                break;
            }
            i3 += iMax;
        }
        if (i3 >= i4) {
            m163462b(list, "");
            return -1;
        }
        int iMo163461d = m163470e().mo163461d(cArr, i3, i3, i4);
        if (iMo163461d > 0) {
            m163462b(list, "");
            return i3 + iMo163461d;
        }
        int iMo163461d2 = m163472h().mo163461d(cArr, i3, i3, i4);
        return iMo163461d2 > 0 ? m163466s(cArr, i3 + iMo163461d2, i4, strBuilder, list, i3, iMo163461d2) : m163466s(cArr, i3, i4, strBuilder, list, 0, 0);
    }

    /* JADX INFO: renamed from: s */
    private int m163466s(char[] cArr, int i3, int i4, StrBuilder strBuilder, List list, int i5, int i6) {
        strBuilder.m163446o();
        boolean z2 = i6 > 0;
        int i7 = i3;
        int iM163449r = 0;
        while (i7 < i4) {
            if (z2) {
                int i8 = iM163449r;
                int i9 = i7;
                if (m163464o(cArr, i7, i4, i5, i6)) {
                    int i10 = i9 + i6;
                    if (m163464o(cArr, i10, i4, i5, i6)) {
                        strBuilder.m163444m(cArr, i9, i6);
                        i7 = i9 + (i6 * 2);
                        iM163449r = strBuilder.m163449r();
                    } else {
                        iM163449r = i8;
                        i7 = i10;
                        z2 = false;
                    }
                } else {
                    i7 = i9 + 1;
                    strBuilder.append(cArr[i9]);
                    iM163449r = strBuilder.m163449r();
                }
            } else {
                int i11 = iM163449r;
                int i12 = i7;
                int iMo163461d = m163470e().mo163461d(cArr, i12, i3, i4);
                if (iMo163461d > 0) {
                    m163462b(list, strBuilder.m163450s(0, i11));
                    return i12 + iMo163461d;
                }
                if (i6 <= 0 || !m163464o(cArr, i12, i4, i5, i6)) {
                    int iMo163461d2 = m163471f().mo163461d(cArr, i12, i3, i4);
                    if (iMo163461d2 <= 0) {
                        iMo163461d2 = m163474l().mo163461d(cArr, i12, i3, i4);
                        if (iMo163461d2 > 0) {
                            strBuilder.m163444m(cArr, i12, iMo163461d2);
                        } else {
                            i7 = i12 + 1;
                            strBuilder.append(cArr[i12]);
                            iM163449r = strBuilder.m163449r();
                        }
                    }
                    i7 = i12 + iMo163461d2;
                    iM163449r = i11;
                } else {
                    i7 = i12 + i6;
                    iM163449r = i11;
                    z2 = true;
                }
            }
        }
        m163462b(list, strBuilder.m163450s(0, iM163449r));
        return -1;
    }

    /* JADX INFO: renamed from: A */
    public StrTokenizer m163467A(StrMatcher strMatcher) {
        if (strMatcher != null) {
            this.f185756i = strMatcher;
        }
        return this;
    }

    /* JADX INFO: renamed from: B */
    protected List mo163452B(char[] cArr, int i3, int i4) {
        if (cArr == null || i4 == 0) {
            return Collections.emptyList();
        }
        StrBuilder strBuilder = new StrBuilder();
        ArrayList arrayList = new ArrayList();
        int iM163465r = i3;
        while (iM163465r >= 0 && iM163465r < i4) {
            iM163465r = m163465r(cArr, iM163465r, i4, strBuilder, arrayList);
            if (iM163465r >= i4) {
                m163462b(arrayList, "");
            }
        }
        return arrayList;
    }

    @Override // java.util.ListIterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(String str) {
        throw new UnsupportedOperationException("add() is unsupported");
    }

    public Object clone() {
        try {
            return m163469d();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    Object m163469d() {
        StrTokenizer strTokenizer = (StrTokenizer) super.clone();
        char[] cArr = strTokenizer.f185750b;
        if (cArr != null) {
            strTokenizer.f185750b = (char[]) cArr.clone();
        }
        strTokenizer.m163479t();
        return strTokenizer;
    }

    /* JADX INFO: renamed from: e */
    public StrMatcher m163470e() {
        return this.f185753f;
    }

    /* JADX INFO: renamed from: f */
    public StrMatcher m163471f() {
        return this.f185755h;
    }

    /* JADX INFO: renamed from: h */
    public StrMatcher m163472h() {
        return this.f185754g;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        m163463c();
        return this.f185752d < this.f185751c.length;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        m163463c();
        return this.f185752d > 0;
    }

    /* JADX INFO: renamed from: i */
    public List m163473i() {
        m163463c();
        ArrayList arrayList = new ArrayList(this.f185751c.length);
        arrayList.addAll(Arrays.asList(this.f185751c));
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public StrMatcher m163474l() {
        return this.f185756i;
    }

    /* JADX INFO: renamed from: m */
    public boolean m163475m() {
        return this.f185757j;
    }

    /* JADX INFO: renamed from: n */
    public boolean m163476n() {
        return this.f185758k;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f185752d;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String[] strArr = this.f185751c;
        int i3 = this.f185752d;
        this.f185752d = i3 + 1;
        return strArr[i3];
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f185752d - 1;
    }

    @Override // java.util.ListIterator
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public String previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        String[] strArr = this.f185751c;
        int i3 = this.f185752d - 1;
        this.f185752d = i3;
        return strArr[i3];
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove() is unsupported");
    }

    /* JADX INFO: renamed from: t */
    public StrTokenizer m163479t() {
        this.f185752d = 0;
        this.f185751c = null;
        return this;
    }

    public String toString() {
        if (this.f185751c == null) {
            return "StrTokenizer[not tokenized yet]";
        }
        return "StrTokenizer" + m163473i();
    }

    @Override // java.util.ListIterator
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void set(String str) {
        throw new UnsupportedOperationException("set() is unsupported");
    }

    /* JADX INFO: renamed from: v */
    public StrTokenizer m163481v(StrMatcher strMatcher) {
        if (strMatcher == null) {
            this.f185753f = StrMatcher.m163455e();
        } else {
            this.f185753f = strMatcher;
        }
        return this;
    }

    /* JADX INFO: renamed from: w */
    public StrTokenizer m163482w(boolean z2) {
        this.f185757j = z2;
        return this;
    }

    /* JADX INFO: renamed from: x */
    public StrTokenizer m163483x(boolean z2) {
        this.f185758k = z2;
        return this;
    }

    /* JADX INFO: renamed from: y */
    public StrTokenizer m163484y(StrMatcher strMatcher) {
        if (strMatcher != null) {
            this.f185755h = strMatcher;
        }
        return this;
    }

    /* JADX INFO: renamed from: z */
    public StrTokenizer m163485z(StrMatcher strMatcher) {
        if (strMatcher != null) {
            this.f185754g = strMatcher;
        }
        return this;
    }
}
