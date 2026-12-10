package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4o */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC73644o {
    public static byte[] A0I;
    public static String[] A0J = {"xyZ8yvYzp3wrHAf7Yx6bEToOMuLBTkeJ", "zRc0P2oS", "sxpemPSbJ0zjH5L170Fpc8WIJnMfTOYM", "JLvxwq6R3Maitb0M5MelMbaPMbiMlz5H", "qno0WD9sdyP92Tf9SwtsGsNlEh6m7cws", "isTf1gingqqcw8OSNjwv80foOygzMJYI", "cYtNYfyLYrQzxoivZChv", "OeXF3cqFYKXlQ2ABbzPAkdUOYZHirWRh"};
    public int A00;
    public C73274C A01;
    public AbstractC737751 A02;
    public C7980FL A03;
    public boolean A08;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public final InterfaceC738559 A0G = new C9291al(this);
    public final InterfaceC738559 A0H = new C9290ak(this);
    public C73875B A04 = new C73875B(this.A0G);
    public C73875B A05 = new C73875B(this.A0H);
    public boolean A09 = false;
    public boolean A07 = false;
    public boolean A06 = false;
    public boolean A0F = true;
    public boolean A0E = true;

    public static String A07(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0I, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 20);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0I = new byte[]{99, -122, -122, -121, -122, 66, 120, -117, -121, -103, 66, -118, -125, -107, 66, 116, -121, -123, -101, -123, -114, -121, -108, 120, -117, -121, -103, 66, -125, -107, 66, -110, -125, -108, -121, -112, -106, 66, -124, -105, -106, 66, -104, -117, -121, -103, 66, -117, -107, 66, -112, -111, -106, 66, -125, 66, -108, -121, -125, -114, 66, -123, -118, -117, -114, -122, 80, 66, 119, -112, -120, -117, -114, -106, -121, -108, -121, -122, 66, -117, -112, -122, -121, -102, 92, -88, -58, -45, -45, -44, -39, -123, -46, -44, -37, -54, -123, -58, -123, -56, -51, -50, -47, -55, -123, -53, -41, -44, -46, -123, -45, -44, -45, -110, -54, -35, -50, -40, -39, -50, -45, -52, -123, -50, -45, -55, -54, -35, -97};
    }

    public abstract int A1d(int i3, C73724w c73724w, C737953 c737953);

    public abstract int A1e(int i3, C73724w c73724w, C737953 c737953);

    public abstract int A1f(C737953 c737953);

    public abstract int A1g(C737953 c737953);

    public abstract int A1h(C737953 c737953);

    public abstract int A1i(C737953 c737953);

    public abstract int A1j(C737953 c737953);

    public abstract int A1k(C737953 c737953);

    public abstract Parcelable A1l();

    public abstract View A1n(View view, int i3, C73724w c73724w, C737953 c737953);

    public abstract C73654p A1o();

    public abstract void A1p(int i3);

    public abstract void A1q(int i3, int i4, C737953 c737953, InterfaceC73624m interfaceC73624m);

    public abstract void A1r(int i3, InterfaceC73624m interfaceC73624m);

    public abstract void A1s(Parcelable parcelable);

    public abstract void A1u(C73724w c73724w, C737953 c737953);

    public abstract void A1x(C7980FL c7980fl, C737953 c737953, int i3);

    public abstract boolean A1z();

    public abstract boolean A20();

    public abstract boolean A21();

    public abstract boolean A22();

    static {
        A08();
    }

    public static int A00(int i3, int i4, int i5) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        switch (mode) {
            case Integer.MIN_VALUE:
                int iMax = Math.max(i4, i5);
                int size2 = A0J[1].length();
                if (size2 != 8) {
                    throw new RuntimeException();
                }
                A0J[1] = "W1fJ2ceK";
                int mode2 = Math.min(size, iMax);
                return mode2;
            case 1073741824:
                return size;
            default:
                int mode3 = Math.max(i4, i5);
                return mode3;
        }
    }

    public static int A01(int i3, int i4, int i5, int i6, boolean z2) {
        int iMax = Math.max(0, i3 - i5);
        int i7 = 0;
        int resultMode = 0;
        if (z2) {
            if (i6 >= 0) {
                i7 = i6;
                resultMode = 1073741824;
            } else if (i6 == -1) {
                switch (i4) {
                    case Integer.MIN_VALUE:
                    case 1073741824:
                        i7 = iMax;
                        resultMode = i4;
                        break;
                    case 0:
                        i7 = 0;
                        resultMode = 0;
                        break;
                }
            } else if (i6 == -2) {
                i7 = 0;
                resultMode = 0;
            }
        } else if (i6 >= 0) {
            i7 = i6;
            resultMode = 1073741824;
        } else if (i6 == -1) {
            i7 = iMax;
            resultMode = i4;
        } else if (i6 == -2) {
            i7 = iMax;
            resultMode = (i4 == Integer.MIN_VALUE || i4 == 1073741824) ? Integer.MIN_VALUE : 0;
        }
        int size = View.MeasureSpec.makeMeasureSpec(i7, resultMode);
        return size;
    }

    private final int A02(View view) {
        return ((C73654p) view.getLayoutParams()).A03.bottom;
    }

    private final int A03(View view) {
        return ((C73654p) view.getLayoutParams()).A03.left;
    }

    private final int A04(View view) {
        return ((C73654p) view.getLayoutParams()).A03.right;
    }

    private final int A05(View view) {
        return ((C73654p) view.getLayoutParams()).A03.top;
    }

    private final int A06(C73724w c73724w, C737953 c737953) {
        return 0;
    }

    private final void A09(int i3) {
        A0C(i3, A0t(i3));
    }

    private final void A0A(int i3) {
        View child = A0t(i3);
        if (child != null) {
            this.A01.A0D(i3);
        }
    }

    private final void A0B(int i3, int i4) {
        View view = A0t(i3);
        if (view != null) {
            A09(i3);
            A0E(view, i4);
            String[] strArr = A0J;
            if (strArr[2].charAt(30) != strArr[5].charAt(30)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0J;
            strArr2[0] = "fev5lwy8caKDFGGcVLFTWETO5UF90dOq";
            strArr2[7] = "EDoCIrgXqzBYQTf4WlngJinORtzJmrfl";
            return;
        }
        throw new IllegalArgumentException(A07(85, 44, 81) + i3 + this.A03.toString());
    }

    private void A0C(int i3, View view) {
        this.A01.A0C(i3);
    }

    private final void A0D(View view) {
        this.A01.A0F(view);
    }

    private final void A0E(View view, int i3) {
        A0F(view, i3, (C73654p) view.getLayoutParams());
    }

    private final void A0F(View view, int i3, C73654p c73654p) {
        AbstractC738256 abstractC738256A0F = C7980FL.A0F(view);
        if (abstractC738256A0F.A0a()) {
            this.A03.A0t.A09(abstractC738256A0F);
        } else {
            this.A03.A0t.A0A(abstractC738256A0F);
        }
        this.A01.A0H(view, i3, c73654p, abstractC738256A0F.A0a());
    }

    private void A0G(View view, int i3, boolean z2) {
        AbstractC738256 abstractC738256A0F = C7980FL.A0F(view);
        if (z2 || abstractC738256A0F.A0a()) {
            this.A03.A0t.A09(abstractC738256A0F);
        } else {
            this.A03.A0t.A0A(abstractC738256A0F);
        }
        C73654p c73654p = (C73654p) view.getLayoutParams();
        if (abstractC738256A0F.A0g() || abstractC738256A0F.A0b()) {
            if (abstractC738256A0F.A0b()) {
                abstractC738256A0F.A0S();
            } else {
                abstractC738256A0F.A0O();
            }
            this.A01.A0H(view, i3, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            C7980FL c7980fl = this.A03;
            if (A0J[3].charAt(19) == 'k') {
                throw new RuntimeException();
            }
            A0J[4] = "uqKRxBtg59XPGVJDkfwEUsBOgdJYSppJ";
            if (parent == c7980fl) {
                int currentIndex = this.A01.A07(view);
                if (i3 == -1) {
                    i3 = this.A01.A05();
                }
                if (currentIndex != -1) {
                    if (currentIndex != i3) {
                        this.A03.A06.A0B(currentIndex, i3);
                    }
                } else {
                    throw new IllegalStateException(A07(0, 85, 14) + this.A03.indexOfChild(view) + this.A03.A1H());
                }
            } else {
                this.A01.A0I(view, i3, false);
                c73654p.A01 = true;
                AbstractC737751 abstractC737751 = this.A02;
                if (A0J[4].charAt(12) == 'v') {
                    throw new RuntimeException();
                }
                A0J[6] = "si9YLNjLFs";
                if (abstractC737751 != null && this.A02.A0F()) {
                    this.A02.A0C(view);
                }
            }
        }
        if (c73654p.A02) {
            View view2 = abstractC738256A0F.A0H;
            if (A0J[1].length() != 8) {
                throw new RuntimeException();
            }
            A0J[1] = "bg493IDm";
            view2.invalidate();
            c73654p.A02 = false;
        }
    }

    private final void A0H(View view, Rect rect) {
        C7980FL.A0o(view, rect);
    }

    private void A0J(C73724w c73724w, int i3, View view) {
        AbstractC738256 abstractC738256A0F = C7980FL.A0F(view);
        if (abstractC738256A0F.A0f()) {
            return;
        }
        if (abstractC738256A0F.A0Z()) {
            boolean zA0a = abstractC738256A0F.A0a();
            if (A0J[3].charAt(19) == 'k') {
                throw new RuntimeException();
            }
            String[] strArr = A0J;
            strArr[2] = "wfzQKDpvqCerNRZHLtQvgaB031c5C1YU";
            strArr[5] = "KgFz3HBRwd8cETJWtdM1PF8pjKUjBKYl";
            if (!zA0a && !this.A03.A04.A0A()) {
                A0A(i3);
                c73724w.A0X(abstractC738256A0F);
                return;
            }
        }
        A09(i3);
        c73724w.A0S(view);
        this.A03.A0t.A0C(abstractC738256A0F);
    }

    private final void A0K(C73724w c73724w, C737953 c737953, AccessibilityEvent accessibilityEvent) {
        if (this.A03 == null || accessibilityEvent == null) {
            return;
        }
        boolean z2 = true;
        if (!this.A03.canScrollVertically(1) && !this.A03.canScrollVertically(-1) && !this.A03.canScrollHorizontally(-1) && !this.A03.canScrollHorizontally(1)) {
            z2 = false;
        }
        accessibilityEvent.setScrollable(z2);
        if (this.A03.A04 != null) {
            accessibilityEvent.setItemCount(this.A03.A04.A0E());
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    /* JADX WARN: Code duplicated, block: B:8:0x002d  */
    private final void A0L(C73724w c73724w, C737953 c737953, C73073s c73073s) {
        if (this.A03.canScrollVertically(-1)) {
            c73073s.A0N(Segment.SIZE);
            c73073s.A0R(true);
        } else {
            boolean zCanScrollHorizontally = this.A03.canScrollHorizontally(-1);
            if (A0J[3].charAt(19) == 'k') {
                throw new RuntimeException();
            }
            String[] strArr = A0J;
            strArr[2] = "KDPDh71uiY9dw6lSrmH00w2HuhKAvOYl";
            strArr[5] = "F84YzGx02ov8ufnexIEGkhiaGhnINbYS";
            if (zCanScrollHorizontally) {
                c73073s.A0N(Segment.SIZE);
                c73073s.A0R(true);
            }
        }
        if (this.A03.canScrollVertically(1)) {
            c73073s.A0N(4096);
            c73073s.A0R(true);
        } else {
            C7980FL c7980fl = this.A03;
            if (A0J[3].charAt(19) != 'k') {
                A0J[6] = "8s5rDkFpP";
                if (c7980fl.canScrollHorizontally(1)) {
                    c73073s.A0N(4096);
                    c73073s.A0R(true);
                }
            } else {
                String[] strArr2 = A0J;
                strArr2[2] = "3WqpoC752q4h2Wya5fT3BPHdY3ZkhgYP";
                strArr2[5] = "HauWKBzmz4VUJQZuXSWVI1MWGOc6zBYt";
                if (c7980fl.canScrollHorizontally(1)) {
                    c73073s.A0N(4096);
                    c73073s.A0R(true);
                }
            }
        }
        C73043p collectionInfo = C73043p.A00(A0r(c73724w, c737953), A0q(c73724w, c737953), A0P(c73724w, c737953), A06(c73724w, c737953));
        c73073s.A0P(collectionInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0M(AbstractC737751 abstractC737751) {
        if (this.A02 == abstractC737751) {
            this.A02 = null;
        }
    }

    private final boolean A0N() {
        return this.A02 != null && this.A02.A0F();
    }

    public static boolean A0O(int i3, int i4, int i5) {
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (i5 > 0 && i3 != i5) {
            return false;
        }
        switch (mode) {
            case Integer.MIN_VALUE:
                return size >= i3;
            case 0:
                return true;
            case 1073741824:
                return size == i3;
            default:
                return false;
        }
    }

    private final boolean A0P(C73724w c73724w, C737953 c737953) {
        return false;
    }

    private final boolean A0Q(C73724w c73724w, C737953 c737953, int i3, Bundle bundle) {
        if (this.A03 == null) {
            return false;
        }
        int hScroll = 0;
        int i4 = 0;
        switch (i3) {
            case 4096:
                if (this.A03.canScrollVertically(1)) {
                    int hScroll2 = A0X();
                    int vScroll = A0g();
                    int hScroll3 = hScroll2 - vScroll;
                    int vScroll2 = A0d();
                    hScroll = hScroll3 - vScroll2;
                }
                if (this.A03.canScrollHorizontally(1)) {
                    int iA0h = A0h();
                    int vScroll3 = A0e();
                    int i5 = iA0h - vScroll3;
                    int vScroll4 = A0f();
                    i4 = i5 - vScroll4;
                }
                break;
            case Segment.SIZE /* 8192 */:
                if (this.A03.canScrollVertically(-1)) {
                    int hScroll4 = A0X();
                    int vScroll5 = A0g();
                    int hScroll5 = hScroll4 - vScroll5;
                    int vScroll6 = A0d();
                    hScroll = -(hScroll5 - vScroll6);
                }
                if (this.A03.canScrollHorizontally(-1)) {
                    int iA0h2 = A0h();
                    int vScroll7 = A0e();
                    int i6 = iA0h2 - vScroll7;
                    int vScroll8 = A0f();
                    i4 = -(i6 - vScroll8);
                }
                break;
        }
        if (hScroll == 0 && i4 == 0) {
            return false;
        }
        this.A03.scrollBy(i4, hScroll);
        return true;
    }

    private final boolean A0R(C73724w c73724w, C737953 c737953, View view, int i3, Bundle bundle) {
        return false;
    }

    private boolean A0S(C7980FL c7980fl, int i3, int i4) {
        View focusedChild = c7980fl.getFocusedChild();
        if (focusedChild == null) {
            return false;
        }
        int parentBottom = A0e();
        int parentRight = A0g();
        int parentTop = A0h();
        int parentTop2 = parentTop - A0f();
        int parentLeft = A0X();
        int parentLeft2 = parentLeft - A0d();
        Rect rect = this.A03.A0p;
        A0H(focusedChild, rect);
        if (rect.left - i3 >= parentTop2 || rect.right - i3 <= parentBottom || rect.top - i4 >= parentLeft2 || rect.bottom - i4 <= parentRight) {
            return false;
        }
        return true;
    }

    @Deprecated
    private final boolean A0T(C7980FL c7980fl, View view, View view2) {
        return A0N() || c7980fl.A1q();
    }

    private int[] A0U(View view, Rect rect) {
        int[] iArr = new int[2];
        int offScreenRight = A0e();
        int offScreenTop = A0g();
        int dy = A0h() - A0f();
        int offScreenLeft = A0X() - A0d();
        int childBottom = (view.getLeft() + rect.left) - view.getScrollX();
        int childRight = (view.getTop() + rect.top) - view.getScrollY();
        int childLeft = rect.width() + childBottom;
        int parentLeft = rect.height();
        int parentBottom = Math.min(0, childBottom - offScreenRight);
        int parentRight = Math.min(0, childRight - offScreenTop);
        int parentTop = Math.max(0, childLeft - dy);
        int parentLeft2 = Math.max(0, (parentLeft + childRight) - offScreenLeft);
        if (A0a() == 1) {
            if (parentTop == 0) {
                parentTop = Math.max(parentBottom, childLeft - dy);
            }
        } else {
            parentTop = parentBottom != 0 ? parentBottom : Math.min(childBottom - offScreenRight, parentTop);
        }
        if (parentRight == 0) {
            parentRight = Math.min(childRight - offScreenTop, parentLeft2);
        }
        iArr[0] = parentTop;
        iArr[1] = parentRight;
        return iArr;
    }

    public final int A0V() {
        return -1;
    }

    public final int A0W() {
        if (this.A01 != null) {
            return this.A01.A05();
        }
        return 0;
    }

    public final int A0X() {
        return this.A0A;
    }

    public final int A0Y() {
        return this.A0B;
    }

    public final int A0Z() {
        AbstractC73524c a3;
        if (this.A03 != null) {
            C7980FL c7980fl = this.A03;
            if (A0J[3].charAt(19) == 'k') {
                throw new RuntimeException();
            }
            A0J[4] = "NhHtbEzlhB3n2IblVpNcmlHtdyAdrFMd";
            a3 = c7980fl.getAdapter();
        } else {
            a3 = null;
        }
        if (a3 != null) {
            return a3.A0E();
        }
        return 0;
    }

    public final int A0a() {
        return AbstractC72833T.A01(this.A03);
    }

    public final int A0b() {
        return AbstractC72833T.A02(this.A03);
    }

    public final int A0c() {
        return AbstractC72833T.A03(this.A03);
    }

    public final int A0d() {
        if (this.A03 != null) {
            return this.A03.getPaddingBottom();
        }
        return 0;
    }

    public final int A0e() {
        if (this.A03 != null) {
            return this.A03.getPaddingLeft();
        }
        return 0;
    }

    public final int A0f() {
        if (this.A03 != null) {
            return this.A03.getPaddingRight();
        }
        return 0;
    }

    public final int A0g() {
        if (this.A03 != null) {
            return this.A03.getPaddingTop();
        }
        return 0;
    }

    public final int A0h() {
        return this.A0C;
    }

    public final int A0i() {
        return this.A0D;
    }

    public final int A0j(View view) {
        return view.getBottom() + A02(view);
    }

    public final int A0k(View view) {
        return view.getLeft() - A03(view);
    }

    public final int A0l(View view) {
        Rect rect = ((C73654p) view.getLayoutParams()).A03;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public final int A0m(View view) {
        Rect rect = ((C73654p) view.getLayoutParams()).A03;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public final int A0n(View view) {
        return view.getRight() + A04(view);
    }

    public final int A0o(View view) {
        return view.getTop() - A05(view);
    }

    public final int A0p(View view) {
        return ((C73654p) view.getLayoutParams()).A00();
    }

    public int A0q(C73724w c73724w, C737953 c737953) {
        if (this.A03 == null || this.A03.A04 == null || !A20()) {
            return 1;
        }
        return this.A03.A04.A0E();
    }

    public int A0r(C73724w c73724w, C737953 c737953) {
        if (this.A03 == null || this.A03.A04 == null || !A21()) {
            return 1;
        }
        return this.A03.A04.A0E();
    }

    public final View A0s() {
        View focusedChild;
        if (this.A03 == null || (focusedChild = this.A03.getFocusedChild()) == null || this.A01.A0K(focusedChild)) {
            return null;
        }
        return focusedChild;
    }

    public final View A0t(int i3) {
        if (this.A01 != null) {
            return this.A01.A09(i3);
        }
        return null;
    }

    public final View A0u(View view, int i3) {
        return null;
    }

    public C73654p A0v(Context context, AttributeSet attributeSet) {
        return new C73654p(context, attributeSet);
    }

    public C73654p A0w(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C73654p) {
            return new C73654p((C73654p) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C73654p((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C73654p(layoutParams);
    }

    public final void A0x() {
        if (this.A02 != null) {
            this.A02.A09();
        }
    }

    public final void A0y() {
        if (this.A03 != null) {
            this.A03.requestLayout();
        }
    }

    public final void A0z(int i3) {
        if (this.A03 != null) {
            this.A03.A1T(i3);
        }
    }

    public final void A10(int i3) {
        if (this.A03 != null) {
            this.A03.A1U(i3);
        }
    }

    public final void A11(int i3, int i4) {
        this.A0C = View.MeasureSpec.getSize(i3);
        this.A0D = View.MeasureSpec.getMode(i3);
        if (this.A0D == 0 && !C7980FL.A1B) {
            this.A0C = 0;
        }
        this.A0A = View.MeasureSpec.getSize(i4);
        this.A0B = View.MeasureSpec.getMode(i4);
        if (this.A0B == 0 && !C7980FL.A1B) {
            this.A0A = 0;
        }
    }

    public final void A12(int i3, int i4) {
        int iA0W = A0W();
        if (iA0W == 0) {
            this.A03.A1a(i3, i4);
            String[] strArr = A0J;
            String str = strArr[2];
            String str2 = strArr[5];
            int iCharAt = str.charAt(30);
            int count = str2.charAt(30);
            if (iCharAt != count) {
                throw new RuntimeException();
            }
            A0J[1] = "XwkGDyjU";
            return;
        }
        int i5 = Integer.MAX_VALUE;
        int i6 = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        int maxX = Integer.MIN_VALUE;
        for (int i7 = 0; i7 < iA0W; i7++) {
            View viewA0t = A0t(i7);
            Rect rect = this.A03.A0p;
            A0H(viewA0t, rect);
            int count2 = rect.left;
            if (count2 < i5) {
                i5 = rect.left;
            }
            int count3 = rect.right;
            if (count3 > maxY) {
                maxY = rect.right;
            }
            int count4 = rect.top;
            if (count4 < i6) {
                i6 = rect.top;
            }
            int count5 = rect.bottom;
            if (count5 > maxX) {
                maxX = rect.bottom;
            }
        }
        this.A03.A0p.set(i5, i6, maxY, maxX);
        A15(this.A03.A0p, i3, i4);
    }

    public final void A13(int i3, int i4) {
        this.A03.setMeasuredDimension(i3, i4);
    }

    public final void A14(int i3, C73724w c73724w) {
        View view = A0t(i3);
        A0A(i3);
        c73724w.A0T(view);
    }

    public void A15(Rect rect, int i3, int i4) {
        int usedHeight = rect.width() + A0e() + A0f();
        int iHeight = rect.height();
        int usedWidth = A0g();
        int i5 = iHeight + usedWidth;
        int usedWidth2 = A0d();
        int width = i5 + usedWidth2;
        int usedWidth3 = A0c();
        int usedHeight2 = A00(i3, usedHeight, usedWidth3);
        int usedWidth4 = A0b();
        A13(usedHeight2, A00(i4, width, usedWidth4));
    }

    public final void A16(View view) {
        A18(view, -1);
    }

    public final void A17(View view) {
        A19(view, -1);
    }

    public final void A18(View view, int i3) {
        A0G(view, i3, true);
    }

    public final void A19(View view, int i3) {
        A0G(view, i3, false);
    }

    public final void A1A(View view, int i3, int i4) {
        C73654p c73654p = (C73654p) view.getLayoutParams();
        Rect rectA1D = this.A03.A1D(view);
        int i5 = i3 + rectA1D.left + rectA1D.right;
        int i6 = i4 + rectA1D.top + rectA1D.bottom;
        int iA01 = A01(A0h(), A0i(), A0e() + A0f() + c73654p.leftMargin + c73654p.rightMargin + i5, c73654p.width, A20());
        int iA0X = A0X();
        int iA0Y = A0Y();
        int widthSpec = A0g();
        int iA02 = A01(iA0X, iA0Y, widthSpec + A0d() + c73654p.topMargin + c73654p.bottomMargin + i6, c73654p.height, A21());
        if (A1W(view, iA01, iA02, c73654p)) {
            view.measure(iA01, iA02);
        }
    }

    public final void A1B(View view, int i3, int i4, int i5, int i6) {
        C73654p c73654p = (C73654p) view.getLayoutParams();
        Rect rect = c73654p.A03;
        view.layout(rect.left + i3 + c73654p.leftMargin, rect.top + i4 + c73654p.topMargin, (i5 - rect.right) - c73654p.rightMargin, (i6 - rect.bottom) - c73654p.bottomMargin);
    }

    public final void A1C(View view, C73073s c73073s) {
        AbstractC738256 abstractC738256A0F = C7980FL.A0F(view);
        if (abstractC738256A0F != null) {
            boolean zA0a = abstractC738256A0F.A0a();
            if (A0J[4].charAt(12) == 'v') {
                throw new RuntimeException();
            }
            A0J[1] = "uJMRqraa";
            if (!zA0a && !this.A01.A0K(abstractC738256A0F.A0H)) {
                A1K(this.A03.A0r, this.A03.A0s, view, c73073s);
            }
        }
    }

    public final void A1D(View view, C73724w c73724w) {
        A0D(view);
        c73724w.A0T(view);
    }

    public final void A1E(View view, boolean z2, Rect rect) {
        Matrix matrix;
        if (z2) {
            Rect rect2 = ((C73654p) view.getLayoutParams()).A03;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        } else {
            rect.set(0, 0, view.getWidth(), view.getHeight());
        }
        C7980FL c7980fl = this.A03;
        String[] strArr = A0J;
        if (strArr[0].charAt(23) != strArr[7].charAt(23)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0J;
        strArr2[0] = "0LJ8GvUexdNG1AG11Ii0XfPOyD5lBlCr";
        strArr2[7] = "NwYNIOYDHD2wNBVOHxFlNgVOQtOI4Jp5";
        if (c7980fl != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.A03.A0q;
            rectF.set(rect);
            matrix.mapRect(rectF);
            int iFloor = (int) Math.floor(rectF.left);
            int iFloor2 = (int) Math.floor(rectF.top);
            double d3 = rectF.right;
            if (A0J[6].length() == 15) {
                throw new RuntimeException();
            }
            String[] strArr3 = A0J;
            strArr3[0] = "AxZOVdXnwoPa2hByvRQIxFpOdsFmpigD";
            strArr3[7] = "eNbgBcin3tlOsNhY3b3xdMmObUbY1NrP";
            rect.set(iFloor, iFloor2, (int) Math.ceil(d3), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public final void A1F(C73073s c73073s) {
        A0L(this.A03.A0r, this.A03.A0s, c73073s);
    }

    public final void A1G(C73724w c73724w) {
        int iA0E = c73724w.A0E();
        for (int i3 = iA0E - 1; i3 >= 0; i3--) {
            View viewA0F = c73724w.A0F(i3);
            AbstractC738256 abstractC738256A0F = C7980FL.A0F(viewA0F);
            if (!abstractC738256A0F.A0f()) {
                abstractC738256A0F.A0X(false);
                if (abstractC738256A0F.A0c()) {
                    this.A03.removeDetachedView(viewA0F, false);
                }
                if (this.A03.A05 != null) {
                    this.A03.A05.A0K(abstractC738256A0F);
                }
                abstractC738256A0F.A0X(true);
                c73724w.A0R(viewA0F);
            }
        }
        c73724w.A0L();
        if (iA0E > 0) {
            this.A03.invalidate();
        }
    }

    public final void A1H(C73724w c73724w) {
        int childCount = A0W();
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            A0J(c73724w, i3, A0t(i3));
        }
    }

    public final void A1I(C73724w c73724w) {
        for (int iA0W = A0W() - 1; iA0W >= 0; iA0W--) {
            if (!C7980FL.A0F(A0t(iA0W)).A0f()) {
                A14(iA0W, c73724w);
            }
        }
    }

    public void A1J(C73724w c73724w, C737953 c737953, int i3, int i4) {
        this.A03.A1a(i3, i4);
    }

    public void A1K(C73724w c73724w, C737953 c737953, View view, C73073s c73073s) {
        C73053q itemInfo = C73053q.A00(A21() ? A0p(view) : 0, 1, A20() ? A0p(view) : 0, 1, false, false);
        c73073s.A0Q(itemInfo);
    }

    public final void A1L(AbstractC737751 abstractC737751) {
        if (this.A02 != null) {
            AbstractC737751 abstractC737752 = this.A02;
            if (A0J[4].charAt(12) == 'v') {
                throw new RuntimeException();
            }
            A0J[6] = RequestConfiguration.MAX_AD_CONTENT_RATING_G;
            if (abstractC737751 != abstractC737752 && this.A02.A0F()) {
                AbstractC737751 abstractC737753 = this.A02;
                if (A0J[6].length() != 15) {
                    A0J[3] = "jdqDA9lv9LoPYcF6nkiuFYbBQf2p3Jna";
                    abstractC737753.A09();
                } else {
                    String[] strArr = A0J;
                    strArr[0] = "CfhUeeIqQu1BzHSX9SgRD70OnW7YoiZA";
                    strArr[7] = "rBLjTriW7e2LTgD4knhZEnVORkWVeovT";
                    abstractC737753.A09();
                }
            }
        }
        this.A02 = abstractC737751;
        this.A02.A0D(this.A03, this);
    }

    public void A1M(C7980FL c7980fl) {
    }

    public final void A1N(C7980FL c7980fl) {
        this.A07 = true;
    }

    public final void A1O(C7980FL c7980fl) {
        A11(View.MeasureSpec.makeMeasureSpec(c7980fl.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(c7980fl.getHeight(), 1073741824));
    }

    public final void A1P(C7980FL c7980fl) {
        if (c7980fl == null) {
            this.A03 = null;
            this.A01 = null;
            this.A0C = 0;
            this.A0A = 0;
        } else {
            this.A03 = c7980fl;
            this.A01 = c7980fl.A01;
            this.A0C = c7980fl.getWidth();
            this.A0A = c7980fl.getHeight();
        }
        this.A0D = 1073741824;
        this.A0B = 1073741824;
    }

    public final void A1Q(C7980FL c7980fl, C73724w c73724w) {
        this.A07 = false;
        A1w(c7980fl, c73724w);
    }

    public final void A1R(boolean z2) {
        this.A06 = z2;
    }

    public final boolean A1S() {
        int iA0W = A0W();
        for (int i3 = 0; i3 < iA0W; i3++) {
            ViewGroup.LayoutParams layoutParams = A0t(i3).getLayoutParams();
            int childCount = layoutParams.width;
            if (childCount < 0) {
                int childCount2 = layoutParams.height;
                if (childCount2 < 0) {
                    return true;
                }
            }
        }
        if (A0J[4].charAt(12) == 'v') {
            throw new RuntimeException();
        }
        A0J[3] = "WAOKNqtGQ8ovYE750tJA7vys4k4qcWl2";
        return false;
    }

    public final boolean A1T() {
        return this.A03 != null && this.A03.A0B;
    }

    public final boolean A1U() {
        return this.A0E;
    }

    public final boolean A1V(int i3, Bundle bundle) {
        return A0Q(this.A03.A0r, this.A03.A0s, i3, bundle);
    }

    public final boolean A1W(View view, int i3, int i4, C73654p c73654p) {
        if (!view.isLayoutRequested()) {
            boolean z2 = this.A0F;
            String[] strArr = A0J;
            if (strArr[0].charAt(23) != strArr[7].charAt(23)) {
                throw new RuntimeException();
            }
            A0J[4] = "WuiXnf3Uz62WBJXd3E4QIRzbwyGUV3fL";
            if (z2 && A0O(view.getWidth(), i3, c73654p.width) && A0O(view.getHeight(), i4, c73654p.height)) {
                return false;
            }
        }
        return true;
    }

    public final boolean A1X(View view, int i3, Bundle bundle) {
        return A0R(this.A03.A0r, this.A03.A0s, view, i3, bundle);
    }

    public boolean A1Y(C73654p c73654p) {
        return c73654p != null;
    }

    public final boolean A1Z(C7980FL c7980fl, View view, Rect rect, boolean z2) {
        return A1a(c7980fl, view, rect, z2, false);
    }

    public final boolean A1a(C7980FL c7980fl, View view, Rect rect, boolean z2, boolean z3) {
        int[] scrollAmount = A0U(view, rect);
        int i3 = scrollAmount[0];
        int i4 = scrollAmount[1];
        if ((z3 && !A0S(c7980fl, i3, i4)) || (i3 == 0 && i4 == 0)) {
            return false;
        }
        if (z2) {
            c7980fl.scrollBy(i3, i4);
        } else {
            c7980fl.A1c(i3, i4);
        }
        return true;
    }

    public final boolean A1b(C7980FL c7980fl, C737953 c737953, View view, View view2) {
        return A0T(c7980fl, view, view2);
    }

    public final boolean A1c(C7980FL c7980fl, ArrayList<View> views, int i3, int i4) {
        return false;
    }

    public View A1m(int i3) {
        int iA0W = A0W();
        for (int i4 = 0; i4 < iA0W; i4++) {
            View child = A0t(i4);
            AbstractC738256 abstractC738256A0F = C7980FL.A0F(child);
            if (abstractC738256A0F != null) {
                int childCount = abstractC738256A0F.A0I();
                if (childCount == i3 && !abstractC738256A0F.A0f() && (this.A03.A0s.A07() || !abstractC738256A0F.A0a())) {
                    return child;
                }
            }
        }
        return null;
    }

    public void A1t(AccessibilityEvent accessibilityEvent) {
        A0K(this.A03.A0r, this.A03.A0s, accessibilityEvent);
    }

    public void A1v(C737953 c737953) {
    }

    public void A1w(C7980FL c7980fl, C73724w c73724w) {
    }

    public void A1y(String str) {
        if (this.A03 != null) {
            this.A03.A1l(str);
        }
    }
}
