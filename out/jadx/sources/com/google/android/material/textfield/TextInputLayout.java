package com.google.android.material.textfield;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.text.BidiFormatter;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.transition.Fade;
import androidx.transition.TransitionManager;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.json.mediationsdk.metadata.C13781a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes6.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: E0 */
    private static final int f84903E0 = R.style.f81606v;

    /* JADX INFO: renamed from: F0 */
    private static final int[][] f84904F0 = {new int[]{android.R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A */
    private ColorStateList f84905A;

    /* JADX INFO: renamed from: A0 */
    private ValueAnimator f84906A0;

    /* JADX INFO: renamed from: B */
    private ColorStateList f84907B;

    /* JADX INFO: renamed from: B0 */
    private boolean f84908B0;

    /* JADX INFO: renamed from: C */
    private ColorStateList f84909C;

    /* JADX INFO: renamed from: C0 */
    private boolean f84910C0;

    /* JADX INFO: renamed from: D */
    private ColorStateList f84911D;

    /* JADX INFO: renamed from: D0 */
    private boolean f84912D0;

    /* JADX INFO: renamed from: E */
    private boolean f84913E;

    /* JADX INFO: renamed from: F */
    private CharSequence f84914F;

    /* JADX INFO: renamed from: G */
    private boolean f84915G;

    /* JADX INFO: renamed from: H */
    private MaterialShapeDrawable f84916H;

    /* JADX INFO: renamed from: I */
    private MaterialShapeDrawable f84917I;

    /* JADX INFO: renamed from: J */
    private StateListDrawable f84918J;

    /* JADX INFO: renamed from: K */
    private boolean f84919K;

    /* JADX INFO: renamed from: L */
    private MaterialShapeDrawable f84920L;

    /* JADX INFO: renamed from: M */
    private MaterialShapeDrawable f84921M;

    /* JADX INFO: renamed from: N */
    private ShapeAppearanceModel f84922N;

    /* JADX INFO: renamed from: O */
    private boolean f84923O;

    /* JADX INFO: renamed from: P */
    private final int f84924P;

    /* JADX INFO: renamed from: Q */
    private int f84925Q;

    /* JADX INFO: renamed from: R */
    private int f84926R;

    /* JADX INFO: renamed from: S */
    private int f84927S;

    /* JADX INFO: renamed from: T */
    private int f84928T;

    /* JADX INFO: renamed from: U */
    private int f84929U;

    /* JADX INFO: renamed from: V */
    private int f84930V;

    /* JADX INFO: renamed from: W */
    private int f84931W;

    /* JADX INFO: renamed from: a0 */
    private final Rect f84932a0;

    /* JADX INFO: renamed from: b */
    private final FrameLayout f84933b;

    /* JADX INFO: renamed from: b0 */
    private final Rect f84934b0;

    /* JADX INFO: renamed from: c */
    private final StartCompoundLayout f84935c;

    /* JADX INFO: renamed from: c0 */
    private final RectF f84936c0;

    /* JADX INFO: renamed from: d */
    private final EndCompoundLayout f84937d;

    /* JADX INFO: renamed from: d0 */
    private Typeface f84938d0;

    /* JADX INFO: renamed from: e0 */
    private Drawable f84939e0;

    /* JADX INFO: renamed from: f */
    EditText f84940f;

    /* JADX INFO: renamed from: f0 */
    private int f84941f0;

    /* JADX INFO: renamed from: g */
    private CharSequence f84942g;

    /* JADX INFO: renamed from: g0 */
    private final LinkedHashSet f84943g0;

    /* JADX INFO: renamed from: h */
    private int f84944h;

    /* JADX INFO: renamed from: h0 */
    private Drawable f84945h0;

    /* JADX INFO: renamed from: i */
    private int f84946i;

    /* JADX INFO: renamed from: i0 */
    private int f84947i0;

    /* JADX INFO: renamed from: j */
    private int f84948j;

    /* JADX INFO: renamed from: j0 */
    private Drawable f84949j0;

    /* JADX INFO: renamed from: k */
    private int f84950k;

    /* JADX INFO: renamed from: k0 */
    private ColorStateList f84951k0;

    /* JADX INFO: renamed from: l */
    private final IndicatorViewController f84952l;

    /* JADX INFO: renamed from: l0 */
    private ColorStateList f84953l0;

    /* JADX INFO: renamed from: m */
    boolean f84954m;

    /* JADX INFO: renamed from: m0 */
    private int f84955m0;

    /* JADX INFO: renamed from: n */
    private int f84956n;

    /* JADX INFO: renamed from: n0 */
    private int f84957n0;

    /* JADX INFO: renamed from: o */
    private boolean f84958o;

    /* JADX INFO: renamed from: o0 */
    private int f84959o0;

    /* JADX INFO: renamed from: p */
    private LengthCounter f84960p;

    /* JADX INFO: renamed from: p0 */
    private ColorStateList f84961p0;

    /* JADX INFO: renamed from: q */
    private TextView f84962q;

    /* JADX INFO: renamed from: q0 */
    private int f84963q0;

    /* JADX INFO: renamed from: r */
    private int f84964r;

    /* JADX INFO: renamed from: r0 */
    private int f84965r0;

    /* JADX INFO: renamed from: s */
    private int f84966s;

    /* JADX INFO: renamed from: s0 */
    private int f84967s0;

    /* JADX INFO: renamed from: t */
    private CharSequence f84968t;

    /* JADX INFO: renamed from: t0 */
    private int f84969t0;

    /* JADX INFO: renamed from: u */
    private boolean f84970u;

    /* JADX INFO: renamed from: u0 */
    private int f84971u0;

    /* JADX INFO: renamed from: v */
    private TextView f84972v;

    /* JADX INFO: renamed from: v0 */
    int f84973v0;

    /* JADX INFO: renamed from: w */
    private ColorStateList f84974w;

    /* JADX INFO: renamed from: w0 */
    private boolean f84975w0;

    /* JADX INFO: renamed from: x */
    private int f84976x;

    /* JADX INFO: renamed from: x0 */
    final CollapsingTextHelper f84977x0;

    /* JADX INFO: renamed from: y */
    private Fade f84978y;

    /* JADX INFO: renamed from: y0 */
    private boolean f84979y0;

    /* JADX INFO: renamed from: z */
    private Fade f84980z;

    /* JADX INFO: renamed from: z0 */
    private boolean f84981z0;

    public static class AccessibilityDelegate extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: d */
        private final TextInputLayout f84987d;

        public AccessibilityDelegate(TextInputLayout textInputLayout) {
            this.f84987d = textInputLayout;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: g */
        public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo20895g(view, accessibilityNodeInfoCompat);
            EditText editText = this.f84987d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f84987d.getHint();
            CharSequence error = this.f84987d.getError();
            CharSequence placeholderText = this.f84987d.getPlaceholderText();
            int counterMaxLength = this.f84987d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f84987d.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zM78501P = this.f84987d.m78501P();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z2 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.f84987d.f84935c.m78406A(accessibilityNodeInfoCompat);
            if (!zIsEmpty) {
                accessibilityNodeInfoCompat.m28351X0(text);
            } else if (!TextUtils.isEmpty(string)) {
                accessibilityNodeInfoCompat.m28351X0(string);
                if (!zM78501P && placeholderText != null) {
                    accessibilityNodeInfoCompat.m28351X0(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                accessibilityNodeInfoCompat.m28351X0(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    accessibilityNodeInfoCompat.m28311C0(string);
                } else {
                    if (!zIsEmpty) {
                        string = ((Object) text) + ", " + string;
                    }
                    accessibilityNodeInfoCompat.m28351X0(string);
                }
                accessibilityNodeInfoCompat.m28343T0(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            accessibilityNodeInfoCompat.m28319H0(counterMaxLength);
            if (z2) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                accessibilityNodeInfoCompat.m28399y0(error);
            }
            View viewM78377t = this.f84987d.f84952l.m78377t();
            if (viewM78377t != null) {
                accessibilityNodeInfoCompat.m28315E0(viewM78377t);
            }
            this.f84987d.f84937d.m78301m().mo78240o(view, accessibilityNodeInfoCompat);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: h */
        public void mo27692h(View view, AccessibilityEvent accessibilityEvent) {
            super.mo27692h(view, accessibilityEvent);
            this.f84987d.f84937d.m78301m().mo78241p(view, accessibilityEvent);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface BoxBackgroundMode {
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface EndIconMode {
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface LengthCounter {
        /* JADX INFO: renamed from: a */
        int mo78513a(Editable editable);
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface OnEditTextAttachedListener {
        /* JADX INFO: renamed from: a */
        void mo78321a(TextInputLayout textInputLayout);
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface OnEndIconChangedListener {
        /* JADX INFO: renamed from: a */
        void m78514a(TextInputLayout textInputLayout, int i3);
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.textfield.TextInputLayout.SavedState.1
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
        CharSequence f84988d;

        /* JADX INFO: renamed from: f */
        boolean f84989f;

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f84988d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f84989f = parcel.readInt() == 1;
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f84988d) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            TextUtils.writeToParcel(this.f84988d, parcel, i3);
            parcel.writeInt(this.f84989f ? 1 : 0);
        }
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f81171D0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i3) {
        int i4 = f84903E0;
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, i4), attributeSet, i3);
        this.f84944h = -1;
        this.f84946i = -1;
        this.f84948j = -1;
        this.f84950k = -1;
        this.f84952l = new IndicatorViewController(this);
        this.f84960p = new LengthCounter() { // from class: com.google.android.material.textfield.w
            @Override // com.google.android.material.textfield.TextInputLayout.LengthCounter
            /* JADX INFO: renamed from: a */
            public final int mo78513a(Editable editable) {
                return TextInputLayout.m78448T(editable);
            }
        };
        this.f84932a0 = new Rect();
        this.f84934b0 = new Rect();
        this.f84936c0 = new RectF();
        this.f84943g0 = new LinkedHashSet();
        CollapsingTextHelper collapsingTextHelper = new CollapsingTextHelper(this);
        this.f84977x0 = collapsingTextHelper;
        this.f84912D0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f84933b = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = AnimationUtils.f82171a;
        collapsingTextHelper.m76838L0(timeInterpolator);
        collapsingTextHelper.m76828G0(timeInterpolator);
        collapsingTextHelper.m76853j0(8388659);
        TintTypedArray tintTypedArrayM77019j = ThemeEnforcement.m77019j(context2, attributeSet, R.styleable.f81863X7, i3, i4, R.styleable.f82114u8, R.styleable.f82092s8, R.styleable.f81752M8, R.styleable.f81804R8, R.styleable.f81844V8);
        StartCompoundLayout startCompoundLayout = new StartCompoundLayout(this, tintTypedArrayM77019j);
        this.f84935c = startCompoundLayout;
        this.f84913E = tintTypedArrayM77019j.m1831a(R.styleable.f81834U8, true);
        setHint(tintTypedArrayM77019j.m1846p(R.styleable.f81916c8));
        this.f84981z0 = tintTypedArrayM77019j.m1831a(R.styleable.f81824T8, true);
        this.f84979y0 = tintTypedArrayM77019j.m1831a(R.styleable.f81774O8, true);
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81938e8)) {
            setMinEms(tintTypedArrayM77019j.m1841k(R.styleable.f81938e8, -1));
        } else if (tintTypedArrayM77019j.m1849s(R.styleable.f81905b8)) {
            setMinWidth(tintTypedArrayM77019j.m1836f(R.styleable.f81905b8, -1));
        }
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81927d8)) {
            setMaxEms(tintTypedArrayM77019j.m1841k(R.styleable.f81927d8, -1));
        } else if (tintTypedArrayM77019j.m1849s(R.styleable.f81894a8)) {
            setMaxWidth(tintTypedArrayM77019j.m1836f(R.styleable.f81894a8, -1));
        }
        this.f84922N = ShapeAppearanceModel.m77598e(context2, attributeSet, i3, i4).m77641m();
        this.f84924P = context2.getResources().getDimensionPixelOffset(R.dimen.f81320I0);
        this.f84926R = tintTypedArrayM77019j.m1835e(R.styleable.f81971h8, 0);
        this.f84928T = tintTypedArrayM77019j.m1836f(R.styleable.f82048o8, context2.getResources().getDimensionPixelSize(R.dimen.f81322J0));
        this.f84929U = tintTypedArrayM77019j.m1836f(R.styleable.f82059p8, context2.getResources().getDimensionPixelSize(R.dimen.f81324K0));
        this.f84927S = this.f84928T;
        float fM1834d = tintTypedArrayM77019j.m1834d(R.styleable.f82015l8, -1.0f);
        float fM1834d2 = tintTypedArrayM77019j.m1834d(R.styleable.f82004k8, -1.0f);
        float fM1834d3 = tintTypedArrayM77019j.m1834d(R.styleable.f81982i8, -1.0f);
        float fM1834d4 = tintTypedArrayM77019j.m1834d(R.styleable.f81993j8, -1.0f);
        ShapeAppearanceModel.Builder builderM77615v = this.f84922N.m77615v();
        if (fM1834d >= 0.0f) {
            builderM77615v.m77635D(fM1834d);
        }
        if (fM1834d2 >= 0.0f) {
            builderM77615v.m77639H(fM1834d2);
        }
        if (fM1834d3 >= 0.0f) {
            builderM77615v.m77653z(fM1834d3);
        }
        if (fM1834d4 >= 0.0f) {
            builderM77615v.m77649v(fM1834d4);
        }
        this.f84922N = builderM77615v.m77641m();
        ColorStateList colorStateListM77340b = MaterialResources.m77340b(context2, tintTypedArrayM77019j, R.styleable.f81949f8);
        if (colorStateListM77340b != null) {
            int defaultColor = colorStateListM77340b.getDefaultColor();
            this.f84963q0 = defaultColor;
            this.f84931W = defaultColor;
            if (colorStateListM77340b.isStateful()) {
                this.f84965r0 = colorStateListM77340b.getColorForState(new int[]{-16842910}, -1);
                this.f84967s0 = colorStateListM77340b.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
                this.f84969t0 = colorStateListM77340b.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            } else {
                this.f84967s0 = this.f84963q0;
                ColorStateList colorStateListM874a = AppCompatResources.m874a(context2, R.color.f81273X);
                this.f84965r0 = colorStateListM874a.getColorForState(new int[]{-16842910}, -1);
                this.f84969t0 = colorStateListM874a.getColorForState(new int[]{android.R.attr.state_hovered}, -1);
            }
        } else {
            this.f84931W = 0;
            this.f84963q0 = 0;
            this.f84965r0 = 0;
            this.f84967s0 = 0;
            this.f84969t0 = 0;
        }
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81883Z7)) {
            ColorStateList colorStateListM1833c = tintTypedArrayM77019j.m1833c(R.styleable.f81883Z7);
            this.f84953l0 = colorStateListM1833c;
            this.f84951k0 = colorStateListM1833c;
        }
        ColorStateList colorStateListM77340b2 = MaterialResources.m77340b(context2, tintTypedArrayM77019j, R.styleable.f82026m8);
        this.f84959o0 = tintTypedArrayM77019j.m1832b(R.styleable.f82026m8, 0);
        this.f84955m0 = ContextCompat.getColor(context2, R.color.f81274Y);
        this.f84971u0 = ContextCompat.getColor(context2, R.color.f81275Z);
        this.f84957n0 = ContextCompat.getColor(context2, R.color.f81277a0);
        if (colorStateListM77340b2 != null) {
            setBoxStrokeColorStateList(colorStateListM77340b2);
        }
        if (tintTypedArrayM77019j.m1849s(R.styleable.f82037n8)) {
            setBoxStrokeErrorColor(MaterialResources.m77340b(context2, tintTypedArrayM77019j, R.styleable.f82037n8));
        }
        if (tintTypedArrayM77019j.m1844n(R.styleable.f81844V8, -1) != -1) {
            setHintTextAppearance(tintTypedArrayM77019j.m1844n(R.styleable.f81844V8, 0));
        }
        this.f84909C = tintTypedArrayM77019j.m1833c(R.styleable.f82136w8);
        this.f84911D = tintTypedArrayM77019j.m1833c(R.styleable.f82147x8);
        int iM1844n = tintTypedArrayM77019j.m1844n(R.styleable.f81752M8, 0);
        CharSequence charSequenceM1846p = tintTypedArrayM77019j.m1846p(R.styleable.f81697H8);
        int iM1841k = tintTypedArrayM77019j.m1841k(R.styleable.f81686G8, 1);
        boolean zM1831a = tintTypedArrayM77019j.m1831a(R.styleable.f81708I8, false);
        int iM1844n2 = tintTypedArrayM77019j.m1844n(R.styleable.f81804R8, 0);
        boolean zM1831a2 = tintTypedArrayM77019j.m1831a(R.styleable.f81794Q8, false);
        CharSequence charSequenceM1846p2 = tintTypedArrayM77019j.m1846p(R.styleable.f81784P8);
        int iM1844n3 = tintTypedArrayM77019j.m1844n(R.styleable.f81928d9, 0);
        CharSequence charSequenceM1846p3 = tintTypedArrayM77019j.m1846p(R.styleable.f81917c9);
        boolean zM1831a3 = tintTypedArrayM77019j.m1831a(R.styleable.f82070q8, false);
        setCounterMaxLength(tintTypedArrayM77019j.m1841k(R.styleable.f82081r8, -1));
        this.f84966s = tintTypedArrayM77019j.m1844n(R.styleable.f82114u8, 0);
        this.f84964r = tintTypedArrayM77019j.m1844n(R.styleable.f82092s8, 0);
        setBoxBackgroundMode(tintTypedArrayM77019j.m1841k(R.styleable.f81960g8, 0));
        setErrorContentDescription(charSequenceM1846p);
        setErrorAccessibilityLiveRegion(iM1841k);
        setCounterOverflowTextAppearance(this.f84964r);
        setHelperTextTextAppearance(iM1844n2);
        setErrorTextAppearance(iM1844n);
        setCounterTextAppearance(this.f84966s);
        setPlaceholderText(charSequenceM1846p3);
        setPlaceholderTextAppearance(iM1844n3);
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81763N8)) {
            setErrorTextColor(tintTypedArrayM77019j.m1833c(R.styleable.f81763N8));
        }
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81814S8)) {
            setHelperTextColor(tintTypedArrayM77019j.m1833c(R.styleable.f81814S8));
        }
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81854W8)) {
            setHintTextColor(tintTypedArrayM77019j.m1833c(R.styleable.f81854W8));
        }
        if (tintTypedArrayM77019j.m1849s(R.styleable.f82125v8)) {
            setCounterTextColor(tintTypedArrayM77019j.m1833c(R.styleable.f82125v8));
        }
        if (tintTypedArrayM77019j.m1849s(R.styleable.f82103t8)) {
            setCounterOverflowTextColor(tintTypedArrayM77019j.m1833c(R.styleable.f82103t8));
        }
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81939e9)) {
            setPlaceholderTextColor(tintTypedArrayM77019j.m1833c(R.styleable.f81939e9));
        }
        EndCompoundLayout endCompoundLayout = new EndCompoundLayout(this, tintTypedArrayM77019j);
        this.f84937d = endCompoundLayout;
        boolean zM1831a4 = tintTypedArrayM77019j.m1831a(R.styleable.f81873Y7, true);
        tintTypedArrayM77019j.m1850w();
        ViewCompat.m27873G0(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            ViewCompat.m27877I0(this, 1);
        }
        frameLayout.addView(startCompoundLayout);
        frameLayout.addView(endCompoundLayout);
        addView(frameLayout);
        setEnabled(zM1831a4);
        setHelperTextEnabled(zM1831a2);
        setErrorEnabled(zM1831a);
        setCounterEnabled(zM1831a3);
        setHelperText(charSequenceM1846p2);
    }

    /* JADX INFO: renamed from: A */
    private Fade m78434A() {
        Fade fade = new Fade();
        fade.mo41011k0(MotionUtils.m77123f(getContext(), R.attr.f81199a0, 87));
        fade.mo41014m0(MotionUtils.m77124g(getContext(), R.attr.f81211g0, AnimationUtils.f82171a));
        return fade;
    }

    /* JADX INFO: renamed from: B */
    private boolean m78435B() {
        return this.f84913E && !TextUtils.isEmpty(this.f84914F) && (this.f84916H instanceof CutoutDrawable);
    }

    /* JADX INFO: renamed from: C */
    private void m78436C() {
        Iterator it = this.f84943g0.iterator();
        while (it.hasNext()) {
            ((OnEditTextAttachedListener) it.next()).mo78321a(this);
        }
    }

    /* JADX INFO: renamed from: D */
    private void m78437D(Canvas canvas) {
        MaterialShapeDrawable materialShapeDrawable;
        if (this.f84921M == null || (materialShapeDrawable = this.f84920L) == null) {
            return;
        }
        materialShapeDrawable.draw(canvas);
        if (this.f84940f.isFocused()) {
            Rect bounds = this.f84921M.getBounds();
            Rect bounds2 = this.f84920L.getBounds();
            float fM76825F = this.f84977x0.m76825F();
            int iCenterX = bounds2.centerX();
            bounds.left = AnimationUtils.m74723c(iCenterX, bounds2.left, fM76825F);
            bounds.right = AnimationUtils.m74723c(iCenterX, bounds2.right, fM76825F);
            this.f84921M.draw(canvas);
        }
    }

    /* JADX INFO: renamed from: E */
    private void m78438E(Canvas canvas) {
        if (this.f84913E) {
            this.f84977x0.m76855l(canvas);
        }
    }

    /* JADX INFO: renamed from: F */
    private void m78439F(boolean z2) {
        ValueAnimator valueAnimator = this.f84906A0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f84906A0.cancel();
        }
        if (z2 && this.f84981z0) {
            m78508l(0.0f);
        } else {
            this.f84977x0.m76873y0(0.0f);
        }
        if (m78435B() && ((CutoutDrawable) this.f84916H).m78201t0()) {
            m78493y();
        }
        this.f84975w0 = true;
        m78445L();
        this.f84935c.m78417l(true);
        this.f84937d.m78269H(true);
    }

    /* JADX INFO: renamed from: G */
    private MaterialShapeDrawable m78440G(boolean z2) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.f81314F0);
        float f3 = z2 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f84940f;
        float popupElevation = editText instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText).getPopupElevation() : getResources().getDimensionPixelOffset(R.dimen.f81311E);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.f81394z0);
        ShapeAppearanceModel shapeAppearanceModelM77641m = ShapeAppearanceModel.m77594a().m77635D(f3).m77639H(f3).m77649v(dimensionPixelOffset).m77653z(dimensionPixelOffset).m77641m();
        EditText editText2 = this.f84940f;
        MaterialShapeDrawable materialShapeDrawableM77534m = MaterialShapeDrawable.m77534m(getContext(), popupElevation, editText2 instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText2).getDropDownBackgroundTintList() : null);
        materialShapeDrawableM77534m.setShapeAppearanceModel(shapeAppearanceModelM77641m);
        materialShapeDrawableM77534m.m77562c0(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return materialShapeDrawableM77534m;
    }

    /* JADX INFO: renamed from: H */
    private static Drawable m78441H(MaterialShapeDrawable materialShapeDrawable, int i3, int i4, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{MaterialColors.m75909l(i4, i3, 0.1f), i3}), materialShapeDrawable, materialShapeDrawable);
    }

    /* JADX INFO: renamed from: I */
    private int m78442I(int i3, boolean z2) {
        int compoundPaddingLeft;
        if (z2 || getPrefixText() == null) {
            compoundPaddingLeft = (!z2 || getSuffixText() == null) ? this.f84940f.getCompoundPaddingLeft() : this.f84937d.m78319y();
        } else {
            compoundPaddingLeft = this.f84935c.m78410c();
        }
        return i3 + compoundPaddingLeft;
    }

    /* JADX INFO: renamed from: J */
    private int m78443J(int i3, boolean z2) {
        int compoundPaddingRight;
        if (z2 || getSuffixText() == null) {
            compoundPaddingRight = (!z2 || getPrefixText() == null) ? this.f84940f.getCompoundPaddingRight() : this.f84935c.m78410c();
        } else {
            compoundPaddingRight = this.f84937d.m78319y();
        }
        return i3 - compoundPaddingRight;
    }

    /* JADX INFO: renamed from: K */
    private static Drawable m78444K(Context context, MaterialShapeDrawable materialShapeDrawable, int i3, int[][] iArr) {
        int iM75900c = MaterialColors.m75900c(context, R.attr.f81238u, "TextInputLayout");
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(materialShapeDrawable.getShapeAppearanceModel());
        int iM75909l = MaterialColors.m75909l(i3, iM75900c, 0.1f);
        materialShapeDrawable2.m77560a0(new ColorStateList(iArr, new int[]{iM75909l, 0}));
        materialShapeDrawable2.setTint(iM75900c);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iM75909l, iM75900c});
        MaterialShapeDrawable materialShapeDrawable3 = new MaterialShapeDrawable(materialShapeDrawable.getShapeAppearanceModel());
        materialShapeDrawable3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, materialShapeDrawable2, materialShapeDrawable3), materialShapeDrawable});
    }

    /* JADX INFO: renamed from: L */
    private void m78445L() {
        TextView textView = this.f84972v;
        if (textView == null || !this.f84970u) {
            return;
        }
        textView.setText((CharSequence) null);
        TransitionManager.m41041b(this.f84933b, this.f84980z);
        this.f84972v.setVisibility(4);
    }

    /* JADX INFO: renamed from: Q */
    private boolean m78446Q() {
        return m78505d0() || (this.f84962q != null && this.f84958o);
    }

    /* JADX INFO: renamed from: S */
    private boolean m78447S() {
        return this.f84925Q == 1 && this.f84940f.getMinLines() <= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static /* synthetic */ int m78448T(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public /* synthetic */ void m78449U() {
        this.f84940f.requestLayout();
    }

    /* JADX INFO: renamed from: V */
    private void m78450V() {
        m78478p();
        m78511r0();
        m78497A0();
        m78467h0();
        m78471k();
        if (this.f84925Q != 0) {
            m78485t0();
        }
        m78457b0();
    }

    /* JADX INFO: renamed from: W */
    private void m78451W() {
        if (m78435B()) {
            RectF rectF = this.f84936c0;
            this.f84977x0.m76858o(rectF, this.f84940f.getWidth(), this.f84940f.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            m78477o(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f84927S);
            ((CutoutDrawable) this.f84916H).m78204w0(rectF);
        }
    }

    /* JADX INFO: renamed from: X */
    private void m78452X() {
        if (!m78435B() || this.f84975w0) {
            return;
        }
        m78493y();
        m78451W();
    }

    /* JADX INFO: renamed from: Y */
    private static void m78453Y(ViewGroup viewGroup, boolean z2) {
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            childAt.setEnabled(z2);
            if (childAt instanceof ViewGroup) {
                m78453Y((ViewGroup) childAt, z2);
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m78455a0() {
        TextView textView = this.f84972v;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m78457b0() {
        EditText editText = this.f84940f;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i3 = this.f84925Q;
                if (i3 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i3 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    private boolean m78461e0() {
        return (this.f84937d.m78268G() || ((this.f84937d.m78265A() && m78498M()) || this.f84937d.m78316w() != null)) && this.f84937d.getMeasuredWidth() > 0;
    }

    /* JADX INFO: renamed from: f0 */
    private boolean m78463f0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f84935c.getMeasuredWidth() > 0;
    }

    /* JADX INFO: renamed from: g0 */
    private void m78465g0() {
        if (this.f84972v == null || !this.f84970u || TextUtils.isEmpty(this.f84968t)) {
            return;
        }
        this.f84972v.setText(this.f84968t);
        TransitionManager.m41041b(this.f84933b, this.f84978y);
        this.f84972v.setVisibility(0);
        this.f84972v.bringToFront();
        announceForAccessibility(this.f84968t);
    }

    @Nullable
    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f84940f;
        if (!(editText instanceof AutoCompleteTextView) || EditTextUtils.m78243a(editText)) {
            return this.f84916H;
        }
        int iM75901d = MaterialColors.m75901d(this.f84940f, R.attr.f81218k);
        int i3 = this.f84925Q;
        if (i3 == 2) {
            return m78444K(getContext(), this.f84916H, iM75901d, f84904F0);
        }
        if (i3 == 1) {
            return m78441H(this.f84916H, this.f84931W, iM75901d, f84904F0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f84918J == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f84918J = stateListDrawable;
            stateListDrawable.addState(new int[]{android.R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f84918J.addState(new int[0], m78440G(false));
        }
        return this.f84918J;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f84917I == null) {
            this.f84917I = m78440G(true);
        }
        return this.f84917I;
    }

    /* JADX INFO: renamed from: h0 */
    private void m78467h0() {
        if (this.f84925Q == 1) {
            if (MaterialResources.m77349k(getContext())) {
                this.f84926R = getResources().getDimensionPixelSize(R.dimen.f81342Z);
            } else if (MaterialResources.m77348j(getContext())) {
                this.f84926R = getResources().getDimensionPixelSize(R.dimen.f81341Y);
            }
        }
    }

    /* JADX INFO: renamed from: i0 */
    private void m78468i0(Rect rect) {
        MaterialShapeDrawable materialShapeDrawable = this.f84920L;
        if (materialShapeDrawable != null) {
            int i3 = rect.bottom;
            materialShapeDrawable.setBounds(rect.left, i3 - this.f84928T, rect.right, i3);
        }
        MaterialShapeDrawable materialShapeDrawable2 = this.f84921M;
        if (materialShapeDrawable2 != null) {
            int i4 = rect.bottom;
            materialShapeDrawable2.setBounds(rect.left, i4 - this.f84929U, rect.right, i4);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m78469j() {
        TextView textView = this.f84972v;
        if (textView != null) {
            this.f84933b.addView(textView);
            this.f84972v.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: j0 */
    private void m78470j0() {
        if (this.f84962q != null) {
            EditText editText = this.f84940f;
            m78507k0(editText == null ? null : editText.getText());
        }
    }

    /* JADX INFO: renamed from: k */
    private void m78471k() {
        if (this.f84940f == null || this.f84925Q != 1) {
            return;
        }
        if (MaterialResources.m77349k(getContext())) {
            EditText editText = this.f84940f;
            ViewCompat.m27889O0(editText, ViewCompat.m27880K(editText), getResources().getDimensionPixelSize(R.dimen.f81340X), ViewCompat.m27878J(this.f84940f), getResources().getDimensionPixelSize(R.dimen.f81339W));
        } else if (MaterialResources.m77348j(getContext())) {
            EditText editText2 = this.f84940f;
            ViewCompat.m27889O0(editText2, ViewCompat.m27880K(editText2), getResources().getDimensionPixelSize(R.dimen.f81338V), ViewCompat.m27878J(this.f84940f), getResources().getDimensionPixelSize(R.dimen.f81337U));
        }
    }

    /* JADX INFO: renamed from: l0 */
    private static void m78472l0(Context context, TextView textView, int i3, int i4, boolean z2) {
        textView.setContentDescription(context.getString(z2 ? R.string.f81535c : R.string.f81533b, Integer.valueOf(i3), Integer.valueOf(i4)));
    }

    /* JADX INFO: renamed from: m */
    private void m78473m() {
        MaterialShapeDrawable materialShapeDrawable = this.f84916H;
        if (materialShapeDrawable == null) {
            return;
        }
        ShapeAppearanceModel shapeAppearanceModel = materialShapeDrawable.getShapeAppearanceModel();
        ShapeAppearanceModel shapeAppearanceModel2 = this.f84922N;
        if (shapeAppearanceModel != shapeAppearanceModel2) {
            this.f84916H.setShapeAppearanceModel(shapeAppearanceModel2);
        }
        if (m78489w()) {
            this.f84916H.m77570j0(this.f84927S, this.f84930V);
        }
        int iM78479q = m78479q();
        this.f84931W = iM78479q;
        this.f84916H.m77560a0(ColorStateList.valueOf(iM78479q));
        m78475n();
        m78511r0();
    }

    /* JADX INFO: renamed from: m0 */
    private void m78474m0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f84962q;
        if (textView != null) {
            m78504c0(textView, this.f84958o ? this.f84964r : this.f84966s);
            if (!this.f84958o && (colorStateList2 = this.f84905A) != null) {
                this.f84962q.setTextColor(colorStateList2);
            }
            if (!this.f84958o || (colorStateList = this.f84907B) == null) {
                return;
            }
            this.f84962q.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m78475n() {
        if (this.f84920L == null || this.f84921M == null) {
            return;
        }
        if (m78491x()) {
            this.f84920L.m77560a0(this.f84940f.isFocused() ? ColorStateList.valueOf(this.f84955m0) : ColorStateList.valueOf(this.f84930V));
            this.f84921M.m77560a0(ColorStateList.valueOf(this.f84930V));
        }
        invalidate();
    }

    /* JADX INFO: renamed from: n0 */
    private void m78476n0() {
        ColorStateList colorStateList;
        ColorStateList colorStateListM75905h = this.f84909C;
        if (colorStateListM75905h == null) {
            colorStateListM75905h = MaterialColors.m75905h(getContext(), R.attr.f81216j);
        }
        EditText editText = this.f84940f;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = DrawableCompat.m27199r(this.f84940f.getTextCursorDrawable()).mutate();
        if (m78446Q() && (colorStateList = this.f84911D) != null) {
            colorStateListM75905h = colorStateList;
        }
        DrawableCompat.m27196o(drawableMutate, colorStateListM75905h);
    }

    /* JADX INFO: renamed from: o */
    private void m78477o(RectF rectF) {
        float f3 = rectF.left;
        int i3 = this.f84924P;
        rectF.left = f3 - i3;
        rectF.right += i3;
    }

    /* JADX INFO: renamed from: p */
    private void m78478p() {
        int i3 = this.f84925Q;
        if (i3 == 0) {
            this.f84916H = null;
            this.f84920L = null;
            this.f84921M = null;
            return;
        }
        if (i3 == 1) {
            this.f84916H = new MaterialShapeDrawable(this.f84922N);
            this.f84920L = new MaterialShapeDrawable();
            this.f84921M = new MaterialShapeDrawable();
        } else {
            if (i3 != 2) {
                throw new IllegalArgumentException(this.f84925Q + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f84913E || (this.f84916H instanceof CutoutDrawable)) {
                this.f84916H = new MaterialShapeDrawable(this.f84922N);
            } else {
                this.f84916H = CutoutDrawable.m78199r0(this.f84922N);
            }
            this.f84920L = null;
            this.f84921M = null;
        }
    }

    /* JADX INFO: renamed from: q */
    private int m78479q() {
        return this.f84925Q == 1 ? MaterialColors.m75908k(MaterialColors.m75902e(this, R.attr.f81238u, 0), this.f84931W) : this.f84931W;
    }

    /* JADX INFO: renamed from: q0 */
    private void m78480q0() {
        ViewCompat.m27861A0(this.f84940f, getEditTextBoxBackground());
    }

    /* JADX INFO: renamed from: r */
    private Rect m78481r(Rect rect) {
        if (this.f84940f == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f84934b0;
        boolean zM77050o = ViewUtils.m77050o(this);
        rect2.bottom = rect.bottom;
        int i3 = this.f84925Q;
        if (i3 == 1) {
            rect2.left = m78442I(rect.left, zM77050o);
            rect2.top = rect.top + this.f84926R;
            rect2.right = m78443J(rect.right, zM77050o);
            return rect2;
        }
        if (i3 != 2) {
            rect2.left = m78442I(rect.left, zM77050o);
            rect2.top = getPaddingTop();
            rect2.right = m78443J(rect.right, zM77050o);
            return rect2;
        }
        rect2.left = rect.left + this.f84940f.getPaddingLeft();
        rect2.top = rect.top - m78487v();
        rect2.right = rect.right - this.f84940f.getPaddingRight();
        return rect2;
    }

    /* JADX INFO: renamed from: s */
    private int m78482s(Rect rect, Rect rect2, float f3) {
        return m78447S() ? (int) (rect2.top + f3) : rect.bottom - this.f84940f.getCompoundPaddingBottom();
    }

    /* JADX INFO: renamed from: s0 */
    private boolean m78483s0() {
        int iMax;
        if (this.f84940f == null || this.f84940f.getMeasuredHeight() >= (iMax = Math.max(this.f84937d.getMeasuredHeight(), this.f84935c.getMeasuredHeight()))) {
            return false;
        }
        this.f84940f.setMinimumHeight(iMax);
        return true;
    }

    private void setEditText(EditText editText) {
        if (this.f84940f != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f84940f = editText;
        int i3 = this.f84944h;
        if (i3 != -1) {
            setMinEms(i3);
        } else {
            setMinWidth(this.f84948j);
        }
        int i4 = this.f84946i;
        if (i4 != -1) {
            setMaxEms(i4);
        } else {
            setMaxWidth(this.f84950k);
        }
        this.f84919K = false;
        m78450V();
        setTextInputAccessibilityDelegate(new AccessibilityDelegate(this));
        this.f84977x0.m76841N0(this.f84940f.getTypeface());
        this.f84977x0.m76870v0(this.f84940f.getTextSize());
        int i5 = Build.VERSION.SDK_INT;
        this.f84977x0.m76863q0(this.f84940f.getLetterSpacing());
        int gravity = this.f84940f.getGravity();
        this.f84977x0.m76853j0((gravity & (-113)) | 48);
        this.f84977x0.m76868u0(gravity);
        this.f84973v0 = ViewCompat.m27872G(editText);
        this.f84940f.addTextChangedListener(new TextWatcher(editText) { // from class: com.google.android.material.textfield.TextInputLayout.1

            /* JADX INFO: renamed from: b */
            int f84982b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ EditText f84983c;

            {
                this.f84983c = editText;
                this.f84982b = editText.getLineCount();
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                TextInputLayout textInputLayout = TextInputLayout.this;
                textInputLayout.m78512u0(!textInputLayout.f84910C0);
                TextInputLayout textInputLayout2 = TextInputLayout.this;
                if (textInputLayout2.f84954m) {
                    textInputLayout2.m78507k0(editable);
                }
                if (TextInputLayout.this.f84970u) {
                    TextInputLayout.this.m78494y0(editable);
                }
                int lineCount = this.f84983c.getLineCount();
                int i6 = this.f84982b;
                if (lineCount != i6) {
                    if (lineCount < i6) {
                        int iM27872G = ViewCompat.m27872G(this.f84983c);
                        int i7 = TextInputLayout.this.f84973v0;
                        if (iM27872G != i7) {
                            this.f84983c.setMinimumHeight(i7);
                        }
                    }
                    this.f84982b = lineCount;
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            }
        });
        if (this.f84951k0 == null) {
            this.f84951k0 = this.f84940f.getHintTextColors();
        }
        if (this.f84913E) {
            if (TextUtils.isEmpty(this.f84914F)) {
                CharSequence hint = this.f84940f.getHint();
                this.f84942g = hint;
                setHint(hint);
                this.f84940f.setHint((CharSequence) null);
            }
            this.f84915G = true;
        }
        if (i5 >= 29) {
            m78476n0();
        }
        if (this.f84962q != null) {
            m78507k0(this.f84940f.getText());
        }
        m78510p0();
        this.f84952l.m78368f();
        this.f84935c.bringToFront();
        this.f84937d.bringToFront();
        m78436C();
        this.f84937d.m78318x0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        m78488v0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f84914F)) {
            return;
        }
        this.f84914F = charSequence;
        this.f84977x0.m76836K0(charSequence);
        if (this.f84975w0) {
            return;
        }
        m78451W();
    }

    private void setPlaceholderTextEnabled(boolean z2) {
        if (this.f84970u == z2) {
            return;
        }
        if (z2) {
            m78469j();
        } else {
            m78455a0();
            this.f84972v = null;
        }
        this.f84970u = z2;
    }

    /* JADX INFO: renamed from: t */
    private int m78484t(Rect rect, float f3) {
        return m78447S() ? (int) (rect.centerY() - (f3 / 2.0f)) : rect.top + this.f84940f.getCompoundPaddingTop();
    }

    /* JADX INFO: renamed from: t0 */
    private void m78485t0() {
        if (this.f84925Q != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f84933b.getLayoutParams();
            int iM78487v = m78487v();
            if (iM78487v != layoutParams.topMargin) {
                layoutParams.topMargin = iM78487v;
                this.f84933b.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private Rect m78486u(Rect rect) {
        if (this.f84940f == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f84934b0;
        float fM76820C = this.f84977x0.m76820C();
        rect2.left = rect.left + this.f84940f.getCompoundPaddingLeft();
        rect2.top = m78484t(rect, fM76820C);
        rect2.right = rect.right - this.f84940f.getCompoundPaddingRight();
        rect2.bottom = m78482s(rect, rect2, fM76820C);
        return rect2;
    }

    /* JADX INFO: renamed from: v */
    private int m78487v() {
        float fM76864r;
        if (!this.f84913E) {
            return 0;
        }
        int i3 = this.f84925Q;
        if (i3 == 0) {
            fM76864r = this.f84977x0.m76864r();
        } else {
            if (i3 != 2) {
                return 0;
            }
            fM76864r = this.f84977x0.m76864r() / 2.0f;
        }
        return (int) fM76864r;
    }

    /* JADX INFO: renamed from: v0 */
    private void m78488v0(boolean z2, boolean z3) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f84940f;
        boolean z4 = false;
        boolean z5 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f84940f;
        if (editText2 != null && editText2.hasFocus()) {
            z4 = true;
        }
        ColorStateList colorStateList2 = this.f84951k0;
        if (colorStateList2 != null) {
            this.f84977x0.m76848d0(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f84951k0;
            this.f84977x0.m76848d0(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f84971u0) : this.f84971u0));
        } else if (m78505d0()) {
            this.f84977x0.m76848d0(this.f84952l.m78375r());
        } else if (this.f84958o && (textView = this.f84962q) != null) {
            this.f84977x0.m76848d0(textView.getTextColors());
        } else if (z4 && (colorStateList = this.f84953l0) != null) {
            this.f84977x0.m76852i0(colorStateList);
        }
        if (z5 || !this.f84979y0 || (isEnabled() && z4)) {
            if (z3 || this.f84975w0) {
                m78495z(z2);
                return;
            }
            return;
        }
        if (z3 || !this.f84975w0) {
            m78439F(z2);
        }
    }

    /* JADX INFO: renamed from: w */
    private boolean m78489w() {
        return this.f84925Q == 2 && m78491x();
    }

    /* JADX INFO: renamed from: w0 */
    private void m78490w0() {
        EditText editText;
        if (this.f84972v == null || (editText = this.f84940f) == null) {
            return;
        }
        this.f84972v.setGravity(editText.getGravity());
        this.f84972v.setPadding(this.f84940f.getCompoundPaddingLeft(), this.f84940f.getCompoundPaddingTop(), this.f84940f.getCompoundPaddingRight(), this.f84940f.getCompoundPaddingBottom());
    }

    /* JADX INFO: renamed from: x */
    private boolean m78491x() {
        return this.f84927S > -1 && this.f84930V != 0;
    }

    /* JADX INFO: renamed from: x0 */
    private void m78492x0() {
        EditText editText = this.f84940f;
        m78494y0(editText == null ? null : editText.getText());
    }

    /* JADX INFO: renamed from: y */
    private void m78493y() {
        if (m78435B()) {
            ((CutoutDrawable) this.f84916H).m78202u0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y0 */
    public void m78494y0(Editable editable) {
        if (this.f84960p.mo78513a(editable) != 0 || this.f84975w0) {
            m78445L();
        } else {
            m78465g0();
        }
    }

    /* JADX INFO: renamed from: z */
    private void m78495z(boolean z2) {
        ValueAnimator valueAnimator = this.f84906A0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f84906A0.cancel();
        }
        if (z2 && this.f84981z0) {
            m78508l(1.0f);
        } else {
            this.f84977x0.m76873y0(1.0f);
        }
        this.f84975w0 = false;
        if (m78435B()) {
            m78451W();
        }
        m78492x0();
        this.f84935c.m78417l(false);
        this.f84937d.m78269H(false);
    }

    /* JADX INFO: renamed from: z0 */
    private void m78496z0(boolean z2, boolean z3) {
        int defaultColor = this.f84961p0.getDefaultColor();
        int colorForState = this.f84961p0.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f84961p0.getColorForState(new int[]{android.R.attr.state_activated, android.R.attr.state_enabled}, defaultColor);
        if (z2) {
            this.f84930V = colorForState2;
        } else if (z3) {
            this.f84930V = colorForState;
        } else {
            this.f84930V = defaultColor;
        }
    }

    /* JADX INFO: renamed from: A0 */
    void m78497A0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f84916H == null || this.f84925Q == 0) {
            return;
        }
        boolean z2 = false;
        boolean z3 = isFocused() || ((editText2 = this.f84940f) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f84940f) != null && editText.isHovered())) {
            z2 = true;
        }
        if (!isEnabled()) {
            this.f84930V = this.f84971u0;
        } else if (m78505d0()) {
            if (this.f84961p0 != null) {
                m78496z0(z3, z2);
            } else {
                this.f84930V = getErrorCurrentTextColors();
            }
        } else if (!this.f84958o || (textView = this.f84962q) == null) {
            if (z3) {
                this.f84930V = this.f84959o0;
            } else if (z2) {
                this.f84930V = this.f84957n0;
            } else {
                this.f84930V = this.f84955m0;
            }
        } else if (this.f84961p0 != null) {
            m78496z0(z3, z2);
        } else {
            this.f84930V = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            m78476n0();
        }
        this.f84937d.m78270I();
        m78503Z();
        if (this.f84925Q == 2) {
            int i3 = this.f84927S;
            if (z3 && isEnabled()) {
                this.f84927S = this.f84929U;
            } else {
                this.f84927S = this.f84928T;
            }
            if (this.f84927S != i3) {
                m78452X();
            }
        }
        if (this.f84925Q == 1) {
            if (!isEnabled()) {
                this.f84931W = this.f84965r0;
            } else if (z2 && !z3) {
                this.f84931W = this.f84969t0;
            } else if (z3) {
                this.f84931W = this.f84967s0;
            } else {
                this.f84931W = this.f84963q0;
            }
        }
        m78473m();
    }

    /* JADX INFO: renamed from: M */
    public boolean m78498M() {
        return this.f84937d.m78267F();
    }

    /* JADX INFO: renamed from: N */
    public boolean m78499N() {
        return this.f84952l.m78353A();
    }

    /* JADX INFO: renamed from: O */
    public boolean m78500O() {
        return this.f84952l.m78354B();
    }

    /* JADX INFO: renamed from: P */
    final boolean m78501P() {
        return this.f84975w0;
    }

    /* JADX INFO: renamed from: R */
    public boolean m78502R() {
        return this.f84915G;
    }

    /* JADX INFO: renamed from: Z */
    public void m78503Z() {
        this.f84935c.m78418m();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i3, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f84933b.addView(view, layoutParams2);
        this.f84933b.setLayoutParams(layoutParams);
        m78485t0();
        setEditText((EditText) view);
    }

    /* JADX INFO: renamed from: c0 */
    void m78504c0(TextView textView, int i3) {
        try {
            TextViewCompat.m28767o(textView, i3);
            if (Build.VERSION.SDK_INT < 23 || textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        TextViewCompat.m28767o(textView, R.style.f81591g);
        textView.setTextColor(ContextCompat.getColor(getContext(), R.color.f81278b));
    }

    /* JADX INFO: renamed from: d0 */
    boolean m78505d0() {
        return this.f84952l.m78370l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i3) {
        EditText editText = this.f84940f;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i3);
            return;
        }
        if (this.f84942g != null) {
            boolean z2 = this.f84915G;
            this.f84915G = false;
            CharSequence hint = editText.getHint();
            this.f84940f.setHint(this.f84942g);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i3);
                return;
            } finally {
                this.f84940f.setHint(hint);
                this.f84915G = z2;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i3);
        onProvideAutofillVirtualStructure(viewStructure, i3);
        viewStructure.setChildCount(this.f84933b.getChildCount());
        for (int i4 = 0; i4 < this.f84933b.getChildCount(); i4++) {
            View childAt = this.f84933b.getChildAt(i4);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i4);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i3);
            if (childAt == this.f84940f) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f84910C0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f84910C0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        m78438E(canvas);
        m78437D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f84908B0) {
            return;
        }
        this.f84908B0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        CollapsingTextHelper collapsingTextHelper = this.f84977x0;
        boolean zM76832I0 = collapsingTextHelper != null ? collapsingTextHelper.m76832I0(drawableState) : false;
        if (this.f84940f != null) {
            m78512u0(ViewCompat.m27910Z(this) && isEnabled());
        }
        m78510p0();
        m78497A0();
        if (zM76832I0) {
            invalidate();
        }
        this.f84908B0 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f84940f;
        return editText != null ? editText.getBaseline() + getPaddingTop() + m78487v() : super.getBaseline();
    }

    @NonNull
    MaterialShapeDrawable getBoxBackground() {
        int i3 = this.f84925Q;
        if (i3 == 1 || i3 == 2) {
            return this.f84916H;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f84931W;
    }

    public int getBoxBackgroundMode() {
        return this.f84925Q;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f84926R;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return ViewUtils.m77050o(this) ? this.f84922N.m77604j().mo77508a(this.f84936c0) : this.f84922N.m77606l().mo77508a(this.f84936c0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return ViewUtils.m77050o(this) ? this.f84922N.m77606l().mo77508a(this.f84936c0) : this.f84922N.m77604j().mo77508a(this.f84936c0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return ViewUtils.m77050o(this) ? this.f84922N.m77611r().mo77508a(this.f84936c0) : this.f84922N.m77613t().mo77508a(this.f84936c0);
    }

    public float getBoxCornerRadiusTopStart() {
        return ViewUtils.m77050o(this) ? this.f84922N.m77613t().mo77508a(this.f84936c0) : this.f84922N.m77611r().mo77508a(this.f84936c0);
    }

    public int getBoxStrokeColor() {
        return this.f84959o0;
    }

    @Nullable
    public ColorStateList getBoxStrokeErrorColor() {
        return this.f84961p0;
    }

    public int getBoxStrokeWidth() {
        return this.f84928T;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f84929U;
    }

    public int getCounterMaxLength() {
        return this.f84956n;
    }

    @Nullable
    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f84954m && this.f84958o && (textView = this.f84962q) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCounterOverflowTextColor() {
        return this.f84907B;
    }

    @Nullable
    public ColorStateList getCounterTextColor() {
        return this.f84905A;
    }

    @Nullable
    @RequiresApi
    public ColorStateList getCursorColor() {
        return this.f84909C;
    }

    @Nullable
    @RequiresApi
    public ColorStateList getCursorErrorColor() {
        return this.f84911D;
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.f84951k0;
    }

    @Nullable
    public EditText getEditText() {
        return this.f84940f;
    }

    @Nullable
    public CharSequence getEndIconContentDescription() {
        return this.f84937d.m78299l();
    }

    @Nullable
    public Drawable getEndIconDrawable() {
        return this.f84937d.m78303n();
    }

    public int getEndIconMinSize() {
        return this.f84937d.m78305o();
    }

    public int getEndIconMode() {
        return this.f84937d.m78307p();
    }

    @NonNull
    public ImageView.ScaleType getEndIconScaleType() {
        return this.f84937d.m78309q();
    }

    @NonNull
    CheckableImageButton getEndIconView() {
        return this.f84937d.m78311r();
    }

    @Nullable
    public CharSequence getError() {
        if (this.f84952l.m78353A()) {
            return this.f84952l.m78373p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f84952l.m78371n();
    }

    @Nullable
    public CharSequence getErrorContentDescription() {
        return this.f84952l.m78372o();
    }

    @ColorInt
    public int getErrorCurrentTextColors() {
        return this.f84952l.m78374q();
    }

    @Nullable
    public Drawable getErrorIconDrawable() {
        return this.f84937d.m78313s();
    }

    @Nullable
    public CharSequence getHelperText() {
        if (this.f84952l.m78354B()) {
            return this.f84952l.m78376s();
        }
        return null;
    }

    @ColorInt
    public int getHelperTextCurrentTextColor() {
        return this.f84952l.m78378u();
    }

    @Nullable
    public CharSequence getHint() {
        if (this.f84913E) {
            return this.f84914F;
        }
        return null;
    }

    @VisibleForTesting
    final float getHintCollapsedTextHeight() {
        return this.f84977x0.m76864r();
    }

    @VisibleForTesting
    final int getHintCurrentCollapsedTextColor() {
        return this.f84977x0.m76871w();
    }

    @Nullable
    public ColorStateList getHintTextColor() {
        return this.f84953l0;
    }

    @NonNull
    public LengthCounter getLengthCounter() {
        return this.f84960p;
    }

    public int getMaxEms() {
        return this.f84946i;
    }

    @Px
    public int getMaxWidth() {
        return this.f84950k;
    }

    public int getMinEms() {
        return this.f84944h;
    }

    @Px
    public int getMinWidth() {
        return this.f84948j;
    }

    @Nullable
    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f84937d.m78314u();
    }

    @Nullable
    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f84937d.m78315v();
    }

    @Nullable
    public CharSequence getPlaceholderText() {
        if (this.f84970u) {
            return this.f84968t;
        }
        return null;
    }

    @StyleRes
    public int getPlaceholderTextAppearance() {
        return this.f84976x;
    }

    @Nullable
    public ColorStateList getPlaceholderTextColor() {
        return this.f84974w;
    }

    @Nullable
    public CharSequence getPrefixText() {
        return this.f84935c.m78408a();
    }

    @Nullable
    public ColorStateList getPrefixTextColor() {
        return this.f84935c.m78409b();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.f84935c.m78411d();
    }

    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.f84922N;
    }

    @Nullable
    public CharSequence getStartIconContentDescription() {
        return this.f84935c.m78412e();
    }

    @Nullable
    public Drawable getStartIconDrawable() {
        return this.f84935c.m78413f();
    }

    public int getStartIconMinSize() {
        return this.f84935c.m78414g();
    }

    @NonNull
    public ImageView.ScaleType getStartIconScaleType() {
        return this.f84935c.m78415h();
    }

    @Nullable
    public CharSequence getSuffixText() {
        return this.f84937d.m78316w();
    }

    @Nullable
    public ColorStateList getSuffixTextColor() {
        return this.f84937d.m78317x();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.f84937d.m78320z();
    }

    @Nullable
    public Typeface getTypeface() {
        return this.f84938d0;
    }

    /* JADX INFO: renamed from: i */
    public void m78506i(OnEditTextAttachedListener onEditTextAttachedListener) {
        this.f84943g0.add(onEditTextAttachedListener);
        if (this.f84940f != null) {
            onEditTextAttachedListener.mo78321a(this);
        }
    }

    /* JADX INFO: renamed from: k0 */
    void m78507k0(Editable editable) {
        int iMo78513a = this.f84960p.mo78513a(editable);
        boolean z2 = this.f84958o;
        int i3 = this.f84956n;
        if (i3 == -1) {
            this.f84962q.setText(String.valueOf(iMo78513a));
            this.f84962q.setContentDescription(null);
            this.f84958o = false;
        } else {
            this.f84958o = iMo78513a > i3;
            m78472l0(getContext(), this.f84962q, iMo78513a, this.f84956n, this.f84958o);
            if (z2 != this.f84958o) {
                m78474m0();
            }
            this.f84962q.setText(BidiFormatter.m27555c().m27562j(getContext().getString(R.string.f81537d, Integer.valueOf(iMo78513a), Integer.valueOf(this.f84956n))));
        }
        if (this.f84940f == null || z2 == this.f84958o) {
            return;
        }
        m78512u0(false);
        m78497A0();
        m78510p0();
    }

    /* JADX INFO: renamed from: l */
    void m78508l(float f3) {
        if (this.f84977x0.m76825F() == f3) {
            return;
        }
        if (this.f84906A0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f84906A0 = valueAnimator;
            valueAnimator.setInterpolator(MotionUtils.m77124g(getContext(), R.attr.f81209f0, AnimationUtils.f82172b));
            this.f84906A0.setDuration(MotionUtils.m77123f(getContext(), R.attr.f81196Y, 167));
            this.f84906A0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.TextInputLayout.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    TextInputLayout.this.f84977x0.m76873y0(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                }
            });
        }
        this.f84906A0.setFloatValues(this.f84977x0.m76825F(), f3);
        this.f84906A0.start();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX INFO: renamed from: o0 */
    boolean m78509o0() {
        boolean z2;
        if (this.f84940f == null) {
            return false;
        }
        boolean z3 = true;
        if (m78463f0()) {
            int measuredWidth = this.f84935c.getMeasuredWidth() - this.f84940f.getPaddingLeft();
            if (this.f84939e0 == null || this.f84941f0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f84939e0 = colorDrawable;
                this.f84941f0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrM28753a = TextViewCompat.m28753a(this.f84940f);
            Drawable drawable = drawableArrM28753a[0];
            Drawable drawable2 = this.f84939e0;
            if (drawable != drawable2) {
                TextViewCompat.m28762j(this.f84940f, drawable2, drawableArrM28753a[1], drawableArrM28753a[2], drawableArrM28753a[3]);
                z2 = true;
            } else {
                z2 = false;
            }
        } else if (this.f84939e0 != null) {
            Drawable[] drawableArrM28753a2 = TextViewCompat.m28753a(this.f84940f);
            TextViewCompat.m28762j(this.f84940f, null, drawableArrM28753a2[1], drawableArrM28753a2[2], drawableArrM28753a2[3]);
            this.f84939e0 = null;
            z2 = true;
        } else {
            z2 = false;
        }
        if (m78461e0()) {
            int measuredWidth2 = this.f84937d.m78320z().getMeasuredWidth() - this.f84940f.getPaddingRight();
            CheckableImageButton checkableImageButtonM78297k = this.f84937d.m78297k();
            if (checkableImageButtonM78297k != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonM78297k.getMeasuredWidth() + MarginLayoutParamsCompat.m27761b((ViewGroup.MarginLayoutParams) checkableImageButtonM78297k.getLayoutParams());
            }
            Drawable[] drawableArrM28753a3 = TextViewCompat.m28753a(this.f84940f);
            Drawable drawable3 = this.f84945h0;
            if (drawable3 == null || this.f84947i0 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f84945h0 = colorDrawable2;
                    this.f84947i0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = drawableArrM28753a3[2];
                Drawable drawable5 = this.f84945h0;
                if (drawable4 != drawable5) {
                    this.f84949j0 = drawable4;
                    TextViewCompat.m28762j(this.f84940f, drawableArrM28753a3[0], drawableArrM28753a3[1], drawable5, drawableArrM28753a3[3]);
                } else {
                    z3 = z2;
                }
            } else {
                this.f84947i0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                TextViewCompat.m28762j(this.f84940f, drawableArrM28753a3[0], drawableArrM28753a3[1], this.f84945h0, drawableArrM28753a3[3]);
            }
        } else {
            if (this.f84945h0 == null) {
                return z2;
            }
            Drawable[] drawableArrM28753a4 = TextViewCompat.m28753a(this.f84940f);
            if (drawableArrM28753a4[2] == this.f84945h0) {
                TextViewCompat.m28762j(this.f84940f, drawableArrM28753a4[0], drawableArrM28753a4[1], this.f84949j0, drawableArrM28753a4[3]);
            } else {
                z3 = z2;
            }
            this.f84945h0 = null;
        }
        return z3;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f84977x0.m76845Y(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f84937d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f84912D0 = false;
        boolean zM78483s0 = m78483s0();
        boolean zM78509o0 = m78509o0();
        if (zM78483s0 || zM78509o0) {
            this.f84940f.post(new Runnable() { // from class: com.google.android.material.textfield.v
                @Override // java.lang.Runnable
                public final void run() {
                    this.f85003b.m78449U();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        EditText editText = this.f84940f;
        if (editText != null) {
            Rect rect = this.f84932a0;
            DescendantOffsetUtils.m76878a(this, editText, rect);
            m78468i0(rect);
            if (this.f84913E) {
                this.f84977x0.m76870v0(this.f84940f.getTextSize());
                int gravity = this.f84940f.getGravity();
                this.f84977x0.m76853j0((gravity & (-113)) | 48);
                this.f84977x0.m76868u0(gravity);
                this.f84977x0.m76850f0(m78481r(rect));
                this.f84977x0.m76861p0(m78486u(rect));
                this.f84977x0.m76846a0();
                if (!m78435B() || this.f84975w0) {
                    return;
                }
                m78451W();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (!this.f84912D0) {
            this.f84937d.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f84912D0 = true;
        }
        m78490w0();
        this.f84937d.m78318x0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m28827c());
        setError(savedState.f84988d);
        if (savedState.f84989f) {
            post(new Runnable() { // from class: com.google.android.material.textfield.TextInputLayout.2
                @Override // java.lang.Runnable
                public void run() {
                    TextInputLayout.this.f84937d.m78294h();
                }
            });
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i3) {
        super.onRtlPropertiesChanged(i3);
        boolean z2 = i3 == 1;
        if (z2 != this.f84923O) {
            float fMo77508a = this.f84922N.m77611r().mo77508a(this.f84936c0);
            float fMo77508a2 = this.f84922N.m77613t().mo77508a(this.f84936c0);
            ShapeAppearanceModel shapeAppearanceModelM77641m = ShapeAppearanceModel.m77594a().m77634C(this.f84922N.m77612s()).m77638G(this.f84922N.m77610q()).m77648u(this.f84922N.m77605k()).m77652y(this.f84922N.m77603i()).m77635D(fMo77508a2).m77639H(fMo77508a).m77649v(this.f84922N.m77606l().mo77508a(this.f84936c0)).m77653z(this.f84922N.m77604j().mo77508a(this.f84936c0)).m77641m();
            this.f84923O = z2;
            setShapeAppearanceModel(shapeAppearanceModelM77641m);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (m78505d0()) {
            savedState.f84988d = getError();
        }
        savedState.f84989f = this.f84937d.m78266E();
        return savedState;
    }

    /* JADX INFO: renamed from: p0 */
    void m78510p0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f84940f;
        if (editText == null || this.f84925Q != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (DrawableUtils.m1583a(background)) {
            background = background.mutate();
        }
        if (m78505d0()) {
            background.setColorFilter(AppCompatDrawableManager.m1358e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f84958o && (textView = this.f84962q) != null) {
            background.setColorFilter(AppCompatDrawableManager.m1358e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            DrawableCompat.m27184c(background);
            this.f84940f.refreshDrawableState();
        }
    }

    /* JADX INFO: renamed from: r0 */
    void m78511r0() {
        EditText editText = this.f84940f;
        if (editText == null || this.f84916H == null) {
            return;
        }
        if ((this.f84919K || editText.getBackground() == null) && this.f84925Q != 0) {
            m78480q0();
            this.f84919K = true;
        }
    }

    public void setBoxBackgroundColor(@ColorInt int i3) {
        if (this.f84931W != i3) {
            this.f84931W = i3;
            this.f84963q0 = i3;
            this.f84967s0 = i3;
            this.f84969t0 = i3;
            m78473m();
        }
    }

    public void setBoxBackgroundColorResource(@ColorRes int i3) {
        setBoxBackgroundColor(ContextCompat.getColor(getContext(), i3));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f84963q0 = defaultColor;
        this.f84931W = defaultColor;
        this.f84965r0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f84967s0 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        this.f84969t0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
        m78473m();
    }

    public void setBoxBackgroundMode(int i3) {
        if (i3 == this.f84925Q) {
            return;
        }
        this.f84925Q = i3;
        if (this.f84940f != null) {
            m78450V();
        }
    }

    public void setBoxCollapsedPaddingTop(int i3) {
        this.f84926R = i3;
    }

    public void setBoxCornerFamily(int i3) {
        this.f84922N = this.f84922N.m77615v().m77633B(i3, this.f84922N.m77611r()).m77637F(i3, this.f84922N.m77613t()).m77647t(i3, this.f84922N.m77604j()).m77651x(i3, this.f84922N.m77606l()).m77641m();
        m78473m();
    }

    public void setBoxStrokeColor(@ColorInt int i3) {
        if (this.f84959o0 != i3) {
            this.f84959o0 = i3;
            m78497A0();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f84955m0 = colorStateList.getDefaultColor();
            this.f84971u0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f84957n0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            this.f84959o0 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        } else if (this.f84959o0 != colorStateList.getDefaultColor()) {
            this.f84959o0 = colorStateList.getDefaultColor();
        }
        m78497A0();
    }

    public void setBoxStrokeErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.f84961p0 != colorStateList) {
            this.f84961p0 = colorStateList;
            m78497A0();
        }
    }

    public void setBoxStrokeWidth(int i3) {
        this.f84928T = i3;
        m78497A0();
    }

    public void setBoxStrokeWidthFocused(int i3) {
        this.f84929U = i3;
        m78497A0();
    }

    public void setBoxStrokeWidthFocusedResource(@DimenRes int i3) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i3));
    }

    public void setBoxStrokeWidthResource(@DimenRes int i3) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i3));
    }

    public void setCounterEnabled(boolean z2) {
        if (this.f84954m != z2) {
            if (z2) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f84962q = appCompatTextView;
                appCompatTextView.setId(R.id.f81444l0);
                Typeface typeface = this.f84938d0;
                if (typeface != null) {
                    this.f84962q.setTypeface(typeface);
                }
                this.f84962q.setMaxLines(1);
                this.f84952l.m78367e(this.f84962q, 2);
                MarginLayoutParamsCompat.m27763d((ViewGroup.MarginLayoutParams) this.f84962q.getLayoutParams(), getResources().getDimensionPixelOffset(R.dimen.f81326L0));
                m78474m0();
                m78470j0();
            } else {
                this.f84952l.m78355C(this.f84962q, 2);
                this.f84962q = null;
            }
            this.f84954m = z2;
        }
    }

    public void setCounterMaxLength(int i3) {
        if (this.f84956n != i3) {
            if (i3 > 0) {
                this.f84956n = i3;
            } else {
                this.f84956n = -1;
            }
            if (this.f84954m) {
                m78470j0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i3) {
        if (this.f84964r != i3) {
            this.f84964r = i3;
            m78474m0();
        }
    }

    public void setCounterOverflowTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f84907B != colorStateList) {
            this.f84907B = colorStateList;
            m78474m0();
        }
    }

    public void setCounterTextAppearance(int i3) {
        if (this.f84966s != i3) {
            this.f84966s = i3;
            m78474m0();
        }
    }

    public void setCounterTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f84905A != colorStateList) {
            this.f84905A = colorStateList;
            m78474m0();
        }
    }

    @RequiresApi
    public void setCursorColor(@Nullable ColorStateList colorStateList) {
        if (this.f84909C != colorStateList) {
            this.f84909C = colorStateList;
            m78476n0();
        }
    }

    @RequiresApi
    public void setCursorErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.f84911D != colorStateList) {
            this.f84911D = colorStateList;
            if (m78446Q()) {
                m78476n0();
            }
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.f84951k0 = colorStateList;
        this.f84953l0 = colorStateList;
        if (this.f84940f != null) {
            m78512u0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z2) {
        m78453Y(this, z2);
        super.setEnabled(z2);
    }

    public void setEndIconActivated(boolean z2) {
        this.f84937d.m78274N(z2);
    }

    public void setEndIconCheckable(boolean z2) {
        this.f84937d.m78275O(z2);
    }

    public void setEndIconContentDescription(@StringRes int i3) {
        this.f84937d.m78276P(i3);
    }

    public void setEndIconContentDescription(@Nullable CharSequence charSequence) {
        this.f84937d.m78277Q(charSequence);
    }

    public void setEndIconDrawable(@DrawableRes int i3) {
        this.f84937d.m78278R(i3);
    }

    public void setEndIconDrawable(@Nullable Drawable drawable) {
        this.f84937d.m78279S(drawable);
    }

    public void setEndIconMinSize(@IntRange int i3) {
        this.f84937d.m78280T(i3);
    }

    public void setEndIconMode(int i3) {
        this.f84937d.m78281U(i3);
    }

    public void setEndIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.f84937d.m78282V(onClickListener);
    }

    public void setEndIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f84937d.m78283W(onLongClickListener);
    }

    public void setEndIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f84937d.m78284X(scaleType);
    }

    public void setEndIconTintList(@Nullable ColorStateList colorStateList) {
        this.f84937d.m78285Y(colorStateList);
    }

    public void setEndIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.f84937d.m78286Z(mode);
    }

    public void setEndIconVisible(boolean z2) {
        this.f84937d.m78287a0(z2);
    }

    public void setError(@Nullable CharSequence charSequence) {
        if (!this.f84952l.m78353A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f84952l.m78379w();
        } else {
            this.f84952l.m78365Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i3) {
        this.f84952l.m78356E(i3);
    }

    public void setErrorContentDescription(@Nullable CharSequence charSequence) {
        this.f84952l.m78357F(charSequence);
    }

    public void setErrorEnabled(boolean z2) {
        this.f84952l.m78358G(z2);
    }

    public void setErrorIconDrawable(@DrawableRes int i3) {
        this.f84937d.m78288b0(i3);
    }

    public void setErrorIconDrawable(@Nullable Drawable drawable) {
        this.f84937d.m78289c0(drawable);
    }

    public void setErrorIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.f84937d.m78290d0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f84937d.m78291e0(onLongClickListener);
    }

    public void setErrorIconTintList(@Nullable ColorStateList colorStateList) {
        this.f84937d.m78292f0(colorStateList);
    }

    public void setErrorIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.f84937d.m78293g0(mode);
    }

    public void setErrorTextAppearance(@StyleRes int i3) {
        this.f84952l.m78359H(i3);
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        this.f84952l.m78360I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z2) {
        if (this.f84979y0 != z2) {
            this.f84979y0 = z2;
            m78512u0(false);
        }
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (m78500O()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!m78500O()) {
                setHelperTextEnabled(true);
            }
            this.f84952l.m78366R(charSequence);
        }
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        this.f84952l.m78363L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z2) {
        this.f84952l.m78362K(z2);
    }

    public void setHelperTextTextAppearance(@StyleRes int i3) {
        this.f84952l.m78361J(i3);
    }

    public void setHint(@StringRes int i3) {
        setHint(i3 != 0 ? getResources().getText(i3) : null);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.f84913E) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(C13781a.f101803n);
        }
    }

    public void setHintAnimationEnabled(boolean z2) {
        this.f84981z0 = z2;
    }

    public void setHintEnabled(boolean z2) {
        if (z2 != this.f84913E) {
            this.f84913E = z2;
            if (z2) {
                CharSequence hint = this.f84940f.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f84914F)) {
                        setHint(hint);
                    }
                    this.f84940f.setHint((CharSequence) null);
                }
                this.f84915G = true;
            } else {
                this.f84915G = false;
                if (!TextUtils.isEmpty(this.f84914F) && TextUtils.isEmpty(this.f84940f.getHint())) {
                    this.f84940f.setHint(this.f84914F);
                }
                setHintInternal(null);
            }
            if (this.f84940f != null) {
                m78485t0();
            }
        }
    }

    public void setHintTextAppearance(@StyleRes int i3) {
        this.f84977x0.m76851g0(i3);
        this.f84953l0 = this.f84977x0.m76860p();
        if (this.f84940f != null) {
            m78512u0(false);
            m78485t0();
        }
    }

    public void setHintTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f84953l0 != colorStateList) {
            if (this.f84951k0 == null) {
                this.f84977x0.m76852i0(colorStateList);
            }
            this.f84953l0 = colorStateList;
            if (this.f84940f != null) {
                m78512u0(false);
            }
        }
    }

    public void setLengthCounter(@NonNull LengthCounter lengthCounter) {
        this.f84960p = lengthCounter;
    }

    public void setMaxEms(int i3) {
        this.f84946i = i3;
        EditText editText = this.f84940f;
        if (editText == null || i3 == -1) {
            return;
        }
        editText.setMaxEms(i3);
    }

    public void setMaxWidth(@Px int i3) {
        this.f84950k = i3;
        EditText editText = this.f84940f;
        if (editText == null || i3 == -1) {
            return;
        }
        editText.setMaxWidth(i3);
    }

    public void setMaxWidthResource(@DimenRes int i3) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i3));
    }

    public void setMinEms(int i3) {
        this.f84944h = i3;
        EditText editText = this.f84940f;
        if (editText == null || i3 == -1) {
            return;
        }
        editText.setMinEms(i3);
    }

    public void setMinWidth(@Px int i3) {
        this.f84948j = i3;
        EditText editText = this.f84940f;
        if (editText == null || i3 == -1) {
            return;
        }
        editText.setMinWidth(i3);
    }

    public void setMinWidthResource(@DimenRes int i3) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i3));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@StringRes int i3) {
        this.f84937d.m78295i0(i3);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.f84937d.m78296j0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@DrawableRes int i3) {
        this.f84937d.m78298k0(i3);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.f84937d.m78300l0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z2) {
        this.f84937d.m78302m0(z2);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        this.f84937d.m78304n0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        this.f84937d.m78306o0(mode);
    }

    public void setPlaceholderText(@Nullable CharSequence charSequence) {
        if (this.f84972v == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f84972v = appCompatTextView;
            appCompatTextView.setId(R.id.f81450o0);
            ViewCompat.m27873G0(this.f84972v, 2);
            Fade fadeM78434A = m78434A();
            this.f84978y = fadeM78434A;
            fadeM78434A.mo41020p0(67L);
            this.f84980z = m78434A();
            setPlaceholderTextAppearance(this.f84976x);
            setPlaceholderTextColor(this.f84974w);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f84970u) {
                setPlaceholderTextEnabled(true);
            }
            this.f84968t = charSequence;
        }
        m78492x0();
    }

    public void setPlaceholderTextAppearance(@StyleRes int i3) {
        this.f84976x = i3;
        TextView textView = this.f84972v;
        if (textView != null) {
            TextViewCompat.m28767o(textView, i3);
        }
    }

    public void setPlaceholderTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f84974w != colorStateList) {
            this.f84974w = colorStateList;
            TextView textView = this.f84972v;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(@Nullable CharSequence charSequence) {
        this.f84935c.m78419n(charSequence);
    }

    public void setPrefixTextAppearance(@StyleRes int i3) {
        this.f84935c.m78420o(i3);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.f84935c.m78421p(colorStateList);
    }

    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        MaterialShapeDrawable materialShapeDrawable = this.f84916H;
        if (materialShapeDrawable == null || materialShapeDrawable.getShapeAppearanceModel() == shapeAppearanceModel) {
            return;
        }
        this.f84922N = shapeAppearanceModel;
        m78473m();
    }

    public void setStartIconCheckable(boolean z2) {
        this.f84935c.m78422q(z2);
    }

    public void setStartIconContentDescription(@StringRes int i3) {
        setStartIconContentDescription(i3 != 0 ? getResources().getText(i3) : null);
    }

    public void setStartIconContentDescription(@Nullable CharSequence charSequence) {
        this.f84935c.m78423r(charSequence);
    }

    public void setStartIconDrawable(@DrawableRes int i3) {
        setStartIconDrawable(i3 != 0 ? AppCompatResources.m875b(getContext(), i3) : null);
    }

    public void setStartIconDrawable(@Nullable Drawable drawable) {
        this.f84935c.m78424s(drawable);
    }

    public void setStartIconMinSize(@IntRange int i3) {
        this.f84935c.m78425t(i3);
    }

    public void setStartIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.f84935c.m78426u(onClickListener);
    }

    public void setStartIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f84935c.m78427v(onLongClickListener);
    }

    public void setStartIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f84935c.m78428w(scaleType);
    }

    public void setStartIconTintList(@Nullable ColorStateList colorStateList) {
        this.f84935c.m78429x(colorStateList);
    }

    public void setStartIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.f84935c.m78430y(mode);
    }

    public void setStartIconVisible(boolean z2) {
        this.f84935c.m78431z(z2);
    }

    public void setSuffixText(@Nullable CharSequence charSequence) {
        this.f84937d.m78308p0(charSequence);
    }

    public void setSuffixTextAppearance(@StyleRes int i3) {
        this.f84937d.m78310q0(i3);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.f84937d.m78312r0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(@Nullable AccessibilityDelegate accessibilityDelegate) {
        EditText editText = this.f84940f;
        if (editText != null) {
            ViewCompat.m27958w0(editText, accessibilityDelegate);
        }
    }

    public void setTypeface(@Nullable Typeface typeface) {
        if (typeface != this.f84938d0) {
            this.f84938d0 = typeface;
            this.f84977x0.m76841N0(typeface);
            this.f84952l.m78364N(typeface);
            TextView textView = this.f84962q;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    /* JADX INFO: renamed from: u0 */
    void m78512u0(boolean z2) {
        m78488v0(z2, false);
    }
}
