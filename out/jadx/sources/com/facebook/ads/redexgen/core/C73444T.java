package com.facebook.ads.redexgen.core;

import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4T */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C73444T {
    public static String[] A0C = {"zYBO", "VrDNMGAmElYb4SYFj9Lpkrq1UWScNn1g", "4mNmwJxO6cgQvBVSRxGC", "9gqvUwqHV9nyPc72vXSv6mEX866dBdM", "nltTkdARyojUYdv3T0NiqQmXwvESfaB", "A7Q8ygVI07x7oKl7LsiAf8", "TfmPmCKdg", "Y"};
    public int A00;
    public int A01;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public boolean A09;
    public boolean A0B = true;
    public int A02 = 0;
    public boolean A0A = false;
    public List<AbstractC738256> A08 = null;

    private View A00() {
        int size = this.A08.size();
        for (int i3 = 0; i3 < size; i3++) {
            View view = this.A08.get(i3).A0H;
            C73654p c73654p = (C73654p) view.getLayoutParams();
            if (!c73654p.A02()) {
                int i4 = this.A01;
                int size2 = c73654p.A00();
                if (i4 == size2) {
                    A02(view);
                    return view;
                }
            }
        }
        String[] strArr = A0C;
        String str = strArr[3];
        String str2 = strArr[4];
        int length = str.length();
        int size3 = str2.length();
        if (length != size3) {
            throw new RuntimeException();
        }
        A0C[0] = "XAMH";
        return null;
    }

    private final View A01(View view) {
        int size = this.A08.size();
        View view2 = null;
        int i3 = Integer.MAX_VALUE;
        for (int i4 = 0; i4 < size; i4++) {
            View view3 = this.A08.get(i4).A0H;
            C73654p c73654p = (C73654p) view3.getLayoutParams();
            if (view3 != view) {
                boolean zA02 = c73654p.A02();
                if (A0C[1].charAt(18) != 'L') {
                    throw new RuntimeException();
                }
                A0C[2] = "5fjKcvOJD7";
                if (zA02) {
                    continue;
                } else {
                    int iA00 = c73654p.A00();
                    int size2 = this.A01;
                    int i5 = iA00 - size2;
                    int size3 = this.A03;
                    int i6 = i5 * size3;
                    if (i6 >= 0 && i6 < i3) {
                        view2 = view3;
                        i3 = i6;
                        if (i6 == 0) {
                            break;
                        }
                    }
                }
            }
        }
        return view2;
    }

    private final void A02(View view) {
        View closest = A01(view);
        if (closest == null) {
            this.A01 = -1;
        } else {
            this.A01 = ((C73654p) closest.getLayoutParams()).A00();
        }
    }

    public final View A03(C73724w c73724w) {
        if (this.A08 != null) {
            return A00();
        }
        View viewA0G = c73724w.A0G(this.A01);
        this.A01 += this.A03;
        return viewA0G;
    }

    public final void A04() {
        A02(null);
    }

    public final boolean A05(C737953 c737953) {
        return this.A01 >= 0 && this.A01 < c737953.A03();
    }
}
