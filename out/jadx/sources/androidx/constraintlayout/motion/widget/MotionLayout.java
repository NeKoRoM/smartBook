package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Flow;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.core.widgets.Placeholder;
import androidx.constraintlayout.core.widgets.VirtualLayout;
import androidx.constraintlayout.motion.utils.StopLogic;
import androidx.constraintlayout.motion.utils.ViewState;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayoutStates;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.StateSet;
import androidx.core.view.NestedScrollingParent3;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes14.dex */
public class MotionLayout extends ConstraintLayout implements NestedScrollingParent3 {

    /* JADX INFO: renamed from: E0 */
    public static boolean f33571E0;

    /* JADX INFO: renamed from: A */
    private boolean f33572A;

    /* JADX INFO: renamed from: A0 */
    private RectF f33573A0;

    /* JADX INFO: renamed from: B */
    private StopLogic f33574B;

    /* JADX INFO: renamed from: B0 */
    private View f33575B0;

    /* JADX INFO: renamed from: C */
    private DecelerateInterpolator f33576C;

    /* JADX INFO: renamed from: C0 */
    private Matrix f33577C0;

    /* JADX INFO: renamed from: D */
    private DesignTool f33578D;

    /* JADX INFO: renamed from: D0 */
    ArrayList f33579D0;

    /* JADX INFO: renamed from: E */
    int f33580E;

    /* JADX INFO: renamed from: F */
    int f33581F;

    /* JADX INFO: renamed from: G */
    int f33582G;

    /* JADX INFO: renamed from: H */
    int f33583H;

    /* JADX INFO: renamed from: I */
    boolean f33584I;

    /* JADX INFO: renamed from: J */
    float f33585J;

    /* JADX INFO: renamed from: K */
    float f33586K;

    /* JADX INFO: renamed from: L */
    long f33587L;

    /* JADX INFO: renamed from: M */
    float f33588M;

    /* JADX INFO: renamed from: N */
    private boolean f33589N;

    /* JADX INFO: renamed from: O */
    private ArrayList f33590O;

    /* JADX INFO: renamed from: P */
    private ArrayList f33591P;

    /* JADX INFO: renamed from: Q */
    private ArrayList f33592Q;

    /* JADX INFO: renamed from: R */
    private CopyOnWriteArrayList f33593R;

    /* JADX INFO: renamed from: S */
    private int f33594S;

    /* JADX INFO: renamed from: T */
    private long f33595T;

    /* JADX INFO: renamed from: U */
    private float f33596U;

    /* JADX INFO: renamed from: V */
    private int f33597V;

    /* JADX INFO: renamed from: W */
    private float f33598W;

    /* JADX INFO: renamed from: a0 */
    boolean f33599a0;

    /* JADX INFO: renamed from: b */
    MotionScene f33600b;

    /* JADX INFO: renamed from: b0 */
    protected boolean f33601b0;

    /* JADX INFO: renamed from: c */
    Interpolator f33602c;

    /* JADX INFO: renamed from: c0 */
    int f33603c0;

    /* JADX INFO: renamed from: d */
    Interpolator f33604d;

    /* JADX INFO: renamed from: d0 */
    int f33605d0;

    /* JADX INFO: renamed from: e0 */
    int f33606e0;

    /* JADX INFO: renamed from: f */
    float f33607f;

    /* JADX INFO: renamed from: f0 */
    int f33608f0;

    /* JADX INFO: renamed from: g */
    private int f33609g;

    /* JADX INFO: renamed from: g0 */
    int f33610g0;

    /* JADX INFO: renamed from: h */
    int f33611h;

    /* JADX INFO: renamed from: h0 */
    int f33612h0;

    /* JADX INFO: renamed from: i */
    private int f33613i;

    /* JADX INFO: renamed from: i0 */
    float f33614i0;

    /* JADX INFO: renamed from: j */
    private int f33615j;

    /* JADX INFO: renamed from: j0 */
    private KeyCache f33616j0;

    /* JADX INFO: renamed from: k */
    private int f33617k;

    /* JADX INFO: renamed from: k0 */
    private boolean f33618k0;

    /* JADX INFO: renamed from: l */
    private boolean f33619l;

    /* JADX INFO: renamed from: l0 */
    private StateCache f33620l0;

    /* JADX INFO: renamed from: m */
    HashMap f33621m;

    /* JADX INFO: renamed from: m0 */
    private Runnable f33622m0;

    /* JADX INFO: renamed from: n */
    private long f33623n;

    /* JADX INFO: renamed from: n0 */
    private int[] f33624n0;

    /* JADX INFO: renamed from: o */
    private float f33625o;

    /* JADX INFO: renamed from: o0 */
    int f33626o0;

    /* JADX INFO: renamed from: p */
    float f33627p;

    /* JADX INFO: renamed from: p0 */
    private boolean f33628p0;

    /* JADX INFO: renamed from: q */
    float f33629q;

    /* JADX INFO: renamed from: q0 */
    int f33630q0;

    /* JADX INFO: renamed from: r */
    private long f33631r;

    /* JADX INFO: renamed from: r0 */
    HashMap f33632r0;

    /* JADX INFO: renamed from: s */
    float f33633s;

    /* JADX INFO: renamed from: s0 */
    private int f33634s0;

    /* JADX INFO: renamed from: t */
    private boolean f33635t;

    /* JADX INFO: renamed from: t0 */
    private int f33636t0;

    /* JADX INFO: renamed from: u */
    boolean f33637u;

    /* JADX INFO: renamed from: u0 */
    private int f33638u0;

    /* JADX INFO: renamed from: v */
    private TransitionListener f33639v;

    /* JADX INFO: renamed from: v0 */
    Rect f33640v0;

    /* JADX INFO: renamed from: w */
    private float f33641w;

    /* JADX INFO: renamed from: w0 */
    private boolean f33642w0;

    /* JADX INFO: renamed from: x */
    private float f33643x;

    /* JADX INFO: renamed from: x0 */
    TransitionState f33644x0;

    /* JADX INFO: renamed from: y */
    int f33645y;

    /* JADX INFO: renamed from: y0 */
    Model f33646y0;

    /* JADX INFO: renamed from: z */
    DevModeDraw f33647z;

    /* JADX INFO: renamed from: z0 */
    private boolean f33648z0;

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$2 */
    /* JADX INFO: loaded from: classes.dex */
    class RunnableC19182 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ MotionLayout f33650b;

        @Override // java.lang.Runnable
        public void run() {
            this.f33650b.f33628p0 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$5 */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class C19215 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f33653a;

        static {
            int[] iArr = new int[TransitionState.values().length];
            f33653a = iArr;
            try {
                iArr[TransitionState.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33653a[TransitionState.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33653a[TransitionState.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33653a[TransitionState.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    class DecelerateInterpolator extends MotionInterpolator {

        /* JADX INFO: renamed from: a */
        float f33654a;

        /* JADX INFO: renamed from: b */
        float f33655b;

        /* JADX INFO: renamed from: c */
        float f33656c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ MotionLayout f33657d;

        @Override // androidx.constraintlayout.motion.widget.MotionInterpolator
        /* JADX INFO: renamed from: a */
        public float mo25578a() {
            return this.f33657d.f33607f;
        }

        /* JADX INFO: renamed from: b */
        public void m25869b(float f3, float f4, float f5) {
            this.f33654a = f3;
            this.f33655b = f4;
            this.f33656c = f5;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f3) {
            float f4;
            float f5;
            float f6 = this.f33654a;
            if (f6 > 0.0f) {
                float f7 = this.f33656c;
                if (f6 / f7 < f3) {
                    f3 = f6 / f7;
                }
                this.f33657d.f33607f = f6 - (f7 * f3);
                f4 = (f6 * f3) - (((f7 * f3) * f3) / 2.0f);
                f5 = this.f33655b;
            } else {
                float f8 = this.f33656c;
                if ((-f6) / f8 < f3) {
                    f3 = (-f6) / f8;
                }
                this.f33657d.f33607f = (f8 * f3) + f6;
                f4 = (f6 * f3) + (((f8 * f3) * f3) / 2.0f);
                f5 = this.f33655b;
            }
            return f4 + f5;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private class DevModeDraw {

        /* JADX INFO: renamed from: a */
        float[] f33658a;

        /* JADX INFO: renamed from: b */
        int[] f33659b;

        /* JADX INFO: renamed from: c */
        float[] f33660c;

        /* JADX INFO: renamed from: d */
        Path f33661d;

        /* JADX INFO: renamed from: e */
        Paint f33662e;

        /* JADX INFO: renamed from: f */
        Paint f33663f;

        /* JADX INFO: renamed from: g */
        Paint f33664g;

        /* JADX INFO: renamed from: h */
        Paint f33665h;

        /* JADX INFO: renamed from: i */
        Paint f33666i;

        /* JADX INFO: renamed from: j */
        private float[] f33667j;

        /* JADX INFO: renamed from: p */
        DashPathEffect f33673p;

        /* JADX INFO: renamed from: q */
        int f33674q;

        /* JADX INFO: renamed from: t */
        int f33677t;

        /* JADX INFO: renamed from: k */
        final int f33668k = -21965;

        /* JADX INFO: renamed from: l */
        final int f33669l = -2067046;

        /* JADX INFO: renamed from: m */
        final int f33670m = -13391360;

        /* JADX INFO: renamed from: n */
        final int f33671n = 1996488704;

        /* JADX INFO: renamed from: o */
        final int f33672o = 10;

        /* JADX INFO: renamed from: r */
        Rect f33675r = new Rect();

        /* JADX INFO: renamed from: s */
        boolean f33676s = false;

        public DevModeDraw() {
            this.f33677t = 1;
            Paint paint = new Paint();
            this.f33662e = paint;
            paint.setAntiAlias(true);
            this.f33662e.setColor(-21965);
            this.f33662e.setStrokeWidth(2.0f);
            Paint paint2 = this.f33662e;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f33663f = paint3;
            paint3.setAntiAlias(true);
            this.f33663f.setColor(-2067046);
            this.f33663f.setStrokeWidth(2.0f);
            this.f33663f.setStyle(style);
            Paint paint4 = new Paint();
            this.f33664g = paint4;
            paint4.setAntiAlias(true);
            this.f33664g.setColor(-13391360);
            this.f33664g.setStrokeWidth(2.0f);
            this.f33664g.setStyle(style);
            Paint paint5 = new Paint();
            this.f33665h = paint5;
            paint5.setAntiAlias(true);
            this.f33665h.setColor(-13391360);
            this.f33665h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f33667j = new float[8];
            Paint paint6 = new Paint();
            this.f33666i = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.f33673p = dashPathEffect;
            this.f33664g.setPathEffect(dashPathEffect);
            this.f33660c = new float[100];
            this.f33659b = new int[50];
            if (this.f33676s) {
                this.f33662e.setStrokeWidth(8.0f);
                this.f33666i.setStrokeWidth(8.0f);
                this.f33663f.setStrokeWidth(8.0f);
                this.f33677t = 4;
            }
        }

        /* JADX INFO: renamed from: c */
        private void m25870c(Canvas canvas) {
            canvas.drawLines(this.f33658a, this.f33662e);
        }

        /* JADX INFO: renamed from: d */
        private void m25871d(Canvas canvas) {
            boolean z2 = false;
            boolean z3 = false;
            for (int i3 = 0; i3 < this.f33674q; i3++) {
                int i4 = this.f33659b[i3];
                if (i4 == 1) {
                    z2 = true;
                }
                if (i4 == 0) {
                    z3 = true;
                }
            }
            if (z2) {
                m25874g(canvas);
            }
            if (z3) {
                m25872e(canvas);
            }
        }

        /* JADX INFO: renamed from: e */
        private void m25872e(Canvas canvas) {
            float[] fArr = this.f33658a;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f3, f5), Math.max(f4, f6), Math.max(f3, f5), Math.max(f4, f6), this.f33664g);
            canvas.drawLine(Math.min(f3, f5), Math.min(f4, f6), Math.min(f3, f5), Math.max(f4, f6), this.f33664g);
        }

        /* JADX INFO: renamed from: f */
        private void m25873f(Canvas canvas, float f3, float f4) {
            float[] fArr = this.f33658a;
            float f5 = fArr[0];
            float f6 = fArr[1];
            float f7 = fArr[fArr.length - 2];
            float f8 = fArr[fArr.length - 1];
            float fMin = Math.min(f5, f7);
            float fMax = Math.max(f6, f8);
            float fMin2 = f3 - Math.min(f5, f7);
            float fMax2 = Math.max(f6, f8) - f4;
            String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f7 - f5))) + 0.5d)) / 100.0f);
            m25881l(str, this.f33665h);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.f33675r.width() / 2)) + fMin, f4 - 20.0f, this.f33665h);
            canvas.drawLine(f3, f4, Math.min(f5, f7), f4, this.f33664g);
            String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f8 - f6))) + 0.5d)) / 100.0f);
            m25881l(str2, this.f33665h);
            canvas.drawText(str2, f3 + 5.0f, fMax - ((fMax2 / 2.0f) - (this.f33675r.height() / 2)), this.f33665h);
            canvas.drawLine(f3, f4, f3, Math.max(f6, f8), this.f33664g);
        }

        /* JADX INFO: renamed from: g */
        private void m25874g(Canvas canvas) {
            float[] fArr = this.f33658a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f33664g);
        }

        /* JADX INFO: renamed from: h */
        private void m25875h(Canvas canvas, float f3, float f4) {
            float[] fArr = this.f33658a;
            float f5 = fArr[0];
            float f6 = fArr[1];
            float f7 = fArr[fArr.length - 2];
            float f8 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f5 - f7, f6 - f8);
            float f9 = f7 - f5;
            float f10 = f8 - f6;
            float f11 = (((f3 - f5) * f9) + ((f4 - f6) * f10)) / (fHypot * fHypot);
            float f12 = f5 + (f9 * f11);
            float f13 = f6 + (f11 * f10);
            Path path = new Path();
            path.moveTo(f3, f4);
            path.lineTo(f12, f13);
            float fHypot2 = (float) Math.hypot(f12 - f3, f13 - f4);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            m25881l(str, this.f33665h);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.f33675r.width() / 2), -20.0f, this.f33665h);
            canvas.drawLine(f3, f4, f12, f13, this.f33664g);
        }

        /* JADX INFO: renamed from: i */
        private void m25876i(Canvas canvas, float f3, float f4, int i3, int i4) {
            String str = "" + (((int) (((double) (((f3 - (i3 / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i3))) + 0.5d)) / 100.0f);
            m25881l(str, this.f33665h);
            canvas.drawText(str, ((f3 / 2.0f) - (this.f33675r.width() / 2)) + 0.0f, f4 - 20.0f, this.f33665h);
            canvas.drawLine(f3, f4, Math.min(0.0f, 1.0f), f4, this.f33664g);
            String str2 = "" + (((int) (((double) (((f4 - (i4 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i4))) + 0.5d)) / 100.0f);
            m25881l(str2, this.f33665h);
            canvas.drawText(str2, f3 + 5.0f, 0.0f - ((f4 / 2.0f) - (this.f33675r.height() / 2)), this.f33665h);
            canvas.drawLine(f3, f4, f3, Math.max(0.0f, 1.0f), this.f33664g);
        }

        /* JADX INFO: renamed from: j */
        private void m25877j(Canvas canvas, MotionController motionController) {
            this.f33661d.reset();
            for (int i3 = 0; i3 <= 50; i3++) {
                motionController.m25783e(i3 / 50, this.f33667j, 0);
                Path path = this.f33661d;
                float[] fArr = this.f33667j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f33661d;
                float[] fArr2 = this.f33667j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f33661d;
                float[] fArr3 = this.f33667j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f33661d;
                float[] fArr4 = this.f33667j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f33661d.close();
            }
            this.f33662e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f33661d, this.f33662e);
            canvas.translate(-2.0f, -2.0f);
            this.f33662e.setColor(-65536);
            canvas.drawPath(this.f33661d, this.f33662e);
        }

        /* JADX INFO: renamed from: k */
        private void m25878k(Canvas canvas, int i3, int i4, MotionController motionController) {
            int width;
            int height;
            View view = motionController.f33541b;
            if (view != null) {
                width = view.getWidth();
                height = motionController.f33541b.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            for (int i5 = 1; i5 < i4 - 1; i5++) {
                if (i3 != 4 || this.f33659b[i5 - 1] != 0) {
                    float[] fArr = this.f33660c;
                    int i6 = i5 * 2;
                    float f3 = fArr[i6];
                    float f4 = fArr[i6 + 1];
                    this.f33661d.reset();
                    this.f33661d.moveTo(f3, f4 + 10.0f);
                    this.f33661d.lineTo(f3 + 10.0f, f4);
                    this.f33661d.lineTo(f3, f4 - 10.0f);
                    this.f33661d.lineTo(f3 - 10.0f, f4);
                    this.f33661d.close();
                    int i7 = i5 - 1;
                    motionController.m25793q(i7);
                    if (i3 == 4) {
                        int i8 = this.f33659b[i7];
                        if (i8 == 1) {
                            m25875h(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else if (i8 == 0) {
                            m25873f(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else {
                            if (i8 == 2) {
                                m25876i(canvas, f3 - 0.0f, f4 - 0.0f, width, height);
                            }
                            canvas.drawPath(this.f33661d, this.f33666i);
                        }
                        canvas.drawPath(this.f33661d, this.f33666i);
                    } else {
                        f4 = f4;
                        f3 = f3;
                    }
                    if (i3 == 2) {
                        m25875h(canvas, f3 - 0.0f, f4 - 0.0f);
                    }
                    if (i3 == 3) {
                        m25873f(canvas, f3 - 0.0f, f4 - 0.0f);
                    }
                    if (i3 == 6) {
                        m25876i(canvas, f3 - 0.0f, f4 - 0.0f, width, height);
                    }
                    canvas.drawPath(this.f33661d, this.f33666i);
                }
            }
            float[] fArr2 = this.f33658a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f33663f);
                float[] fArr3 = this.f33658a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f33663f);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m25879a(Canvas canvas, HashMap map, int i3, int i4) {
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (i4 & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.f33613i) + StringUtils.PROCESS_POSTFIX_DELIMITER + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.f33665h);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.f33662e);
            }
            for (MotionController motionController : map.values()) {
                int iM25790m = motionController.m25790m();
                if (i4 > 0 && iM25790m == 0) {
                    iM25790m = 1;
                }
                if (iM25790m != 0) {
                    this.f33674q = motionController.m25781c(this.f33660c, this.f33659b);
                    if (iM25790m >= 1) {
                        int i5 = i3 / 16;
                        float[] fArr = this.f33658a;
                        if (fArr == null || fArr.length != i5 * 2) {
                            this.f33658a = new float[i5 * 2];
                            this.f33661d = new Path();
                        }
                        int i6 = this.f33677t;
                        canvas.translate(i6, i6);
                        this.f33662e.setColor(1996488704);
                        this.f33666i.setColor(1996488704);
                        this.f33663f.setColor(1996488704);
                        this.f33664g.setColor(1996488704);
                        motionController.m25782d(this.f33658a, i5);
                        m25880b(canvas, iM25790m, this.f33674q, motionController);
                        this.f33662e.setColor(-21965);
                        this.f33663f.setColor(-2067046);
                        this.f33666i.setColor(-2067046);
                        this.f33664g.setColor(-13391360);
                        int i7 = this.f33677t;
                        canvas.translate(-i7, -i7);
                        m25880b(canvas, iM25790m, this.f33674q, motionController);
                        if (iM25790m == 5) {
                            m25877j(canvas, motionController);
                        }
                    }
                }
            }
            canvas.restore();
        }

        /* JADX INFO: renamed from: b */
        public void m25880b(Canvas canvas, int i3, int i4, MotionController motionController) {
            if (i3 == 4) {
                m25871d(canvas);
            }
            if (i3 == 2) {
                m25874g(canvas);
            }
            if (i3 == 3) {
                m25872e(canvas);
            }
            m25870c(canvas);
            m25878k(canvas, i3, i4, motionController);
        }

        /* JADX INFO: renamed from: l */
        void m25881l(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f33675r);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    class Model {

        /* JADX INFO: renamed from: a */
        ConstraintWidgetContainer f33679a;

        /* JADX INFO: renamed from: b */
        ConstraintWidgetContainer f33680b;

        /* JADX INFO: renamed from: c */
        ConstraintSet f33681c;

        /* JADX INFO: renamed from: d */
        ConstraintSet f33682d;

        /* JADX INFO: renamed from: e */
        int f33683e;

        /* JADX INFO: renamed from: f */
        int f33684f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ MotionLayout f33685g;

        /* JADX INFO: renamed from: b */
        private void m25882b(int i3, int i4) {
            int optimizationLevel = this.f33685g.getOptimizationLevel();
            MotionLayout motionLayout = this.f33685g;
            if (motionLayout.f33611h == motionLayout.getStartState()) {
                MotionLayout motionLayout2 = this.f33685g;
                ConstraintWidgetContainer constraintWidgetContainer = this.f33680b;
                ConstraintSet constraintSet = this.f33682d;
                motionLayout2.resolveSystem(constraintWidgetContainer, optimizationLevel, (constraintSet == null || constraintSet.f34098d == 0) ? i3 : i4, (constraintSet == null || constraintSet.f34098d == 0) ? i4 : i3);
                ConstraintSet constraintSet2 = this.f33681c;
                if (constraintSet2 != null) {
                    MotionLayout motionLayout3 = this.f33685g;
                    ConstraintWidgetContainer constraintWidgetContainer2 = this.f33679a;
                    int i5 = constraintSet2.f34098d;
                    int i6 = i5 == 0 ? i3 : i4;
                    if (i5 == 0) {
                        i3 = i4;
                    }
                    motionLayout3.resolveSystem(constraintWidgetContainer2, optimizationLevel, i6, i3);
                    return;
                }
                return;
            }
            ConstraintSet constraintSet3 = this.f33681c;
            if (constraintSet3 != null) {
                MotionLayout motionLayout4 = this.f33685g;
                ConstraintWidgetContainer constraintWidgetContainer3 = this.f33679a;
                int i7 = constraintSet3.f34098d;
                motionLayout4.resolveSystem(constraintWidgetContainer3, optimizationLevel, i7 == 0 ? i3 : i4, i7 == 0 ? i4 : i3);
            }
            MotionLayout motionLayout5 = this.f33685g;
            ConstraintWidgetContainer constraintWidgetContainer4 = this.f33680b;
            ConstraintSet constraintSet4 = this.f33682d;
            int i8 = (constraintSet4 == null || constraintSet4.f34098d == 0) ? i3 : i4;
            if (constraintSet4 == null || constraintSet4.f34098d == 0) {
                i3 = i4;
            }
            motionLayout5.resolveSystem(constraintWidgetContainer4, optimizationLevel, i8, i3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: j */
        private void m25883j(ConstraintWidgetContainer constraintWidgetContainer, ConstraintSet constraintSet) {
            SparseArray sparseArray = new SparseArray();
            Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, constraintWidgetContainer);
            sparseArray.put(this.f33685g.getId(), constraintWidgetContainer);
            if (constraintSet != null && constraintSet.f34098d != 0) {
                MotionLayout motionLayout = this.f33685g;
                motionLayout.resolveSystem(this.f33680b, motionLayout.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(this.f33685g.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f33685g.getWidth(), 1073741824));
            }
            for (ConstraintWidget constraintWidget : constraintWidgetContainer.m25465z1()) {
                constraintWidget.m25230G0(true);
                sparseArray.put(((View) constraintWidget.m25316u()).getId(), constraintWidget);
            }
            for (ConstraintWidget constraintWidget2 : constraintWidgetContainer.m25465z1()) {
                View view = (View) constraintWidget2.m25316u();
                constraintSet.m26174l(view.getId(), layoutParams);
                constraintWidget2.m25310r1(constraintSet.m26162E(view.getId()));
                constraintWidget2.m25253S0(constraintSet.m26158A(view.getId()));
                if (view instanceof ConstraintHelper) {
                    constraintSet.m26172j((ConstraintHelper) view, constraintWidget2, layoutParams, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).m26118w();
                    }
                }
                layoutParams.resolveLayoutDirection(this.f33685g.getLayoutDirection());
                this.f33685g.applyConstraintsFromLayoutParams(false, view, constraintWidget2, layoutParams, sparseArray);
                if (constraintSet.m26161D(view.getId()) == 1) {
                    constraintWidget2.m25308q1(view.getVisibility());
                } else {
                    constraintWidget2.m25308q1(constraintSet.m26160C(view.getId()));
                }
            }
            for (ConstraintWidget constraintWidget3 : constraintWidgetContainer.m25465z1()) {
                if (constraintWidget3 instanceof VirtualLayout) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) constraintWidget3.m25316u();
                    Helper helper = (Helper) constraintWidget3;
                    constraintHelper.mo25575u(constraintWidgetContainer, helper, sparseArray);
                    ((VirtualLayout) helper).m25441B1();
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:26:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:27:0x0108  */
        /* JADX WARN: Code duplicated, block: B:29:0x010e  */
        /* JADX WARN: Code duplicated, block: B:42:0x013c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x013c A[SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:29:0x010e, please report this as an issue */
        /* JADX INFO: renamed from: a */
        public void m25884a() {
            ConstraintWidget constraintWidgetM25886d;
            int childCount = this.f33685g.getChildCount();
            this.f33685g.f33621m.clear();
            SparseArray sparseArray = new SparseArray();
            int[] iArr = new int[childCount];
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = this.f33685g.getChildAt(i3);
                MotionController motionController = new MotionController(childAt);
                int id = childAt.getId();
                iArr[i3] = id;
                sparseArray.put(id, motionController);
                this.f33685g.f33621m.put(childAt, motionController);
            }
            int i4 = 0;
            while (i4 < childCount) {
                View childAt2 = this.f33685g.getChildAt(i4);
                MotionController motionController2 = (MotionController) this.f33685g.f33621m.get(childAt2);
                if (motionController2 == null) {
                    sparseArray = sparseArray;
                } else {
                    if (this.f33681c != null) {
                        ConstraintWidget constraintWidgetM25886d2 = m25886d(this.f33679a, childAt2);
                        if (constraintWidgetM25886d2 != null) {
                            motionController2.m25774F(this.f33685g.m25826j0(constraintWidgetM25886d2), this.f33681c, this.f33685g.getWidth(), this.f33685g.getHeight());
                        } else if (this.f33685g.f33645y != 0) {
                            Log.e("MotionLayout", Debug.m25599b() + "no widget for  " + Debug.m25601d(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    } else {
                        if (this.f33685g.f33628p0) {
                            ViewState viewState = (ViewState) this.f33685g.f33632r0.get(childAt2);
                            MotionLayout motionLayout = this.f33685g;
                            motionController2.m25775G(viewState, childAt2, motionLayout.f33630q0, motionLayout.f33634s0, this.f33685g.f33636t0);
                        }
                        if (this.f33682d == null) {
                            constraintWidgetM25886d = m25886d(this.f33680b, childAt2);
                            if (constraintWidgetM25886d != null) {
                                motionController2.m25771C(this.f33685g.m25826j0(constraintWidgetM25886d), this.f33682d, this.f33685g.getWidth(), this.f33685g.getHeight());
                            } else if (this.f33685g.f33645y != 0) {
                                Log.e("MotionLayout", Debug.m25599b() + "no widget for  " + Debug.m25601d(childAt2) + " (" + childAt2.getClass().getName() + ")");
                            }
                        }
                    }
                    if (this.f33682d == null) {
                        constraintWidgetM25886d = m25886d(this.f33680b, childAt2);
                        if (constraintWidgetM25886d != null) {
                            motionController2.m25771C(this.f33685g.m25826j0(constraintWidgetM25886d), this.f33682d, this.f33685g.getWidth(), this.f33685g.getHeight());
                        } else if (this.f33685g.f33645y != 0) {
                            Log.e("MotionLayout", Debug.m25599b() + "no widget for  " + Debug.m25601d(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                }
                i4++;
                sparseArray = sparseArray;
            }
            SparseArray sparseArray2 = sparseArray;
            int i5 = 0;
            while (i5 < childCount) {
                SparseArray sparseArray3 = sparseArray2;
                MotionController motionController3 = (MotionController) sparseArray3.get(iArr[i5]);
                int iM25785h = motionController3.m25785h();
                if (iM25785h != -1) {
                    motionController3.m25778J((MotionController) sparseArray3.get(iM25785h));
                }
                i5++;
                sparseArray2 = sparseArray3;
            }
        }

        /* JADX INFO: renamed from: c */
        void m25885c(ConstraintWidgetContainer constraintWidgetContainer, ConstraintWidgetContainer constraintWidgetContainer2) {
            ConstraintWidget helperWidget;
            ArrayList<ConstraintWidget> arrayListM25465z1 = constraintWidgetContainer.m25465z1();
            HashMap map = new HashMap();
            map.put(constraintWidgetContainer, constraintWidgetContainer2);
            constraintWidgetContainer2.m25465z1().clear();
            constraintWidgetContainer2.mo25182n(constraintWidgetContainer, map);
            for (ConstraintWidget constraintWidget : arrayListM25465z1) {
                if (constraintWidget instanceof androidx.constraintlayout.core.widgets.Barrier) {
                    helperWidget = new androidx.constraintlayout.core.widgets.Barrier();
                } else if (constraintWidget instanceof Guideline) {
                    helperWidget = new Guideline();
                } else if (constraintWidget instanceof Flow) {
                    helperWidget = new Flow();
                } else if (constraintWidget instanceof Placeholder) {
                    helperWidget = new Placeholder();
                } else {
                    helperWidget = constraintWidget instanceof Helper ? new HelperWidget() : new ConstraintWidget();
                }
                constraintWidgetContainer2.m25463a(helperWidget);
                map.put(constraintWidget, helperWidget);
            }
            for (ConstraintWidget constraintWidget2 : arrayListM25465z1) {
                ((ConstraintWidget) map.get(constraintWidget2)).mo25182n(constraintWidget2, map);
            }
        }

        /* JADX INFO: renamed from: d */
        ConstraintWidget m25886d(ConstraintWidgetContainer constraintWidgetContainer, View view) {
            if (constraintWidgetContainer.m25316u() == view) {
                return constraintWidgetContainer;
            }
            ArrayList arrayListM25465z1 = constraintWidgetContainer.m25465z1();
            int size = arrayListM25465z1.size();
            for (int i3 = 0; i3 < size; i3++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) arrayListM25465z1.get(i3);
                if (constraintWidget.m25316u() == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        void m25887e(ConstraintWidgetContainer constraintWidgetContainer, ConstraintSet constraintSet, ConstraintSet constraintSet2) {
            this.f33681c = constraintSet;
            this.f33682d = constraintSet2;
            this.f33679a = new ConstraintWidgetContainer();
            this.f33680b = new ConstraintWidgetContainer();
            this.f33679a.m25361e2(((ConstraintLayout) this.f33685g).mLayoutWidget.m25350R1());
            this.f33680b.m25361e2(((ConstraintLayout) this.f33685g).mLayoutWidget.m25350R1());
            this.f33679a.m25462C1();
            this.f33680b.m25462C1();
            m25885c(((ConstraintLayout) this.f33685g).mLayoutWidget, this.f33679a);
            m25885c(((ConstraintLayout) this.f33685g).mLayoutWidget, this.f33680b);
            if (this.f33685g.f33629q > 0.5d) {
                if (constraintSet != null) {
                    m25883j(this.f33679a, constraintSet);
                }
                m25883j(this.f33680b, constraintSet2);
            } else {
                m25883j(this.f33680b, constraintSet2);
                if (constraintSet != null) {
                    m25883j(this.f33679a, constraintSet);
                }
            }
            this.f33679a.m25364h2(this.f33685g.isRtl());
            this.f33679a.m25366j2();
            this.f33680b.m25364h2(this.f33685g.isRtl());
            this.f33680b.m25366j2();
            ViewGroup.LayoutParams layoutParams = this.f33685g.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    ConstraintWidgetContainer constraintWidgetContainer2 = this.f33679a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    constraintWidgetContainer2.m25260W0(dimensionBehaviour);
                    this.f33680b.m25260W0(dimensionBehaviour);
                }
                if (layoutParams.height == -2) {
                    ConstraintWidgetContainer constraintWidgetContainer3 = this.f33679a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    constraintWidgetContainer3.m25299n1(dimensionBehaviour2);
                    this.f33680b.m25299n1(dimensionBehaviour2);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public boolean m25888f(int i3, int i4) {
            return (i3 == this.f33683e && i4 == this.f33684f) ? false : true;
        }

        /* JADX INFO: renamed from: g */
        public void m25889g(int i3, int i4) {
            int mode = View.MeasureSpec.getMode(i3);
            int mode2 = View.MeasureSpec.getMode(i4);
            MotionLayout motionLayout = this.f33685g;
            motionLayout.f33610g0 = mode;
            motionLayout.f33612h0 = mode2;
            motionLayout.getOptimizationLevel();
            m25882b(i3, i4);
            if (!(this.f33685g.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                m25882b(i3, i4);
                this.f33685g.f33603c0 = this.f33679a.m25267a0();
                this.f33685g.f33605d0 = this.f33679a.m25330z();
                this.f33685g.f33606e0 = this.f33680b.m25267a0();
                this.f33685g.f33608f0 = this.f33680b.m25330z();
                MotionLayout motionLayout2 = this.f33685g;
                motionLayout2.f33601b0 = (motionLayout2.f33603c0 == motionLayout2.f33606e0 && motionLayout2.f33605d0 == motionLayout2.f33608f0) ? false : true;
            }
            MotionLayout motionLayout3 = this.f33685g;
            int i5 = motionLayout3.f33603c0;
            int i6 = motionLayout3.f33605d0;
            int i7 = motionLayout3.f33610g0;
            if (i7 == Integer.MIN_VALUE || i7 == 0) {
                i5 = (int) (i5 + (motionLayout3.f33614i0 * (motionLayout3.f33606e0 - i5)));
            }
            int i8 = i5;
            int i9 = motionLayout3.f33612h0;
            if (i9 == Integer.MIN_VALUE || i9 == 0) {
                i6 = (int) (i6 + (motionLayout3.f33614i0 * (motionLayout3.f33608f0 - i6)));
            }
            this.f33685g.resolveMeasuredDimension(i3, i4, i8, i6, this.f33679a.m25358Z1() || this.f33680b.m25358Z1(), this.f33679a.m25356X1() || this.f33680b.m25356X1());
        }

        /* JADX INFO: renamed from: h */
        public void m25890h() {
            m25889g(this.f33685g.f33615j, this.f33685g.f33617k);
            this.f33685g.m25825i0();
        }

        /* JADX INFO: renamed from: i */
        public void m25891i(int i3, int i4) {
            this.f33683e = i3;
            this.f33684f = i4;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    protected interface MotionTracker {
        /* JADX INFO: renamed from: a */
        void mo25892a();

        /* JADX INFO: renamed from: b */
        void mo25893b(MotionEvent motionEvent);

        /* JADX INFO: renamed from: c */
        float mo25894c();

        /* JADX INFO: renamed from: d */
        void mo25895d(int i3);

        /* JADX INFO: renamed from: e */
        float mo25896e();
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class MyTracker implements MotionTracker {

        /* JADX INFO: renamed from: b */
        private static MyTracker f33686b = new MyTracker();

        /* JADX INFO: renamed from: a */
        VelocityTracker f33687a;

        private MyTracker() {
        }

        /* JADX INFO: renamed from: f */
        public static MyTracker m25897f() {
            f33686b.f33687a = VelocityTracker.obtain();
            return f33686b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        /* JADX INFO: renamed from: a */
        public void mo25892a() {
            VelocityTracker velocityTracker = this.f33687a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f33687a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        /* JADX INFO: renamed from: b */
        public void mo25893b(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f33687a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        /* JADX INFO: renamed from: c */
        public float mo25894c() {
            VelocityTracker velocityTracker = this.f33687a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        /* JADX INFO: renamed from: d */
        public void mo25895d(int i3) {
            VelocityTracker velocityTracker = this.f33687a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i3);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        /* JADX INFO: renamed from: e */
        public float mo25896e() {
            VelocityTracker velocityTracker = this.f33687a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    class StateCache {

        /* JADX INFO: renamed from: a */
        float f33688a = Float.NaN;

        /* JADX INFO: renamed from: b */
        float f33689b = Float.NaN;

        /* JADX INFO: renamed from: c */
        int f33690c = -1;

        /* JADX INFO: renamed from: d */
        int f33691d = -1;

        /* JADX INFO: renamed from: e */
        final String f33692e = "motion.progress";

        /* JADX INFO: renamed from: f */
        final String f33693f = "motion.velocity";

        /* JADX INFO: renamed from: g */
        final String f33694g = "motion.StartState";

        /* JADX INFO: renamed from: h */
        final String f33695h = "motion.EndState";

        StateCache() {
        }

        /* JADX INFO: renamed from: a */
        void m25898a() {
            int i3 = this.f33690c;
            if (i3 != -1 || this.f33691d != -1) {
                if (i3 == -1) {
                    MotionLayout.this.m25862o0(this.f33691d);
                } else {
                    int i4 = this.f33691d;
                    if (i4 == -1) {
                        MotionLayout.this.setState(i3, -1, -1);
                    } else {
                        MotionLayout.this.m25857h0(i3, i4);
                    }
                }
                MotionLayout.this.setState(TransitionState.SETUP);
            }
            if (Float.isNaN(this.f33689b)) {
                if (Float.isNaN(this.f33688a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.f33688a);
            } else {
                MotionLayout.this.m25856g0(this.f33688a, this.f33689b);
                this.f33688a = Float.NaN;
                this.f33689b = Float.NaN;
                this.f33690c = -1;
                this.f33691d = -1;
            }
        }

        /* JADX INFO: renamed from: b */
        public Bundle m25899b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f33688a);
            bundle.putFloat("motion.velocity", this.f33689b);
            bundle.putInt("motion.StartState", this.f33690c);
            bundle.putInt("motion.EndState", this.f33691d);
            return bundle;
        }

        /* JADX INFO: renamed from: c */
        public void m25900c() {
            this.f33691d = MotionLayout.this.f33613i;
            this.f33690c = MotionLayout.this.f33609g;
            this.f33689b = MotionLayout.this.getVelocity();
            this.f33688a = MotionLayout.this.getProgress();
        }

        /* JADX INFO: renamed from: d */
        public void m25901d(int i3) {
            this.f33691d = i3;
        }

        /* JADX INFO: renamed from: e */
        public void m25902e(float f3) {
            this.f33688a = f3;
        }

        /* JADX INFO: renamed from: f */
        public void m25903f(int i3) {
            this.f33690c = i3;
        }

        /* JADX INFO: renamed from: g */
        public void m25904g(Bundle bundle) {
            this.f33688a = bundle.getFloat("motion.progress");
            this.f33689b = bundle.getFloat("motion.velocity");
            this.f33690c = bundle.getInt("motion.StartState");
            this.f33691d = bundle.getInt("motion.EndState");
        }

        /* JADX INFO: renamed from: h */
        public void m25905h(float f3) {
            this.f33689b = f3;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface TransitionListener {
        /* JADX INFO: renamed from: a */
        void mo25555a(MotionLayout motionLayout, int i3, int i4, float f3);

        /* JADX INFO: renamed from: b */
        void mo25556b(MotionLayout motionLayout, int i3);

        /* JADX INFO: renamed from: c */
        void mo25804c(MotionLayout motionLayout, int i3, int i4);

        /* JADX INFO: renamed from: d */
        void mo25805d(MotionLayout motionLayout, int i3, boolean z2, float f3);
    }

    /* JADX INFO: loaded from: classes11.dex */
    enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    /* JADX INFO: renamed from: N */
    private boolean m25819N(View view, MotionEvent motionEvent, float f3, float f4) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f3, f4);
            boolean zOnTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f3, -f4);
            return zOnTouchEvent;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(f3, f4);
        if (this.f33577C0 == null) {
            this.f33577C0 = new Matrix();
        }
        matrix.invert(this.f33577C0);
        motionEventObtain.transform(this.f33577C0);
        boolean zOnTouchEvent2 = view.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zOnTouchEvent2;
    }

    /* JADX INFO: renamed from: O */
    private void m25820O() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            MotionController motionController = (MotionController) this.f33621m.get(childAt);
            if (motionController != null) {
                motionController.m25773E(childAt);
            }
        }
    }

    /* JADX INFO: renamed from: R */
    private void m25821R() {
        boolean z2;
        float fSignum = Math.signum(this.f33633s - this.f33629q);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.f33602c;
        float interpolation = this.f33629q + (!(interpolator instanceof StopLogic) ? (((nanoTime - this.f33631r) * fSignum) * 1.0E-9f) / this.f33625o : 0.0f);
        if (this.f33635t) {
            interpolation = this.f33633s;
        }
        if ((fSignum <= 0.0f || interpolation < this.f33633s) && (fSignum > 0.0f || interpolation > this.f33633s)) {
            z2 = false;
        } else {
            interpolation = this.f33633s;
            z2 = true;
        }
        if (interpolator != null && !z2) {
            interpolation = this.f33572A ? interpolator.getInterpolation((nanoTime - this.f33623n) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.f33633s) || (fSignum <= 0.0f && interpolation <= this.f33633s)) {
            interpolation = this.f33633s;
        }
        this.f33614i0 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.f33604d;
        if (interpolator2 != null) {
            interpolation = interpolator2.getInterpolation(interpolation);
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            MotionController motionController = (MotionController) this.f33621m.get(childAt);
            if (motionController != null) {
                motionController.m25798x(childAt, interpolation, nanoTime2, this.f33616j0);
            }
        }
        if (this.f33601b0) {
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: S */
    private void m25822S() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.f33639v == null && ((copyOnWriteArrayList = this.f33593R) == null || copyOnWriteArrayList.isEmpty())) || this.f33598W == this.f33627p) {
            return;
        }
        if (this.f33597V != -1) {
            TransitionListener transitionListener = this.f33639v;
            if (transitionListener != null) {
                transitionListener.mo25804c(this, this.f33609g, this.f33613i);
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.f33593R;
            if (copyOnWriteArrayList2 != null) {
                Iterator it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    ((TransitionListener) it.next()).mo25804c(this, this.f33609g, this.f33613i);
                }
            }
            this.f33599a0 = true;
        }
        this.f33597V = -1;
        float f3 = this.f33627p;
        this.f33598W = f3;
        TransitionListener transitionListener2 = this.f33639v;
        if (transitionListener2 != null) {
            transitionListener2.mo25555a(this, this.f33609g, this.f33613i, f3);
        }
        CopyOnWriteArrayList copyOnWriteArrayList3 = this.f33593R;
        if (copyOnWriteArrayList3 != null) {
            Iterator it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                ((TransitionListener) it2.next()).mo25555a(this, this.f33609g, this.f33613i, this.f33627p);
            }
        }
        this.f33599a0 = true;
    }

    /* JADX INFO: renamed from: a0 */
    private boolean m25823a0(float f3, float f4, View view, MotionEvent motionEvent) {
        boolean z2;
        if (!(view instanceof ViewGroup)) {
            z2 = false;
            break;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                z2 = false;
                break;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (m25823a0((childAt.getLeft() + f3) - view.getScrollX(), (childAt.getTop() + f4) - view.getScrollY(), childAt, motionEvent)) {
                z2 = true;
                break;
            }
            childCount--;
        }
        if (!z2) {
            this.f33573A0.set(f3, f4, (view.getRight() + f3) - view.getLeft(), (view.getBottom() + f4) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.f33573A0.contains(motionEvent.getX(), motionEvent.getY())) && m25819N(view, motionEvent, -f3, -f4)) {
                return true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: e0 */
    private void m25824e0() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (this.f33639v == null && ((copyOnWriteArrayList = this.f33593R) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.f33599a0 = false;
        for (Integer num : this.f33579D0) {
            TransitionListener transitionListener = this.f33639v;
            if (transitionListener != null) {
                transitionListener.mo25556b(this, num.intValue());
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.f33593R;
            if (copyOnWriteArrayList2 != null) {
                Iterator it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    ((TransitionListener) it.next()).mo25556b(this, num.intValue());
                }
            }
        }
        this.f33579D0.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public void m25825i0() {
        int childCount = getChildCount();
        this.f33646y0.m25884a();
        this.f33637u = true;
        SparseArray sparseArray = new SparseArray();
        int i3 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            sparseArray.put(childAt.getId(), (MotionController) this.f33621m.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int iM25966j = this.f33600b.m25966j();
        if (iM25966j != -1) {
            for (int i5 = 0; i5 < childCount; i5++) {
                MotionController motionController = (MotionController) this.f33621m.get(getChildAt(i5));
                if (motionController != null) {
                    motionController.m25772D(iM25966j);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.f33621m.size()];
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            MotionController motionController2 = (MotionController) this.f33621m.get(getChildAt(i7));
            if (motionController2.m25785h() != -1) {
                sparseBooleanArray.put(motionController2.m25785h(), true);
                iArr[i6] = motionController2.m25785h();
                i6++;
            }
        }
        if (this.f33592Q != null) {
            for (int i8 = 0; i8 < i6; i8++) {
                MotionController motionController3 = (MotionController) this.f33621m.get(findViewById(iArr[i8]));
                if (motionController3 != null) {
                    this.f33600b.m25975t(motionController3);
                }
            }
            Iterator it = this.f33592Q.iterator();
            while (it.hasNext()) {
                ((MotionHelper) it.next()).mo25573D(this, this.f33621m);
            }
            for (int i9 = 0; i9 < i6; i9++) {
                MotionController motionController4 = (MotionController) this.f33621m.get(findViewById(iArr[i9]));
                if (motionController4 != null) {
                    motionController4.m25777I(width, height, this.f33625o, getNanoTime());
                }
            }
        } else {
            for (int i10 = 0; i10 < i6; i10++) {
                MotionController motionController5 = (MotionController) this.f33621m.get(findViewById(iArr[i10]));
                if (motionController5 != null) {
                    this.f33600b.m25975t(motionController5);
                    motionController5.m25777I(width, height, this.f33625o, getNanoTime());
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            MotionController motionController6 = (MotionController) this.f33621m.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && motionController6 != null) {
                this.f33600b.m25975t(motionController6);
                motionController6.m25777I(width, height, this.f33625o, getNanoTime());
            }
        }
        float fM25946E = this.f33600b.m25946E();
        if (fM25946E != 0.0f) {
            boolean z2 = ((double) fM25946E) < 0.0d;
            float fAbs = Math.abs(fM25946E);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMin2 = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            for (int i12 = 0; i12 < childCount; i12++) {
                MotionController motionController7 = (MotionController) this.f33621m.get(getChildAt(i12));
                if (!Float.isNaN(motionController7.f33552m)) {
                    for (int i13 = 0; i13 < childCount; i13++) {
                        MotionController motionController8 = (MotionController) this.f33621m.get(getChildAt(i13));
                        if (!Float.isNaN(motionController8.f33552m)) {
                            fMin = Math.min(fMin, motionController8.f33552m);
                            fMax = Math.max(fMax, motionController8.f33552m);
                        }
                    }
                    while (i3 < childCount) {
                        MotionController motionController9 = (MotionController) this.f33621m.get(getChildAt(i3));
                        if (!Float.isNaN(motionController9.f33552m)) {
                            motionController9.f33554o = 1.0f / (1.0f - fAbs);
                            if (z2) {
                                motionController9.f33553n = fAbs - (((fMax - motionController9.f33552m) / (fMax - fMin)) * fAbs);
                            } else {
                                motionController9.f33553n = fAbs - (((motionController9.f33552m - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i3++;
                    }
                    return;
                }
                float fM25791n = motionController7.m25791n();
                float fM25792o = motionController7.m25792o();
                float f3 = z2 ? fM25792o - fM25791n : fM25792o + fM25791n;
                fMin2 = Math.min(fMin2, f3);
                fMax2 = Math.max(fMax2, f3);
            }
            while (i3 < childCount) {
                MotionController motionController10 = (MotionController) this.f33621m.get(getChildAt(i3));
                float fM25791n2 = motionController10.m25791n();
                float fM25792o2 = motionController10.m25792o();
                float f4 = z2 ? fM25792o2 - fM25791n2 : fM25792o2 + fM25791n2;
                motionController10.f33554o = 1.0f / (1.0f - fAbs);
                motionController10.f33553n = fAbs - (((f4 - fMin2) * fAbs) / (fMax2 - fMin2));
                i3++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public Rect m25826j0(ConstraintWidget constraintWidget) {
        this.f33640v0.top = constraintWidget.m25271c0();
        this.f33640v0.left = constraintWidget.m25269b0();
        Rect rect = this.f33640v0;
        int iM25267a0 = constraintWidget.m25267a0();
        Rect rect2 = this.f33640v0;
        rect.right = iM25267a0 + rect2.left;
        int iM25330z = constraintWidget.m25330z();
        Rect rect3 = this.f33640v0;
        rect2.bottom = iM25330z + rect3.top;
        return rect3;
    }

    /* JADX INFO: renamed from: v0 */
    private static boolean m25836v0(float f3, float f4, float f5) {
        if (f3 > 0.0f) {
            float f6 = f3 / f5;
            return f4 + ((f3 * f6) - (((f5 * f6) * f6) / 2.0f)) > 1.0f;
        }
        float f7 = (-f3) / f5;
        return f4 + ((f3 * f7) + (((f5 * f7) * f7) / 2.0f)) < 0.0f;
    }

    /* JADX INFO: renamed from: L */
    void m25841L(float f3) {
        MotionScene motionScene = this.f33600b;
        if (motionScene == null) {
            return;
        }
        float f4 = this.f33629q;
        float f5 = this.f33627p;
        if (f4 != f5 && this.f33635t) {
            this.f33629q = f5;
        }
        float f6 = this.f33629q;
        if (f6 == f3) {
            return;
        }
        this.f33572A = false;
        this.f33633s = f3;
        this.f33625o = motionScene.m25972p() / 1000.0f;
        setProgress(this.f33633s);
        this.f33602c = null;
        this.f33604d = this.f33600b.m25974s();
        this.f33635t = false;
        this.f33623n = getNanoTime();
        this.f33637u = true;
        this.f33627p = f6;
        this.f33629q = f6;
        invalidate();
    }

    /* JADX INFO: renamed from: M */
    public boolean m25842M(int i3, MotionController motionController) {
        MotionScene motionScene = this.f33600b;
        if (motionScene != null) {
            return motionScene.m25963g(i3, motionController);
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    void m25843P(boolean z2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            MotionController motionController = (MotionController) this.f33621m.get(getChildAt(i3));
            if (motionController != null) {
                motionController.m25784f(z2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:127:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:143:0x0227  */
    /* JADX WARN: Code duplicated, block: B:180:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e6 A[PHI: r2
      0x00e6: PHI (r2v48 float) = (r2v47 float), (r2v49 float), (r2v49 float) binds: [B:47:0x00ae, B:58:0x00da, B:60:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x0116  */
    /* JADX WARN: Code duplicated, block: B:74:0x011d  */
    /* JADX WARN: Code duplicated, block: B:86:0x013d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0154  */
    /* JADX WARN: Code duplicated, block: B:90:0x0156  */
    /* JADX WARN: Code duplicated, block: B:93:0x015e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0175  */
    /* JADX WARN: Code duplicated, block: B:98:0x0185  */
    /* JADX INFO: renamed from: Q */
    void m25844Q(boolean z2) {
        boolean z3;
        char c3;
        int childCount;
        long nanoTime;
        Interpolator interpolator;
        float interpolation;
        Interpolator interpolator2;
        int i3;
        int i4;
        int i5;
        int i6;
        View childAt;
        MotionController motionController;
        boolean z4;
        if (this.f33631r == -1) {
            this.f33631r = getNanoTime();
        }
        float f3 = this.f33629q;
        if (f3 > 0.0f && f3 < 1.0f) {
            this.f33611h = -1;
        }
        boolean z5 = false;
        if (this.f33589N || (this.f33637u && (z2 || this.f33633s != f3))) {
            float fSignum = Math.signum(this.f33633s - f3);
            long nanoTime2 = getNanoTime();
            Interpolator interpolator3 = this.f33602c;
            float f4 = !(interpolator3 instanceof MotionInterpolator) ? (((nanoTime2 - this.f33631r) * fSignum) * 1.0E-9f) / this.f33625o : 0.0f;
            float f5 = this.f33629q + f4;
            if (this.f33635t) {
                f5 = this.f33633s;
            }
            if ((fSignum <= 0.0f || f5 < this.f33633s) && (fSignum > 0.0f || f5 > this.f33633s)) {
                z3 = false;
            } else {
                f5 = this.f33633s;
                this.f33637u = false;
                z3 = true;
            }
            this.f33629q = f5;
            this.f33627p = f5;
            this.f33631r = nanoTime2;
            if (interpolator3 == null || z3) {
                this.f33607f = f4;
            } else {
                if (this.f33572A) {
                    float interpolation2 = interpolator3.getInterpolation((nanoTime2 - this.f33623n) * 1.0E-9f);
                    Interpolator interpolator4 = this.f33602c;
                    StopLogic stopLogic = this.f33574B;
                    c3 = interpolator4 == stopLogic ? stopLogic.m25580c() ? (char) 2 : (char) 1 : (char) 0;
                    this.f33629q = interpolation2;
                    this.f33631r = nanoTime2;
                    Interpolator interpolator5 = this.f33602c;
                    if (interpolator5 instanceof MotionInterpolator) {
                        float fMo25578a = ((MotionInterpolator) interpolator5).mo25578a();
                        this.f33607f = fMo25578a;
                        if (Math.abs(fMo25578a) * this.f33625o <= 1.0E-5f && c3 == 2) {
                            this.f33637u = false;
                        }
                        if (fMo25578a > 0.0f && interpolation2 >= 1.0f) {
                            this.f33629q = 1.0f;
                            this.f33637u = false;
                            interpolation2 = 1.0f;
                        }
                        if (fMo25578a >= 0.0f || interpolation2 > 0.0f) {
                            f5 = interpolation2;
                        } else {
                            this.f33629q = 0.0f;
                            this.f33637u = false;
                            f5 = 0.0f;
                        }
                    } else {
                        f5 = interpolation2;
                    }
                } else {
                    float interpolation3 = interpolator3.getInterpolation(f5);
                    Interpolator interpolator6 = this.f33602c;
                    if (interpolator6 instanceof MotionInterpolator) {
                        this.f33607f = ((MotionInterpolator) interpolator6).mo25578a();
                    } else {
                        this.f33607f = ((interpolator6.getInterpolation(f5 + f4) - interpolation3) * fSignum) / f4;
                    }
                    f5 = interpolation3;
                }
                if (Math.abs(this.f33607f) > 1.0E-5f) {
                    setState(TransitionState.MOVING);
                }
                if (c3 != 1) {
                    if ((fSignum <= 0.0f && f5 >= this.f33633s) || (fSignum <= 0.0f && f5 <= this.f33633s)) {
                        f5 = this.f33633s;
                        this.f33637u = false;
                    }
                    if (f5 < 1.0f || f5 <= 0.0f) {
                        this.f33637u = false;
                        setState(TransitionState.FINISHED);
                    }
                }
                childCount = getChildCount();
                this.f33589N = false;
                nanoTime = getNanoTime();
                this.f33614i0 = f5;
                interpolator = this.f33604d;
                if (interpolator == null) {
                    interpolation = f5;
                } else {
                    interpolation = interpolator.getInterpolation(f5);
                }
                interpolator2 = this.f33604d;
                if (interpolator2 != null) {
                    float interpolation4 = interpolator2.getInterpolation((fSignum / this.f33625o) + f5);
                    this.f33607f = interpolation4;
                    this.f33607f = interpolation4 - this.f33604d.getInterpolation(f5);
                }
                for (i3 = 0; i3 < childCount; i3++) {
                    childAt = getChildAt(i3);
                    motionController = (MotionController) this.f33621m.get(childAt);
                    if (motionController != null) {
                        this.f33589N = motionController.m25798x(childAt, interpolation, nanoTime, this.f33616j0) | this.f33589N;
                    }
                }
                boolean z6 = (fSignum <= 0.0f && f5 >= this.f33633s) || (fSignum <= 0.0f && f5 <= this.f33633s);
                if (!this.f33589N && !this.f33637u && z6) {
                    setState(TransitionState.FINISHED);
                }
                if (this.f33601b0) {
                    requestLayout();
                }
                this.f33589N = (!z6) | this.f33589N;
                if (f5 <= 0.0f && (i6 = this.f33609g) != -1 && this.f33611h != i6) {
                    this.f33611h = i6;
                    this.f33600b.m25968l(i6).m26169g(this);
                    setState(TransitionState.FINISHED);
                    z5 = true;
                }
                if (f5 >= 1.0d) {
                    i4 = this.f33611h;
                    i5 = this.f33613i;
                    if (i4 != i5) {
                        this.f33611h = i5;
                        this.f33600b.m25968l(i5).m26169g(this);
                        setState(TransitionState.FINISHED);
                        z5 = true;
                    }
                }
                if (!this.f33589N || this.f33637u) {
                    invalidate();
                } else if ((fSignum > 0.0f && f5 == 1.0f) || (fSignum < 0.0f && f5 == 0.0f)) {
                    setState(TransitionState.FINISHED);
                }
                if (!this.f33589N && !this.f33637u && ((fSignum > 0.0f && f5 == 1.0f) || (fSignum < 0.0f && f5 == 0.0f))) {
                    m25854d0();
                }
            }
            c3 = 0;
            if (Math.abs(this.f33607f) > 1.0E-5f) {
                setState(TransitionState.MOVING);
            }
            if (c3 != 1) {
                if (fSignum <= 0.0f) {
                    f5 = this.f33633s;
                    this.f33637u = false;
                } else {
                    f5 = this.f33633s;
                    this.f33637u = false;
                }
                if (f5 < 1.0f) {
                    this.f33637u = false;
                    setState(TransitionState.FINISHED);
                } else {
                    this.f33637u = false;
                    setState(TransitionState.FINISHED);
                }
            }
            childCount = getChildCount();
            this.f33589N = false;
            nanoTime = getNanoTime();
            this.f33614i0 = f5;
            interpolator = this.f33604d;
            if (interpolator == null) {
                interpolation = f5;
            } else {
                interpolation = interpolator.getInterpolation(f5);
            }
            interpolator2 = this.f33604d;
            if (interpolator2 != null) {
                float interpolation5 = interpolator2.getInterpolation((fSignum / this.f33625o) + f5);
                this.f33607f = interpolation5;
                this.f33607f = interpolation5 - this.f33604d.getInterpolation(f5);
            }
            while (i3 < childCount) {
                childAt = getChildAt(i3);
                motionController = (MotionController) this.f33621m.get(childAt);
                if (motionController != null) {
                    this.f33589N = motionController.m25798x(childAt, interpolation, nanoTime, this.f33616j0) | this.f33589N;
                }
            }
            if (fSignum <= 0.0f) {
            }
            if (!this.f33589N) {
                setState(TransitionState.FINISHED);
            }
            if (this.f33601b0) {
                requestLayout();
            }
            this.f33589N = (!z6) | this.f33589N;
            if (f5 <= 0.0f) {
                this.f33611h = i6;
                this.f33600b.m25968l(i6).m26169g(this);
                setState(TransitionState.FINISHED);
                z5 = true;
            }
            if (f5 >= 1.0d) {
                i4 = this.f33611h;
                i5 = this.f33613i;
                if (i4 != i5) {
                    this.f33611h = i5;
                    this.f33600b.m25968l(i5).m26169g(this);
                    setState(TransitionState.FINISHED);
                    z5 = true;
                }
            }
            if (this.f33589N) {
                invalidate();
            } else {
                invalidate();
            }
            if (!this.f33589N) {
                m25854d0();
            }
        }
        float f6 = this.f33629q;
        if (f6 < 1.0f) {
            if (f6 <= 0.0f) {
                int i7 = this.f33611h;
                int i8 = this.f33609g;
                z4 = i7 == i8 ? z5 : true;
                this.f33611h = i8;
            }
            this.f33648z0 |= z5;
            if (z5 && !this.f33618k0) {
                requestLayout();
            }
            this.f33627p = this.f33629q;
        }
        int i9 = this.f33611h;
        int i10 = this.f33613i;
        z4 = i9 == i10 ? z5 : true;
        this.f33611h = i10;
        z5 = z4;
        this.f33648z0 |= z5;
        if (z5) {
            requestLayout();
        }
        this.f33627p = this.f33629q;
    }

    /* JADX INFO: renamed from: T */
    protected void m25845T() {
        int iIntValue;
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.f33639v != null || ((copyOnWriteArrayList = this.f33593R) != null && !copyOnWriteArrayList.isEmpty())) && this.f33597V == -1) {
            this.f33597V = this.f33611h;
            if (this.f33579D0.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList arrayList = this.f33579D0;
                iIntValue = ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
            }
            int i3 = this.f33611h;
            if (iIntValue != i3 && i3 != -1) {
                this.f33579D0.add(Integer.valueOf(i3));
            }
        }
        m25824e0();
        Runnable runnable = this.f33622m0;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.f33624n0;
        if (iArr == null || this.f33626o0 <= 0) {
            return;
        }
        m25862o0(iArr[0]);
        int[] iArr2 = this.f33624n0;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.f33626o0--;
    }

    /* JADX INFO: renamed from: U */
    public void m25846U(int i3, boolean z2, float f3) {
        TransitionListener transitionListener = this.f33639v;
        if (transitionListener != null) {
            transitionListener.mo25805d(this, i3, z2, f3);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f33593R;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((TransitionListener) it.next()).mo25805d(this, i3, z2, f3);
            }
        }
    }

    /* JADX INFO: renamed from: V */
    void m25847V(int i3, float f3, float f4, float f5, float[] fArr) {
        String resourceName;
        HashMap map = this.f33621m;
        View viewById = getViewById(i3);
        MotionController motionController = (MotionController) map.get(viewById);
        if (motionController != null) {
            motionController.m25789l(f3, f4, f5, fArr);
            float y2 = viewById.getY();
            this.f33641w = f3;
            this.f33643x = y2;
            return;
        }
        if (viewById == null) {
            resourceName = "" + i3;
        } else {
            resourceName = viewById.getContext().getResources().getResourceName(i3);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + resourceName);
    }

    /* JADX INFO: renamed from: W */
    public ConstraintSet m25848W(int i3) {
        MotionScene motionScene = this.f33600b;
        if (motionScene == null) {
            return null;
        }
        return motionScene.m25968l(i3);
    }

    /* JADX INFO: renamed from: X */
    MotionController m25849X(int i3) {
        return (MotionController) this.f33621m.get(findViewById(i3));
    }

    /* JADX INFO: renamed from: Y */
    public MotionScene.Transition m25850Y(int i3) {
        return this.f33600b.m25948G(i3);
    }

    /* JADX INFO: renamed from: Z */
    public void m25851Z(View view, float f3, float f4, float[] fArr, int i3) {
        float interpolation;
        float fMo25578a = this.f33607f;
        float f5 = this.f33629q;
        if (this.f33602c != null) {
            float fSignum = Math.signum(this.f33633s - f5);
            float interpolation2 = this.f33602c.getInterpolation(this.f33629q + 1.0E-5f);
            interpolation = this.f33602c.getInterpolation(this.f33629q);
            fMo25578a = (fSignum * ((interpolation2 - interpolation) / 1.0E-5f)) / this.f33625o;
        } else {
            interpolation = f5;
        }
        Interpolator interpolator = this.f33602c;
        if (interpolator instanceof MotionInterpolator) {
            fMo25578a = ((MotionInterpolator) interpolator).mo25578a();
        }
        MotionController motionController = (MotionController) this.f33621m.get(view);
        if ((i3 & 1) == 0) {
            motionController.m25794r(interpolation, view.getWidth(), view.getHeight(), f3, f4, fArr);
        } else {
            motionController.m25789l(interpolation, f3, f4, fArr);
        }
        if (i3 < 2) {
            fArr[0] = fArr[0] * fMo25578a;
            fArr[1] = fArr[1] * fMo25578a;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m25852b0() {
        return this.f33619l;
    }

    /* JADX INFO: renamed from: c0 */
    protected MotionTracker m25853c0() {
        return MyTracker.m25897f();
    }

    /* JADX INFO: renamed from: d0 */
    void m25854d0() {
        MotionScene motionScene = this.f33600b;
        if (motionScene == null) {
            return;
        }
        if (motionScene.m25964h(this, this.f33611h)) {
            requestLayout();
            return;
        }
        int i3 = this.f33611h;
        if (i3 != -1) {
            this.f33600b.m25962f(this, i3);
        }
        if (this.f33600b.m25960b0()) {
            this.f33600b.m25959Z();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        ViewTransitionController viewTransitionController;
        ArrayList arrayList = this.f33592Q;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((MotionHelper) it.next()).m25802C(canvas);
            }
        }
        m25844Q(false);
        MotionScene motionScene = this.f33600b;
        if (motionScene != null && (viewTransitionController = motionScene.f33740s) != null) {
            viewTransitionController.m26069c();
        }
        super.dispatchDraw(canvas);
        if (this.f33600b == null) {
            return;
        }
        if ((this.f33645y & 1) == 1 && !isInEditMode()) {
            this.f33594S++;
            long nanoTime = getNanoTime();
            long j3 = this.f33595T;
            if (j3 != -1) {
                long j4 = nanoTime - j3;
                if (j4 > 200000000) {
                    this.f33596U = ((int) ((this.f33594S / (j4 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.f33594S = 0;
                    this.f33595T = nanoTime;
                }
            } else {
                this.f33595T = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            String str = this.f33596U + " fps " + Debug.m25602e(this, this.f33609g) + " -> ";
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(Debug.m25602e(this, this.f33613i));
            sb.append(" (progress: ");
            sb.append(progress);
            sb.append(" ) state=");
            int i3 = this.f33611h;
            sb.append(i3 == -1 ? "undefined" : Debug.m25602e(this, i3));
            String string = sb.toString();
            paint.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.f33645y > 1) {
            if (this.f33647z == null) {
                this.f33647z = new DevModeDraw();
            }
            this.f33647z.m25879a(canvas, this.f33621m, this.f33600b.m25972p(), this.f33645y);
        }
        ArrayList arrayList2 = this.f33592Q;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((MotionHelper) it2.next()).m25801B(canvas);
            }
        }
    }

    /* JADX INFO: renamed from: f0 */
    public void m25855f0() {
        this.f33646y0.m25890h();
        invalidate();
    }

    /* JADX INFO: renamed from: g0 */
    public void m25856g0(float f3, float f4) {
        if (!isAttachedToWindow()) {
            if (this.f33620l0 == null) {
                this.f33620l0 = new StateCache();
            }
            this.f33620l0.m25902e(f3);
            this.f33620l0.m25905h(f4);
            return;
        }
        setProgress(f3);
        setState(TransitionState.MOVING);
        this.f33607f = f4;
        if (f4 != 0.0f) {
            m25841L(f4 <= 0.0f ? 0.0f : 1.0f);
        } else {
            if (f3 == 0.0f || f3 == 1.0f) {
                return;
            }
            m25841L(f3 <= 0.5f ? 0.0f : 1.0f);
        }
    }

    public int[] getConstraintSetIds() {
        MotionScene motionScene = this.f33600b;
        if (motionScene == null) {
            return null;
        }
        return motionScene.m25970n();
    }

    public int getCurrentState() {
        return this.f33611h;
    }

    public ArrayList<MotionScene.Transition> getDefinedTransitions() {
        MotionScene motionScene = this.f33600b;
        if (motionScene == null) {
            return null;
        }
        return motionScene.m25971o();
    }

    public DesignTool getDesignTool() {
        if (this.f33578D == null) {
            this.f33578D = new DesignTool(this);
        }
        return this.f33578D;
    }

    public int getEndState() {
        return this.f33613i;
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f33629q;
    }

    public MotionScene getScene() {
        return this.f33600b;
    }

    public int getStartState() {
        return this.f33609g;
    }

    public float getTargetPosition() {
        return this.f33633s;
    }

    public Bundle getTransitionState() {
        if (this.f33620l0 == null) {
            this.f33620l0 = new StateCache();
        }
        this.f33620l0.m25900c();
        return this.f33620l0.m25899b();
    }

    public long getTransitionTimeMs() {
        MotionScene motionScene = this.f33600b;
        if (motionScene != null) {
            this.f33625o = motionScene.m25972p() / 1000.0f;
        }
        return (long) (this.f33625o * 1000.0f);
    }

    public float getVelocity() {
        return this.f33607f;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: h */
    public void mo1237h(View view, View view2, int i3, int i4) {
        this.f33587L = getNanoTime();
        this.f33588M = 0.0f;
        this.f33585J = 0.0f;
        this.f33586K = 0.0f;
    }

    /* JADX INFO: renamed from: h0 */
    public void m25857h0(int i3, int i4) {
        if (!isAttachedToWindow()) {
            if (this.f33620l0 == null) {
                this.f33620l0 = new StateCache();
            }
            this.f33620l0.m25903f(i3);
            this.f33620l0.m25901d(i4);
            return;
        }
        MotionScene motionScene = this.f33600b;
        if (motionScene != null) {
            this.f33609g = i3;
            this.f33613i = i4;
            motionScene.m25957X(i3, i4);
            this.f33646y0.m25887e(this.mLayoutWidget, this.f33600b.m25968l(i3), this.f33600b.m25968l(i4));
            m25855f0();
            this.f33629q = 0.0f;
            m25861n0();
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: i */
    public void mo1238i(View view, int i3) {
        MotionScene motionScene = this.f33600b;
        if (motionScene != null) {
            float f3 = this.f33588M;
            if (f3 == 0.0f) {
                return;
            }
            motionScene.m25951Q(this.f33585J / f3, this.f33586K / f3);
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: j */
    public void mo1239j(View view, int i3, int i4, int i5, int i6, int i7) {
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0093  */
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c0  */
    /* JADX INFO: renamed from: k0 */
    public void m25858k0(int i3, float f3, float f4) {
        if (this.f33600b == null || this.f33629q == f3) {
            return;
        }
        this.f33572A = true;
        this.f33623n = getNanoTime();
        this.f33625o = this.f33600b.m25972p() / 1000.0f;
        this.f33633s = f3;
        this.f33637u = true;
        if (i3 == 0 || i3 == 1 || i3 == 2) {
            if (i3 != 1 || i3 == 7) {
                f3 = 0.0f;
            } else if (i3 == 2 || i3 == 6) {
                f3 = 1.0f;
            }
            if (this.f33600b.m25967k() == 0) {
                this.f33574B.m25579b(this.f33629q, f3, f4, this.f33625o, this.f33600b.m25976u(), this.f33600b.m25977v());
            } else {
                this.f33574B.m25581d(this.f33629q, f3, f4, this.f33600b.m25943B(), this.f33600b.m25944C(), this.f33600b.m25942A(), this.f33600b.m25945D(), this.f33600b.m25980z());
            }
            int i4 = this.f33611h;
            this.f33633s = f3;
            this.f33611h = i4;
            this.f33602c = this.f33574B;
        } else if (i3 == 4) {
            this.f33576C.m25869b(f4, this.f33629q, this.f33600b.m25976u());
            this.f33602c = this.f33576C;
        } else if (i3 != 5) {
            if (i3 == 6 || i3 == 7) {
                if (i3 != 1) {
                    f3 = 0.0f;
                } else {
                    f3 = 0.0f;
                }
                if (this.f33600b.m25967k() == 0) {
                    this.f33574B.m25579b(this.f33629q, f3, f4, this.f33625o, this.f33600b.m25976u(), this.f33600b.m25977v());
                } else {
                    this.f33574B.m25581d(this.f33629q, f3, f4, this.f33600b.m25943B(), this.f33600b.m25944C(), this.f33600b.m25942A(), this.f33600b.m25945D(), this.f33600b.m25980z());
                }
                int i5 = this.f33611h;
                this.f33633s = f3;
                this.f33611h = i5;
                this.f33602c = this.f33574B;
            }
        } else if (m25836v0(f4, this.f33629q, this.f33600b.m25976u())) {
            this.f33576C.m25869b(f4, this.f33629q, this.f33600b.m25976u());
            this.f33602c = this.f33576C;
        } else {
            this.f33574B.m25579b(this.f33629q, f3, f4, this.f33625o, this.f33600b.m25976u(), this.f33600b.m25977v());
            this.f33607f = 0.0f;
            int i6 = this.f33611h;
            this.f33633s = f3;
            this.f33611h = i6;
            this.f33602c = this.f33574B;
        }
        this.f33635t = false;
        this.f33623n = getNanoTime();
        invalidate();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: l */
    public void mo1241l(final View view, int i3, int i4, int[] iArr, int i5) {
        MotionScene.Transition transition;
        TouchResponse touchResponseM26003B;
        int iM26036q;
        MotionScene motionScene = this.f33600b;
        if (motionScene == null || (transition = motionScene.f33724c) == null || !transition.m26004C()) {
            return;
        }
        int i6 = -1;
        if (!transition.m26004C() || (touchResponseM26003B = transition.m26003B()) == null || (iM26036q = touchResponseM26003B.m26036q()) == -1 || view.getId() == iM26036q) {
            if (motionScene.m25978w()) {
                TouchResponse touchResponseM26003B2 = transition.m26003B();
                if (touchResponseM26003B2 != null && (touchResponseM26003B2.m26024e() & 4) != 0) {
                    i6 = i4;
                }
                float f3 = this.f33627p;
                if ((f3 == 1.0f || f3 == 0.0f) && view.canScrollVertically(i6)) {
                    return;
                }
            }
            if (transition.m26003B() != null && (transition.m26003B().m26024e() & 1) != 0) {
                float fM25979x = motionScene.m25979x(i3, i4);
                float f4 = this.f33629q;
                if ((f4 <= 0.0f && fM25979x < 0.0f) || (f4 >= 1.0f && fM25979x > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new Runnable(this) { // from class: androidx.constraintlayout.motion.widget.MotionLayout.3
                        @Override // java.lang.Runnable
                        public void run() {
                            view.setNestedScrollingEnabled(true);
                        }
                    });
                    return;
                }
            }
            float f5 = this.f33627p;
            long nanoTime = getNanoTime();
            float f6 = i3;
            this.f33585J = f6;
            float f7 = i4;
            this.f33586K = f7;
            this.f33588M = (float) ((nanoTime - this.f33587L) * 1.0E-9d);
            this.f33587L = nanoTime;
            motionScene.m25950P(f6, f7);
            if (f5 != this.f33627p) {
                iArr[0] = i3;
                iArr[1] = i4;
            }
            m25844Q(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.f33584I = true;
        }
    }

    /* JADX INFO: renamed from: l0 */
    public void m25859l0() {
        m25841L(1.0f);
        this.f33622m0 = null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void loadLayoutDescription(int i3) {
        MotionScene.Transition transition;
        if (i3 == 0) {
            this.f33600b = null;
            return;
        }
        try {
            MotionScene motionScene = new MotionScene(getContext(), this, i3);
            this.f33600b = motionScene;
            if (this.f33611h == -1) {
                this.f33611h = motionScene.m25947F();
                this.f33609g = this.f33600b.m25947F();
                this.f33613i = this.f33600b.m25973q();
            }
            if (!isAttachedToWindow()) {
                this.f33600b = null;
                return;
            }
            try {
                Display display = getDisplay();
                this.f33638u0 = display == null ? 0 : display.getRotation();
                MotionScene motionScene2 = this.f33600b;
                if (motionScene2 != null) {
                    ConstraintSet constraintSetM25968l = motionScene2.m25968l(this.f33611h);
                    this.f33600b.m25953T(this);
                    ArrayList arrayList = this.f33592Q;
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((MotionHelper) it.next()).m25800A(this);
                        }
                    }
                    if (constraintSetM25968l != null) {
                        constraintSetM25968l.m26171i(this);
                    }
                    this.f33609g = this.f33611h;
                }
                m25854d0();
                StateCache stateCache = this.f33620l0;
                if (stateCache != null) {
                    if (this.f33642w0) {
                        post(new Runnable() { // from class: androidx.constraintlayout.motion.widget.MotionLayout.1
                            @Override // java.lang.Runnable
                            public void run() {
                                MotionLayout.this.f33620l0.m25898a();
                            }
                        });
                        return;
                    } else {
                        stateCache.m25898a();
                        return;
                    }
                }
                MotionScene motionScene3 = this.f33600b;
                if (motionScene3 == null || (transition = motionScene3.f33724c) == null || transition.m26013x() != 4) {
                    return;
                }
                m25859l0();
                setState(TransitionState.SETUP);
                setState(TransitionState.MOVING);
            } catch (Exception e3) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e3);
            }
        } catch (Exception e4) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e4);
        }
    }

    /* JADX INFO: renamed from: m0 */
    public void m25860m0(Runnable runnable) {
        m25841L(1.0f);
        this.f33622m0 = runnable;
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* JADX INFO: renamed from: n */
    public void mo1243n(View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        if (this.f33584I || i3 != 0 || i4 != 0) {
            iArr[0] = iArr[0] + i5;
            iArr[1] = iArr[1] + i6;
        }
        this.f33584I = false;
    }

    /* JADX INFO: renamed from: n0 */
    public void m25861n0() {
        m25841L(0.0f);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: o */
    public boolean mo1244o(View view, View view2, int i3, int i4) {
        MotionScene.Transition transition;
        MotionScene motionScene = this.f33600b;
        return (motionScene == null || (transition = motionScene.f33724c) == null || transition.m26003B() == null || (this.f33600b.f33724c.m26003B().m26024e() & 2) != 0) ? false : true;
    }

    /* JADX INFO: renamed from: o0 */
    public void m25862o0(int i3) {
        if (isAttachedToWindow()) {
            m25864q0(i3, -1, -1);
            return;
        }
        if (this.f33620l0 == null) {
            this.f33620l0 = new StateCache();
        }
        this.f33620l0.m25901d(i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        MotionScene.Transition transition;
        int i3;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.f33638u0 = display.getRotation();
        }
        MotionScene motionScene = this.f33600b;
        if (motionScene != null && (i3 = this.f33611h) != -1) {
            ConstraintSet constraintSetM25968l = motionScene.m25968l(i3);
            this.f33600b.m25953T(this);
            ArrayList arrayList = this.f33592Q;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((MotionHelper) it.next()).m25800A(this);
                }
            }
            if (constraintSetM25968l != null) {
                constraintSetM25968l.m26171i(this);
            }
            this.f33609g = this.f33611h;
        }
        m25854d0();
        StateCache stateCache = this.f33620l0;
        if (stateCache != null) {
            if (this.f33642w0) {
                post(new Runnable() { // from class: androidx.constraintlayout.motion.widget.MotionLayout.4
                    @Override // java.lang.Runnable
                    public void run() {
                        MotionLayout.this.f33620l0.m25898a();
                    }
                });
                return;
            } else {
                stateCache.m25898a();
                return;
            }
        }
        MotionScene motionScene2 = this.f33600b;
        if (motionScene2 == null || (transition = motionScene2.f33724c) == null || transition.m26013x() != 4) {
            return;
        }
        m25859l0();
        setState(TransitionState.SETUP);
        setState(TransitionState.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        TouchResponse touchResponseM26003B;
        int iM26036q;
        RectF rectFM26035p;
        MotionScene motionScene = this.f33600b;
        if (motionScene != null && this.f33619l) {
            ViewTransitionController viewTransitionController = motionScene.f33740s;
            if (viewTransitionController != null) {
                viewTransitionController.m26073h(motionEvent);
            }
            MotionScene.Transition transition = this.f33600b.f33724c;
            if (transition != null && transition.m26004C() && (touchResponseM26003B = transition.m26003B()) != null && ((motionEvent.getAction() != 0 || (rectFM26035p = touchResponseM26003B.m26035p(this, new RectF())) == null || rectFM26035p.contains(motionEvent.getX(), motionEvent.getY())) && (iM26036q = touchResponseM26003B.m26036q()) != -1)) {
                View view = this.f33575B0;
                if (view == null || view.getId() != iM26036q) {
                    this.f33575B0 = findViewById(iM26036q);
                }
                View view2 = this.f33575B0;
                if (view2 != null) {
                    this.f33573A0.set(view2.getLeft(), this.f33575B0.getTop(), this.f33575B0.getRight(), this.f33575B0.getBottom());
                    if (this.f33573A0.contains(motionEvent.getX(), motionEvent.getY()) && !m25823a0(this.f33575B0.getLeft(), this.f33575B0.getTop(), this.f33575B0, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        this.f33618k0 = true;
        try {
            if (this.f33600b == null) {
                super.onLayout(z2, i3, i4, i5, i6);
                return;
            }
            int i7 = i5 - i3;
            int i8 = i6 - i4;
            if (this.f33582G != i7 || this.f33583H != i8) {
                m25855f0();
                m25844Q(true);
            }
            this.f33582G = i7;
            this.f33583H = i8;
            this.f33580E = i7;
            this.f33581F = i8;
        } finally {
            this.f33618k0 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        if (this.f33600b == null) {
            super.onMeasure(i3, i4);
            return;
        }
        boolean z2 = false;
        boolean z3 = (this.f33615j == i3 && this.f33617k == i4) ? false : true;
        if (this.f33648z0) {
            this.f33648z0 = false;
            m25854d0();
            m25824e0();
            z3 = true;
        }
        if (this.mDirtyHierarchy) {
            z3 = true;
        }
        this.f33615j = i3;
        this.f33617k = i4;
        int iM25947F = this.f33600b.m25947F();
        int iM25973q = this.f33600b.m25973q();
        if ((z3 || this.f33646y0.m25888f(iM25947F, iM25973q)) && this.f33609g != -1) {
            super.onMeasure(i3, i4);
            this.f33646y0.m25887e(this.mLayoutWidget, this.f33600b.m25968l(iM25947F), this.f33600b.m25968l(iM25973q));
            this.f33646y0.m25890h();
            this.f33646y0.m25891i(iM25947F, iM25973q);
        } else {
            if (z3) {
                super.onMeasure(i3, i4);
            }
            z2 = true;
        }
        if (this.f33601b0 || z2) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int iM25267a0 = this.mLayoutWidget.m25267a0() + getPaddingLeft() + getPaddingRight();
            int iM25330z = this.mLayoutWidget.m25330z() + paddingTop;
            int i5 = this.f33610g0;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                int i6 = this.f33603c0;
                iM25267a0 = (int) (i6 + (this.f33614i0 * (this.f33606e0 - i6)));
                requestLayout();
            }
            int i7 = this.f33612h0;
            if (i7 == Integer.MIN_VALUE || i7 == 0) {
                int i8 = this.f33605d0;
                iM25330z = (int) (i8 + (this.f33614i0 * (this.f33608f0 - i8)));
                requestLayout();
            }
            setMeasuredDimension(iM25267a0, iM25330z);
        }
        m25821R();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f3, float f4, boolean z2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f3, float f4) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i3) {
        MotionScene motionScene = this.f33600b;
        if (motionScene != null) {
            motionScene.m25956W(isRtl());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionScene motionScene = this.f33600b;
        if (motionScene == null || !this.f33619l || !motionScene.m25960b0()) {
            return super.onTouchEvent(motionEvent);
        }
        MotionScene.Transition transition = this.f33600b.f33724c;
        if (transition != null && !transition.m26004C()) {
            return super.onTouchEvent(motionEvent);
        }
        this.f33600b.m25952R(motionEvent, getCurrentState(), this);
        if (this.f33600b.f33724c.m26005D(4)) {
            return this.f33600b.f33724c.m26003B().m26037r();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.f33593R == null) {
                this.f33593R = new CopyOnWriteArrayList();
            }
            this.f33593R.add(motionHelper);
            if (motionHelper.m25807z()) {
                if (this.f33590O == null) {
                    this.f33590O = new ArrayList();
                }
                this.f33590O.add(motionHelper);
            }
            if (motionHelper.m25806y()) {
                if (this.f33591P == null) {
                    this.f33591P = new ArrayList();
                }
                this.f33591P.add(motionHelper);
            }
            if (motionHelper.mo25574x()) {
                if (this.f33592Q == null) {
                    this.f33592Q = new ArrayList();
                }
                this.f33592Q.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.f33590O;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.f33591P;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    /* JADX INFO: renamed from: p0 */
    public void m25863p0(int i3, int i4) {
        if (isAttachedToWindow()) {
            m25865r0(i3, -1, -1, i4);
            return;
        }
        if (this.f33620l0 == null) {
            this.f33620l0 = new StateCache();
        }
        this.f33620l0.m25901d(i3);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    protected void parseLayoutDescription(int i3) {
        this.mConstraintLayoutSpec = null;
    }

    /* JADX INFO: renamed from: q0 */
    public void m25864q0(int i3, int i4, int i5) {
        m25865r0(i3, i4, i5, -1);
    }

    /* JADX INFO: renamed from: r0 */
    public void m25865r0(int i3, int i4, int i5, int i6) {
        StateSet stateSet;
        int iM26216a;
        MotionScene motionScene = this.f33600b;
        if (motionScene != null && (stateSet = motionScene.f33723b) != null && (iM26216a = stateSet.m26216a(this.f33611h, i3, i4, i5)) != -1) {
            i3 = iM26216a;
        }
        int i7 = this.f33611h;
        if (i7 == i3) {
            return;
        }
        if (this.f33609g == i3) {
            m25841L(0.0f);
            if (i6 > 0) {
                this.f33625o = i6 / 1000.0f;
                return;
            }
            return;
        }
        if (this.f33613i == i3) {
            m25841L(1.0f);
            if (i6 > 0) {
                this.f33625o = i6 / 1000.0f;
                return;
            }
            return;
        }
        this.f33613i = i3;
        if (i7 != -1) {
            m25857h0(i7, i3);
            m25841L(1.0f);
            this.f33629q = 0.0f;
            m25859l0();
            if (i6 > 0) {
                this.f33625o = i6 / 1000.0f;
                return;
            }
            return;
        }
        this.f33572A = false;
        this.f33633s = 1.0f;
        this.f33627p = 0.0f;
        this.f33629q = 0.0f;
        this.f33631r = getNanoTime();
        this.f33623n = getNanoTime();
        this.f33635t = false;
        this.f33602c = null;
        if (i6 == -1) {
            this.f33625o = this.f33600b.m25972p() / 1000.0f;
        }
        this.f33609g = -1;
        this.f33600b.m25957X(-1, this.f33613i);
        SparseArray sparseArray = new SparseArray();
        if (i6 == 0) {
            this.f33625o = this.f33600b.m25972p() / 1000.0f;
        } else if (i6 > 0) {
            this.f33625o = i6 / 1000.0f;
        }
        int childCount = getChildCount();
        this.f33621m.clear();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            this.f33621m.put(childAt, new MotionController(childAt));
            sparseArray.put(childAt.getId(), (MotionController) this.f33621m.get(childAt));
        }
        this.f33637u = true;
        this.f33646y0.m25887e(this.mLayoutWidget, null, this.f33600b.m25968l(i3));
        m25855f0();
        this.f33646y0.m25884a();
        m25820O();
        int width = getWidth();
        int height = getHeight();
        if (this.f33592Q != null) {
            for (int i9 = 0; i9 < childCount; i9++) {
                MotionController motionController = (MotionController) this.f33621m.get(getChildAt(i9));
                if (motionController != null) {
                    this.f33600b.m25975t(motionController);
                }
            }
            Iterator it = this.f33592Q.iterator();
            while (it.hasNext()) {
                ((MotionHelper) it.next()).mo25573D(this, this.f33621m);
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                MotionController motionController2 = (MotionController) this.f33621m.get(getChildAt(i10));
                if (motionController2 != null) {
                    motionController2.m25777I(width, height, this.f33625o, getNanoTime());
                }
            }
        } else {
            for (int i11 = 0; i11 < childCount; i11++) {
                MotionController motionController3 = (MotionController) this.f33621m.get(getChildAt(i11));
                if (motionController3 != null) {
                    this.f33600b.m25975t(motionController3);
                    motionController3.m25777I(width, height, this.f33625o, getNanoTime());
                }
            }
        }
        float fM25946E = this.f33600b.m25946E();
        if (fM25946E != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i12 = 0; i12 < childCount; i12++) {
                MotionController motionController4 = (MotionController) this.f33621m.get(getChildAt(i12));
                float fM25792o = motionController4.m25792o() + motionController4.m25791n();
                fMin = Math.min(fMin, fM25792o);
                fMax = Math.max(fMax, fM25792o);
            }
            for (int i13 = 0; i13 < childCount; i13++) {
                MotionController motionController5 = (MotionController) this.f33621m.get(getChildAt(i13));
                float fM25791n = motionController5.m25791n();
                float fM25792o2 = motionController5.m25792o();
                motionController5.f33554o = 1.0f / (1.0f - fM25946E);
                motionController5.f33553n = fM25946E - ((((fM25791n + fM25792o2) - fMin) * fM25946E) / (fMax - fMin));
            }
        }
        this.f33627p = 0.0f;
        this.f33629q = 0.0f;
        this.f33637u = true;
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        MotionScene motionScene;
        MotionScene.Transition transition;
        if (!this.f33601b0 && this.f33611h == -1 && (motionScene = this.f33600b) != null && (transition = motionScene.f33724c) != null) {
            int iM26015z = transition.m26015z();
            if (iM26015z == 0) {
                return;
            }
            if (iM26015z == 2) {
                int childCount = getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    ((MotionController) this.f33621m.get(getChildAt(i3))).m25799z();
                }
                return;
            }
        }
        super.requestLayout();
    }

    /* JADX INFO: renamed from: s0 */
    public void m25866s0() {
        this.f33646y0.m25887e(this.mLayoutWidget, this.f33600b.m25968l(this.f33609g), this.f33600b.m25968l(this.f33613i));
        m25855f0();
    }

    public void setDebugMode(int i3) {
        this.f33645y = i3;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z2) {
        this.f33642w0 = z2;
    }

    public void setInteractionEnabled(boolean z2) {
        this.f33619l = z2;
    }

    public void setInterpolatedProgress(float f3) {
        if (this.f33600b != null) {
            setState(TransitionState.MOVING);
            Interpolator interpolatorM25974s = this.f33600b.m25974s();
            if (interpolatorM25974s != null) {
                setProgress(interpolatorM25974s.getInterpolation(f3));
                return;
            }
        }
        setProgress(f3);
    }

    public void setOnHide(float f3) {
        ArrayList arrayList = this.f33591P;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((MotionHelper) this.f33591P.get(i3)).setProgress(f3);
            }
        }
    }

    public void setOnShow(float f3) {
        ArrayList arrayList = this.f33590O;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((MotionHelper) this.f33590O.get(i3)).setProgress(f3);
            }
        }
    }

    public void setProgress(float f3) {
        if (f3 < 0.0f || f3 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.f33620l0 == null) {
                this.f33620l0 = new StateCache();
            }
            this.f33620l0.m25902e(f3);
            return;
        }
        if (f3 <= 0.0f) {
            if (this.f33629q == 1.0f && this.f33611h == this.f33613i) {
                setState(TransitionState.MOVING);
            }
            this.f33611h = this.f33609g;
            if (this.f33629q == 0.0f) {
                setState(TransitionState.FINISHED);
            }
        } else if (f3 >= 1.0f) {
            if (this.f33629q == 0.0f && this.f33611h == this.f33609g) {
                setState(TransitionState.MOVING);
            }
            this.f33611h = this.f33613i;
            if (this.f33629q == 1.0f) {
                setState(TransitionState.FINISHED);
            }
        } else {
            this.f33611h = -1;
            setState(TransitionState.MOVING);
        }
        if (this.f33600b == null) {
            return;
        }
        this.f33635t = true;
        this.f33633s = f3;
        this.f33627p = f3;
        this.f33631r = -1L;
        this.f33623n = -1L;
        this.f33602c = null;
        this.f33637u = true;
        invalidate();
    }

    public void setScene(MotionScene motionScene) {
        this.f33600b = motionScene;
        motionScene.m25956W(isRtl());
        m25855f0();
    }

    void setStartState(int i3) {
        if (isAttachedToWindow()) {
            this.f33611h = i3;
            return;
        }
        if (this.f33620l0 == null) {
            this.f33620l0 = new StateCache();
        }
        this.f33620l0.m25903f(i3);
        this.f33620l0.m25901d(i3);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int i3, int i4, int i5) {
        setState(TransitionState.SETUP);
        this.f33611h = i3;
        this.f33609g = -1;
        this.f33613i = -1;
        ConstraintLayoutStates constraintLayoutStates = this.mConstraintLayoutSpec;
        if (constraintLayoutStates != null) {
            constraintLayoutStates.m26133d(i3, i4, i5);
            return;
        }
        MotionScene motionScene = this.f33600b;
        if (motionScene != null) {
            motionScene.m25968l(i3).m26171i(this);
        }
    }

    void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.f33611h == -1) {
            return;
        }
        TransitionState transitionState3 = this.f33644x0;
        this.f33644x0 = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            m25822S();
        }
        int i3 = C19215.f33653a[transitionState3.ordinal()];
        if (i3 != 1 && i3 != 2) {
            if (i3 == 3 && transitionState == transitionState2) {
                m25845T();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            m25822S();
        }
        if (transitionState == transitionState2) {
            m25845T();
        }
    }

    public void setTransition(int i3) {
        float f3;
        if (this.f33600b != null) {
            MotionScene.Transition transitionM25850Y = m25850Y(i3);
            this.f33609g = transitionM25850Y.m26002A();
            this.f33613i = transitionM25850Y.m26014y();
            if (!isAttachedToWindow()) {
                if (this.f33620l0 == null) {
                    this.f33620l0 = new StateCache();
                }
                this.f33620l0.m25903f(this.f33609g);
                this.f33620l0.m25901d(this.f33613i);
                return;
            }
            int i4 = this.f33611h;
            if (i4 == this.f33609g) {
                f3 = 0.0f;
            } else {
                f3 = i4 == this.f33613i ? 1.0f : Float.NaN;
            }
            this.f33600b.m25958Y(transitionM25850Y);
            this.f33646y0.m25887e(this.mLayoutWidget, this.f33600b.m25968l(this.f33609g), this.f33600b.m25968l(this.f33613i));
            m25855f0();
            if (this.f33629q != f3) {
                if (f3 == 0.0f) {
                    m25843P(true);
                    this.f33600b.m25968l(this.f33609g).m26171i(this);
                } else if (f3 == 1.0f) {
                    m25843P(false);
                    this.f33600b.m25968l(this.f33613i).m26171i(this);
                }
            }
            this.f33629q = Float.isNaN(f3) ? 0.0f : f3;
            if (!Float.isNaN(f3)) {
                setProgress(f3);
                return;
            }
            Log.v("MotionLayout", Debug.m25599b() + " transitionToStart ");
            m25861n0();
        }
    }

    protected void setTransition(MotionScene.Transition transition) {
        this.f33600b.m25958Y(transition);
        setState(TransitionState.SETUP);
        if (this.f33611h == this.f33600b.m25973q()) {
            this.f33629q = 1.0f;
            this.f33627p = 1.0f;
            this.f33633s = 1.0f;
        } else {
            this.f33629q = 0.0f;
            this.f33627p = 0.0f;
            this.f33633s = 0.0f;
        }
        this.f33631r = transition.m26005D(1) ? -1L : getNanoTime();
        int iM25947F = this.f33600b.m25947F();
        int iM25973q = this.f33600b.m25973q();
        if (iM25947F == this.f33609g && iM25973q == this.f33613i) {
            return;
        }
        this.f33609g = iM25947F;
        this.f33613i = iM25973q;
        this.f33600b.m25957X(iM25947F, iM25973q);
        this.f33646y0.m25887e(this.mLayoutWidget, this.f33600b.m25968l(this.f33609g), this.f33600b.m25968l(this.f33613i));
        this.f33646y0.m25891i(this.f33609g, this.f33613i);
        this.f33646y0.m25890h();
        m25855f0();
    }

    public void setTransitionDuration(int i3) {
        MotionScene motionScene = this.f33600b;
        if (motionScene == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            motionScene.m25955V(i3);
        }
    }

    public void setTransitionListener(TransitionListener transitionListener) {
        this.f33639v = transitionListener;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f33620l0 == null) {
            this.f33620l0 = new StateCache();
        }
        this.f33620l0.m25904g(bundle);
        if (isAttachedToWindow()) {
            this.f33620l0.m25898a();
        }
    }

    /* JADX INFO: renamed from: t0 */
    public void m25867t0(int i3, ConstraintSet constraintSet) {
        MotionScene motionScene = this.f33600b;
        if (motionScene != null) {
            motionScene.m25954U(i3, constraintSet);
        }
        m25866s0();
        if (this.f33611h == i3) {
            constraintSet.m26171i(this);
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return Debug.m25600c(context, this.f33609g) + "->" + Debug.m25600c(context, this.f33613i) + " (pos:" + this.f33629q + " Dpos/Dt:" + this.f33607f;
    }

    /* JADX INFO: renamed from: u0 */
    public void m25868u0(int i3, View... viewArr) {
        MotionScene motionScene = this.f33600b;
        if (motionScene != null) {
            motionScene.m25961c0(i3, viewArr);
        } else {
            Log.e("MotionLayout", " no motionScene");
        }
    }
}
