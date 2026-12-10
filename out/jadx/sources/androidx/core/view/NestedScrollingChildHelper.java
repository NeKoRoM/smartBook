package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes9.dex */
public class NestedScrollingChildHelper {

    /* JADX INFO: renamed from: a */
    private ViewParent f35953a;

    /* JADX INFO: renamed from: b */
    private ViewParent f35954b;

    /* JADX INFO: renamed from: c */
    private final View f35955c;

    /* JADX INFO: renamed from: d */
    private boolean f35956d;

    /* JADX INFO: renamed from: e */
    private int[] f35957e;

    public NestedScrollingChildHelper(View view) {
        this.f35955c = view;
    }

    /* JADX INFO: renamed from: h */
    private boolean m27805h(int i3, int i4, int i5, int i6, int[] iArr, int i7, int[] iArr2) {
        ViewParent viewParentM27806i;
        int i8;
        int i9;
        int[] iArr3;
        if (!m27818m() || (viewParentM27806i = m27806i(i7)) == null) {
            return false;
        }
        if (i3 == 0 && i4 == 0 && i5 == 0 && i6 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f35955c.getLocationInWindow(iArr);
            i8 = iArr[0];
            i9 = iArr[1];
        } else {
            i8 = 0;
            i9 = 0;
        }
        if (iArr2 == null) {
            int[] iArrM27807j = m27807j();
            iArrM27807j[0] = 0;
            iArrM27807j[1] = 0;
            iArr3 = iArrM27807j;
        } else {
            iArr3 = iArr2;
        }
        ViewParentCompat.m28110d(viewParentM27806i, this.f35955c, i3, i4, i5, i6, i7, iArr3);
        if (iArr != null) {
            this.f35955c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i8;
            iArr[1] = iArr[1] - i9;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    private ViewParent m27806i(int i3) {
        if (i3 == 0) {
            return this.f35953a;
        }
        if (i3 != 1) {
            return null;
        }
        return this.f35954b;
    }

    /* JADX INFO: renamed from: j */
    private int[] m27807j() {
        if (this.f35957e == null) {
            this.f35957e = new int[2];
        }
        return this.f35957e;
    }

    /* JADX INFO: renamed from: o */
    private void m27808o(int i3, ViewParent viewParent) {
        if (i3 == 0) {
            this.f35953a = viewParent;
        } else {
            if (i3 != 1) {
                return;
            }
            this.f35954b = viewParent;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m27809a(float f3, float f4, boolean z2) {
        ViewParent viewParentM27806i;
        if (!m27818m() || (viewParentM27806i = m27806i(0)) == null) {
            return false;
        }
        return ViewParentCompat.m28107a(viewParentM27806i, this.f35955c, f3, f4, z2);
    }

    /* JADX INFO: renamed from: b */
    public boolean m27810b(float f3, float f4) {
        ViewParent viewParentM27806i;
        if (!m27818m() || (viewParentM27806i = m27806i(0)) == null) {
            return false;
        }
        return ViewParentCompat.m28108b(viewParentM27806i, this.f35955c, f3, f4);
    }

    /* JADX INFO: renamed from: c */
    public boolean m27811c(int i3, int i4, int[] iArr, int[] iArr2) {
        return m27812d(i3, i4, iArr, iArr2, 0);
    }

    /* JADX INFO: renamed from: d */
    public boolean m27812d(int i3, int i4, int[] iArr, int[] iArr2, int i5) {
        ViewParent viewParentM27806i;
        int i6;
        int i7;
        if (!m27818m() || (viewParentM27806i = m27806i(i5)) == null) {
            return false;
        }
        if (i3 == 0 && i4 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            this.f35955c.getLocationInWindow(iArr2);
            i6 = iArr2[0];
            i7 = iArr2[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr == null) {
            iArr = m27807j();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        ViewParentCompat.m28109c(viewParentM27806i, this.f35955c, i3, i4, iArr, i5);
        if (iArr2 != null) {
            this.f35955c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i6;
            iArr2[1] = iArr2[1] - i7;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public void m27813e(int i3, int i4, int i5, int i6, int[] iArr, int i7, int[] iArr2) {
        m27805h(i3, i4, i5, i6, iArr, i7, iArr2);
    }

    /* JADX INFO: renamed from: f */
    public boolean m27814f(int i3, int i4, int i5, int i6, int[] iArr) {
        return m27805h(i3, i4, i5, i6, iArr, 0, null);
    }

    /* JADX INFO: renamed from: g */
    public boolean m27815g(int i3, int i4, int i5, int i6, int[] iArr, int i7) {
        return m27805h(i3, i4, i5, i6, iArr, i7, null);
    }

    /* JADX INFO: renamed from: k */
    public boolean m27816k() {
        return m27817l(0);
    }

    /* JADX INFO: renamed from: l */
    public boolean m27817l(int i3) {
        return m27806i(i3) != null;
    }

    /* JADX INFO: renamed from: m */
    public boolean m27818m() {
        return this.f35956d;
    }

    /* JADX INFO: renamed from: n */
    public void m27819n(boolean z2) {
        if (this.f35956d) {
            ViewCompat.m27911Z0(this.f35955c);
        }
        this.f35956d = z2;
    }

    /* JADX INFO: renamed from: p */
    public boolean m27820p(int i3) {
        return m27821q(i3, 0);
    }

    /* JADX INFO: renamed from: q */
    public boolean m27821q(int i3, int i4) {
        if (m27817l(i4)) {
            return true;
        }
        if (!m27818m()) {
            return false;
        }
        View view = this.f35955c;
        for (ViewParent parent = this.f35955c.getParent(); parent != null; parent = parent.getParent()) {
            if (ViewParentCompat.m28112f(parent, view, this.f35955c, i3, i4)) {
                m27808o(i4, parent);
                ViewParentCompat.m28111e(parent, view, this.f35955c, i3, i4);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public void m27822r() {
        m27823s(0);
    }

    /* JADX INFO: renamed from: s */
    public void m27823s(int i3) {
        ViewParent viewParentM27806i = m27806i(i3);
        if (viewParentM27806i != null) {
            ViewParentCompat.m28113g(viewParentM27806i, this.f35955c, i3);
            m27808o(i3, null);
        }
    }
}
