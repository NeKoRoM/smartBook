package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.core.widgets.HelperWidget;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes13.dex */
public abstract class ConstraintHelper extends View {

    /* JADX INFO: renamed from: b */
    protected int[] f33981b;

    /* JADX INFO: renamed from: c */
    protected int f33982c;

    /* JADX INFO: renamed from: d */
    protected Context f33983d;

    /* JADX INFO: renamed from: f */
    protected Helper f33984f;

    /* JADX INFO: renamed from: g */
    protected boolean f33985g;

    /* JADX INFO: renamed from: h */
    protected String f33986h;

    /* JADX INFO: renamed from: i */
    protected String f33987i;

    /* JADX INFO: renamed from: j */
    private View[] f33988j;

    /* JADX INFO: renamed from: k */
    protected HashMap f33989k;

    public ConstraintHelper(Context context) {
        super(context);
        this.f33981b = new int[32];
        this.f33985g = false;
        this.f33988j = null;
        this.f33989k = new HashMap();
        this.f33983d = context;
        mo25563o(null);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f33981b = new int[32];
        this.f33985g = false;
        this.f33988j = null;
        this.f33989k = new HashMap();
        this.f33983d = context;
        mo25563o(attributeSet);
    }

    /* JADX INFO: renamed from: e */
    private void m26107e(String str) {
        if (str == null || str.length() == 0 || this.f33983d == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iM26112m = m26112m(strTrim);
        if (iM26112m != 0) {
            this.f33989k.put(Integer.valueOf(iM26112m), strTrim);
            m26108f(iM26112m);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    /* JADX INFO: renamed from: f */
    private void m26108f(int i3) {
        if (i3 == getId()) {
            return;
        }
        int i4 = this.f33982c + 1;
        int[] iArr = this.f33981b;
        if (i4 > iArr.length) {
            this.f33981b = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f33981b;
        int i5 = this.f33982c;
        iArr2[i5] = i3;
        this.f33982c = i5 + 1;
    }

    /* JADX INFO: renamed from: g */
    private void m26109g(String str) {
        if (str == null || str.length() == 0 || this.f33983d == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = constraintLayout.getChildAt(i3);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && strTrim.equals(((ConstraintLayout.LayoutParams) layoutParams).f34022c0)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    m26108f(childAt.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private int[] m26110k(View view, String str) {
        String[] strArrSplit = str.split(StringUtils.COMMA);
        view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i3 = 0;
        for (String str2 : strArrSplit) {
            int iM26112m = m26112m(str2.trim());
            if (iM26112m != 0) {
                iArr[i3] = iM26112m;
                i3++;
            }
        }
        return i3 != strArrSplit.length ? Arrays.copyOf(iArr, i3) : iArr;
    }

    /* JADX INFO: renamed from: l */
    private int m26111l(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f33983d.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = constraintLayout.getChildAt(i3);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    private int m26112m(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iM26111l = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, str);
            if (designInformation instanceof Integer) {
                iM26111l = ((Integer) designInformation).intValue();
            }
        }
        if (iM26111l == 0 && constraintLayout != null) {
            iM26111l = m26111l(constraintLayout, str);
        }
        if (iM26111l == 0) {
            try {
                iM26111l = R.id.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iM26111l == 0 ? this.f33983d.getResources().getIdentifier(str, "id", this.f33983d.getPackageName()) : iM26111l;
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f33981b, this.f33982c);
    }

    /* JADX INFO: renamed from: h */
    protected void m26113h() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m26114i((ConstraintLayout) parent);
    }

    /* JADX INFO: renamed from: i */
    protected void m26114i(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i3 = 0; i3 < this.f33982c; i3++) {
            View viewById = constraintLayout.getViewById(this.f33981b[i3]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    protected void mo25569j(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: n */
    protected View[] m26115n(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f33988j;
        if (viewArr == null || viewArr.length != this.f33982c) {
            this.f33988j = new View[this.f33982c];
        }
        for (int i3 = 0; i3 < this.f33982c; i3++) {
            this.f33988j[i3] = constraintLayout.getViewById(this.f33981b[i3]);
        }
        return this.f33988j;
    }

    /* JADX INFO: renamed from: o */
    protected void mo25563o(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.f34702n1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.f34381L1) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f33986h = string;
                    setIds(string);
                } else if (index == R.styleable.f34392M1) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f33987i = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f33986h;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f33987i;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        if (this.f33985g) {
            super.onMeasure(i3, i4);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX INFO: renamed from: p */
    public void mo25564p(ConstraintSet.Constraint constraint, HelperWidget helperWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        ConstraintSet.Layout layout = constraint.f34106e;
        int[] iArr = layout.f34170k0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = layout.f34172l0;
            if (str != null) {
                if (str.length() > 0) {
                    ConstraintSet.Layout layout2 = constraint.f34106e;
                    layout2.f34170k0 = m26110k(this, layout2.f34172l0);
                } else {
                    constraint.f34106e.f34170k0 = null;
                }
            }
        }
        if (helperWidget == null) {
            return;
        }
        helperWidget.mo25434b();
        if (constraint.f34106e.f34170k0 == null) {
            return;
        }
        int i3 = 0;
        while (true) {
            int[] iArr2 = constraint.f34106e.f34170k0;
            if (i3 >= iArr2.length) {
                return;
            }
            ConstraintWidget constraintWidget = (ConstraintWidget) sparseArray.get(iArr2[i3]);
            if (constraintWidget != null) {
                helperWidget.mo25433a(constraintWidget);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: q */
    public void mo25565q(ConstraintWidget constraintWidget, boolean z2) {
    }

    /* JADX INFO: renamed from: r */
    public void mo25570r(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: s */
    public void m26116s(ConstraintLayout constraintLayout) {
    }

    protected void setIds(String str) {
        this.f33986h = str;
        if (str == null) {
            return;
        }
        int i3 = 0;
        this.f33982c = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i3);
            if (iIndexOf == -1) {
                m26107e(str.substring(i3));
                return;
            } else {
                m26107e(str.substring(i3, iIndexOf));
                i3 = iIndexOf + 1;
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.f33987i = str;
        if (str == null) {
            return;
        }
        int i3 = 0;
        this.f33982c = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i3);
            if (iIndexOf == -1) {
                m26109g(str.substring(i3));
                return;
            } else {
                m26109g(str.substring(i3, iIndexOf));
                i3 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f33986h = null;
        this.f33982c = 0;
        for (int i3 : iArr) {
            m26108f(i3);
        }
    }

    @Override // android.view.View
    public void setTag(int i3, Object obj) {
        super.setTag(i3, obj);
        if (obj == null && this.f33986h == null) {
            m26108f(i3);
        }
    }

    /* JADX INFO: renamed from: t */
    public void mo25571t(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: u */
    public void mo25575u(ConstraintWidgetContainer constraintWidgetContainer, Helper helper, SparseArray sparseArray) {
        helper.mo25434b();
        for (int i3 = 0; i3 < this.f33982c; i3++) {
            helper.mo25433a((ConstraintWidget) sparseArray.get(this.f33981b[i3]));
        }
    }

    /* JADX INFO: renamed from: v */
    public void m26117v(ConstraintLayout constraintLayout) {
        String str;
        int iM26111l;
        if (isInEditMode()) {
            setIds(this.f33986h);
        }
        Helper helper = this.f33984f;
        if (helper == null) {
            return;
        }
        helper.mo25434b();
        for (int i3 = 0; i3 < this.f33982c; i3++) {
            int i4 = this.f33981b[i3];
            View viewById = constraintLayout.getViewById(i4);
            if (viewById == null && (iM26111l = m26111l(constraintLayout, (str = (String) this.f33989k.get(Integer.valueOf(i4))))) != 0) {
                this.f33981b[i3] = iM26111l;
                this.f33989k.put(Integer.valueOf(iM26111l), str);
                viewById = constraintLayout.getViewById(iM26111l);
            }
            if (viewById != null) {
                this.f33984f.mo25433a(constraintLayout.getViewWidget(viewById));
            }
        }
        this.f33984f.mo25435c(constraintLayout.mLayoutWidget);
    }

    /* JADX INFO: renamed from: w */
    public void m26118w() {
        if (this.f33984f == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).f34060v0 = (ConstraintWidget) this.f33984f;
        }
    }
}
