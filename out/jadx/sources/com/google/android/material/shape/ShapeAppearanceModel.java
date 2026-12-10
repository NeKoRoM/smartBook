package com.google.android.material.shape;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.RestrictTo;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes3.dex */
public class ShapeAppearanceModel {

    /* JADX INFO: renamed from: m */
    public static final CornerSize f84323m = new RelativeCornerSize(0.5f);

    /* JADX INFO: renamed from: a */
    CornerTreatment f84324a;

    /* JADX INFO: renamed from: b */
    CornerTreatment f84325b;

    /* JADX INFO: renamed from: c */
    CornerTreatment f84326c;

    /* JADX INFO: renamed from: d */
    CornerTreatment f84327d;

    /* JADX INFO: renamed from: e */
    CornerSize f84328e;

    /* JADX INFO: renamed from: f */
    CornerSize f84329f;

    /* JADX INFO: renamed from: g */
    CornerSize f84330g;

    /* JADX INFO: renamed from: h */
    CornerSize f84331h;

    /* JADX INFO: renamed from: i */
    EdgeTreatment f84332i;

    /* JADX INFO: renamed from: j */
    EdgeTreatment f84333j;

    /* JADX INFO: renamed from: k */
    EdgeTreatment f84334k;

    /* JADX INFO: renamed from: l */
    EdgeTreatment f84335l;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private CornerTreatment f84336a;

        /* JADX INFO: renamed from: b */
        private CornerTreatment f84337b;

        /* JADX INFO: renamed from: c */
        private CornerTreatment f84338c;

        /* JADX INFO: renamed from: d */
        private CornerTreatment f84339d;

        /* JADX INFO: renamed from: e */
        private CornerSize f84340e;

        /* JADX INFO: renamed from: f */
        private CornerSize f84341f;

        /* JADX INFO: renamed from: g */
        private CornerSize f84342g;

        /* JADX INFO: renamed from: h */
        private CornerSize f84343h;

        /* JADX INFO: renamed from: i */
        private EdgeTreatment f84344i;

        /* JADX INFO: renamed from: j */
        private EdgeTreatment f84345j;

        /* JADX INFO: renamed from: k */
        private EdgeTreatment f84346k;

        /* JADX INFO: renamed from: l */
        private EdgeTreatment f84347l;

        public Builder() {
            this.f84336a = MaterialShapeUtils.m77587b();
            this.f84337b = MaterialShapeUtils.m77587b();
            this.f84338c = MaterialShapeUtils.m77587b();
            this.f84339d = MaterialShapeUtils.m77587b();
            this.f84340e = new AbsoluteCornerSize(0.0f);
            this.f84341f = new AbsoluteCornerSize(0.0f);
            this.f84342g = new AbsoluteCornerSize(0.0f);
            this.f84343h = new AbsoluteCornerSize(0.0f);
            this.f84344i = MaterialShapeUtils.m77588c();
            this.f84345j = MaterialShapeUtils.m77588c();
            this.f84346k = MaterialShapeUtils.m77588c();
            this.f84347l = MaterialShapeUtils.m77588c();
        }

        public Builder(ShapeAppearanceModel shapeAppearanceModel) {
            this.f84336a = MaterialShapeUtils.m77587b();
            this.f84337b = MaterialShapeUtils.m77587b();
            this.f84338c = MaterialShapeUtils.m77587b();
            this.f84339d = MaterialShapeUtils.m77587b();
            this.f84340e = new AbsoluteCornerSize(0.0f);
            this.f84341f = new AbsoluteCornerSize(0.0f);
            this.f84342g = new AbsoluteCornerSize(0.0f);
            this.f84343h = new AbsoluteCornerSize(0.0f);
            this.f84344i = MaterialShapeUtils.m77588c();
            this.f84345j = MaterialShapeUtils.m77588c();
            this.f84346k = MaterialShapeUtils.m77588c();
            this.f84347l = MaterialShapeUtils.m77588c();
            this.f84336a = shapeAppearanceModel.f84324a;
            this.f84337b = shapeAppearanceModel.f84325b;
            this.f84338c = shapeAppearanceModel.f84326c;
            this.f84339d = shapeAppearanceModel.f84327d;
            this.f84340e = shapeAppearanceModel.f84328e;
            this.f84341f = shapeAppearanceModel.f84329f;
            this.f84342g = shapeAppearanceModel.f84330g;
            this.f84343h = shapeAppearanceModel.f84331h;
            this.f84344i = shapeAppearanceModel.f84332i;
            this.f84345j = shapeAppearanceModel.f84333j;
            this.f84346k = shapeAppearanceModel.f84334k;
            this.f84347l = shapeAppearanceModel.f84335l;
        }

        /* JADX INFO: renamed from: n */
        private static float m77631n(CornerTreatment cornerTreatment) {
            if (cornerTreatment instanceof RoundedCornerTreatment) {
                return ((RoundedCornerTreatment) cornerTreatment).f84322a;
            }
            if (cornerTreatment instanceof CutCornerTreatment) {
                return ((CutCornerTreatment) cornerTreatment).f84261a;
            }
            return -1.0f;
        }

        /* JADX INFO: renamed from: A */
        public Builder m77632A(CornerSize cornerSize) {
            this.f84342g = cornerSize;
            return this;
        }

        /* JADX INFO: renamed from: B */
        public Builder m77633B(int i3, CornerSize cornerSize) {
            return m77634C(MaterialShapeUtils.m77586a(i3)).m77636E(cornerSize);
        }

        /* JADX INFO: renamed from: C */
        public Builder m77634C(CornerTreatment cornerTreatment) {
            this.f84336a = cornerTreatment;
            float fM77631n = m77631n(cornerTreatment);
            if (fM77631n != -1.0f) {
                m77635D(fM77631n);
            }
            return this;
        }

        /* JADX INFO: renamed from: D */
        public Builder m77635D(float f3) {
            this.f84340e = new AbsoluteCornerSize(f3);
            return this;
        }

        /* JADX INFO: renamed from: E */
        public Builder m77636E(CornerSize cornerSize) {
            this.f84340e = cornerSize;
            return this;
        }

        /* JADX INFO: renamed from: F */
        public Builder m77637F(int i3, CornerSize cornerSize) {
            return m77638G(MaterialShapeUtils.m77586a(i3)).m77640I(cornerSize);
        }

        /* JADX INFO: renamed from: G */
        public Builder m77638G(CornerTreatment cornerTreatment) {
            this.f84337b = cornerTreatment;
            float fM77631n = m77631n(cornerTreatment);
            if (fM77631n != -1.0f) {
                m77639H(fM77631n);
            }
            return this;
        }

        /* JADX INFO: renamed from: H */
        public Builder m77639H(float f3) {
            this.f84341f = new AbsoluteCornerSize(f3);
            return this;
        }

        /* JADX INFO: renamed from: I */
        public Builder m77640I(CornerSize cornerSize) {
            this.f84341f = cornerSize;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public ShapeAppearanceModel m77641m() {
            return new ShapeAppearanceModel(this);
        }

        /* JADX INFO: renamed from: o */
        public Builder m77642o(float f3) {
            return m77635D(f3).m77639H(f3).m77653z(f3).m77649v(f3);
        }

        /* JADX INFO: renamed from: p */
        public Builder m77643p(CornerSize cornerSize) {
            return m77636E(cornerSize).m77640I(cornerSize).m77632A(cornerSize).m77650w(cornerSize);
        }

        /* JADX INFO: renamed from: q */
        public Builder m77644q(int i3, float f3) {
            return m77645r(MaterialShapeUtils.m77586a(i3)).m77642o(f3);
        }

        /* JADX INFO: renamed from: r */
        public Builder m77645r(CornerTreatment cornerTreatment) {
            return m77634C(cornerTreatment).m77638G(cornerTreatment).m77652y(cornerTreatment).m77648u(cornerTreatment);
        }

        /* JADX INFO: renamed from: s */
        public Builder m77646s(EdgeTreatment edgeTreatment) {
            this.f84346k = edgeTreatment;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public Builder m77647t(int i3, CornerSize cornerSize) {
            return m77648u(MaterialShapeUtils.m77586a(i3)).m77650w(cornerSize);
        }

        /* JADX INFO: renamed from: u */
        public Builder m77648u(CornerTreatment cornerTreatment) {
            this.f84339d = cornerTreatment;
            float fM77631n = m77631n(cornerTreatment);
            if (fM77631n != -1.0f) {
                m77649v(fM77631n);
            }
            return this;
        }

        /* JADX INFO: renamed from: v */
        public Builder m77649v(float f3) {
            this.f84343h = new AbsoluteCornerSize(f3);
            return this;
        }

        /* JADX INFO: renamed from: w */
        public Builder m77650w(CornerSize cornerSize) {
            this.f84343h = cornerSize;
            return this;
        }

        /* JADX INFO: renamed from: x */
        public Builder m77651x(int i3, CornerSize cornerSize) {
            return m77652y(MaterialShapeUtils.m77586a(i3)).m77632A(cornerSize);
        }

        /* JADX INFO: renamed from: y */
        public Builder m77652y(CornerTreatment cornerTreatment) {
            this.f84338c = cornerTreatment;
            float fM77631n = m77631n(cornerTreatment);
            if (fM77631n != -1.0f) {
                m77653z(fM77631n);
            }
            return this;
        }

        /* JADX INFO: renamed from: z */
        public Builder m77653z(float f3) {
            this.f84342g = new AbsoluteCornerSize(f3);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RestrictTo
    public interface CornerSizeUnaryOperator {
        /* JADX INFO: renamed from: a */
        CornerSize mo75614a(CornerSize cornerSize);
    }

    public ShapeAppearanceModel() {
        this.f84324a = MaterialShapeUtils.m77587b();
        this.f84325b = MaterialShapeUtils.m77587b();
        this.f84326c = MaterialShapeUtils.m77587b();
        this.f84327d = MaterialShapeUtils.m77587b();
        this.f84328e = new AbsoluteCornerSize(0.0f);
        this.f84329f = new AbsoluteCornerSize(0.0f);
        this.f84330g = new AbsoluteCornerSize(0.0f);
        this.f84331h = new AbsoluteCornerSize(0.0f);
        this.f84332i = MaterialShapeUtils.m77588c();
        this.f84333j = MaterialShapeUtils.m77588c();
        this.f84334k = MaterialShapeUtils.m77588c();
        this.f84335l = MaterialShapeUtils.m77588c();
    }

    private ShapeAppearanceModel(Builder builder) {
        this.f84324a = builder.f84336a;
        this.f84325b = builder.f84337b;
        this.f84326c = builder.f84338c;
        this.f84327d = builder.f84339d;
        this.f84328e = builder.f84340e;
        this.f84329f = builder.f84341f;
        this.f84330g = builder.f84342g;
        this.f84331h = builder.f84343h;
        this.f84332i = builder.f84344i;
        this.f84333j = builder.f84345j;
        this.f84334k = builder.f84346k;
        this.f84335l = builder.f84347l;
    }

    /* JADX INFO: renamed from: a */
    public static Builder m77594a() {
        return new Builder();
    }

    /* JADX INFO: renamed from: b */
    public static Builder m77595b(Context context, int i3, int i4) {
        return m77596c(context, i3, i4, 0);
    }

    /* JADX INFO: renamed from: c */
    private static Builder m77596c(Context context, int i3, int i4, int i5) {
        return m77597d(context, i3, i4, new AbsoluteCornerSize(i5));
    }

    /* JADX INFO: renamed from: d */
    private static Builder m77597d(Context context, int i3, int i4, CornerSize cornerSize) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i3);
        if (i4 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i4);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(R.styleable.f81991j6);
        try {
            int i5 = typedArrayObtainStyledAttributes.getInt(R.styleable.f82002k6, 0);
            int i6 = typedArrayObtainStyledAttributes.getInt(R.styleable.f82035n6, i5);
            int i7 = typedArrayObtainStyledAttributes.getInt(R.styleable.f82046o6, i5);
            int i8 = typedArrayObtainStyledAttributes.getInt(R.styleable.f82024m6, i5);
            int i9 = typedArrayObtainStyledAttributes.getInt(R.styleable.f82013l6, i5);
            CornerSize cornerSizeM77601m = m77601m(typedArrayObtainStyledAttributes, R.styleable.f82057p6, cornerSize);
            CornerSize cornerSizeM77601m2 = m77601m(typedArrayObtainStyledAttributes, R.styleable.f82090s6, cornerSizeM77601m);
            CornerSize cornerSizeM77601m3 = m77601m(typedArrayObtainStyledAttributes, R.styleable.f82101t6, cornerSizeM77601m);
            CornerSize cornerSizeM77601m4 = m77601m(typedArrayObtainStyledAttributes, R.styleable.f82079r6, cornerSizeM77601m);
            return new Builder().m77633B(i6, cornerSizeM77601m2).m77637F(i7, cornerSizeM77601m3).m77651x(i8, cornerSizeM77601m4).m77647t(i9, m77601m(typedArrayObtainStyledAttributes, R.styleable.f82068q6, cornerSizeM77601m));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: e */
    public static Builder m77598e(Context context, AttributeSet attributeSet, int i3, int i4) {
        return m77599f(context, attributeSet, i3, i4, 0);
    }

    /* JADX INFO: renamed from: f */
    public static Builder m77599f(Context context, AttributeSet attributeSet, int i3, int i4, int i5) {
        return m77600g(context, attributeSet, i3, i4, new AbsoluteCornerSize(i5));
    }

    /* JADX INFO: renamed from: g */
    public static Builder m77600g(Context context, AttributeSet attributeSet, int i3, int i4, CornerSize cornerSize) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f81780P4, i3, i4);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f81790Q4, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f81800R4, 0);
        typedArrayObtainStyledAttributes.recycle();
        return m77597d(context, resourceId, resourceId2, cornerSize);
    }

    /* JADX INFO: renamed from: m */
    private static CornerSize m77601m(TypedArray typedArray, int i3, CornerSize cornerSize) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i3);
        if (typedValuePeekValue == null) {
            return cornerSize;
        }
        int i4 = typedValuePeekValue.type;
        if (i4 == 5) {
            return new AbsoluteCornerSize(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i4 == 6 ? new RelativeCornerSize(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cornerSize;
    }

    /* JADX INFO: renamed from: h */
    public EdgeTreatment m77602h() {
        return this.f84334k;
    }

    /* JADX INFO: renamed from: i */
    public CornerTreatment m77603i() {
        return this.f84327d;
    }

    /* JADX INFO: renamed from: j */
    public CornerSize m77604j() {
        return this.f84331h;
    }

    /* JADX INFO: renamed from: k */
    public CornerTreatment m77605k() {
        return this.f84326c;
    }

    /* JADX INFO: renamed from: l */
    public CornerSize m77606l() {
        return this.f84330g;
    }

    /* JADX INFO: renamed from: n */
    public EdgeTreatment m77607n() {
        return this.f84335l;
    }

    /* JADX INFO: renamed from: o */
    public EdgeTreatment m77608o() {
        return this.f84333j;
    }

    /* JADX INFO: renamed from: p */
    public EdgeTreatment m77609p() {
        return this.f84332i;
    }

    /* JADX INFO: renamed from: q */
    public CornerTreatment m77610q() {
        return this.f84324a;
    }

    /* JADX INFO: renamed from: r */
    public CornerSize m77611r() {
        return this.f84328e;
    }

    /* JADX INFO: renamed from: s */
    public CornerTreatment m77612s() {
        return this.f84325b;
    }

    /* JADX INFO: renamed from: t */
    public CornerSize m77613t() {
        return this.f84329f;
    }

    /* JADX INFO: renamed from: u */
    public boolean m77614u(RectF rectF) {
        boolean z2 = this.f84335l.getClass().equals(EdgeTreatment.class) && this.f84333j.getClass().equals(EdgeTreatment.class) && this.f84332i.getClass().equals(EdgeTreatment.class) && this.f84334k.getClass().equals(EdgeTreatment.class);
        float fMo77508a = this.f84328e.mo77508a(rectF);
        return z2 && ((this.f84329f.mo77508a(rectF) > fMo77508a ? 1 : (this.f84329f.mo77508a(rectF) == fMo77508a ? 0 : -1)) == 0 && (this.f84331h.mo77508a(rectF) > fMo77508a ? 1 : (this.f84331h.mo77508a(rectF) == fMo77508a ? 0 : -1)) == 0 && (this.f84330g.mo77508a(rectF) > fMo77508a ? 1 : (this.f84330g.mo77508a(rectF) == fMo77508a ? 0 : -1)) == 0) && ((this.f84325b instanceof RoundedCornerTreatment) && (this.f84324a instanceof RoundedCornerTreatment) && (this.f84326c instanceof RoundedCornerTreatment) && (this.f84327d instanceof RoundedCornerTreatment));
    }

    /* JADX INFO: renamed from: v */
    public Builder m77615v() {
        return new Builder(this);
    }

    /* JADX INFO: renamed from: w */
    public ShapeAppearanceModel m77616w(float f3) {
        return m77615v().m77642o(f3).m77641m();
    }

    /* JADX INFO: renamed from: x */
    public ShapeAppearanceModel m77617x(CornerSize cornerSize) {
        return m77615v().m77643p(cornerSize).m77641m();
    }

    /* JADX INFO: renamed from: y */
    public ShapeAppearanceModel m77618y(CornerSizeUnaryOperator cornerSizeUnaryOperator) {
        return m77615v().m77636E(cornerSizeUnaryOperator.mo75614a(m77611r())).m77640I(cornerSizeUnaryOperator.mo75614a(m77613t())).m77650w(cornerSizeUnaryOperator.mo75614a(m77604j())).m77632A(cornerSizeUnaryOperator.mo75614a(m77606l())).m77641m();
    }
}
