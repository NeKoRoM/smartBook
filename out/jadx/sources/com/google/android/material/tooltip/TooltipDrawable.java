package com.google.android.material.tooltip;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.MarkerEdgeTreatment;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.OffsetEdgeTreatment;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public class TooltipDrawable extends MaterialShapeDrawable implements TextDrawableHelper.TextDrawableDelegate {

    /* JADX INFO: renamed from: T */
    private static final int f85137T = R.style.f81584W;

    /* JADX INFO: renamed from: U */
    private static final int f85138U = R.attr.f81177G0;

    /* JADX INFO: renamed from: B */
    private CharSequence f85139B;

    /* JADX INFO: renamed from: C */
    private final Context f85140C;

    /* JADX INFO: renamed from: D */
    private final Paint.FontMetrics f85141D;

    /* JADX INFO: renamed from: E */
    private final TextDrawableHelper f85142E;

    /* JADX INFO: renamed from: F */
    private final View.OnLayoutChangeListener f85143F;

    /* JADX INFO: renamed from: G */
    private final Rect f85144G;

    /* JADX INFO: renamed from: H */
    private int f85145H;

    /* JADX INFO: renamed from: I */
    private int f85146I;

    /* JADX INFO: renamed from: J */
    private int f85147J;

    /* JADX INFO: renamed from: K */
    private int f85148K;

    /* JADX INFO: renamed from: L */
    private boolean f85149L;

    /* JADX INFO: renamed from: M */
    private int f85150M;

    /* JADX INFO: renamed from: N */
    private int f85151N;

    /* JADX INFO: renamed from: O */
    private float f85152O;

    /* JADX INFO: renamed from: P */
    private float f85153P;

    /* JADX INFO: renamed from: Q */
    private final float f85154Q;

    /* JADX INFO: renamed from: R */
    private float f85155R;

    /* JADX INFO: renamed from: S */
    private float f85156S;

    private TooltipDrawable(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        this.f85141D = new Paint.FontMetrics();
        TextDrawableHelper textDrawableHelper = new TextDrawableHelper(this);
        this.f85142E = textDrawableHelper;
        this.f85143F = new View.OnLayoutChangeListener() { // from class: com.google.android.material.tooltip.TooltipDrawable.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                TooltipDrawable.this.m78665E0(view);
            }
        };
        this.f85144G = new Rect();
        this.f85152O = 1.0f;
        this.f85153P = 1.0f;
        this.f85154Q = 0.5f;
        this.f85155R = 0.5f;
        this.f85156S = 1.0f;
        this.f85140C = context;
        textDrawableHelper.m77002g().density = context.getResources().getDisplayMetrics().density;
        textDrawableHelper.m77002g().setTextAlign(Paint.Align.CENTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public void m78665E0(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.f85151N = iArr[0];
        view.getWindowVisibleDisplayFrame(this.f85144G);
    }

    /* JADX INFO: renamed from: r0 */
    private float m78667r0() {
        int i3;
        if (((this.f85144G.right - getBounds().right) - this.f85151N) - this.f85148K < 0) {
            i3 = ((this.f85144G.right - getBounds().right) - this.f85151N) - this.f85148K;
        } else {
            if (((this.f85144G.left - getBounds().left) - this.f85151N) + this.f85148K <= 0) {
                return 0.0f;
            }
            i3 = ((this.f85144G.left - getBounds().left) - this.f85151N) + this.f85148K;
        }
        return i3;
    }

    /* JADX INFO: renamed from: s0 */
    private float m78668s0() {
        this.f85142E.m77002g().getFontMetrics(this.f85141D);
        Paint.FontMetrics fontMetrics = this.f85141D;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* JADX INFO: renamed from: t0 */
    private float m78669t0(Rect rect) {
        return rect.centerY() - m78668s0();
    }

    /* JADX INFO: renamed from: u0 */
    public static TooltipDrawable m78670u0(Context context, AttributeSet attributeSet, int i3, int i4) {
        TooltipDrawable tooltipDrawable = new TooltipDrawable(context, attributeSet, i3, i4);
        tooltipDrawable.m78674z0(attributeSet, i3, i4);
        return tooltipDrawable;
    }

    /* JADX INFO: renamed from: v0 */
    private EdgeTreatment m78671v0() {
        float f3 = -m78667r0();
        float fWidth = ((float) (((double) getBounds().width()) - (((double) this.f85150M) * Math.sqrt(2.0d)))) / 2.0f;
        return new OffsetEdgeTreatment(new MarkerEdgeTreatment(this.f85150M), Math.min(Math.max(f3, -fWidth), fWidth));
    }

    /* JADX INFO: renamed from: x0 */
    private void m78672x0(Canvas canvas) {
        if (this.f85139B == null) {
            return;
        }
        Rect bounds = getBounds();
        int iM78669t0 = (int) m78669t0(bounds);
        if (this.f85142E.m77000e() != null) {
            this.f85142E.m77002g().drawableState = getState();
            this.f85142E.m77008n(this.f85140C);
            this.f85142E.m77002g().setAlpha((int) (this.f85156S * 255.0f));
        }
        CharSequence charSequence = this.f85139B;
        canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), iM78669t0, this.f85142E.m77002g());
    }

    /* JADX INFO: renamed from: y0 */
    private float m78673y0() {
        CharSequence charSequence = this.f85139B;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f85142E.m77003h(charSequence.toString());
    }

    /* JADX INFO: renamed from: z0 */
    private void m78674z0(AttributeSet attributeSet, int i3, int i4) {
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(this.f85140C, attributeSet, R.styleable.f82148x9, i3, i4, new int[0]);
        this.f85150M = this.f85140C.getResources().getDimensionPixelSize(R.dimen.f81328M0);
        boolean z2 = typedArrayM77018i.getBoolean(R.styleable.f81687G9, true);
        this.f85149L = z2;
        if (z2) {
            setShapeAppearanceModel(getShapeAppearanceModel().m77615v().m77646s(m78671v0()).m77641m());
        } else {
            this.f85150M = 0;
        }
        m78677C0(typedArrayM77018i.getText(R.styleable.f81665E9));
        TextAppearance textAppearanceM77346h = MaterialResources.m77346h(this.f85140C, typedArrayM77018i, R.styleable.f82159y9);
        if (textAppearanceM77346h != null && typedArrayM77018i.hasValue(R.styleable.f82170z9)) {
            textAppearanceM77346h.m77361k(MaterialResources.m77339a(this.f85140C, typedArrayM77018i, R.styleable.f82170z9));
        }
        m78678D0(textAppearanceM77346h);
        m77560a0(ColorStateList.valueOf(typedArrayM77018i.getColor(R.styleable.f81676F9, MaterialColors.m75908k(ColorUtils.m27088o(MaterialColors.m75900c(this.f85140C, android.R.attr.colorBackground, TooltipDrawable.class.getCanonicalName()), 229), ColorUtils.m27088o(MaterialColors.m75900c(this.f85140C, R.attr.f81224n, TooltipDrawable.class.getCanonicalName()), 153)))));
        m77573l0(ColorStateList.valueOf(MaterialColors.m75900c(this.f85140C, R.attr.f81238u, TooltipDrawable.class.getCanonicalName())));
        this.f85145H = typedArrayM77018i.getDimensionPixelSize(R.styleable.f81621A9, 0);
        this.f85146I = typedArrayM77018i.getDimensionPixelSize(R.styleable.f81643C9, 0);
        this.f85147J = typedArrayM77018i.getDimensionPixelSize(R.styleable.f81654D9, 0);
        this.f85148K = typedArrayM77018i.getDimensionPixelSize(R.styleable.f81632B9, 0);
        typedArrayM77018i.recycle();
    }

    /* JADX INFO: renamed from: A0 */
    public void m78675A0(View view) {
        if (view == null) {
            return;
        }
        m78665E0(view);
        view.addOnLayoutChangeListener(this.f85143F);
    }

    /* JADX INFO: renamed from: B0 */
    public void m78676B0(float f3) {
        this.f85155R = 1.2f;
        this.f85152O = f3;
        this.f85153P = f3;
        this.f85156S = AnimationUtils.m74722b(0.0f, 1.0f, 0.19f, 1.0f, f3);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: C0 */
    public void m78677C0(CharSequence charSequence) {
        if (TextUtils.equals(this.f85139B, charSequence)) {
            return;
        }
        this.f85139B = charSequence;
        this.f85142E.m77007m(true);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: D0 */
    public void m78678D0(TextAppearance textAppearance) {
        this.f85142E.m77005k(textAppearance, this.f85140C);
    }

    @Override // com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    /* JADX INFO: renamed from: a */
    public void mo74933a() {
        invalidateSelf();
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        float fM78667r0 = m78667r0();
        float f3 = (float) (-((((double) this.f85150M) * Math.sqrt(2.0d)) - ((double) this.f85150M)));
        canvas.scale(this.f85152O, this.f85153P, getBounds().left + (getBounds().width() * 0.5f), getBounds().top + (getBounds().height() * this.f85155R));
        canvas.translate(fM78667r0, f3);
        super.draw(canvas);
        m78672x0(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.f85142E.m77002g().getTextSize(), this.f85147J);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.f85145H * 2) + m78673y0(), this.f85146I);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f85149L) {
            setShapeAppearanceModel(getShapeAppearanceModel().m77615v().m77646s(m78671v0()).m77641m());
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    /* JADX INFO: renamed from: w0 */
    public void m78679w0(View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.f85143F);
    }
}
