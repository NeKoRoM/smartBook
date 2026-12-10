package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l */
/* JADX INFO: loaded from: classes9.dex */
abstract class AbstractC21962l<T> implements Iterator<T> {

    /* JADX INFO: renamed from: b */
    private int f154831b = 2;

    /* JADX INFO: renamed from: c */
    @CheckForNull
    private String f154832c;

    protected AbstractC21962l() {
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        int i3 = this.f154831b;
        if (i3 == 4) {
            throw new IllegalStateException();
        }
        int iM134737a = C21393c8.m134737a(i3);
        if (iM134737a == 0) {
            return true;
        }
        if (iM134737a == 2) {
            return false;
        }
        this.f154831b = 4;
        xu1.AbstractC22782a abstractC22782a = (xu1.AbstractC22782a) this;
        int i4 = abstractC22782a.f161063g;
        while (true) {
            int i5 = abstractC22782a.f161063g;
            if (i5 == -1) {
                abstractC22782a.f154831b = 3;
                string = null;
                break;
            }
            vu1 vu1Var = (vu1) abstractC22782a;
            int iMo135502a = vu1Var.f160300i.f160656a.mo135502a(vu1Var.f161060d, i5);
            if (iMo135502a == -1) {
                iMo135502a = abstractC22782a.f161060d.length();
                abstractC22782a.f161063g = -1;
            } else {
                abstractC22782a.f161063g = iMo135502a + 1;
            }
            int i6 = abstractC22782a.f161063g;
            if (i6 == i4) {
                int i7 = i6 + 1;
                abstractC22782a.f161063g = i7;
                if (i7 > abstractC22782a.f161060d.length()) {
                    abstractC22782a.f161063g = -1;
                }
            } else {
                while (i4 < iMo135502a && abstractC22782a.f161061e.mo135503a(abstractC22782a.f161060d.charAt(i4))) {
                    i4++;
                }
                while (iMo135502a > i4 && abstractC22782a.f161061e.mo135503a(abstractC22782a.f161060d.charAt(iMo135502a - 1))) {
                    iMo135502a--;
                }
                if (!abstractC22782a.f161062f || i4 != iMo135502a) {
                    int i8 = abstractC22782a.f161064h;
                    if (i8 == 1) {
                        iMo135502a = abstractC22782a.f161060d.length();
                        abstractC22782a.f161063g = -1;
                        while (iMo135502a > i4 && abstractC22782a.f161061e.mo135503a(abstractC22782a.f161060d.charAt(iMo135502a - 1))) {
                            iMo135502a--;
                        }
                    } else {
                        abstractC22782a.f161064h = i8 - 1;
                    }
                    string = abstractC22782a.f161060d.subSequence(i4, iMo135502a).toString();
                    break;
                }
                i4 = abstractC22782a.f161063g;
            }
        }
        this.f154832c = string;
        if (this.f154831b == 3) {
            return false;
        }
        this.f154831b = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f154831b = 2;
        T t2 = (T) this.f154832c;
        this.f154832c = null;
        return t2;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
