package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.Openable;
import androidx.customview.widget.ViewDragHelper;
import com.json.InterfaceC13347c3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DrawerLayout extends ViewGroup implements Openable {

    /* JADX INFO: renamed from: N */
    private static final int[] f37188N = {R.attr.colorPrimaryDark};

    /* JADX INFO: renamed from: O */
    static final int[] f37189O = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: P */
    static final boolean f37190P;

    /* JADX INFO: renamed from: Q */
    private static final boolean f37191Q;

    /* JADX INFO: renamed from: R */
    private static boolean f37192R;

    /* JADX INFO: renamed from: A */
    private Drawable f37193A;

    /* JADX INFO: renamed from: B */
    private CharSequence f37194B;

    /* JADX INFO: renamed from: C */
    private CharSequence f37195C;

    /* JADX INFO: renamed from: D */
    private Object f37196D;

    /* JADX INFO: renamed from: E */
    private boolean f37197E;

    /* JADX INFO: renamed from: F */
    private Drawable f37198F;

    /* JADX INFO: renamed from: G */
    private Drawable f37199G;

    /* JADX INFO: renamed from: H */
    private Drawable f37200H;

    /* JADX INFO: renamed from: I */
    private Drawable f37201I;

    /* JADX INFO: renamed from: J */
    private final ArrayList f37202J;

    /* JADX INFO: renamed from: K */
    private Rect f37203K;

    /* JADX INFO: renamed from: L */
    private Matrix f37204L;

    /* JADX INFO: renamed from: M */
    private final AccessibilityViewCommand f37205M;

    /* JADX INFO: renamed from: b */
    private final ChildAccessibilityDelegate f37206b;

    /* JADX INFO: renamed from: c */
    private float f37207c;

    /* JADX INFO: renamed from: d */
    private int f37208d;

    /* JADX INFO: renamed from: f */
    private int f37209f;

    /* JADX INFO: renamed from: g */
    private float f37210g;

    /* JADX INFO: renamed from: h */
    private Paint f37211h;

    /* JADX INFO: renamed from: i */
    private final ViewDragHelper f37212i;

    /* JADX INFO: renamed from: j */
    private final ViewDragHelper f37213j;

    /* JADX INFO: renamed from: k */
    private final ViewDragCallback f37214k;

    /* JADX INFO: renamed from: l */
    private final ViewDragCallback f37215l;

    /* JADX INFO: renamed from: m */
    private int f37216m;

    /* JADX INFO: renamed from: n */
    private boolean f37217n;

    /* JADX INFO: renamed from: o */
    private boolean f37218o;

    /* JADX INFO: renamed from: p */
    private int f37219p;

    /* JADX INFO: renamed from: q */
    private int f37220q;

    /* JADX INFO: renamed from: r */
    private int f37221r;

    /* JADX INFO: renamed from: s */
    private int f37222s;

    /* JADX INFO: renamed from: t */
    private boolean f37223t;

    /* JADX INFO: renamed from: u */
    private DrawerListener f37224u;

    /* JADX INFO: renamed from: v */
    private List f37225v;

    /* JADX INFO: renamed from: w */
    private float f37226w;

    /* JADX INFO: renamed from: x */
    private float f37227x;

    /* JADX INFO: renamed from: y */
    private Drawable f37228y;

    /* JADX INFO: renamed from: z */
    private Drawable f37229z;

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$1 */
    /* JADX INFO: loaded from: classes12.dex */
    class C22531 implements AccessibilityViewCommand {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ DrawerLayout f37230a;

        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        /* JADX INFO: renamed from: a */
        public boolean mo28441a(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
            if (!this.f37230a.m30281C(view) || this.f37230a.m30311r(view) == 2) {
                return false;
            }
            this.f37230a.m30300f(view);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$2 */
    /* JADX INFO: loaded from: classes9.dex */
    class ViewOnApplyWindowInsetsListenerC22542 implements View.OnApplyWindowInsetsListener {
        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).m30291R(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    class AccessibilityDelegate extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: d */
        private final Rect f37231d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ DrawerLayout f37232e;

        /* JADX INFO: renamed from: n */
        private void m30315n(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (DrawerLayout.m30266A(childAt)) {
                    accessibilityNodeInfoCompat.m28360c(childAt);
                }
            }
        }

        /* JADX INFO: renamed from: o */
        private void m30316o(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2) {
            Rect rect = this.f37231d;
            accessibilityNodeInfoCompat2.m28378n(rect);
            accessibilityNodeInfoCompat.m28375l0(rect);
            accessibilityNodeInfoCompat.m28366e1(accessibilityNodeInfoCompat2.m28354Z());
            accessibilityNodeInfoCompat.m28323J0(accessibilityNodeInfoCompat2.m28400z());
            accessibilityNodeInfoCompat.m28383p0(accessibilityNodeInfoCompat2.m28384q());
            accessibilityNodeInfoCompat.m28390t0(accessibilityNodeInfoCompat2.m28389t());
            accessibilityNodeInfoCompat.m28398x0(accessibilityNodeInfoCompat2.m28332O());
            accessibilityNodeInfoCompat.m28307A0(accessibilityNodeInfoCompat2.m28336Q());
            accessibilityNodeInfoCompat.m28370h0(accessibilityNodeInfoCompat2.m28322J());
            accessibilityNodeInfoCompat.m28341S0(accessibilityNodeInfoCompat2.m28348W());
            accessibilityNodeInfoCompat.m28356a(accessibilityNodeInfoCompat2.m28373k());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: a */
        public boolean mo27689a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.mo27689a(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewM30309p = this.f37232e.m30309p();
            if (viewM30309p == null) {
                return true;
            }
            CharSequence charSequenceM30312s = this.f37232e.m30312s(this.f37232e.m30313t(viewM30309p));
            if (charSequenceM30312s == null) {
                return true;
            }
            text.add(charSequenceM30312s);
            return true;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: f */
        public void mo27691f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo27691f(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: g */
        public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (DrawerLayout.f37190P) {
                super.mo20895g(view, accessibilityNodeInfoCompat);
            } else {
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM28295c0 = AccessibilityNodeInfoCompat.m28295c0(accessibilityNodeInfoCompat);
                super.mo20895g(view, accessibilityNodeInfoCompatM28295c0);
                accessibilityNodeInfoCompat.m28345U0(view);
                Object objM27882L = ViewCompat.m27882L(view);
                if (objM27882L instanceof View) {
                    accessibilityNodeInfoCompat.m28327L0((View) objM27882L);
                }
                m30316o(accessibilityNodeInfoCompat, accessibilityNodeInfoCompatM28295c0);
                accessibilityNodeInfoCompatM28295c0.m28365e0();
                m30315n(accessibilityNodeInfoCompat, (ViewGroup) view);
            }
            accessibilityNodeInfoCompat.m28383p0("androidx.drawerlayout.widget.DrawerLayout");
            accessibilityNodeInfoCompat.m28401z0(false);
            accessibilityNodeInfoCompat.m28307A0(false);
            accessibilityNodeInfoCompat.m28368f0(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36130e);
            accessibilityNodeInfoCompat.m28368f0(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36131f);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: i */
        public boolean mo27693i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.f37190P || DrawerLayout.m30266A(view)) {
                return super.mo27693i(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class ChildAccessibilityDelegate extends AccessibilityDelegateCompat {
        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: g */
        public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo20895g(view, accessibilityNodeInfoCompat);
            if (DrawerLayout.m30266A(view)) {
                return;
            }
            accessibilityNodeInfoCompat.m28327L0(null);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface DrawerListener {
        /* JADX INFO: renamed from: a */
        void mo540a(View view);

        /* JADX INFO: renamed from: b */
        void mo541b(View view);

        /* JADX INFO: renamed from: c */
        void mo542c(int i3);

        /* JADX INFO: renamed from: d */
        void mo543d(View view, float f3);
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public int f37233a;

        /* JADX INFO: renamed from: b */
        float f37234b;

        /* JADX INFO: renamed from: c */
        boolean f37235c;

        /* JADX INFO: renamed from: d */
        int f37236d;

        public LayoutParams(int i3, int i4) {
            super(i3, i4);
            this.f37233a = 0;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f37233a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f37189O);
            this.f37233a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f37233a = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f37233a = 0;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f37233a = 0;
            this.f37233a = layoutParams.f37233a;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.drawerlayout.widget.DrawerLayout.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: d */
        int f37237d;

        /* JADX INFO: renamed from: f */
        int f37238f;

        /* JADX INFO: renamed from: g */
        int f37239g;

        /* JADX INFO: renamed from: h */
        int f37240h;

        /* JADX INFO: renamed from: i */
        int f37241i;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f37237d = 0;
            this.f37237d = parcel.readInt();
            this.f37238f = parcel.readInt();
            this.f37239g = parcel.readInt();
            this.f37240h = parcel.readInt();
            this.f37241i = parcel.readInt();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.f37237d = 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f37237d);
            parcel.writeInt(this.f37238f);
            parcel.writeInt(this.f37239g);
            parcel.writeInt(this.f37240h);
            parcel.writeInt(this.f37241i);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static abstract class SimpleDrawerListener implements DrawerListener {
        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        /* JADX INFO: renamed from: a */
        public void mo540a(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        /* JADX INFO: renamed from: b */
        public void mo541b(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        /* JADX INFO: renamed from: c */
        public void mo542c(int i3) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        /* JADX INFO: renamed from: d */
        public void mo543d(View view, float f3) {
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class ViewDragCallback extends ViewDragHelper.Callback {

        /* JADX INFO: renamed from: a */
        private final int f37242a;

        /* JADX INFO: renamed from: b */
        private ViewDragHelper f37243b;

        /* JADX INFO: renamed from: c */
        private final Runnable f37244c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ DrawerLayout f37245d;

        /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback$1 */
        class RunnableC22561 implements Runnable {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ ViewDragCallback f37246b;

            @Override // java.lang.Runnable
            public void run() {
                this.f37246b.m30321o();
            }
        }

        /* JADX INFO: renamed from: n */
        private void m30320n() {
            View viewM30307n = this.f37245d.m30307n(this.f37242a == 3 ? 5 : 3);
            if (viewM30307n != null) {
                this.f37245d.m30300f(viewM30307n);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: a */
        public int mo28936a(View view, int i3, int i4) {
            if (this.f37245d.m30297c(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i3, 0));
            }
            int width = this.f37245d.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i3, width));
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: b */
        public int mo28937b(View view, int i3, int i4) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: d */
        public int mo28939d(View view) {
            if (this.f37245d.m30282D(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: f */
        public void mo28941f(int i3, int i4) {
            View viewM30307n = (i3 & 1) == 1 ? this.f37245d.m30307n(3) : this.f37245d.m30307n(5);
            if (viewM30307n == null || this.f37245d.m30311r(viewM30307n) != 0) {
                return;
            }
            this.f37243b.m28928c(viewM30307n, i4);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: g */
        public boolean mo28942g(int i3) {
            return false;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: h */
        public void mo28943h(int i3, int i4) {
            this.f37245d.postDelayed(this.f37244c, 160L);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: i */
        public void mo28944i(View view, int i3) {
            ((LayoutParams) view.getLayoutParams()).f37235c = false;
            m30320n();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: j */
        public void mo28945j(int i3) {
            this.f37245d.m30294W(i3, this.f37243b.m28933w());
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: k */
        public void mo28946k(View view, int i3, int i4, int i5, int i6) {
            int width = view.getWidth();
            float width2 = (this.f37245d.m30297c(view, 3) ? i3 + width : this.f37245d.getWidth() - i3) / width;
            this.f37245d.m30293T(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            this.f37245d.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: l */
        public void mo28947l(View view, float f3, float f4) {
            int i3;
            float fM30314u = this.f37245d.m30314u(view);
            int width = view.getWidth();
            if (this.f37245d.m30297c(view, 3)) {
                i3 = (f3 > 0.0f || (f3 == 0.0f && fM30314u > 0.5f)) ? 0 : -width;
            } else {
                int width2 = this.f37245d.getWidth();
                if (f3 < 0.0f || (f3 == 0.0f && fM30314u > 0.5f)) {
                    width2 -= width;
                }
                i3 = width2;
            }
            this.f37243b.m28922Q(i3, view.getTop());
            this.f37245d.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: m */
        public boolean mo28948m(View view, int i3) {
            return this.f37245d.m30282D(view) && this.f37245d.m30297c(view, this.f37242a) && this.f37245d.m30311r(view) == 0;
        }

        /* JADX INFO: renamed from: o */
        void m30321o() {
            View viewM30307n;
            int width;
            int iM28935y = this.f37243b.m28935y();
            boolean z2 = this.f37242a == 3;
            if (z2) {
                viewM30307n = this.f37245d.m30307n(3);
                width = (viewM30307n != null ? -viewM30307n.getWidth() : 0) + iM28935y;
            } else {
                viewM30307n = this.f37245d.m30307n(5);
                width = this.f37245d.getWidth() - iM28935y;
            }
            if (viewM30307n != null) {
                if (((!z2 || viewM30307n.getLeft() >= width) && (z2 || viewM30307n.getLeft() <= width)) || this.f37245d.m30311r(viewM30307n) != 0) {
                    return;
                }
                LayoutParams layoutParams = (LayoutParams) viewM30307n.getLayoutParams();
                this.f37243b.m28924S(viewM30307n, width, viewM30307n.getTop());
                layoutParams.f37235c = true;
                this.f37245d.invalidate();
                m30320n();
                this.f37245d.m30296b();
            }
        }

        /* JADX INFO: renamed from: p */
        public void m30322p() {
            this.f37245d.removeCallbacks(this.f37244c);
        }
    }

    static {
        int i3 = Build.VERSION.SDK_INT;
        f37190P = true;
        f37191Q = true;
        f37192R = i3 >= 29;
    }

    /* JADX INFO: renamed from: A */
    static boolean m30266A(View view) {
        return (ViewCompat.m27866D(view) == 4 || ViewCompat.m27866D(view) == 2) ? false : true;
    }

    /* JADX INFO: renamed from: G */
    private boolean m30267G(float f3, float f4, View view) {
        if (this.f37203K == null) {
            this.f37203K = new Rect();
        }
        view.getHitRect(this.f37203K);
        return this.f37203K.contains((int) f3, (int) f4);
    }

    /* JADX INFO: renamed from: H */
    private void m30268H(Drawable drawable, int i3) {
        if (drawable == null || !DrawableCompat.m27189h(drawable)) {
            return;
        }
        DrawableCompat.m27194m(drawable, i3);
    }

    /* JADX INFO: renamed from: O */
    private Drawable m30269O() {
        int iM27870F = ViewCompat.m27870F(this);
        if (iM27870F == 0) {
            Drawable drawable = this.f37198F;
            if (drawable != null) {
                m30268H(drawable, iM27870F);
                return this.f37198F;
            }
        } else {
            Drawable drawable2 = this.f37199G;
            if (drawable2 != null) {
                m30268H(drawable2, iM27870F);
                return this.f37199G;
            }
        }
        return this.f37200H;
    }

    /* JADX INFO: renamed from: P */
    private Drawable m30270P() {
        int iM27870F = ViewCompat.m27870F(this);
        if (iM27870F == 0) {
            Drawable drawable = this.f37199G;
            if (drawable != null) {
                m30268H(drawable, iM27870F);
                return this.f37199G;
            }
        } else {
            Drawable drawable2 = this.f37198F;
            if (drawable2 != null) {
                m30268H(drawable2, iM27870F);
                return this.f37198F;
            }
        }
        return this.f37201I;
    }

    /* JADX INFO: renamed from: Q */
    private void m30271Q() {
        if (f37191Q) {
            return;
        }
        this.f37229z = m30269O();
        this.f37193A = m30270P();
    }

    /* JADX INFO: renamed from: U */
    private void m30272U(View view) {
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36150y;
        ViewCompat.m27944p0(view, accessibilityActionCompat.m28403b());
        if (!m30281C(view) || m30311r(view) == 2) {
            return;
        }
        ViewCompat.m27948r0(view, accessibilityActionCompat, null, this.f37205M);
    }

    /* JADX INFO: renamed from: V */
    private void m30273V(View view, boolean z2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if ((z2 || m30282D(childAt)) && !(z2 && childAt == view)) {
                ViewCompat.m27873G0(childAt, 4);
            } else {
                ViewCompat.m27873G0(childAt, 1);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m30274m(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventM30275v = m30275v(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventM30275v);
            motionEventM30275v.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    /* JADX INFO: renamed from: v */
    private MotionEvent m30275v(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f37204L == null) {
                this.f37204L = new Matrix();
            }
            matrix.invert(this.f37204L);
            motionEventObtain.transform(this.f37204L);
        }
        return motionEventObtain;
    }

    /* JADX INFO: renamed from: w */
    static String m30276w(int i3) {
        if ((i3 & 3) == 3) {
            return "LEFT";
        }
        return (i3 & 5) == 5 ? "RIGHT" : Integer.toHexString(i3);
    }

    /* JADX INFO: renamed from: x */
    private static boolean m30277x(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    /* JADX INFO: renamed from: y */
    private boolean m30278y() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            if (((LayoutParams) getChildAt(i3).getLayoutParams()).f37235c) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    private boolean m30279z() {
        return m30309p() != null;
    }

    /* JADX INFO: renamed from: B */
    boolean m30280B(View view) {
        return ((LayoutParams) view.getLayoutParams()).f37233a == 0;
    }

    /* JADX INFO: renamed from: C */
    public boolean m30281C(View view) {
        if (m30282D(view)) {
            return (((LayoutParams) view.getLayoutParams()).f37236d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* JADX INFO: renamed from: D */
    boolean m30282D(View view) {
        int iM27752b = GravityCompat.m27752b(((LayoutParams) view.getLayoutParams()).f37233a, ViewCompat.m27870F(view));
        return ((iM27752b & 3) == 0 && (iM27752b & 5) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: E */
    public boolean m30283E(int i3) {
        View viewM30307n = m30307n(i3);
        if (viewM30307n != null) {
            return m30284F(viewM30307n);
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    public boolean m30284F(View view) {
        if (m30282D(view)) {
            return ((LayoutParams) view.getLayoutParams()).f37234b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* JADX INFO: renamed from: I */
    void m30285I(View view, float f3) {
        float fM30314u = m30314u(view);
        float width = view.getWidth();
        int i3 = ((int) (width * f3)) - ((int) (fM30314u * width));
        if (!m30297c(view, 3)) {
            i3 = -i3;
        }
        view.offsetLeftAndRight(i3);
        m30293T(view, f3);
    }

    /* JADX INFO: renamed from: J */
    public void m30286J(int i3) {
        m30287K(i3, true);
    }

    /* JADX INFO: renamed from: K */
    public void m30287K(int i3, boolean z2) {
        View viewM30307n = m30307n(i3);
        if (viewM30307n != null) {
            m30289M(viewM30307n, z2);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m30276w(i3));
    }

    /* JADX INFO: renamed from: L */
    public void m30288L(View view) {
        m30289M(view, true);
    }

    /* JADX INFO: renamed from: M */
    public void m30289M(View view, boolean z2) {
        if (!m30282D(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f37218o) {
            layoutParams.f37234b = 1.0f;
            layoutParams.f37236d = 1;
            m30273V(view, true);
            m30272U(view);
        } else if (z2) {
            layoutParams.f37236d |= 2;
            if (m30297c(view, 3)) {
                this.f37212i.m28924S(view, 0, view.getTop());
            } else {
                this.f37213j.m28924S(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            m30285I(view, 1.0f);
            m30294W(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    /* JADX INFO: renamed from: N */
    public void m30290N(DrawerListener drawerListener) {
        List list;
        if (drawerListener == null || (list = this.f37225v) == null) {
            return;
        }
        list.remove(drawerListener);
    }

    /* JADX INFO: renamed from: R */
    public void m30291R(Object obj, boolean z2) {
        this.f37196D = obj;
        this.f37197E = z2;
        setWillNotDraw(!z2 && getBackground() == null);
        requestLayout();
    }

    /* JADX INFO: renamed from: S */
    public void m30292S(int i3, int i4) {
        View viewM30307n;
        int iM27752b = GravityCompat.m27752b(i4, ViewCompat.m27870F(this));
        if (i4 == 3) {
            this.f37219p = i3;
        } else if (i4 == 5) {
            this.f37220q = i3;
        } else if (i4 == 8388611) {
            this.f37221r = i3;
        } else if (i4 == 8388613) {
            this.f37222s = i3;
        }
        if (i3 != 0) {
            (iM27752b == 3 ? this.f37212i : this.f37213j).m28927b();
        }
        if (i3 != 1) {
            if (i3 == 2 && (viewM30307n = m30307n(iM27752b)) != null) {
                m30288L(viewM30307n);
                return;
            }
            return;
        }
        View viewM30307n2 = m30307n(iM27752b);
        if (viewM30307n2 != null) {
            m30300f(viewM30307n2);
        }
    }

    /* JADX INFO: renamed from: T */
    void m30293T(View view, float f3) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f3 == layoutParams.f37234b) {
            return;
        }
        layoutParams.f37234b = f3;
        m30306l(view, f3);
    }

    /* JADX INFO: renamed from: W */
    void m30294W(int i3, View view) {
        int i4;
        int iM28913C = this.f37212i.m28913C();
        int iM28913C2 = this.f37213j.m28913C();
        if (iM28913C == 1 || iM28913C2 == 1) {
            i4 = 1;
        } else {
            i4 = 2;
            if (iM28913C != 2 && iM28913C2 != 2) {
                i4 = 0;
            }
        }
        if (view != null && i3 == 0) {
            float f3 = ((LayoutParams) view.getLayoutParams()).f37234b;
            if (f3 == 0.0f) {
                m30304j(view);
            } else if (f3 == 1.0f) {
                m30305k(view);
            }
        }
        if (i4 != this.f37216m) {
            this.f37216m = i4;
            List list = this.f37225v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((DrawerListener) this.f37225v.get(size)).mo542c(i4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m30295a(DrawerListener drawerListener) {
        if (drawerListener == null) {
            return;
        }
        if (this.f37225v == null) {
            this.f37225v = new ArrayList();
        }
        this.f37225v.add(drawerListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i3, int i4) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (!m30282D(childAt)) {
                this.f37202J.add(childAt);
            } else if (m30281C(childAt)) {
                childAt.addFocusables(arrayList, i3, i4);
                z2 = true;
            }
        }
        if (!z2) {
            int size = this.f37202J.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = (View) this.f37202J.get(i6);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i3, i4);
                }
            }
        }
        this.f37202J.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i3, layoutParams);
        if (m30308o() != null || m30282D(view)) {
            ViewCompat.m27873G0(view, 4);
        } else {
            ViewCompat.m27873G0(view, 1);
        }
        if (f37190P) {
            return;
        }
        ViewCompat.m27958w0(view, this.f37206b);
    }

    /* JADX INFO: renamed from: b */
    void m30296b() {
        if (this.f37223t) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.f37223t = true;
    }

    /* JADX INFO: renamed from: c */
    boolean m30297c(View view, int i3) {
        return (m30313t(view) & i3) == i3;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            fMax = Math.max(fMax, ((LayoutParams) getChildAt(i3).getLayoutParams()).f37234b);
        }
        this.f37210g = fMax;
        boolean zM28931n = this.f37212i.m28931n(true);
        boolean zM28931n2 = this.f37213j.m28931n(true);
        if (zM28931n || zM28931n2) {
            ViewCompat.m27938m0(this);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m30298d(int i3) {
        m30299e(i3, true);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f37210g <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt = getChildAt(i3);
            if (m30267G(x2, y2, childAt) && !m30280B(childAt) && m30274m(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j3) {
        int height = getHeight();
        boolean zM30280B = m30280B(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i3 = 0;
        if (zM30280B) {
            int childCount = getChildCount();
            int i4 = 0;
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != view && childAt.getVisibility() == 0 && m30277x(childAt) && m30282D(childAt) && childAt.getHeight() >= height) {
                    if (m30297c(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i4) {
                            i4 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i4, 0, width, getHeight());
            i3 = i4;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j3);
        canvas.restoreToCount(iSave);
        float f3 = this.f37210g;
        if (f3 > 0.0f && zM30280B) {
            int i6 = this.f37209f;
            this.f37211h.setColor((i6 & 16777215) | (((int) ((((-16777216) & i6) >>> 24) * f3)) << 24));
            canvas.drawRect(i3, 0.0f, width, getHeight(), this.f37211h);
        } else if (this.f37229z != null && m30297c(view, 3)) {
            int intrinsicWidth = this.f37229z.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.f37212i.m28935y(), 1.0f));
            this.f37229z.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f37229z.setAlpha((int) (fMax * 255.0f));
            this.f37229z.draw(canvas);
        } else if (this.f37193A != null && m30297c(view, 5)) {
            int intrinsicWidth2 = this.f37193A.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f37213j.m28935y(), 1.0f));
            this.f37193A.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f37193A.setAlpha((int) (fMax2 * 255.0f));
            this.f37193A.draw(canvas);
        }
        return zDrawChild;
    }

    /* JADX INFO: renamed from: e */
    public void m30299e(int i3, boolean z2) {
        View viewM30307n = m30307n(i3);
        if (viewM30307n != null) {
            m30301g(viewM30307n, z2);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m30276w(i3));
    }

    /* JADX INFO: renamed from: f */
    public void m30300f(View view) {
        m30301g(view, true);
    }

    /* JADX INFO: renamed from: g */
    public void m30301g(View view, boolean z2) {
        if (!m30282D(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f37218o) {
            layoutParams.f37234b = 0.0f;
            layoutParams.f37236d = 0;
        } else if (z2) {
            layoutParams.f37236d |= 4;
            if (m30297c(view, 3)) {
                this.f37212i.m28924S(view, -view.getWidth(), view.getTop());
            } else {
                this.f37213j.m28924S(view, getWidth(), view.getTop());
            }
        } else {
            m30285I(view, 0.0f);
            m30294W(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public float getDrawerElevation() {
        if (f37191Q) {
            return this.f37207c;
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getStatusBarBackgroundDrawable() {
        return this.f37228y;
    }

    /* JADX INFO: renamed from: h */
    public void m30302h() {
        m30303i(false);
    }

    /* JADX INFO: renamed from: i */
    void m30303i(boolean z2) {
        int childCount = getChildCount();
        boolean zM28924S = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (m30282D(childAt) && (!z2 || layoutParams.f37235c)) {
                zM28924S |= m30297c(childAt, 3) ? this.f37212i.m28924S(childAt, -childAt.getWidth(), childAt.getTop()) : this.f37213j.m28924S(childAt, getWidth(), childAt.getTop());
                layoutParams.f37235c = false;
            }
        }
        this.f37214k.m30322p();
        this.f37215l.m30322p();
        if (zM28924S) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: j */
    void m30304j(View view) {
        View rootView;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f37236d & 1) == 1) {
            layoutParams.f37236d = 0;
            List list = this.f37225v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((DrawerListener) this.f37225v.get(size)).mo541b(view);
                }
            }
            m30273V(view, false);
            m30272U(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    /* JADX INFO: renamed from: k */
    void m30305k(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f37236d & 1) == 0) {
            layoutParams.f37236d = 1;
            List list = this.f37225v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((DrawerListener) this.f37225v.get(size)).mo540a(view);
                }
            }
            m30273V(view, true);
            m30272U(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    void m30306l(View view, float f3) {
        List list = this.f37225v;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((DrawerListener) this.f37225v.get(size)).mo543d(view, f3);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    View m30307n(int i3) {
        int iM27752b = GravityCompat.m27752b(i3, ViewCompat.m27870F(this)) & 7;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if ((m30313t(childAt) & 7) == iM27752b) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    View m30308o() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if ((((LayoutParams) childAt.getLayoutParams()).f37236d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f37218o = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f37218o = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f37197E || this.f37228y == null) {
            return;
        }
        Object obj = this.f37196D;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f37228y.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f37228y.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        View viewM28932u;
        int actionMasked = motionEvent.getActionMasked();
        boolean zM28923R = this.f37212i.m28923R(motionEvent) | this.f37213j.m28923R(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                m30303i(true);
                this.f37223t = false;
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    m30303i(true);
                    this.f37223t = false;
                }
            } else if (this.f37212i.m28929e(3)) {
                this.f37214k.m30322p();
                this.f37215l.m30322p();
            }
            z2 = false;
        } else {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            this.f37226w = x2;
            this.f37227x = y2;
            z2 = this.f37210g > 0.0f && (viewM28932u = this.f37212i.m28932u((int) x2, (int) y2)) != null && m30280B(viewM28932u);
            this.f37223t = false;
        }
        return zM28923R || z2 || m30278y() || this.f37223t;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (i3 != 4 || !m30279z()) {
            return super.onKeyDown(i3, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i3, KeyEvent keyEvent) {
        if (i3 != 4) {
            return super.onKeyUp(i3, keyEvent);
        }
        View viewM30309p = m30309p();
        if (viewM30309p != null && m30311r(viewM30309p) == 0) {
            m30302h();
        }
        return viewM30309p != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        WindowInsets rootWindowInsets;
        float f3;
        int i7;
        this.f37217n = true;
        int i8 = i5 - i3;
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (m30280B(childAt)) {
                    int i10 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i10, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, childAt.getMeasuredWidth() + i10, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m30297c(childAt, 3)) {
                        float f4 = measuredWidth;
                        i7 = (-measuredWidth) + ((int) (layoutParams.f37234b * f4));
                        f3 = (measuredWidth + i7) / f4;
                    } else {
                        float f5 = measuredWidth;
                        int i11 = i8 - ((int) (layoutParams.f37234b * f5));
                        f3 = (i8 - i11) / f5;
                        i7 = i11;
                    }
                    boolean z3 = f3 != layoutParams.f37234b;
                    int i12 = layoutParams.f37233a & InterfaceC13347c3.d.b.f99519j;
                    if (i12 == 16) {
                        int i13 = i6 - i4;
                        int i14 = (i13 - measuredHeight) / 2;
                        int i15 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        if (i14 < i15) {
                            i14 = i15;
                        } else {
                            int i16 = i14 + measuredHeight;
                            int i17 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (i16 > i13 - i17) {
                                i14 = (i13 - i17) - measuredHeight;
                            }
                        }
                        childAt.layout(i7, i14, measuredWidth + i7, measuredHeight + i14);
                    } else if (i12 != 80) {
                        int i18 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        childAt.layout(i7, i18, measuredWidth + i7, measuredHeight + i18);
                    } else {
                        int i19 = i6 - i4;
                        childAt.layout(i7, (i19 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i7, i19 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    }
                    if (z3) {
                        m30293T(childAt, f3);
                    }
                    int i20 = layoutParams.f37234b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i20) {
                        childAt.setVisibility(i20);
                    }
                }
            }
        }
        if (f37192R && (rootWindowInsets = getRootWindowInsets()) != null) {
            Insets insetsM28193i = WindowInsetsCompat.m28183y(rootWindowInsets).m28193i();
            ViewDragHelper viewDragHelper = this.f37212i;
            viewDragHelper.m28919N(Math.max(viewDragHelper.m28934x(), insetsM28193i.f35484a));
            ViewDragHelper viewDragHelper2 = this.f37213j;
            viewDragHelper2.m28919N(Math.max(viewDragHelper2.m28934x(), insetsM28193i.f35486c));
        }
        this.f37217n = false;
        this.f37218o = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z2 = this.f37196D != null && ViewCompat.m27864C(this);
        int iM27870F = ViewCompat.m27870F(this);
        int childCount = getChildCount();
        boolean z3 = false;
        boolean z4 = false;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z2) {
                    int iM27752b = GravityCompat.m27752b(layoutParams.f37233a, iM27870F);
                    if (ViewCompat.m27864C(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.f37196D;
                        if (iM27752b == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (iM27752b == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.f37196D;
                        if (iM27752b == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (iM27752b == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (m30280B(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, 1073741824));
                } else {
                    if (!m30282D(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i5 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (f37191Q) {
                        float fM27963z = ViewCompat.m27963z(childAt);
                        float f3 = this.f37207c;
                        if (fM27963z != f3) {
                            ViewCompat.m27869E0(childAt, f3);
                        }
                    }
                    int iM30313t = m30313t(childAt) & 7;
                    boolean z5 = iM30313t == 3;
                    if ((z5 && z3) || (!z5 && z4)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + m30276w(iM30313t) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z5) {
                        z3 = true;
                    } else {
                        z4 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i3, this.f37208d + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i4, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                }
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View viewM30307n;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m28827c());
        int i3 = savedState.f37237d;
        if (i3 != 0 && (viewM30307n = m30307n(i3)) != null) {
            m30288L(viewM30307n);
        }
        int i4 = savedState.f37238f;
        if (i4 != 3) {
            m30292S(i4, 3);
        }
        int i5 = savedState.f37239g;
        if (i5 != 3) {
            m30292S(i5, 5);
        }
        int i6 = savedState.f37240h;
        if (i6 != 3) {
            m30292S(i6, 8388611);
        }
        int i7 = savedState.f37241i;
        if (i7 != 3) {
            m30292S(i7, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i3) {
        m30271Q();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i3).getLayoutParams();
            int i4 = layoutParams.f37236d;
            boolean z2 = i4 == 1;
            boolean z3 = i4 == 2;
            if (z2 || z3) {
                savedState.f37237d = layoutParams.f37233a;
                break;
            }
        }
        savedState.f37238f = this.f37219p;
        savedState.f37239g = this.f37220q;
        savedState.f37240h = this.f37221r;
        savedState.f37241i = this.f37222s;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        View viewM30308o;
        this.f37212i.m28917H(motionEvent);
        this.f37213j.m28917H(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            this.f37226w = x2;
            this.f37227x = y2;
            this.f37223t = false;
        } else if (action == 1) {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            View viewM28932u = this.f37212i.m28932u((int) x3, (int) y3);
            if (viewM28932u != null && m30280B(viewM28932u)) {
                float f3 = x3 - this.f37226w;
                float f4 = y3 - this.f37227x;
                int iM28912B = this.f37212i.m28912B();
                z2 = (f3 * f3) + (f4 * f4) >= ((float) (iM28912B * iM28912B)) || (viewM30308o = m30308o()) == null || m30311r(viewM30308o) == 2;
            }
            m30303i(z2);
        } else if (action == 3) {
            m30303i(true);
            this.f37223t = false;
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    View m30309p() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (m30282D(childAt) && m30284F(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public int m30310q(int i3) {
        int iM27870F = ViewCompat.m27870F(this);
        if (i3 == 3) {
            int i4 = this.f37219p;
            if (i4 != 3) {
                return i4;
            }
            int i5 = iM27870F == 0 ? this.f37221r : this.f37222s;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        }
        if (i3 == 5) {
            int i6 = this.f37220q;
            if (i6 != 3) {
                return i6;
            }
            int i7 = iM27870F == 0 ? this.f37222s : this.f37221r;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        }
        if (i3 == 8388611) {
            int i8 = this.f37221r;
            if (i8 != 3) {
                return i8;
            }
            int i9 = iM27870F == 0 ? this.f37219p : this.f37220q;
            if (i9 != 3) {
                return i9;
            }
            return 0;
        }
        if (i3 != 8388613) {
            return 0;
        }
        int i10 = this.f37222s;
        if (i10 != 3) {
            return i10;
        }
        int i11 = iM27870F == 0 ? this.f37220q : this.f37219p;
        if (i11 != 3) {
            return i11;
        }
        return 0;
    }

    /* JADX INFO: renamed from: r */
    public int m30311r(View view) {
        if (m30282D(view)) {
            return m30310q(((LayoutParams) view.getLayoutParams()).f37233a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z2) {
        super.requestDisallowInterceptTouchEvent(z2);
        if (z2) {
            m30303i(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f37217n) {
            return;
        }
        super.requestLayout();
    }

    /* JADX INFO: renamed from: s */
    public CharSequence m30312s(int i3) {
        int iM27752b = GravityCompat.m27752b(i3, ViewCompat.m27870F(this));
        if (iM27752b == 3) {
            return this.f37194B;
        }
        if (iM27752b == 5) {
            return this.f37195C;
        }
        return null;
    }

    public void setDrawerElevation(float f3) {
        this.f37207c = f3;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (m30282D(childAt)) {
                ViewCompat.m27869E0(childAt, this.f37207c);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(DrawerListener drawerListener) {
        DrawerListener drawerListener2 = this.f37224u;
        if (drawerListener2 != null) {
            m30290N(drawerListener2);
        }
        if (drawerListener != null) {
            m30295a(drawerListener);
        }
        this.f37224u = drawerListener;
    }

    public void setDrawerLockMode(int i3) {
        m30292S(i3, 3);
        m30292S(i3, 5);
    }

    public void setScrimColor(@ColorInt int i3) {
        this.f37209f = i3;
        invalidate();
    }

    public void setStatusBarBackground(int i3) {
        this.f37228y = i3 != 0 ? ContextCompat.getDrawable(getContext(), i3) : null;
        invalidate();
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        this.f37228y = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(@ColorInt int i3) {
        this.f37228y = new ColorDrawable(i3);
        invalidate();
    }

    /* JADX INFO: renamed from: t */
    int m30313t(View view) {
        return GravityCompat.m27752b(((LayoutParams) view.getLayoutParams()).f37233a, ViewCompat.m27870F(this));
    }

    /* JADX INFO: renamed from: u */
    float m30314u(View view) {
        return ((LayoutParams) view.getLayoutParams()).f37234b;
    }
}
