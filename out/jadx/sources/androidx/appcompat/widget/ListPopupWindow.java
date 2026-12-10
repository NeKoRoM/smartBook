package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.core.view.ViewCompat;
import androidx.core.widget.PopupWindowCompat;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
public class ListPopupWindow implements ShowableListMenu {

    /* JADX INFO: renamed from: I */
    private static Method f3275I;

    /* JADX INFO: renamed from: J */
    private static Method f3276J;

    /* JADX INFO: renamed from: K */
    private static Method f3277K;

    /* JADX INFO: renamed from: A */
    private final PopupScrollListener f3278A;

    /* JADX INFO: renamed from: B */
    private final ListSelectorHider f3279B;

    /* JADX INFO: renamed from: C */
    private Runnable f3280C;

    /* JADX INFO: renamed from: D */
    final Handler f3281D;

    /* JADX INFO: renamed from: E */
    private final Rect f3282E;

    /* JADX INFO: renamed from: F */
    private Rect f3283F;

    /* JADX INFO: renamed from: G */
    private boolean f3284G;

    /* JADX INFO: renamed from: H */
    PopupWindow f3285H;

    /* JADX INFO: renamed from: b */
    private Context f3286b;

    /* JADX INFO: renamed from: c */
    private ListAdapter f3287c;

    /* JADX INFO: renamed from: d */
    DropDownListView f3288d;

    /* JADX INFO: renamed from: f */
    private int f3289f;

    /* JADX INFO: renamed from: g */
    private int f3290g;

    /* JADX INFO: renamed from: h */
    private int f3291h;

    /* JADX INFO: renamed from: i */
    private int f3292i;

    /* JADX INFO: renamed from: j */
    private int f3293j;

    /* JADX INFO: renamed from: k */
    private boolean f3294k;

    /* JADX INFO: renamed from: l */
    private boolean f3295l;

    /* JADX INFO: renamed from: m */
    private boolean f3296m;

    /* JADX INFO: renamed from: n */
    private int f3297n;

    /* JADX INFO: renamed from: o */
    private boolean f3298o;

    /* JADX INFO: renamed from: p */
    private boolean f3299p;

    /* JADX INFO: renamed from: q */
    int f3300q;

    /* JADX INFO: renamed from: r */
    private View f3301r;

    /* JADX INFO: renamed from: s */
    private int f3302s;

    /* JADX INFO: renamed from: t */
    private DataSetObserver f3303t;

    /* JADX INFO: renamed from: u */
    private View f3304u;

    /* JADX INFO: renamed from: v */
    private Drawable f3305v;

    /* JADX INFO: renamed from: w */
    private AdapterView.OnItemClickListener f3306w;

    /* JADX INFO: renamed from: x */
    private AdapterView.OnItemSelectedListener f3307x;

    /* JADX INFO: renamed from: y */
    final ResizePopupRunnable f3308y;

    /* JADX INFO: renamed from: z */
    private final PopupTouchInterceptor f3309z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ListPopupWindow$1 */
    /* JADX INFO: loaded from: classes2.dex */
    class C04351 extends ForwardingListener {

        /* JADX INFO: renamed from: l */
        final /* synthetic */ ListPopupWindow f3310l;

        @Override // androidx.appcompat.widget.ForwardingListener
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public ListPopupWindow mo1018b() {
            return this.f3310l;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m1660a(PopupWindow popupWindow, View view, int i3, boolean z2) {
            return popupWindow.getMaxAvailableHeight(view, i3, z2);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m1661a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m1662b(PopupWindow popupWindow, boolean z2) {
            popupWindow.setIsClippedToScreen(z2);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private class ListSelectorHider implements Runnable {
        ListSelectorHider() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.m1650q();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class PopupDataSetObserver extends DataSetObserver {
        PopupDataSetObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (ListPopupWindow.this.mo1050a()) {
                ListPopupWindow.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.dismiss();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class PopupScrollListener implements AbsListView.OnScrollListener {
        PopupScrollListener() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i3, int i4, int i5) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i3) {
            if (i3 != 1 || ListPopupWindow.this.m1658z() || ListPopupWindow.this.f3285H.getContentView() == null) {
                return;
            }
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            listPopupWindow.f3281D.removeCallbacks(listPopupWindow.f3308y);
            ListPopupWindow.this.f3308y.run();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private class PopupTouchInterceptor implements View.OnTouchListener {
        PopupTouchInterceptor() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x2 = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = ListPopupWindow.this.f3285H) != null && popupWindow.isShowing() && x2 >= 0 && x2 < ListPopupWindow.this.f3285H.getWidth() && y2 >= 0 && y2 < ListPopupWindow.this.f3285H.getHeight()) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                listPopupWindow.f3281D.postDelayed(listPopupWindow.f3308y, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            ListPopupWindow listPopupWindow2 = ListPopupWindow.this;
            listPopupWindow2.f3281D.removeCallbacks(listPopupWindow2.f3308y);
            return false;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class ResizePopupRunnable implements Runnable {
        ResizePopupRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView dropDownListView = ListPopupWindow.this.f3288d;
            if (dropDownListView == null || !ViewCompat.m27908Y(dropDownListView) || ListPopupWindow.this.f3288d.getCount() <= ListPopupWindow.this.f3288d.getChildCount()) {
                return;
            }
            int childCount = ListPopupWindow.this.f3288d.getChildCount();
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            if (childCount <= listPopupWindow.f3300q) {
                listPopupWindow.f3285H.setInputMethodMode(2);
                ListPopupWindow.this.show();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f3275I = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f3277K = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f3276J = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public ListPopupWindow(Context context) {
        this(context, null, R.attr.f1662H);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i3) {
        this(context, attributeSet, i3, 0);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i3, int i4) {
        this.f3289f = -2;
        this.f3290g = -2;
        this.f3293j = 1002;
        this.f3297n = 0;
        this.f3298o = false;
        this.f3299p = false;
        this.f3300q = Integer.MAX_VALUE;
        this.f3302s = 0;
        this.f3308y = new ResizePopupRunnable();
        this.f3309z = new PopupTouchInterceptor();
        this.f3278A = new PopupScrollListener();
        this.f3279B = new ListSelectorHider();
        this.f3282E = new Rect();
        this.f3286b = context;
        this.f3281D = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f2103v1, i3, i4);
        this.f3291h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.f2108w1, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.f2113x1, 0);
        this.f3292i = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f3294k = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        AppCompatPopupWindow appCompatPopupWindow = new AppCompatPopupWindow(context, attributeSet, i3, i4);
        this.f3285H = appCompatPopupWindow;
        appCompatPopupWindow.setInputMethodMode(1);
    }

    /* JADX INFO: renamed from: B */
    private void m1625B() {
        View view = this.f3301r;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f3301r);
            }
        }
    }

    /* JADX INFO: renamed from: N */
    private void m1626N(boolean z2) {
        if (Build.VERSION.SDK_INT > 28) {
            Api29Impl.m1662b(this.f3285H, z2);
            return;
        }
        Method method = f3275I;
        if (method != null) {
            try {
                method.invoke(this.f3285H, Boolean.valueOf(z2));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private int m1627p() {
        int measuredHeight;
        int i3;
        int iMakeMeasureSpec;
        View view;
        int i4;
        if (this.f3288d == null) {
            Context context = this.f3286b;
            this.f3280C = new Runnable() { // from class: androidx.appcompat.widget.ListPopupWindow.2
                @Override // java.lang.Runnable
                public void run() {
                    View viewM1652s = ListPopupWindow.this.m1652s();
                    if (viewM1652s == null || viewM1652s.getWindowToken() == null) {
                        return;
                    }
                    ListPopupWindow.this.show();
                }
            };
            DropDownListView dropDownListViewMo1651r = mo1651r(context, !this.f3284G);
            this.f3288d = dropDownListViewMo1651r;
            Drawable drawable = this.f3305v;
            if (drawable != null) {
                dropDownListViewMo1651r.setSelector(drawable);
            }
            this.f3288d.setAdapter(this.f3287c);
            this.f3288d.setOnItemClickListener(this.f3306w);
            this.f3288d.setFocusable(true);
            this.f3288d.setFocusableInTouchMode(true);
            this.f3288d.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: androidx.appcompat.widget.ListPopupWindow.3
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView adapterView, View view2, int i5, long j3) {
                    DropDownListView dropDownListView;
                    if (i5 == -1 || (dropDownListView = ListPopupWindow.this.f3288d) == null) {
                        return;
                    }
                    dropDownListView.setListSelectionHidden(false);
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView adapterView) {
                }
            });
            this.f3288d.setOnScrollListener(this.f3278A);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f3307x;
            if (onItemSelectedListener != null) {
                this.f3288d.setOnItemSelectedListener(onItemSelectedListener);
            }
            DropDownListView dropDownListView = this.f3288d;
            View view2 = this.f3301r;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i5 = this.f3302s;
                if (i5 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(dropDownListView, layoutParams);
                } else if (i5 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f3302s);
                } else {
                    linearLayout.addView(dropDownListView, layoutParams);
                    linearLayout.addView(view2);
                }
                int i6 = this.f3290g;
                if (i6 >= 0) {
                    i4 = Integer.MIN_VALUE;
                } else {
                    i6 = 0;
                    i4 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i6, i4), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = dropDownListView;
            }
            this.f3285H.setContentView(view);
        } else {
            View view3 = this.f3301r;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f3285H.getBackground();
        if (background != null) {
            background.getPadding(this.f3282E);
            Rect rect = this.f3282E;
            int i7 = rect.top;
            i3 = rect.bottom + i7;
            if (!this.f3294k) {
                this.f3292i = -i7;
            }
        } else {
            this.f3282E.setEmpty();
            i3 = 0;
        }
        int iM1628t = m1628t(m1652s(), this.f3292i, this.f3285H.getInputMethodMode() == 2);
        if (this.f3298o || this.f3289f == -1) {
            return iM1628t + i3;
        }
        int i8 = this.f3290g;
        if (i8 == -2) {
            int i9 = this.f3286b.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f3282E;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i8 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
        } else {
            int i10 = this.f3286b.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f3282E;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10 - (rect3.left + rect3.right), 1073741824);
        }
        int iMo1602f = this.f3288d.mo1602f(iMakeMeasureSpec, 0, -1, iM1628t - measuredHeight, -1);
        if (iMo1602f > 0) {
            measuredHeight += i3 + this.f3288d.getPaddingTop() + this.f3288d.getPaddingBottom();
        }
        return iMo1602f + measuredHeight;
    }

    /* JADX INFO: renamed from: t */
    private int m1628t(View view, int i3, boolean z2) {
        if (Build.VERSION.SDK_INT > 23) {
            return Api24Impl.m1660a(this.f3285H, view, i3, z2);
        }
        Method method = f3276J;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.f3285H, view, Integer.valueOf(i3), Boolean.valueOf(z2))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.f3285H.getMaxAvailableHeight(view, i3);
    }

    /* JADX INFO: renamed from: A */
    public boolean m1629A() {
        return this.f3284G;
    }

    /* JADX INFO: renamed from: C */
    public void m1630C(View view) {
        this.f3304u = view;
    }

    /* JADX INFO: renamed from: D */
    public void m1631D(int i3) {
        this.f3285H.setAnimationStyle(i3);
    }

    /* JADX INFO: renamed from: E */
    public void m1632E(int i3) {
        Drawable background = this.f3285H.getBackground();
        if (background == null) {
            m1643Q(i3);
            return;
        }
        background.getPadding(this.f3282E);
        Rect rect = this.f3282E;
        this.f3290g = rect.left + rect.right + i3;
    }

    /* JADX INFO: renamed from: F */
    public void m1633F(int i3) {
        this.f3297n = i3;
    }

    /* JADX INFO: renamed from: G */
    public void m1634G(Rect rect) {
        this.f3283F = rect != null ? new Rect(rect) : null;
    }

    /* JADX INFO: renamed from: H */
    public void m1635H(int i3) {
        this.f3285H.setInputMethodMode(i3);
    }

    /* JADX INFO: renamed from: I */
    public void m1636I(boolean z2) {
        this.f3284G = z2;
        this.f3285H.setFocusable(z2);
    }

    /* JADX INFO: renamed from: J */
    public void m1637J(PopupWindow.OnDismissListener onDismissListener) {
        this.f3285H.setOnDismissListener(onDismissListener);
    }

    /* JADX INFO: renamed from: K */
    public void m1638K(AdapterView.OnItemClickListener onItemClickListener) {
        this.f3306w = onItemClickListener;
    }

    /* JADX INFO: renamed from: L */
    public void m1639L(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f3307x = onItemSelectedListener;
    }

    /* JADX INFO: renamed from: M */
    public void m1640M(boolean z2) {
        this.f3296m = true;
        this.f3295l = z2;
    }

    /* JADX INFO: renamed from: O */
    public void m1641O(int i3) {
        this.f3302s = i3;
    }

    /* JADX INFO: renamed from: P */
    public void m1642P(int i3) {
        DropDownListView dropDownListView = this.f3288d;
        if (!mo1050a() || dropDownListView == null) {
            return;
        }
        dropDownListView.setListSelectionHidden(false);
        dropDownListView.setSelection(i3);
        if (dropDownListView.getChoiceMode() != 0) {
            dropDownListView.setItemChecked(i3, true);
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m1643Q(int i3) {
        this.f3290g = i3;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* JADX INFO: renamed from: a */
    public boolean mo1050a() {
        return this.f3285H.isShowing();
    }

    /* JADX INFO: renamed from: b */
    public Drawable m1644b() {
        return this.f3285H.getBackground();
    }

    /* JADX INFO: renamed from: c */
    public void m1645c(Drawable drawable) {
        this.f3285H.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void dismiss() {
        this.f3285H.dismiss();
        m1625B();
        this.f3285H.setContentView(null);
        this.f3288d = null;
        this.f3281D.removeCallbacks(this.f3308y);
    }

    /* JADX INFO: renamed from: e */
    public void m1646e(int i3) {
        this.f3292i = i3;
        this.f3294k = true;
    }

    /* JADX INFO: renamed from: h */
    public int m1647h() {
        if (this.f3294k) {
            return this.f3292i;
        }
        return 0;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    /* JADX INFO: renamed from: j */
    public ListView mo1052j() {
        return this.f3288d;
    }

    /* JADX INFO: renamed from: k */
    public int m1648k() {
        return this.f3291h;
    }

    /* JADX INFO: renamed from: l */
    public void m1649l(int i3) {
        this.f3291h = i3;
    }

    /* JADX INFO: renamed from: o */
    public void mo1446o(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f3303t;
        if (dataSetObserver == null) {
            this.f3303t = new PopupDataSetObserver();
        } else {
            ListAdapter listAdapter2 = this.f3287c;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f3287c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f3303t);
        }
        DropDownListView dropDownListView = this.f3288d;
        if (dropDownListView != null) {
            dropDownListView.setAdapter(this.f3287c);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m1650q() {
        DropDownListView dropDownListView = this.f3288d;
        if (dropDownListView != null) {
            dropDownListView.setListSelectionHidden(true);
            dropDownListView.requestLayout();
        }
    }

    /* JADX INFO: renamed from: r */
    DropDownListView mo1651r(Context context, boolean z2) {
        return new DropDownListView(context, z2);
    }

    /* JADX INFO: renamed from: s */
    public View m1652s() {
        return this.f3304u;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void show() {
        int iM1627p = m1627p();
        boolean zM1658z = m1658z();
        PopupWindowCompat.m28740b(this.f3285H, this.f3293j);
        if (this.f3285H.isShowing()) {
            if (ViewCompat.m27908Y(m1652s())) {
                int width = this.f3290g;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = m1652s().getWidth();
                }
                int i3 = this.f3289f;
                if (i3 == -1) {
                    if (!zM1658z) {
                        iM1627p = -1;
                    }
                    if (zM1658z) {
                        this.f3285H.setWidth(this.f3290g == -1 ? -1 : 0);
                        this.f3285H.setHeight(0);
                    } else {
                        this.f3285H.setWidth(this.f3290g == -1 ? -1 : 0);
                        this.f3285H.setHeight(-1);
                    }
                } else if (i3 != -2) {
                    iM1627p = i3;
                }
                this.f3285H.setOutsideTouchable((this.f3299p || this.f3298o) ? false : true);
                this.f3285H.update(m1652s(), this.f3291h, this.f3292i, width < 0 ? -1 : width, iM1627p < 0 ? -1 : iM1627p);
                return;
            }
            return;
        }
        int width2 = this.f3290g;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = m1652s().getWidth();
        }
        int i4 = this.f3289f;
        if (i4 == -1) {
            iM1627p = -1;
        } else if (i4 != -2) {
            iM1627p = i4;
        }
        this.f3285H.setWidth(width2);
        this.f3285H.setHeight(iM1627p);
        m1626N(true);
        this.f3285H.setOutsideTouchable((this.f3299p || this.f3298o) ? false : true);
        this.f3285H.setTouchInterceptor(this.f3309z);
        if (this.f3296m) {
            PopupWindowCompat.m28739a(this.f3285H, this.f3295l);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f3277K;
            if (method != null) {
                try {
                    method.invoke(this.f3285H, this.f3283F);
                } catch (Exception e3) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e3);
                }
            }
        } else {
            Api29Impl.m1661a(this.f3285H, this.f3283F);
        }
        PopupWindowCompat.m28741c(this.f3285H, m1652s(), this.f3291h, this.f3292i, this.f3297n);
        this.f3288d.setSelection(-1);
        if (!this.f3284G || this.f3288d.isInTouchMode()) {
            m1650q();
        }
        if (this.f3284G) {
            return;
        }
        this.f3281D.post(this.f3279B);
    }

    /* JADX INFO: renamed from: u */
    public Object m1653u() {
        if (mo1050a()) {
            return this.f3288d.getSelectedItem();
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public long m1654v() {
        if (mo1050a()) {
            return this.f3288d.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: w */
    public int m1655w() {
        if (mo1050a()) {
            return this.f3288d.getSelectedItemPosition();
        }
        return -1;
    }

    /* JADX INFO: renamed from: x */
    public View m1656x() {
        if (mo1050a()) {
            return this.f3288d.getSelectedView();
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public int m1657y() {
        return this.f3290g;
    }

    /* JADX INFO: renamed from: z */
    public boolean m1658z() {
        return this.f3285H.getInputMethodMode() == 2;
    }
}
