package com.google.android.material.imageview;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.R;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

/* JADX INFO: loaded from: classes8.dex */
public class ShapeableImageView extends AppCompatImageView implements Shapeable {

    /* JADX INFO: renamed from: u */
    private static final int f83533u = R.style.f81579R;

    /* JADX INFO: renamed from: b */
    private final ShapeAppearancePathProvider f83534b;

    /* JADX INFO: renamed from: c */
    private final RectF f83535c;

    /* JADX INFO: renamed from: d */
    private final RectF f83536d;

    /* JADX INFO: renamed from: f */
    private final Paint f83537f;

    /* JADX INFO: renamed from: g */
    private final Paint f83538g;

    /* JADX INFO: renamed from: h */
    private final Path f83539h;

    /* JADX INFO: renamed from: i */
    private ColorStateList f83540i;

    /* JADX INFO: renamed from: j */
    private MaterialShapeDrawable f83541j;

    /* JADX INFO: renamed from: k */
    private ShapeAppearanceModel f83542k;

    /* JADX INFO: renamed from: l */
    private float f83543l;

    /* JADX INFO: renamed from: m */
    private Path f83544m;

    /* JADX INFO: renamed from: n */
    private int f83545n;

    /* JADX INFO: renamed from: o */
    private int f83546o;

    /* JADX INFO: renamed from: p */
    private int f83547p;

    /* JADX INFO: renamed from: q */
    private int f83548q;

    /* JADX INFO: renamed from: r */
    private int f83549r;

    /* JADX INFO: renamed from: s */
    private int f83550s;

    /* JADX INFO: renamed from: t */
    private boolean f83551t;

    /* JADX INFO: loaded from: classes12.dex */
    @TargetApi(21)
    class OutlineProvider extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a */
        private final Rect f83552a = new Rect();

        OutlineProvider() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.f83542k == null) {
                return;
            }
            if (ShapeableImageView.this.f83541j == null) {
                ShapeableImageView.this.f83541j = new MaterialShapeDrawable(ShapeableImageView.this.f83542k);
            }
            ShapeableImageView.this.f83535c.round(this.f83552a);
            ShapeableImageView.this.f83541j.setBounds(this.f83552a);
            ShapeableImageView.this.f83541j.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShapeableImageView(Context context, AttributeSet attributeSet, int i3) {
        int i4 = f83533u;
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, i4), attributeSet, i3);
        this.f83534b = ShapeAppearancePathProvider.m77662k();
        this.f83539h = new Path();
        this.f83551t = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f83538g = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f83535c = new RectF();
        this.f83536d = new RectF();
        this.f83544m = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R.styleable.f82112u6, i3, i4);
        setLayerType(2, null);
        this.f83540i = MaterialResources.m77339a(context2, typedArrayObtainStyledAttributes, R.styleable.f81640C6);
        this.f83543l = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f81651D6, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f82123v6, 0);
        this.f83545n = dimensionPixelSize;
        this.f83546o = dimensionPixelSize;
        this.f83547p = dimensionPixelSize;
        this.f83548q = dimensionPixelSize;
        this.f83545n = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f82156y6, dimensionPixelSize);
        this.f83546o = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f81629B6, dimensionPixelSize);
        this.f83547p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f82167z6, dimensionPixelSize);
        this.f83548q = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f82134w6, dimensionPixelSize);
        this.f83549r = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f81618A6, Integer.MIN_VALUE);
        this.f83550s = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f82145x6, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f83537f = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f83542k = ShapeAppearanceModel.m77598e(context2, attributeSet, i3, i4).m77641m();
        setOutlineProvider(new OutlineProvider());
    }

    /* JADX INFO: renamed from: p */
    private void m76750p(Canvas canvas) {
        if (this.f83540i == null) {
            return;
        }
        this.f83537f.setStrokeWidth(this.f83543l);
        int colorForState = this.f83540i.getColorForState(getDrawableState(), this.f83540i.getDefaultColor());
        if (this.f83543l <= 0.0f || colorForState == 0) {
            return;
        }
        this.f83537f.setColor(colorForState);
        canvas.drawPath(this.f83539h, this.f83537f);
    }

    /* JADX INFO: renamed from: q */
    private boolean m76751q() {
        return (this.f83549r == Integer.MIN_VALUE && this.f83550s == Integer.MIN_VALUE) ? false : true;
    }

    /* JADX INFO: renamed from: r */
    private boolean m76752r() {
        return getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: s */
    private void m76753s(int i3, int i4) {
        this.f83535c.set(getPaddingLeft(), getPaddingTop(), i3 - getPaddingRight(), i4 - getPaddingBottom());
        this.f83534b.m77666d(this.f83542k, 1.0f, this.f83535c, this.f83539h);
        this.f83544m.rewind();
        this.f83544m.addPath(this.f83539h);
        this.f83536d.set(0.0f, 0.0f, i3, i4);
        this.f83544m.addRect(this.f83536d, Path.Direction.CCW);
    }

    @Dimension
    public int getContentPaddingBottom() {
        return this.f83548q;
    }

    @Dimension
    public final int getContentPaddingEnd() {
        int i3 = this.f83550s;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        return m76752r() ? this.f83545n : this.f83547p;
    }

    @Dimension
    public int getContentPaddingLeft() {
        int i3;
        int i4;
        if (m76751q()) {
            if (m76752r() && (i4 = this.f83550s) != Integer.MIN_VALUE) {
                return i4;
            }
            if (!m76752r() && (i3 = this.f83549r) != Integer.MIN_VALUE) {
                return i3;
            }
        }
        return this.f83545n;
    }

    @Dimension
    public int getContentPaddingRight() {
        int i3;
        int i4;
        if (m76751q()) {
            if (m76752r() && (i4 = this.f83549r) != Integer.MIN_VALUE) {
                return i4;
            }
            if (!m76752r() && (i3 = this.f83550s) != Integer.MIN_VALUE) {
                return i3;
            }
        }
        return this.f83547p;
    }

    @Dimension
    public final int getContentPaddingStart() {
        int i3 = this.f83549r;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        return m76752r() ? this.f83547p : this.f83545n;
    }

    @Dimension
    public int getContentPaddingTop() {
        return this.f83546o;
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    @Override // com.google.android.material.shape.Shapeable
    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.f83542k;
    }

    @Nullable
    public ColorStateList getStrokeColor() {
        return this.f83540i;
    }

    @Dimension
    public float getStrokeWidth() {
        return this.f83543l;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f83544m, this.f83538g);
        m76750p(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (!this.f83551t && isLayoutDirectionResolved()) {
            this.f83551t = true;
            if (isPaddingRelative() || m76751q()) {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            } else {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        m76753s(i3, i4);
    }

    @Override // android.view.View
    public void setPadding(int i3, int i4, int i5, int i6) {
        super.setPadding(i3 + getContentPaddingLeft(), i4 + getContentPaddingTop(), i5 + getContentPaddingRight(), i6 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(int i3, int i4, int i5, int i6) {
        super.setPaddingRelative(i3 + getContentPaddingStart(), i4 + getContentPaddingTop(), i5 + getContentPaddingEnd(), i6 + getContentPaddingBottom());
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        this.f83542k = shapeAppearanceModel;
        MaterialShapeDrawable materialShapeDrawable = this.f83541j;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(shapeAppearanceModel);
        }
        m76753s(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        this.f83540i = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(@ColorRes int i3) {
        setStrokeColor(AppCompatResources.m874a(getContext(), i3));
    }

    public void setStrokeWidth(@Dimension float f3) {
        if (this.f83543l != f3) {
            this.f83543l = f3;
            invalidate();
        }
    }

    public void setStrokeWidthResource(@DimenRes int i3) {
        setStrokeWidth(getResources().getDimensionPixelSize(i3));
    }
}
