package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class ScrollEventAdapter extends RecyclerView.OnScrollListener {

    /* JADX INFO: renamed from: a */
    private ViewPager2.OnPageChangeCallback f48238a;

    /* JADX INFO: renamed from: b */
    private final ViewPager2 f48239b;

    /* JADX INFO: renamed from: c */
    private final RecyclerView f48240c;

    /* JADX INFO: renamed from: d */
    private final LinearLayoutManager f48241d;

    /* JADX INFO: renamed from: e */
    private int f48242e;

    /* JADX INFO: renamed from: f */
    private int f48243f;

    /* JADX INFO: renamed from: g */
    private ScrollEventValues f48244g;

    /* JADX INFO: renamed from: h */
    private int f48245h;

    /* JADX INFO: renamed from: i */
    private int f48246i;

    /* JADX INFO: renamed from: j */
    private boolean f48247j;

    /* JADX INFO: renamed from: k */
    private boolean f48248k;

    /* JADX INFO: renamed from: l */
    private boolean f48249l;

    /* JADX INFO: renamed from: m */
    private boolean f48250m;

    /* JADX INFO: loaded from: classes3.dex */
    private static final class ScrollEventValues {

        /* JADX INFO: renamed from: a */
        int f48251a;

        /* JADX INFO: renamed from: b */
        float f48252b;

        /* JADX INFO: renamed from: c */
        int f48253c;

        ScrollEventValues() {
        }

        /* JADX INFO: renamed from: a */
        void m41387a() {
            this.f48251a = -1;
            this.f48252b = 0.0f;
            this.f48253c = 0;
        }
    }

    ScrollEventAdapter(ViewPager2 viewPager2) {
        this.f48239b = viewPager2;
        RecyclerView recyclerView = viewPager2.f48264l;
        this.f48240c = recyclerView;
        this.f48241d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f48244g = new ScrollEventValues();
        m41377l();
    }

    /* JADX INFO: renamed from: a */
    private void m41372a(int i3, float f3, int i4) {
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f48238a;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.onPageScrolled(i3, f3, i4);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m41373b(int i3) {
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f48238a;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.onPageSelected(i3);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m41374c(int i3) {
        if ((this.f48242e == 3 && this.f48243f == 0) || this.f48243f == i3) {
            return;
        }
        this.f48243f = i3;
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f48238a;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.onPageScrollStateChanged(i3);
        }
    }

    /* JADX INFO: renamed from: d */
    private int m41375d() {
        return this.f48241d.findFirstVisibleItemPosition();
    }

    /* JADX INFO: renamed from: i */
    private boolean m41376i() {
        int i3 = this.f48242e;
        return i3 == 1 || i3 == 4;
    }

    /* JADX INFO: renamed from: l */
    private void m41377l() {
        this.f48242e = 0;
        this.f48243f = 0;
        this.f48244g.m41387a();
        this.f48245h = -1;
        this.f48246i = -1;
        this.f48247j = false;
        this.f48248k = false;
        this.f48250m = false;
        this.f48249l = false;
    }

    /* JADX INFO: renamed from: n */
    private void m41378n(boolean z2) {
        this.f48250m = z2;
        this.f48242e = z2 ? 4 : 1;
        int i3 = this.f48246i;
        if (i3 != -1) {
            this.f48245h = i3;
            this.f48246i = -1;
        } else if (this.f48245h == -1) {
            this.f48245h = m41375d();
        }
        m41374c(1);
    }

    /* JADX INFO: renamed from: o */
    private void m41379o() {
        int top;
        ScrollEventValues scrollEventValues = this.f48244g;
        int iFindFirstVisibleItemPosition = this.f48241d.findFirstVisibleItemPosition();
        scrollEventValues.f48251a = iFindFirstVisibleItemPosition;
        if (iFindFirstVisibleItemPosition == -1) {
            scrollEventValues.m41387a();
            return;
        }
        View viewFindViewByPosition = this.f48241d.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            scrollEventValues.m41387a();
            return;
        }
        int leftDecorationWidth = this.f48241d.getLeftDecorationWidth(viewFindViewByPosition);
        int rightDecorationWidth = this.f48241d.getRightDecorationWidth(viewFindViewByPosition);
        int topDecorationHeight = this.f48241d.getTopDecorationHeight(viewFindViewByPosition);
        int bottomDecorationHeight = this.f48241d.getBottomDecorationHeight(viewFindViewByPosition);
        ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = viewFindViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = viewFindViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        if (this.f48241d.getOrientation() == 0) {
            top = (viewFindViewByPosition.getLeft() - leftDecorationWidth) - this.f48240c.getPaddingLeft();
            if (this.f48239b.m41396e()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewFindViewByPosition.getTop() - topDecorationHeight) - this.f48240c.getPaddingTop();
        }
        int i3 = -top;
        scrollEventValues.f48253c = i3;
        if (i3 >= 0) {
            scrollEventValues.f48252b = height == 0 ? 0.0f : i3 / height;
        } else {
            if (!new AnimateLayoutChangeDetector(this.f48241d).m41362d()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(scrollEventValues.f48253c)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }

    /* JADX INFO: renamed from: e */
    double m41380e() {
        m41379o();
        ScrollEventValues scrollEventValues = this.f48244g;
        return ((double) scrollEventValues.f48251a) + ((double) scrollEventValues.f48252b);
    }

    /* JADX INFO: renamed from: f */
    int m41381f() {
        return this.f48243f;
    }

    /* JADX INFO: renamed from: g */
    boolean m41382g() {
        return this.f48250m;
    }

    /* JADX INFO: renamed from: h */
    boolean m41383h() {
        return this.f48243f == 0;
    }

    /* JADX INFO: renamed from: j */
    void m41384j() {
        this.f48249l = true;
    }

    /* JADX INFO: renamed from: k */
    void m41385k(int i3, boolean z2) {
        this.f48242e = z2 ? 2 : 3;
        this.f48250m = false;
        boolean z3 = this.f48246i != i3;
        this.f48246i = i3;
        m41374c(2);
        if (z3) {
            m41373b(i3);
        }
    }

    /* JADX INFO: renamed from: m */
    void m41386m(ViewPager2.OnPageChangeCallback onPageChangeCallback) {
        this.f48238a = onPageChangeCallback;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i3) {
        if (!(this.f48242e == 1 && this.f48243f == 1) && i3 == 1) {
            m41378n(false);
            return;
        }
        if (m41376i() && i3 == 2) {
            if (this.f48248k) {
                m41374c(2);
                this.f48247j = true;
                return;
            }
            return;
        }
        if (m41376i() && i3 == 0) {
            m41379o();
            if (this.f48248k) {
                ScrollEventValues scrollEventValues = this.f48244g;
                if (scrollEventValues.f48253c == 0) {
                    int i4 = this.f48245h;
                    int i5 = scrollEventValues.f48251a;
                    if (i4 != i5) {
                        m41373b(i5);
                    }
                }
            } else {
                int i6 = this.f48244g.f48251a;
                if (i6 != -1) {
                    m41372a(i6, 0.0f, 0);
                }
            }
            m41374c(0);
            m41377l();
        }
        if (this.f48242e == 2 && i3 == 0 && this.f48249l) {
            m41379o();
            ScrollEventValues scrollEventValues2 = this.f48244g;
            if (scrollEventValues2.f48253c == 0) {
                int i7 = this.f48246i;
                int i8 = scrollEventValues2.f48251a;
                if (i7 != i8) {
                    if (i8 == -1) {
                        i8 = 0;
                    }
                    m41373b(i8);
                }
                m41374c(0);
                m41377l();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i3, int i4) {
        ScrollEventValues scrollEventValues;
        int i5;
        this.f48248k = true;
        m41379o();
        if (this.f48247j) {
            this.f48247j = false;
            if (i4 > 0) {
                scrollEventValues = this.f48244g;
                if (scrollEventValues.f48253c != 0) {
                    i5 = scrollEventValues.f48251a + 1;
                } else {
                    i5 = this.f48244g.f48251a;
                }
            } else {
                if (i4 == 0) {
                    if ((i3 < 0) == this.f48239b.m41396e()) {
                        scrollEventValues = this.f48244g;
                        if (scrollEventValues.f48253c != 0) {
                            i5 = scrollEventValues.f48251a + 1;
                        }
                    }
                }
                i5 = this.f48244g.f48251a;
            }
            this.f48246i = i5;
            if (this.f48245h != i5) {
                m41373b(i5);
            }
        } else if (this.f48242e == 0) {
            int i6 = this.f48244g.f48251a;
            if (i6 == -1) {
                i6 = 0;
            }
            m41373b(i6);
        }
        ScrollEventValues scrollEventValues2 = this.f48244g;
        int i7 = scrollEventValues2.f48251a;
        if (i7 == -1) {
            i7 = 0;
        }
        m41372a(i7, scrollEventValues2.f48252b, scrollEventValues2.f48253c);
        ScrollEventValues scrollEventValues3 = this.f48244g;
        int i8 = scrollEventValues3.f48251a;
        int i9 = this.f48246i;
        if ((i8 == i9 || i9 == -1) && scrollEventValues3.f48253c == 0 && this.f48243f != 1) {
            m41374c(0);
            m41377l();
        }
    }
}
