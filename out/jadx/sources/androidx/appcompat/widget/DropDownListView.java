package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.appcompat.R;
import androidx.appcompat.graphics.drawable.DrawableWrapperCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.os.BuildCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.widget.ListViewAutoScrollHelper;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes9.dex */
class DropDownListView extends ListView {

    /* JADX INFO: renamed from: b */
    private final Rect f3242b;

    /* JADX INFO: renamed from: c */
    private int f3243c;

    /* JADX INFO: renamed from: d */
    private int f3244d;

    /* JADX INFO: renamed from: f */
    private int f3245f;

    /* JADX INFO: renamed from: g */
    private int f3246g;

    /* JADX INFO: renamed from: h */
    private int f3247h;

    /* JADX INFO: renamed from: i */
    private GateKeeperDrawable f3248i;

    /* JADX INFO: renamed from: j */
    private boolean f3249j;

    /* JADX INFO: renamed from: k */
    private boolean f3250k;

    /* JADX INFO: renamed from: l */
    private boolean f3251l;

    /* JADX INFO: renamed from: m */
    private ViewPropertyAnimatorCompat f3252m;

    /* JADX INFO: renamed from: n */
    private ListViewAutoScrollHelper f3253n;

    /* JADX INFO: renamed from: o */
    ResolveHoverRunnable f3254o;

    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m1604a(View view, float f3, float f4) {
            view.drawableHotspotChanged(f3, f4);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    static class Api30Impl {

        /* JADX INFO: renamed from: a */
        private static Method f3255a;

        /* JADX INFO: renamed from: b */
        private static Method f3256b;

        /* JADX INFO: renamed from: c */
        private static Method f3257c;

        /* JADX INFO: renamed from: d */
        private static boolean f3258d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, Boolean.TYPE, cls2, cls2);
                f3255a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f3256b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f3257c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f3258d = true;
            } catch (NoSuchMethodException e3) {
                e3.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: a */
        static boolean m1605a() {
            return f3258d;
        }

        /* JADX INFO: renamed from: b */
        static void m1606b(DropDownListView dropDownListView, int i3, View view) {
            try {
                f3255a.invoke(dropDownListView, Integer.valueOf(i3), view, Boolean.FALSE, -1, -1);
                f3256b.invoke(dropDownListView, Integer.valueOf(i3));
                f3257c.invoke(dropDownListView, Integer.valueOf(i3));
            } catch (IllegalAccessException e3) {
                e3.printStackTrace();
            } catch (InvocationTargetException e4) {
                e4.printStackTrace();
            }
        }
    }

    @RequiresApi
    static class Api33Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m1607a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m1608b(AbsListView absListView, boolean z2) {
            absListView.setSelectedChildViewEnabled(z2);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class GateKeeperDrawable extends DrawableWrapperCompat {

        /* JADX INFO: renamed from: c */
        private boolean f3259c;

        GateKeeperDrawable(Drawable drawable) {
            super(drawable);
            this.f3259c = true;
        }

        /* JADX INFO: renamed from: c */
        void m1609c(boolean z2) {
            this.f3259c = z2;
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f3259c) {
                super.draw(canvas);
            }
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
        public void setHotspot(float f3, float f4) {
            if (this.f3259c) {
                super.setHotspot(f3, f4);
            }
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i3, int i4, int i5, int i6) {
            if (this.f3259c) {
                super.setHotspotBounds(i3, i4, i5, i6);
            }
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f3259c) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z2, boolean z3) {
            if (this.f3259c) {
                return super.setVisible(z2, z3);
            }
            return false;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class PreApi33Impl {

        /* JADX INFO: renamed from: a */
        private static final Field f3260a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e3) {
                e3.printStackTrace();
            }
            f3260a = declaredField;
        }

        /* JADX INFO: renamed from: a */
        static boolean m1610a(AbsListView absListView) {
            Field field = f3260a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e3) {
                e3.printStackTrace();
                return false;
            }
        }

        /* JADX INFO: renamed from: b */
        static void m1611b(AbsListView absListView, boolean z2) {
            Field field = f3260a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z2));
                } catch (IllegalAccessException e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class ResolveHoverRunnable implements Runnable {
        ResolveHoverRunnable() {
        }

        /* JADX INFO: renamed from: a */
        public void m1612a() {
            DropDownListView dropDownListView = DropDownListView.this;
            dropDownListView.f3254o = null;
            dropDownListView.removeCallbacks(this);
        }

        /* JADX INFO: renamed from: b */
        public void m1613b() {
            DropDownListView.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView dropDownListView = DropDownListView.this;
            dropDownListView.f3254o = null;
            dropDownListView.drawableStateChanged();
        }
    }

    DropDownListView(Context context, boolean z2) {
        super(context, null, R.attr.f1658D);
        this.f3242b = new Rect();
        this.f3243c = 0;
        this.f3244d = 0;
        this.f3245f = 0;
        this.f3246g = 0;
        this.f3250k = z2;
        setCacheColorHint(0);
    }

    /* JADX INFO: renamed from: b */
    private void m1590b() {
        this.f3251l = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f3247h - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f3252m;
        if (viewPropertyAnimatorCompat != null) {
            viewPropertyAnimatorCompat.m28125c();
            this.f3252m = null;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m1591d(View view, int i3) {
        performItemClick(view, i3, getItemIdAtPosition(i3));
    }

    /* JADX INFO: renamed from: e */
    private void m1592e(Canvas canvas) {
        Drawable selector;
        if (this.f3242b.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f3242b);
        selector.draw(canvas);
    }

    /* JADX INFO: renamed from: h */
    private void m1593h(int i3, View view) {
        Rect rect = this.f3242b;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f3243c;
        rect.top -= this.f3244d;
        rect.right += this.f3245f;
        rect.bottom += this.f3246g;
        boolean zM1598m = m1598m();
        if (view.isEnabled() != zM1598m) {
            m1599n(!zM1598m);
            if (i3 != -1) {
                refreshDrawableState();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m1594i(int i3, View view) {
        Drawable selector = getSelector();
        boolean z2 = (selector == null || i3 == -1) ? false : true;
        if (z2) {
            selector.setVisible(false, false);
        }
        m1593h(i3, view);
        if (z2) {
            Rect rect = this.f3242b;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            DrawableCompat.m27192k(selector, fExactCenterX, fExactCenterY);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m1595j(int i3, View view, float f3, float f4) {
        m1594i(i3, view);
        Drawable selector = getSelector();
        if (selector == null || i3 == -1) {
            return;
        }
        DrawableCompat.m27192k(selector, f3, f4);
    }

    /* JADX INFO: renamed from: k */
    private void m1596k(View view, int i3, float f3, float f4) {
        View childAt;
        this.f3251l = true;
        Api21Impl.m1604a(this, f3, f4);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i4 = this.f3247h;
        if (i4 != -1 && (childAt = getChildAt(i4 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f3247h = i3;
        Api21Impl.m1604a(view, f3 - view.getLeft(), f4 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        m1595j(i3, view, f3, f4);
        m1597l(false);
        refreshDrawableState();
    }

    /* JADX INFO: renamed from: l */
    private void m1597l(boolean z2) {
        GateKeeperDrawable gateKeeperDrawable = this.f3248i;
        if (gateKeeperDrawable != null) {
            gateKeeperDrawable.m1609c(z2);
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m1598m() {
        return BuildCompat.m27410b() ? Api33Impl.m1607a(this) : PreApi33Impl.m1610a(this);
    }

    /* JADX INFO: renamed from: n */
    private void m1599n(boolean z2) {
        if (BuildCompat.m27410b()) {
            Api33Impl.m1608b(this, z2);
        } else {
            PreApi33Impl.m1611b(this, z2);
        }
    }

    /* JADX INFO: renamed from: o */
    private boolean m1600o() {
        return this.f3251l;
    }

    /* JADX INFO: renamed from: p */
    private void m1601p() {
        Drawable selector = getSelector();
        if (selector != null && m1600o() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m1592e(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f3254o != null) {
            return;
        }
        super.drawableStateChanged();
        m1597l(true);
        m1601p();
    }

    /* JADX INFO: renamed from: f */
    public int mo1602f(int i3, int i4, int i5, int i6, int i7) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < count) {
            int itemViewType = adapter.getItemViewType(i8);
            if (itemViewType != i9) {
                view = null;
                i9 = itemViewType;
            }
            view = adapter.getView(i8, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i11 = layoutParams.height;
            view.measure(i3, i11 > 0 ? View.MeasureSpec.makeMeasureSpec(i11, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i8 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i6) {
                return (i7 < 0 || i8 <= i7 || i10 <= 0 || measuredHeight == i6) ? i6 : i10;
            }
            if (i7 >= 0 && i8 >= i7) {
                i10 = measuredHeight;
            }
            i8++;
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    /* JADX INFO: renamed from: g */
    public boolean mo1603g(MotionEvent motionEvent, int i3) {
        boolean z2;
        boolean z3;
        ListViewAutoScrollHelper listViewAutoScrollHelper;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z2 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z3 = false;
                    z2 = true;
                } else {
                    z3 = false;
                    z2 = false;
                }
                if (z2 || z3) {
                    m1590b();
                }
                if (z2) {
                    if (this.f3253n == null) {
                        this.f3253n = new ListViewAutoScrollHelper(this);
                    }
                    this.f3253n.m28626m(true);
                    this.f3253n.onTouch(this, motionEvent);
                } else {
                    listViewAutoScrollHelper = this.f3253n;
                    if (listViewAutoScrollHelper != null) {
                        listViewAutoScrollHelper.m28626m(false);
                    }
                }
                return z2;
            }
            z2 = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i3);
        if (iFindPointerIndex < 0) {
            z3 = false;
            z2 = false;
        } else {
            int x2 = (int) motionEvent.getX(iFindPointerIndex);
            int y2 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x2, y2);
            if (iPointToPosition == -1) {
                z3 = true;
            } else {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                m1596k(childAt, iPointToPosition, x2, y2);
                if (actionMasked == 1) {
                    m1591d(childAt, iPointToPosition);
                }
                z3 = false;
                z2 = true;
            }
        }
        if (z2) {
            m1590b();
        } else {
            m1590b();
        }
        if (z2) {
            if (this.f3253n == null) {
                this.f3253n = new ListViewAutoScrollHelper(this);
            }
            this.f3253n.m28626m(true);
            this.f3253n.onTouch(this, motionEvent);
        } else {
            listViewAutoScrollHelper = this.f3253n;
            if (listViewAutoScrollHelper != null) {
                listViewAutoScrollHelper.m28626m(false);
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f3250k || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f3250k || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f3250k || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f3250k && this.f3249j) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f3254o = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f3254o == null) {
            ResolveHoverRunnable resolveHoverRunnable = new ResolveHoverRunnable();
            this.f3254o = resolveHoverRunnable;
            resolveHoverRunnable.m1613b();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i3 < 30 || !Api30Impl.m1605a()) {
                        setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                    } else {
                        Api30Impl.m1606b(this, iPointToPosition, childAt);
                    }
                }
                m1601p();
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f3247h = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        ResolveHoverRunnable resolveHoverRunnable = this.f3254o;
        if (resolveHoverRunnable != null) {
            resolveHoverRunnable.m1612a();
        }
        return super.onTouchEvent(motionEvent);
    }

    void setListSelectionHidden(boolean z2) {
        this.f3249j = z2;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        GateKeeperDrawable gateKeeperDrawable = drawable != null ? new GateKeeperDrawable(drawable) : null;
        this.f3248i = gateKeeperDrawable;
        super.setSelector(gateKeeperDrawable);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f3243c = rect.left;
        this.f3244d = rect.top;
        this.f3245f = rect.right;
        this.f3246g = rect.bottom;
    }
}
