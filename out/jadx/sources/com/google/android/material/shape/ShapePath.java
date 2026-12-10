package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.google.android.material.shadow.ShadowRenderer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public class ShapePath {

    /* JADX INFO: renamed from: a */
    public float f84366a;

    /* JADX INFO: renamed from: b */
    public float f84367b;

    /* JADX INFO: renamed from: c */
    public float f84368c;

    /* JADX INFO: renamed from: d */
    public float f84369d;

    /* JADX INFO: renamed from: e */
    public float f84370e;

    /* JADX INFO: renamed from: f */
    public float f84371f;

    /* JADX INFO: renamed from: g */
    private final List f84372g = new ArrayList();

    /* JADX INFO: renamed from: h */
    private final List f84373h = new ArrayList();

    /* JADX INFO: renamed from: i */
    private boolean f84374i;

    /* JADX INFO: loaded from: classes11.dex */
    static class ArcShadowOperation extends ShadowCompatOperation {

        /* JADX INFO: renamed from: c */
        private final PathArcOperation f84378c;

        public ArcShadowOperation(PathArcOperation pathArcOperation) {
            this.f84378c = pathArcOperation;
        }

        @Override // com.google.android.material.shape.ShapePath.ShadowCompatOperation
        /* JADX INFO: renamed from: a */
        public void mo77690a(Matrix matrix, ShadowRenderer shadowRenderer, int i3, Canvas canvas) {
            shadowRenderer.m77503a(canvas, matrix, new RectF(this.f84378c.m77704k(), this.f84378c.m77708o(), this.f84378c.m77705l(), this.f84378c.m77703j()), i3, this.f84378c.m77706m(), this.f84378c.m77707n());
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class InnerCornerShadowOperation extends ShadowCompatOperation {

        /* JADX INFO: renamed from: c */
        private final PathLineOperation f84379c;

        /* JADX INFO: renamed from: d */
        private final PathLineOperation f84380d;

        /* JADX INFO: renamed from: e */
        private final float f84381e;

        /* JADX INFO: renamed from: f */
        private final float f84382f;

        public InnerCornerShadowOperation(PathLineOperation pathLineOperation, PathLineOperation pathLineOperation2, float f3, float f4) {
            this.f84379c = pathLineOperation;
            this.f84380d = pathLineOperation2;
            this.f84381e = f3;
            this.f84382f = f4;
        }

        @Override // com.google.android.material.shape.ShapePath.ShadowCompatOperation
        /* JADX INFO: renamed from: a */
        public void mo77690a(Matrix matrix, ShadowRenderer shadowRenderer, int i3, Canvas canvas) {
            float fM77693e = m77693e();
            if (fM77693e > 0.0f) {
                return;
            }
            double dHypot = Math.hypot(this.f84379c.f84399b - this.f84381e, this.f84379c.f84400c - this.f84382f);
            double dHypot2 = Math.hypot(this.f84380d.f84399b - this.f84379c.f84399b, this.f84380d.f84400c - this.f84379c.f84400c);
            float fMin = (float) Math.min(i3, Math.min(dHypot, dHypot2));
            double d3 = fMin;
            double dTan = Math.tan(Math.toRadians((-fM77693e) / 2.0f)) * d3;
            if (dHypot > dTan) {
                RectF rectF = new RectF(0.0f, 0.0f, (float) (dHypot - dTan), 0.0f);
                this.f84407a.set(matrix);
                this.f84407a.preTranslate(this.f84381e, this.f84382f);
                this.f84407a.preRotate(m77692d());
                shadowRenderer.m77504b(canvas, this.f84407a, rectF, i3);
            }
            float f3 = 2.0f * fMin;
            RectF rectF2 = new RectF(0.0f, 0.0f, f3, f3);
            this.f84407a.set(matrix);
            this.f84407a.preTranslate(this.f84379c.f84399b, this.f84379c.f84400c);
            this.f84407a.preRotate(m77692d());
            this.f84407a.preTranslate((float) ((-dTan) - d3), (-2.0f) * fMin);
            shadowRenderer.m77505c(canvas, this.f84407a, rectF2, (int) fMin, 450.0f, fM77693e, new float[]{(float) (d3 + dTan), f3});
            if (dHypot2 > dTan) {
                RectF rectF3 = new RectF(0.0f, 0.0f, (float) (dHypot2 - dTan), 0.0f);
                this.f84407a.set(matrix);
                this.f84407a.preTranslate(this.f84379c.f84399b, this.f84379c.f84400c);
                this.f84407a.preRotate(m77691c());
                this.f84407a.preTranslate((float) dTan, 0.0f);
                shadowRenderer.m77504b(canvas, this.f84407a, rectF3, i3);
            }
        }

        /* JADX INFO: renamed from: c */
        float m77691c() {
            return (float) Math.toDegrees(Math.atan((this.f84380d.f84400c - this.f84379c.f84400c) / (this.f84380d.f84399b - this.f84379c.f84399b)));
        }

        /* JADX INFO: renamed from: d */
        float m77692d() {
            return (float) Math.toDegrees(Math.atan((this.f84379c.f84400c - this.f84382f) / (this.f84379c.f84399b - this.f84381e)));
        }

        /* JADX INFO: renamed from: e */
        float m77693e() {
            float fM77691c = ((m77691c() - m77692d()) + 360.0f) % 360.0f;
            return fM77691c <= 180.0f ? fM77691c : fM77691c - 360.0f;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class LineShadowOperation extends ShadowCompatOperation {

        /* JADX INFO: renamed from: c */
        private final PathLineOperation f84383c;

        /* JADX INFO: renamed from: d */
        private final float f84384d;

        /* JADX INFO: renamed from: e */
        private final float f84385e;

        public LineShadowOperation(PathLineOperation pathLineOperation, float f3, float f4) {
            this.f84383c = pathLineOperation;
            this.f84384d = f3;
            this.f84385e = f4;
        }

        @Override // com.google.android.material.shape.ShapePath.ShadowCompatOperation
        /* JADX INFO: renamed from: a */
        public void mo77690a(Matrix matrix, ShadowRenderer shadowRenderer, int i3, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f84383c.f84400c - this.f84385e, this.f84383c.f84399b - this.f84384d), 0.0f);
            this.f84407a.set(matrix);
            this.f84407a.preTranslate(this.f84384d, this.f84385e);
            this.f84407a.preRotate(m77694c());
            shadowRenderer.m77504b(canvas, this.f84407a, rectF, i3);
        }

        /* JADX INFO: renamed from: c */
        float m77694c() {
            return (float) Math.toDegrees(Math.atan((this.f84383c.f84400c - this.f84385e) / (this.f84383c.f84399b - this.f84384d)));
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static class PathArcOperation extends PathOperation {

        /* JADX INFO: renamed from: h */
        private static final RectF f84386h = new RectF();

        /* JADX INFO: renamed from: b */
        public float f84387b;

        /* JADX INFO: renamed from: c */
        public float f84388c;

        /* JADX INFO: renamed from: d */
        public float f84389d;

        /* JADX INFO: renamed from: e */
        public float f84390e;

        /* JADX INFO: renamed from: f */
        public float f84391f;

        /* JADX INFO: renamed from: g */
        public float f84392g;

        public PathArcOperation(float f3, float f4, float f5, float f6) {
            m77710q(f3);
            m77714u(f4);
            m77711r(f5);
            m77709p(f6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public float m77703j() {
            return this.f84390e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public float m77704k() {
            return this.f84387b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public float m77705l() {
            return this.f84389d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public float m77706m() {
            return this.f84391f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public float m77707n() {
            return this.f84392g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public float m77708o() {
            return this.f84388c;
        }

        /* JADX INFO: renamed from: p */
        private void m77709p(float f3) {
            this.f84390e = f3;
        }

        /* JADX INFO: renamed from: q */
        private void m77710q(float f3) {
            this.f84387b = f3;
        }

        /* JADX INFO: renamed from: r */
        private void m77711r(float f3) {
            this.f84389d = f3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public void m77712s(float f3) {
            this.f84391f = f3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public void m77713t(float f3) {
            this.f84392g = f3;
        }

        /* JADX INFO: renamed from: u */
        private void m77714u(float f3) {
            this.f84388c = f3;
        }

        @Override // com.google.android.material.shape.ShapePath.PathOperation
        /* JADX INFO: renamed from: a */
        public void mo77715a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f84401a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f84386h;
            rectF.set(m77704k(), m77708o(), m77705l(), m77703j());
            path.arcTo(rectF, m77706m(), m77707n(), false);
            path.transform(matrix);
        }
    }

    public static class PathCubicOperation extends PathOperation {

        /* JADX INFO: renamed from: b */
        private float f84393b;

        /* JADX INFO: renamed from: c */
        private float f84394c;

        /* JADX INFO: renamed from: d */
        private float f84395d;

        /* JADX INFO: renamed from: e */
        private float f84396e;

        /* JADX INFO: renamed from: f */
        private float f84397f;

        /* JADX INFO: renamed from: g */
        private float f84398g;

        @Override // com.google.android.material.shape.ShapePath.PathOperation
        /* JADX INFO: renamed from: a */
        public void mo77715a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f84401a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.cubicTo(this.f84393b, this.f84394c, this.f84395d, this.f84396e, this.f84397f, this.f84398g);
            path.transform(matrix);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class PathLineOperation extends PathOperation {

        /* JADX INFO: renamed from: b */
        private float f84399b;

        /* JADX INFO: renamed from: c */
        private float f84400c;

        @Override // com.google.android.material.shape.ShapePath.PathOperation
        /* JADX INFO: renamed from: a */
        public void mo77715a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f84401a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f84399b, this.f84400c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static abstract class PathOperation {

        /* JADX INFO: renamed from: a */
        protected final Matrix f84401a = new Matrix();

        /* JADX INFO: renamed from: a */
        public abstract void mo77715a(Matrix matrix, Path path);
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class PathQuadOperation extends PathOperation {

        /* JADX INFO: renamed from: b */
        public float f84402b;

        /* JADX INFO: renamed from: c */
        public float f84403c;

        /* JADX INFO: renamed from: d */
        public float f84404d;

        /* JADX INFO: renamed from: e */
        public float f84405e;

        /* JADX INFO: renamed from: b */
        private float m77720b() {
            return this.f84402b;
        }

        /* JADX INFO: renamed from: c */
        private float m77721c() {
            return this.f84403c;
        }

        /* JADX INFO: renamed from: d */
        private float m77722d() {
            return this.f84404d;
        }

        /* JADX INFO: renamed from: e */
        private float m77723e() {
            return this.f84405e;
        }

        @Override // com.google.android.material.shape.ShapePath.PathOperation
        /* JADX INFO: renamed from: a */
        public void mo77715a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f84401a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.quadTo(m77720b(), m77721c(), m77722d(), m77723e());
            path.transform(matrix);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static abstract class ShadowCompatOperation {

        /* JADX INFO: renamed from: b */
        static final Matrix f84406b = new Matrix();

        /* JADX INFO: renamed from: a */
        final Matrix f84407a = new Matrix();

        ShadowCompatOperation() {
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo77690a(Matrix matrix, ShadowRenderer shadowRenderer, int i3, Canvas canvas);

        /* JADX INFO: renamed from: b */
        public final void m77724b(ShadowRenderer shadowRenderer, int i3, Canvas canvas) {
            mo77690a(f84406b, shadowRenderer, i3, canvas);
        }
    }

    public ShapePath() {
        m77688o(0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: b */
    private void m77668b(float f3) {
        if (m77670g() == f3) {
            return;
        }
        float fM77670g = ((f3 - m77670g()) + 360.0f) % 360.0f;
        if (fM77670g > 180.0f) {
            return;
        }
        PathArcOperation pathArcOperation = new PathArcOperation(m77682i(), m77683j(), m77682i(), m77683j());
        pathArcOperation.m77712s(m77670g());
        pathArcOperation.m77713t(fM77670g);
        this.f84373h.add(new ArcShadowOperation(pathArcOperation));
        m77672q(f3);
    }

    /* JADX INFO: renamed from: c */
    private void m77669c(ShadowCompatOperation shadowCompatOperation, float f3, float f4) {
        m77668b(f3);
        this.f84373h.add(shadowCompatOperation);
        m77672q(f4);
    }

    /* JADX INFO: renamed from: g */
    private float m77670g() {
        return this.f84370e;
    }

    /* JADX INFO: renamed from: h */
    private float m77671h() {
        return this.f84371f;
    }

    /* JADX INFO: renamed from: q */
    private void m77672q(float f3) {
        this.f84370e = f3;
    }

    /* JADX INFO: renamed from: r */
    private void m77673r(float f3) {
        this.f84371f = f3;
    }

    /* JADX INFO: renamed from: s */
    private void m77674s(float f3) {
        this.f84368c = f3;
    }

    /* JADX INFO: renamed from: t */
    private void m77675t(float f3) {
        this.f84369d = f3;
    }

    /* JADX INFO: renamed from: u */
    private void m77676u(float f3) {
        this.f84366a = f3;
    }

    /* JADX INFO: renamed from: v */
    private void m77677v(float f3) {
        this.f84367b = f3;
    }

    /* JADX INFO: renamed from: a */
    public void m77678a(float f3, float f4, float f5, float f6, float f7, float f8) {
        PathArcOperation pathArcOperation = new PathArcOperation(f3, f4, f5, f6);
        pathArcOperation.m77712s(f7);
        pathArcOperation.m77713t(f8);
        this.f84372g.add(pathArcOperation);
        ArcShadowOperation arcShadowOperation = new ArcShadowOperation(pathArcOperation);
        float f9 = f7 + f8;
        boolean z2 = f8 < 0.0f;
        if (z2) {
            f7 = (f7 + 180.0f) % 360.0f;
        }
        m77669c(arcShadowOperation, f7, z2 ? (180.0f + f9) % 360.0f : f9);
        double d3 = f9;
        m77674s(((f3 + f5) * 0.5f) + (((f5 - f3) / 2.0f) * ((float) Math.cos(Math.toRadians(d3)))));
        m77675t(((f4 + f6) * 0.5f) + (((f6 - f4) / 2.0f) * ((float) Math.sin(Math.toRadians(d3)))));
    }

    /* JADX INFO: renamed from: d */
    public void m77679d(Matrix matrix, Path path) {
        int size = this.f84372g.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((PathOperation) this.f84372g.get(i3)).mo77715a(matrix, path);
        }
    }

    /* JADX INFO: renamed from: e */
    boolean m77680e() {
        return this.f84374i;
    }

    /* JADX INFO: renamed from: f */
    ShadowCompatOperation m77681f(Matrix matrix) {
        m77668b(m77671h());
        final Matrix matrix2 = new Matrix(matrix);
        final ArrayList arrayList = new ArrayList(this.f84373h);
        return new ShadowCompatOperation() { // from class: com.google.android.material.shape.ShapePath.1
            @Override // com.google.android.material.shape.ShapePath.ShadowCompatOperation
            /* JADX INFO: renamed from: a */
            public void mo77690a(Matrix matrix3, ShadowRenderer shadowRenderer, int i3, Canvas canvas) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((ShadowCompatOperation) it.next()).mo77690a(matrix2, shadowRenderer, i3, canvas);
                }
            }
        };
    }

    /* JADX INFO: renamed from: i */
    float m77682i() {
        return this.f84368c;
    }

    /* JADX INFO: renamed from: j */
    float m77683j() {
        return this.f84369d;
    }

    /* JADX INFO: renamed from: k */
    float m77684k() {
        return this.f84366a;
    }

    /* JADX INFO: renamed from: l */
    float m77685l() {
        return this.f84367b;
    }

    /* JADX INFO: renamed from: m */
    public void m77686m(float f3, float f4) {
        PathLineOperation pathLineOperation = new PathLineOperation();
        pathLineOperation.f84399b = f3;
        pathLineOperation.f84400c = f4;
        this.f84372g.add(pathLineOperation);
        LineShadowOperation lineShadowOperation = new LineShadowOperation(pathLineOperation, m77682i(), m77683j());
        m77669c(lineShadowOperation, lineShadowOperation.m77694c() + 270.0f, lineShadowOperation.m77694c() + 270.0f);
        m77674s(f3);
        m77675t(f4);
    }

    /* JADX INFO: renamed from: n */
    public void m77687n(float f3, float f4, float f5, float f6) {
        if ((Math.abs(f3 - m77682i()) < 0.001f && Math.abs(f4 - m77683j()) < 0.001f) || (Math.abs(f3 - f5) < 0.001f && Math.abs(f4 - f6) < 0.001f)) {
            m77686m(f5, f6);
            return;
        }
        PathLineOperation pathLineOperation = new PathLineOperation();
        pathLineOperation.f84399b = f3;
        pathLineOperation.f84400c = f4;
        this.f84372g.add(pathLineOperation);
        PathLineOperation pathLineOperation2 = new PathLineOperation();
        pathLineOperation2.f84399b = f5;
        pathLineOperation2.f84400c = f6;
        this.f84372g.add(pathLineOperation2);
        InnerCornerShadowOperation innerCornerShadowOperation = new InnerCornerShadowOperation(pathLineOperation, pathLineOperation2, m77682i(), m77683j());
        if (innerCornerShadowOperation.m77693e() > 0.0f) {
            m77686m(f3, f4);
            m77686m(f5, f6);
        } else {
            m77669c(innerCornerShadowOperation, innerCornerShadowOperation.m77692d() + 270.0f, innerCornerShadowOperation.m77691c() + 270.0f);
            m77674s(f5);
            m77675t(f6);
        }
    }

    /* JADX INFO: renamed from: o */
    public void m77688o(float f3, float f4) {
        m77689p(f3, f4, 270.0f, 0.0f);
    }

    /* JADX INFO: renamed from: p */
    public void m77689p(float f3, float f4, float f5, float f6) {
        m77676u(f3);
        m77677v(f4);
        m77674s(f3);
        m77675t(f4);
        m77672q(f5);
        m77673r((f5 + f6) % 360.0f);
        this.f84372g.clear();
        this.f84373h.clear();
        this.f84374i = false;
    }
}
