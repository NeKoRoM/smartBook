package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4P */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RunnableC73404P implements Runnable {
    public static Comparator<C73394O> A04;
    public static byte[] A05;
    public static String[] A06 = {"ZWObiMwNkhaZGfEgqHenCxQvRQCezgXM", "iKaB5ntiNbaiz6tgW", "JplxjEE1IYbCInXXNCkbxZV0", "UEoPOy6vCmPnpiXEMXmcZKvRtDoHf0nN", "JvUlYJe7lgtJoJN1gtwvhyIs", "RcG3r4ysor4dcgCWVGn8CFYsdgQ7jZkt", "cxmAjzJ", "EyohaYHYoMvb6y9gFGiucolIeU60NsdM"};
    public static final ThreadLocal<RunnableC73404P> A07;
    public long A00;
    public long A01;
    public ArrayList<C7980FL> A02 = new ArrayList<>();
    public ArrayList<C73394O> A03 = new ArrayList<>();

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 104);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{105, 109, Ascii.ESC, 117, 94, 72, 79, 94, 95, Ascii.ESC, 107, 73, 94, 93, 94, 79, 88, 83, 100, 96, Ascii.SYN, 102, 68, 83, 80, 83, 66, 85, 94};
    }

    static {
        A03();
        A07 = new ThreadLocal<>();
        A04 = new Comparator<C73394O>() { // from class: com.facebook.ads.redexgen.X.4N
            public static String[] A00 = {"RlDlwXS4AA55AOqx8zmN7uoMQ4", "FglEZvMIBCB6z", "AxTekMmYmWDdJoDxuavW255zDNKNRAPE", "pDpvZxom4p5NfzWuwibdxFCyrgD8wKok", "A10HdUhRMRjxQ62diLF5JQ0qPoODY0oj", "HiaacAz8KFEe90RKULVJfn7mD15J7Igj", "NHRqTP3H9N0qm1ewn1pnzRz0iIE8sZVk", "d5VyinGL3JDhuqMz7l90vG32rgbNgkhM"};

            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final int compare(C73394O c73394o, C73394O c73394o2) {
                if ((c73394o.A03 == null) != (c73394o2.A03 == null)) {
                    C7980FL c7980fl = c73394o.A03;
                    if (A00[1].length() == 18) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A00;
                    strArr[7] = "WTdcF3CBINcFCy4xHoe1W3dXr7HqLtJl";
                    strArr[3] = "sYvRb4Jfa5Xca5GLbtDoWdBBrccl9kaR";
                    return c7980fl == null ? 1 : -1;
                }
                if (c73394o.A04 != c73394o2.A04) {
                    return c73394o.A04 ? -1 : 1;
                }
                int i3 = c73394o2.A02 - c73394o.A02;
                if (i3 != 0) {
                    return i3;
                }
                int i4 = c73394o.A00;
                int deltaViewVelocity = c73394o2.A00;
                int i5 = i4 - deltaViewVelocity;
                if (i5 != 0) {
                    return i5;
                }
                return 0;
            }
        };
    }

    private AbstractC738256 A00(C7980FL c7980fl, int i3, long j3) {
        if (A08(c7980fl, i3)) {
            return null;
        }
        C73724w c73724w = c7980fl.A0r;
        try {
            c7980fl.A1K();
            AbstractC738256 abstractC738256A0I = c73724w.A0I(i3, false, j3);
            if (abstractC738256A0I != null) {
                if (abstractC738256A0I.A0Y() && !abstractC738256A0I.A0Z()) {
                    c73724w.A0T(abstractC738256A0I.A0H);
                } else {
                    c73724w.A0Z(abstractC738256A0I, false);
                }
            }
            return abstractC738256A0I;
        } finally {
            c7980fl.A1m(false);
        }
    }

    private void A02() {
        C73394O c73394o;
        int size = this.A02.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            C7980FL c7980fl = this.A02.get(i4);
            int viewCount = c7980fl.getWindowVisibility();
            if (viewCount == 0) {
                c7980fl.A02.A04(c7980fl, false);
                int viewCount2 = c7980fl.A02.A00;
                i3 += viewCount2;
            }
        }
        this.A03.ensureCapacity(i3);
        int j3 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            C7980FL c7980fl2 = this.A02.get(i5);
            int viewCount3 = c7980fl2.getWindowVisibility();
            if (viewCount3 == 0) {
                C9300au c9300au = c7980fl2.A02;
                int viewCount4 = c9300au.A01;
                int i6 = Math.abs(viewCount4);
                int viewCount5 = c9300au.A02;
                int i7 = i6 + Math.abs(viewCount5);
                for (int i8 = 0; i8 < viewCount * 2; i8 += 2) {
                    int viewCount6 = this.A03.size();
                    if (j3 >= viewCount6) {
                        c73394o = new C73394O();
                        this.A03.add(c73394o);
                    } else {
                        c73394o = this.A03.get(j3);
                    }
                    int totalTaskCount = i8 + 1;
                    int totalTaskIndex = c9300au.A03[totalTaskCount];
                    c73394o.A04 = totalTaskIndex <= i7;
                    c73394o.A02 = i7;
                    c73394o.A00 = totalTaskIndex;
                    c73394o.A03 = c7980fl2;
                    int totalTaskCount2 = c9300au.A03[i8];
                    c73394o.A01 = totalTaskCount2;
                    j3++;
                }
            }
        }
        Collections.sort(this.A03, A04);
    }

    private void A04(long j3) {
        for (int i3 = 0; i3 < i; i3++) {
            C73394O c73394o = this.A03.get(i3);
            if (A06[7].charAt(15) != 'g') {
                throw new RuntimeException();
            }
            A06[6] = "gpZ2KV2";
            C73394O c73394o2 = c73394o;
            if (c73394o2.A03 == null) {
                return;
            }
            A06(c73394o2, j3);
            c73394o2.A00();
        }
    }

    private final void A05(long j3) {
        A02();
        A04(j3);
    }

    private void A06(C73394O c73394o, long j3) {
        AbstractC738256 abstractC738256A00 = A00(c73394o.A03, c73394o.A01, c73394o.A04 ? Long.MAX_VALUE : j3);
        if (abstractC738256A00 != null && abstractC738256A00.A09 != null && abstractC738256A00.A0Y() && !abstractC738256A00.A0Z()) {
            C7980FL c7980fl = abstractC738256A00.A09.get();
            if (A06[3].charAt(4) != 'O') {
                throw new RuntimeException();
            }
            String[] strArr = A06;
            strArr[0] = "y01bdO2VJYUoPT1JEr7HCeGbjhjinZRt";
            strArr[5] = "ogbTL45N3M3fzw26YptkCantwmvhDLLM";
            A07(c7980fl, j3);
        }
    }

    private void A07(C7980FL c7980fl, long j3) {
        if (c7980fl == null) {
            return;
        }
        if (c7980fl.A0C && c7980fl.A01.A06() != 0) {
            c7980fl.A1N();
        }
        C9300au c9300au = c7980fl.A02;
        c9300au.A04(c7980fl, true);
        if (c9300au.A00 != 0) {
            try {
                AbstractC72452q.A01(A01(0, 18, 83));
                c7980fl.A0s.A05(c7980fl.A04);
                for (int i3 = 0; i3 < c9300au.A00 * 2; i3 += 2) {
                    A00(c7980fl, c9300au.A03[i3], j3);
                }
                AbstractC72452q.A00();
            } catch (Throwable th) {
                AbstractC72452q.A00();
                throw th;
            }
        }
    }

    public static boolean A08(C7980FL c7980fl, int i3) {
        int iA06 = c7980fl.A01.A06();
        for (int i4 = 0; i4 < iA06; i4++) {
            AbstractC738256 abstractC738256A0F = C7980FL.A0F(c7980fl.A01.A0A(i4));
            int childCount = abstractC738256A0F.A03;
            if (childCount == i3 && !abstractC738256A0F.A0Z()) {
                return true;
            }
        }
        return false;
    }

    public final void A09(C7980FL c7980fl) {
        this.A02.add(c7980fl);
    }

    public final void A0A(C7980FL c7980fl) {
        this.A02.remove(c7980fl);
    }

    public final void A0B(C7980FL c7980fl, int i3, int i4) {
        if (c7980fl.isAttachedToWindow()) {
            long j3 = this.A01;
            String[] strArr = A06;
            if (strArr[0].charAt(20) != strArr[5].charAt(20)) {
                throw new RuntimeException();
            }
            A06[6] = "T8Y6UBY";
            if (j3 == 0) {
                this.A01 = c7980fl.getNanoTime();
                c7980fl.post(this);
            }
        }
        c7980fl.A02.A03(i3, i4);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC72452q.A01(A01(18, 11, 94));
            if (this.A02.isEmpty()) {
                this.A01 = 0L;
                if (A06[6].length() != 7) {
                    throw new RuntimeException();
                }
                A06[7] = "jOxF3Mzmcdx8L8GgZmI4I6pGAsyGGZV3";
                AbstractC72452q.A00();
                return;
            }
            int size = this.A02.size();
            long jMax = 0;
            for (int i3 = 0; i3 < size; i3++) {
                C7980FL c7980fl = this.A02.get(i3);
                if (c7980fl.getWindowVisibility() == 0) {
                    jMax = Math.max(c7980fl.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.A01 = 0L;
                AbstractC72452q.A00();
            } else {
                A05(TimeUnit.MILLISECONDS.toNanos(jMax) + this.A00);
                this.A01 = 0L;
                AbstractC72452q.A00();
            }
        } catch (Throwable th) {
            this.A01 = 0L;
            AbstractC72452q.A00();
            throw th;
        }
    }
}
