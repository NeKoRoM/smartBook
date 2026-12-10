package com.google.android.material.shape;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.util.ObjectsCompat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.shadow.ShadowRenderer;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class MaterialShapeDrawable extends Drawable implements TintAwareDrawable, Shapeable {

    /* JADX INFO: renamed from: A */
    private static final Paint f84269A;

    /* JADX INFO: renamed from: z */
    private static final String f84270z = "MaterialShapeDrawable";

    /* JADX INFO: renamed from: b */
    private MaterialShapeDrawableState f84271b;

    /* JADX INFO: renamed from: c */
    private final ShapePath.ShadowCompatOperation[] f84272c;

    /* JADX INFO: renamed from: d */
    private final ShapePath.ShadowCompatOperation[] f84273d;

    /* JADX INFO: renamed from: f */
    private final BitSet f84274f;

    /* JADX INFO: renamed from: g */
    private boolean f84275g;

    /* JADX INFO: renamed from: h */
    private final Matrix f84276h;

    /* JADX INFO: renamed from: i */
    private final Path f84277i;

    /* JADX INFO: renamed from: j */
    private final Path f84278j;

    /* JADX INFO: renamed from: k */
    private final RectF f84279k;

    /* JADX INFO: renamed from: l */
    private final RectF f84280l;

    /* JADX INFO: renamed from: m */
    private final Region f84281m;

    /* JADX INFO: renamed from: n */
    private final Region f84282n;

    /* JADX INFO: renamed from: o */
    private ShapeAppearanceModel f84283o;

    /* JADX INFO: renamed from: p */
    private final Paint f84284p;

    /* JADX INFO: renamed from: q */
    private final Paint f84285q;

    /* JADX INFO: renamed from: r */
    private final ShadowRenderer f84286r;

    /* JADX INFO: renamed from: s */
    private final ShapeAppearancePathProvider.PathListener f84287s;

    /* JADX INFO: renamed from: t */
    private final ShapeAppearancePathProvider f84288t;

    /* JADX INFO: renamed from: u */
    private PorterDuffColorFilter f84289u;

    /* JADX INFO: renamed from: v */
    private PorterDuffColorFilter f84290v;

    /* JADX INFO: renamed from: w */
    private int f84291w;

    /* JADX INFO: renamed from: x */
    private final RectF f84292x;

    /* JADX INFO: renamed from: y */
    private boolean f84293y;

    /* JADX INFO: loaded from: classes8.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface CompatibilityShadowMode {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: loaded from: classes8.dex */
    @RestrictTo
    public static class MaterialShapeDrawableState extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        ShapeAppearanceModel f84297a;

        /* JADX INFO: renamed from: b */
        ElevationOverlayProvider f84298b;

        /* JADX INFO: renamed from: c */
        ColorFilter f84299c;

        /* JADX INFO: renamed from: d */
        ColorStateList f84300d;

        /* JADX INFO: renamed from: e */
        ColorStateList f84301e;

        /* JADX INFO: renamed from: f */
        ColorStateList f84302f;

        /* JADX INFO: renamed from: g */
        ColorStateList f84303g;

        /* JADX INFO: renamed from: h */
        PorterDuff.Mode f84304h;

        /* JADX INFO: renamed from: i */
        Rect f84305i;

        /* JADX INFO: renamed from: j */
        float f84306j;

        /* JADX INFO: renamed from: k */
        float f84307k;

        /* JADX INFO: renamed from: l */
        float f84308l;

        /* JADX INFO: renamed from: m */
        int f84309m;

        /* JADX INFO: renamed from: n */
        float f84310n;

        /* JADX INFO: renamed from: o */
        float f84311o;

        /* JADX INFO: renamed from: p */
        float f84312p;

        /* JADX INFO: renamed from: q */
        int f84313q;

        /* JADX INFO: renamed from: r */
        int f84314r;

        /* JADX INFO: renamed from: s */
        int f84315s;

        /* JADX INFO: renamed from: t */
        int f84316t;

        /* JADX INFO: renamed from: u */
        boolean f84317u;

        /* JADX INFO: renamed from: v */
        Paint.Style f84318v;

        public MaterialShapeDrawableState(MaterialShapeDrawableState materialShapeDrawableState) {
            this.f84300d = null;
            this.f84301e = null;
            this.f84302f = null;
            this.f84303g = null;
            this.f84304h = PorterDuff.Mode.SRC_IN;
            this.f84305i = null;
            this.f84306j = 1.0f;
            this.f84307k = 1.0f;
            this.f84309m = 255;
            this.f84310n = 0.0f;
            this.f84311o = 0.0f;
            this.f84312p = 0.0f;
            this.f84313q = 0;
            this.f84314r = 0;
            this.f84315s = 0;
            this.f84316t = 0;
            this.f84317u = false;
            this.f84318v = Paint.Style.FILL_AND_STROKE;
            this.f84297a = materialShapeDrawableState.f84297a;
            this.f84298b = materialShapeDrawableState.f84298b;
            this.f84308l = materialShapeDrawableState.f84308l;
            this.f84299c = materialShapeDrawableState.f84299c;
            this.f84300d = materialShapeDrawableState.f84300d;
            this.f84301e = materialShapeDrawableState.f84301e;
            this.f84304h = materialShapeDrawableState.f84304h;
            this.f84303g = materialShapeDrawableState.f84303g;
            this.f84309m = materialShapeDrawableState.f84309m;
            this.f84306j = materialShapeDrawableState.f84306j;
            this.f84315s = materialShapeDrawableState.f84315s;
            this.f84313q = materialShapeDrawableState.f84313q;
            this.f84317u = materialShapeDrawableState.f84317u;
            this.f84307k = materialShapeDrawableState.f84307k;
            this.f84310n = materialShapeDrawableState.f84310n;
            this.f84311o = materialShapeDrawableState.f84311o;
            this.f84312p = materialShapeDrawableState.f84312p;
            this.f84314r = materialShapeDrawableState.f84314r;
            this.f84316t = materialShapeDrawableState.f84316t;
            this.f84302f = materialShapeDrawableState.f84302f;
            this.f84318v = materialShapeDrawableState.f84318v;
            if (materialShapeDrawableState.f84305i != null) {
                this.f84305i = new Rect(materialShapeDrawableState.f84305i);
            }
        }

        public MaterialShapeDrawableState(ShapeAppearanceModel shapeAppearanceModel, ElevationOverlayProvider elevationOverlayProvider) {
            this.f84300d = null;
            this.f84301e = null;
            this.f84302f = null;
            this.f84303g = null;
            this.f84304h = PorterDuff.Mode.SRC_IN;
            this.f84305i = null;
            this.f84306j = 1.0f;
            this.f84307k = 1.0f;
            this.f84309m = 255;
            this.f84310n = 0.0f;
            this.f84311o = 0.0f;
            this.f84312p = 0.0f;
            this.f84313q = 0;
            this.f84314r = 0;
            this.f84315s = 0;
            this.f84316t = 0;
            this.f84317u = false;
            this.f84318v = Paint.Style.FILL_AND_STROKE;
            this.f84297a = shapeAppearanceModel;
            this.f84298b = elevationOverlayProvider;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this);
            materialShapeDrawable.f84275g = true;
            return materialShapeDrawable;
        }
    }

    static {
        Paint paint = new Paint(1);
        f84269A = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public MaterialShapeDrawable() {
        this(new ShapeAppearanceModel());
    }

    public MaterialShapeDrawable(Context context, AttributeSet attributeSet, int i3, int i4) {
        this(ShapeAppearanceModel.m77598e(context, attributeSet, i3, i4).m77641m());
    }

    protected MaterialShapeDrawable(MaterialShapeDrawableState materialShapeDrawableState) {
        this.f84272c = new ShapePath.ShadowCompatOperation[4];
        this.f84273d = new ShapePath.ShadowCompatOperation[4];
        this.f84274f = new BitSet(8);
        this.f84276h = new Matrix();
        this.f84277i = new Path();
        this.f84278j = new Path();
        this.f84279k = new RectF();
        this.f84280l = new RectF();
        this.f84281m = new Region();
        this.f84282n = new Region();
        Paint paint = new Paint(1);
        this.f84284p = paint;
        Paint paint2 = new Paint(1);
        this.f84285q = paint2;
        this.f84286r = new ShadowRenderer();
        this.f84288t = Looper.getMainLooper().getThread() == Thread.currentThread() ? ShapeAppearancePathProvider.m77662k() : new ShapeAppearancePathProvider();
        this.f84292x = new RectF();
        this.f84293y = true;
        this.f84271b = materialShapeDrawableState;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m77538o0();
        m77536n0(getState());
        this.f84287s = new ShapeAppearancePathProvider.PathListener() { // from class: com.google.android.material.shape.MaterialShapeDrawable.1
            @Override // com.google.android.material.shape.ShapeAppearancePathProvider.PathListener
            /* JADX INFO: renamed from: a */
            public void mo77584a(ShapePath shapePath, Matrix matrix, int i3) {
                MaterialShapeDrawable.this.f84274f.set(i3, shapePath.m77680e());
                MaterialShapeDrawable.this.f84272c[i3] = shapePath.m77681f(matrix);
            }

            @Override // com.google.android.material.shape.ShapeAppearancePathProvider.PathListener
            /* JADX INFO: renamed from: b */
            public void mo77585b(ShapePath shapePath, Matrix matrix, int i3) {
                MaterialShapeDrawable.this.f84274f.set(i3 + 4, shapePath.m77680e());
                MaterialShapeDrawable.this.f84273d[i3] = shapePath.m77681f(matrix);
            }
        };
    }

    public MaterialShapeDrawable(ShapeAppearanceModel shapeAppearanceModel) {
        this(new MaterialShapeDrawableState(shapeAppearanceModel, null));
    }

    /* JADX INFO: renamed from: F */
    private float m77517F() {
        if (m77520O()) {
            return this.f84285q.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: M */
    private boolean m77518M() {
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        int i3 = materialShapeDrawableState.f84313q;
        return i3 != 1 && materialShapeDrawableState.f84314r > 0 && (i3 == 2 || m77556W());
    }

    /* JADX INFO: renamed from: N */
    private boolean m77519N() {
        Paint.Style style = this.f84271b.f84318v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    /* JADX INFO: renamed from: O */
    private boolean m77520O() {
        Paint.Style style = this.f84271b.f84318v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f84285q.getStrokeWidth() > 0.0f;
    }

    /* JADX INFO: renamed from: Q */
    private void m77521Q() {
        super.invalidateSelf();
    }

    /* JADX INFO: renamed from: T */
    private void m77522T(Canvas canvas) {
        if (m77518M()) {
            canvas.save();
            m77524V(canvas);
            if (!this.f84293y) {
                m77535n(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.f84292x.width() - getBounds().width());
            int iHeight = (int) (this.f84292x.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f84292x.width()) + (this.f84271b.f84314r * 2) + iWidth, ((int) this.f84292x.height()) + (this.f84271b.f84314r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f3 = (getBounds().left - this.f84271b.f84314r) - iWidth;
            float f4 = (getBounds().top - this.f84271b.f84314r) - iHeight;
            canvas2.translate(-f3, -f4);
            m77535n(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f3, f4, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: U */
    private static int m77523U(int i3, int i4) {
        return (i3 * (i4 + (i4 >>> 7))) >>> 8;
    }

    /* JADX INFO: renamed from: V */
    private void m77524V(Canvas canvas) {
        canvas.translate(m77543B(), m77544C());
    }

    /* JADX INFO: renamed from: f */
    private PorterDuffColorFilter m77529f(Paint paint, boolean z2) {
        if (!z2) {
            return null;
        }
        int color = paint.getColor();
        int iM77572l = m77572l(color);
        this.f84291w = iM77572l;
        if (iM77572l != color) {
            return new PorterDuffColorFilter(iM77572l, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private void m77530g(RectF rectF, Path path) {
        m77567h(rectF, path);
        if (this.f84271b.f84306j != 1.0f) {
            this.f84276h.reset();
            Matrix matrix = this.f84276h;
            float f3 = this.f84271b.f84306j;
            matrix.setScale(f3, f3, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f84276h);
        }
        path.computeBounds(this.f84292x, true);
    }

    /* JADX INFO: renamed from: i */
    private void m77531i() {
        final float f3 = -m77517F();
        ShapeAppearanceModel shapeAppearanceModelM77618y = getShapeAppearanceModel().m77618y(new ShapeAppearanceModel.CornerSizeUnaryOperator() { // from class: com.google.android.material.shape.MaterialShapeDrawable.2
            @Override // com.google.android.material.shape.ShapeAppearanceModel.CornerSizeUnaryOperator
            /* JADX INFO: renamed from: a */
            public CornerSize mo75614a(CornerSize cornerSize) {
                return cornerSize instanceof RelativeCornerSize ? cornerSize : new AdjustedCornerSize(f3, cornerSize);
            }
        });
        this.f84283o = shapeAppearanceModelM77618y;
        this.f84288t.m77666d(shapeAppearanceModelM77618y, this.f84271b.f84307k, m77541v(), this.f84278j);
    }

    /* JADX INFO: renamed from: j */
    private PorterDuffColorFilter m77532j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z2) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z2) {
            colorForState = m77572l(colorForState);
        }
        this.f84291w = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* JADX INFO: renamed from: k */
    private PorterDuffColorFilter m77533k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z2) {
        return (colorStateList == null || mode == null) ? m77529f(paint, z2) : m77532j(colorStateList, mode, z2);
    }

    /* JADX INFO: renamed from: m */
    public static MaterialShapeDrawable m77534m(Context context, float f3, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(MaterialColors.m75900c(context, R.attr.f81238u, MaterialShapeDrawable.class.getSimpleName()));
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        materialShapeDrawable.m77553P(context);
        materialShapeDrawable.m77560a0(colorStateList);
        materialShapeDrawable.m77559Z(f3);
        return materialShapeDrawable;
    }

    /* JADX INFO: renamed from: n */
    private void m77535n(Canvas canvas) {
        if (this.f84274f.cardinality() > 0) {
            Log.w(f84270z, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f84271b.f84315s != 0) {
            canvas.drawPath(this.f84277i, this.f84286r.m77506d());
        }
        for (int i3 = 0; i3 < 4; i3++) {
            this.f84272c[i3].m77724b(this.f84286r, this.f84271b.f84314r, canvas);
            this.f84273d[i3].m77724b(this.f84286r, this.f84271b.f84314r, canvas);
        }
        if (this.f84293y) {
            int iM77543B = m77543B();
            int iM77544C = m77544C();
            canvas.translate(-iM77543B, -iM77544C);
            canvas.drawPath(this.f84277i, f84269A);
            canvas.translate(iM77543B, iM77544C);
        }
    }

    /* JADX INFO: renamed from: n0 */
    private boolean m77536n0(int[] iArr) {
        boolean z2;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f84271b.f84300d == null || color2 == (colorForState2 = this.f84271b.f84300d.getColorForState(iArr, (color2 = this.f84284p.getColor())))) {
            z2 = false;
        } else {
            this.f84284p.setColor(colorForState2);
            z2 = true;
        }
        if (this.f84271b.f84301e == null || color == (colorForState = this.f84271b.f84301e.getColorForState(iArr, (color = this.f84285q.getColor())))) {
            return z2;
        }
        this.f84285q.setColor(colorForState);
        return true;
    }

    /* JADX INFO: renamed from: o */
    private void m77537o(Canvas canvas) {
        m77540q(canvas, this.f84284p, this.f84277i, this.f84271b.f84297a, m77579u());
    }

    /* JADX INFO: renamed from: o0 */
    private boolean m77538o0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f84289u;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f84290v;
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        this.f84289u = m77533k(materialShapeDrawableState.f84303g, materialShapeDrawableState.f84304h, this.f84284p, true);
        MaterialShapeDrawableState materialShapeDrawableState2 = this.f84271b;
        this.f84290v = m77533k(materialShapeDrawableState2.f84302f, materialShapeDrawableState2.f84304h, this.f84285q, false);
        MaterialShapeDrawableState materialShapeDrawableState3 = this.f84271b;
        if (materialShapeDrawableState3.f84317u) {
            this.f84286r.m77507e(materialShapeDrawableState3.f84303g.getColorForState(getState(), 0));
        }
        return (ObjectsCompat.m27654a(porterDuffColorFilter, this.f84289u) && ObjectsCompat.m27654a(porterDuffColorFilter2, this.f84290v)) ? false : true;
    }

    /* JADX INFO: renamed from: p0 */
    private void m77539p0() {
        float fM77552L = m77552L();
        this.f84271b.f84314r = (int) Math.ceil(0.75f * fM77552L);
        this.f84271b.f84315s = (int) Math.ceil(fM77552L * 0.25f);
        m77538o0();
        m77521Q();
    }

    /* JADX INFO: renamed from: q */
    private void m77540q(Canvas canvas, Paint paint, Path path, ShapeAppearanceModel shapeAppearanceModel, RectF rectF) {
        if (!shapeAppearanceModel.m77614u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fMo77508a = shapeAppearanceModel.m77613t().mo77508a(rectF) * this.f84271b.f84307k;
            canvas.drawRoundRect(rectF, fMo77508a, fMo77508a, paint);
        }
    }

    /* JADX INFO: renamed from: v */
    private RectF m77541v() {
        this.f84280l.set(m77579u());
        float fM77517F = m77517F();
        this.f84280l.inset(fM77517F, fM77517F);
        return this.f84280l;
    }

    /* JADX INFO: renamed from: A */
    public int m77542A() {
        return this.f84291w;
    }

    /* JADX INFO: renamed from: B */
    public int m77543B() {
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        return (int) (((double) materialShapeDrawableState.f84315s) * Math.sin(Math.toRadians(materialShapeDrawableState.f84316t)));
    }

    /* JADX INFO: renamed from: C */
    public int m77544C() {
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        return (int) (((double) materialShapeDrawableState.f84315s) * Math.cos(Math.toRadians(materialShapeDrawableState.f84316t)));
    }

    /* JADX INFO: renamed from: D */
    public int m77545D() {
        return this.f84271b.f84314r;
    }

    /* JADX INFO: renamed from: E */
    public ColorStateList m77546E() {
        return this.f84271b.f84301e;
    }

    /* JADX INFO: renamed from: G */
    public float m77547G() {
        return this.f84271b.f84308l;
    }

    /* JADX INFO: renamed from: H */
    public ColorStateList m77548H() {
        return this.f84271b.f84303g;
    }

    /* JADX INFO: renamed from: I */
    public float m77549I() {
        return this.f84271b.f84297a.m77611r().mo77508a(m77579u());
    }

    /* JADX INFO: renamed from: J */
    public float m77550J() {
        return this.f84271b.f84297a.m77613t().mo77508a(m77579u());
    }

    /* JADX INFO: renamed from: K */
    public float m77551K() {
        return this.f84271b.f84312p;
    }

    /* JADX INFO: renamed from: L */
    public float m77552L() {
        return m77580w() + m77551K();
    }

    /* JADX INFO: renamed from: P */
    public void m77553P(Context context) {
        this.f84271b.f84298b = new ElevationOverlayProvider(context);
        m77539p0();
    }

    /* JADX INFO: renamed from: R */
    public boolean m77554R() {
        ElevationOverlayProvider elevationOverlayProvider = this.f84271b.f84298b;
        return elevationOverlayProvider != null && elevationOverlayProvider.m76573e();
    }

    /* JADX INFO: renamed from: S */
    public boolean m77555S() {
        return this.f84271b.f84297a.m77614u(m77579u());
    }

    /* JADX INFO: renamed from: W */
    public boolean m77556W() {
        return (m77555S() || this.f84277i.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    /* JADX INFO: renamed from: X */
    public void m77557X(float f3) {
        setShapeAppearanceModel(this.f84271b.f84297a.m77616w(f3));
    }

    /* JADX INFO: renamed from: Y */
    public void m77558Y(CornerSize cornerSize) {
        setShapeAppearanceModel(this.f84271b.f84297a.m77617x(cornerSize));
    }

    /* JADX INFO: renamed from: Z */
    public void m77559Z(float f3) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        if (materialShapeDrawableState.f84311o != f3) {
            materialShapeDrawableState.f84311o = f3;
            m77539p0();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m77560a0(ColorStateList colorStateList) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        if (materialShapeDrawableState.f84300d != colorStateList) {
            materialShapeDrawableState.f84300d = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m77561b0(float f3) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        if (materialShapeDrawableState.f84307k != f3) {
            materialShapeDrawableState.f84307k = f3;
            this.f84275g = true;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m77562c0(int i3, int i4, int i5, int i6) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        if (materialShapeDrawableState.f84305i == null) {
            materialShapeDrawableState.f84305i = new Rect();
        }
        this.f84271b.f84305i.set(i3, i4, i5, i6);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: d0 */
    public void m77563d0(float f3) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        if (materialShapeDrawableState.f84310n != f3) {
            materialShapeDrawableState.f84310n = f3;
            m77539p0();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f84284p.setColorFilter(this.f84289u);
        int alpha = this.f84284p.getAlpha();
        this.f84284p.setAlpha(m77523U(alpha, this.f84271b.f84309m));
        this.f84285q.setColorFilter(this.f84290v);
        this.f84285q.setStrokeWidth(this.f84271b.f84308l);
        int alpha2 = this.f84285q.getAlpha();
        this.f84285q.setAlpha(m77523U(alpha2, this.f84271b.f84309m));
        if (this.f84275g) {
            m77531i();
            m77530g(m77579u(), this.f84277i);
            this.f84275g = false;
        }
        m77522T(canvas);
        if (m77519N()) {
            m77537o(canvas);
        }
        if (m77520O()) {
            mo77576r(canvas);
        }
        this.f84284p.setAlpha(alpha);
        this.f84285q.setAlpha(alpha2);
    }

    /* JADX INFO: renamed from: e0 */
    public void m77564e0(boolean z2) {
        this.f84293y = z2;
    }

    /* JADX INFO: renamed from: f0 */
    public void m77565f0(int i3) {
        this.f84286r.m77507e(i3);
        this.f84271b.f84317u = false;
        m77521Q();
    }

    /* JADX INFO: renamed from: g0 */
    public void m77566g0(int i3) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        if (materialShapeDrawableState.f84316t != i3) {
            materialShapeDrawableState.f84316t = i3;
            m77521Q();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f84271b.f84309m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f84271b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f84271b.f84313q == 2) {
            return;
        }
        if (m77555S()) {
            outline.setRoundRect(getBounds(), m77549I() * this.f84271b.f84307k);
        } else {
            m77530g(m77579u(), this.f84277i);
            DrawableUtils.m76557l(outline, this.f84277i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f84271b.f84305i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // com.google.android.material.shape.Shapeable
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.f84271b.f84297a;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f84281m.set(getBounds());
        m77530g(m77579u(), this.f84277i);
        this.f84282n.setPath(this.f84277i, this.f84281m);
        this.f84281m.op(this.f84282n, Region.Op.DIFFERENCE);
        return this.f84281m;
    }

    /* JADX INFO: renamed from: h */
    protected final void m77567h(RectF rectF, Path path) {
        ShapeAppearancePathProvider shapeAppearancePathProvider = this.f84288t;
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        shapeAppearancePathProvider.m77667e(materialShapeDrawableState.f84297a, materialShapeDrawableState.f84307k, rectF, this.f84287s, path);
    }

    /* JADX INFO: renamed from: h0 */
    public void m77568h0(int i3) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        if (materialShapeDrawableState.f84313q != i3) {
            materialShapeDrawableState.f84313q = i3;
            m77521Q();
        }
    }

    /* JADX INFO: renamed from: i0 */
    public void m77569i0(int i3) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        if (materialShapeDrawableState.f84315s != i3) {
            materialShapeDrawableState.f84315s = i3;
            m77521Q();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f84275g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f84271b.f84303g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f84271b.f84302f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f84271b.f84301e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f84271b.f84300d) != null && colorStateList4.isStateful())));
    }

    /* JADX INFO: renamed from: j0 */
    public void m77570j0(float f3, int i3) {
        m77574m0(f3);
        m77573l0(ColorStateList.valueOf(i3));
    }

    /* JADX INFO: renamed from: k0 */
    public void m77571k0(float f3, ColorStateList colorStateList) {
        m77574m0(f3);
        m77573l0(colorStateList);
    }

    /* JADX INFO: renamed from: l */
    protected int m77572l(int i3) {
        float fM77552L = m77552L() + m77583z();
        ElevationOverlayProvider elevationOverlayProvider = this.f84271b.f84298b;
        return elevationOverlayProvider != null ? elevationOverlayProvider.m76571c(i3, fM77552L) : i3;
    }

    /* JADX INFO: renamed from: l0 */
    public void m77573l0(ColorStateList colorStateList) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        if (materialShapeDrawableState.f84301e != colorStateList) {
            materialShapeDrawableState.f84301e = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: m0 */
    public void m77574m0(float f3) {
        this.f84271b.f84308l = f3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f84271b = new MaterialShapeDrawableState(this.f84271b);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f84275g = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    protected boolean onStateChange(int[] iArr) {
        boolean z2 = m77536n0(iArr) || m77538o0();
        if (z2) {
            invalidateSelf();
        }
        return z2;
    }

    /* JADX INFO: renamed from: p */
    protected void m77575p(Canvas canvas, Paint paint, Path path, RectF rectF) {
        m77540q(canvas, paint, path, this.f84271b.f84297a, rectF);
    }

    /* JADX INFO: renamed from: r */
    protected void mo77576r(Canvas canvas) {
        m77540q(canvas, this.f84285q, this.f84278j, this.f84283o, m77541v());
    }

    /* JADX INFO: renamed from: s */
    public float m77577s() {
        return this.f84271b.f84297a.m77604j().mo77508a(m77579u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        if (materialShapeDrawableState.f84309m != i3) {
            materialShapeDrawableState.f84309m = i3;
            m77521Q();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f84271b.f84299c = colorFilter;
        m77521Q();
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(ShapeAppearanceModel shapeAppearanceModel) {
        this.f84271b.f84297a = shapeAppearanceModel;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i3) {
        setTintList(ColorStateList.valueOf(i3));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f84271b.f84303g = colorStateList;
        m77538o0();
        m77521Q();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f84271b;
        if (materialShapeDrawableState.f84304h != mode) {
            materialShapeDrawableState.f84304h = mode;
            m77538o0();
            m77521Q();
        }
    }

    /* JADX INFO: renamed from: t */
    public float m77578t() {
        return this.f84271b.f84297a.m77606l().mo77508a(m77579u());
    }

    /* JADX INFO: renamed from: u */
    protected RectF m77579u() {
        this.f84279k.set(getBounds());
        return this.f84279k;
    }

    /* JADX INFO: renamed from: w */
    public float m77580w() {
        return this.f84271b.f84311o;
    }

    /* JADX INFO: renamed from: x */
    public ColorStateList m77581x() {
        return this.f84271b.f84300d;
    }

    /* JADX INFO: renamed from: y */
    public float m77582y() {
        return this.f84271b.f84307k;
    }

    /* JADX INFO: renamed from: z */
    public float m77583z() {
        return this.f84271b.f84310n;
    }
}
