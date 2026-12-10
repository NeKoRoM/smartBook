package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.R;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes6.dex */
class TouchResponse {

    /* JADX INFO: renamed from: G */
    private static final float[][] f33765G = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* JADX INFO: renamed from: H */
    private static final float[][] f33766H = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* JADX INFO: renamed from: r */
    private float f33790r;

    /* JADX INFO: renamed from: s */
    private float f33791s;

    /* JADX INFO: renamed from: t */
    private final MotionLayout f33792t;

    /* JADX INFO: renamed from: a */
    private int f33773a = 0;

    /* JADX INFO: renamed from: b */
    private int f33774b = 0;

    /* JADX INFO: renamed from: c */
    private int f33775c = 0;

    /* JADX INFO: renamed from: d */
    private int f33776d = -1;

    /* JADX INFO: renamed from: e */
    private int f33777e = -1;

    /* JADX INFO: renamed from: f */
    private int f33778f = -1;

    /* JADX INFO: renamed from: g */
    private float f33779g = 0.5f;

    /* JADX INFO: renamed from: h */
    private float f33780h = 0.5f;

    /* JADX INFO: renamed from: i */
    float f33781i = 0.5f;

    /* JADX INFO: renamed from: j */
    float f33782j = 0.5f;

    /* JADX INFO: renamed from: k */
    private int f33783k = -1;

    /* JADX INFO: renamed from: l */
    boolean f33784l = false;

    /* JADX INFO: renamed from: m */
    private float f33785m = 0.0f;

    /* JADX INFO: renamed from: n */
    private float f33786n = 1.0f;

    /* JADX INFO: renamed from: o */
    private boolean f33787o = false;

    /* JADX INFO: renamed from: p */
    private float[] f33788p = new float[2];

    /* JADX INFO: renamed from: q */
    private int[] f33789q = new int[2];

    /* JADX INFO: renamed from: u */
    private float f33793u = 4.0f;

    /* JADX INFO: renamed from: v */
    private float f33794v = 1.2f;

    /* JADX INFO: renamed from: w */
    private boolean f33795w = true;

    /* JADX INFO: renamed from: x */
    private float f33796x = 1.0f;

    /* JADX INFO: renamed from: y */
    private int f33797y = 0;

    /* JADX INFO: renamed from: z */
    private float f33798z = 10.0f;

    /* JADX INFO: renamed from: A */
    private float f33767A = 10.0f;

    /* JADX INFO: renamed from: B */
    private float f33768B = 1.0f;

    /* JADX INFO: renamed from: C */
    private float f33769C = Float.NaN;

    /* JADX INFO: renamed from: D */
    private float f33770D = Float.NaN;

    /* JADX INFO: renamed from: E */
    private int f33771E = 0;

    /* JADX INFO: renamed from: F */
    private int f33772F = 0;

    TouchResponse(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.f33792t = motionLayout;
        m26020c(context, Xml.asAttributeSet(xmlPullParser));
    }

    /* JADX INFO: renamed from: b */
    private void m26019b(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArray.getIndex(i3);
            if (index == R.styleable.f34710n9) {
                this.f33776d = typedArray.getResourceId(index, this.f33776d);
            } else if (index == R.styleable.f34722o9) {
                int i4 = typedArray.getInt(index, this.f33773a);
                this.f33773a = i4;
                float[] fArr = f33765G[i4];
                this.f33780h = fArr[0];
                this.f33779g = fArr[1];
            } else if (index == R.styleable.f34531Y8) {
                int i5 = typedArray.getInt(index, this.f33774b);
                this.f33774b = i5;
                float[][] fArr2 = f33766H;
                if (i5 < fArr2.length) {
                    float[] fArr3 = fArr2[i5];
                    this.f33785m = fArr3[0];
                    this.f33786n = fArr3[1];
                } else {
                    this.f33786n = Float.NaN;
                    this.f33785m = Float.NaN;
                    this.f33784l = true;
                }
            } else if (index == R.styleable.f34590d9) {
                this.f33793u = typedArray.getFloat(index, this.f33793u);
            } else if (index == R.styleable.f34578c9) {
                this.f33794v = typedArray.getFloat(index, this.f33794v);
            } else if (index == R.styleable.f34602e9) {
                this.f33795w = typedArray.getBoolean(index, this.f33795w);
            } else if (index == R.styleable.f34542Z8) {
                this.f33796x = typedArray.getFloat(index, this.f33796x);
            } else if (index == R.styleable.f34554a9) {
                this.f33798z = typedArray.getFloat(index, this.f33798z);
            } else if (index == R.styleable.f34734p9) {
                this.f33777e = typedArray.getResourceId(index, this.f33777e);
            } else if (index == R.styleable.f34626g9) {
                this.f33775c = typedArray.getInt(index, this.f33775c);
            } else if (index == R.styleable.f34614f9) {
                this.f33797y = typedArray.getInteger(index, 0);
            } else if (index == R.styleable.f34566b9) {
                this.f33778f = typedArray.getResourceId(index, 0);
            } else if (index == R.styleable.f34638h9) {
                this.f33783k = typedArray.getResourceId(index, this.f33783k);
            } else if (index == R.styleable.f34662j9) {
                this.f33767A = typedArray.getFloat(index, this.f33767A);
            } else if (index == R.styleable.f34674k9) {
                this.f33768B = typedArray.getFloat(index, this.f33768B);
            } else if (index == R.styleable.f34686l9) {
                this.f33769C = typedArray.getFloat(index, this.f33769C);
            } else if (index == R.styleable.f34698m9) {
                this.f33770D = typedArray.getFloat(index, this.f33770D);
            } else if (index == R.styleable.f34650i9) {
                this.f33771E = typedArray.getInt(index, this.f33771E);
            } else if (index == R.styleable.f34520X8) {
                this.f33772F = typedArray.getInt(index, this.f33772F);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m26020c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f34509W8);
        m26019b(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: A */
    void m26021A() {
        View viewFindViewById;
        int i3 = this.f33776d;
        if (i3 != -1) {
            viewFindViewById = this.f33792t.findViewById(i3);
            if (viewFindViewById == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + Debug.m25600c(this.f33792t.getContext(), this.f33776d));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new View.OnTouchListener(this) { // from class: androidx.constraintlayout.motion.widget.TouchResponse.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    return false;
                }
            });
            nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener(this) { // from class: androidx.constraintlayout.motion.widget.TouchResponse.2
                @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                /* JADX INFO: renamed from: a */
                public void mo576a(NestedScrollView nestedScrollView2, int i4, int i5, int i6, int i7) {
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    float m26022a(float f3, float f4) {
        return (f3 * this.f33785m) + (f4 * this.f33786n);
    }

    /* JADX INFO: renamed from: d */
    public int m26023d() {
        return this.f33772F;
    }

    /* JADX INFO: renamed from: e */
    public int m26024e() {
        return this.f33797y;
    }

    /* JADX INFO: renamed from: f */
    RectF m26025f(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i3 = this.f33778f;
        if (i3 == -1 || (viewFindViewById = viewGroup.findViewById(i3)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    /* JADX INFO: renamed from: g */
    float m26026g() {
        return this.f33794v;
    }

    /* JADX INFO: renamed from: h */
    public float m26027h() {
        return this.f33793u;
    }

    /* JADX INFO: renamed from: i */
    boolean m26028i() {
        return this.f33795w;
    }

    /* JADX INFO: renamed from: j */
    float m26029j(float f3, float f4) {
        this.f33792t.m25847V(this.f33776d, this.f33792t.getProgress(), this.f33780h, this.f33779g, this.f33788p);
        float f5 = this.f33785m;
        if (f5 != 0.0f) {
            float[] fArr = this.f33788p;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f3 * f5) / fArr[0];
        }
        float[] fArr2 = this.f33788p;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f4 * this.f33786n) / fArr2[1];
    }

    /* JADX INFO: renamed from: k */
    public int m26030k() {
        return this.f33771E;
    }

    /* JADX INFO: renamed from: l */
    public float m26031l() {
        return this.f33767A;
    }

    /* JADX INFO: renamed from: m */
    public float m26032m() {
        return this.f33768B;
    }

    /* JADX INFO: renamed from: n */
    public float m26033n() {
        return this.f33769C;
    }

    /* JADX INFO: renamed from: o */
    public float m26034o() {
        return this.f33770D;
    }

    /* JADX INFO: renamed from: p */
    RectF m26035p(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i3 = this.f33777e;
        if (i3 == -1 || (viewFindViewById = viewGroup.findViewById(i3)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    /* JADX INFO: renamed from: q */
    int m26036q() {
        return this.f33777e;
    }

    /* JADX INFO: renamed from: r */
    boolean m26037r() {
        return this.f33787o;
    }

    /* JADX INFO: renamed from: s */
    void m26038s(MotionEvent motionEvent, MotionLayout.MotionTracker motionTracker, int i3, MotionScene motionScene) {
        int i4;
        if (this.f33784l) {
            m26039t(motionEvent, motionTracker, i3, motionScene);
            return;
        }
        motionTracker.mo25893b(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f33790r = motionEvent.getRawX();
            this.f33791s = motionEvent.getRawY();
            this.f33787o = false;
            return;
        }
        if (action == 1) {
            this.f33787o = false;
            motionTracker.mo25895d(1000);
            float fMo25896e = motionTracker.mo25896e();
            float fMo25894c = motionTracker.mo25894c();
            float progress = this.f33792t.getProgress();
            int i5 = this.f33776d;
            if (i5 != -1) {
                this.f33792t.m25847V(i5, progress, this.f33780h, this.f33779g, this.f33788p);
            } else {
                float fMin = Math.min(this.f33792t.getWidth(), this.f33792t.getHeight());
                float[] fArr = this.f33788p;
                fArr[1] = this.f33786n * fMin;
                fArr[0] = fMin * this.f33785m;
            }
            float f3 = this.f33785m;
            float[] fArr2 = this.f33788p;
            float fAbs = f3 != 0.0f ? fMo25896e / fArr2[0] : fMo25894c / fArr2[1];
            float f4 = !Float.isNaN(fAbs) ? (fAbs / 3.0f) + progress : progress;
            if (f4 == 0.0f || f4 == 1.0f || (i4 = this.f33775c) == 3) {
                if (0.0f >= f4 || 1.0f <= f4) {
                    this.f33792t.setState(MotionLayout.TransitionState.FINISHED);
                    return;
                }
                return;
            }
            float f5 = ((double) f4) < 0.5d ? 0.0f : 1.0f;
            if (i4 == 6) {
                if (progress + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f5 = 1.0f;
            }
            if (this.f33775c == 7) {
                if (progress + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f5 = 0.0f;
            }
            this.f33792t.m25858k0(this.f33775c, f5, fAbs);
            if (0.0f >= progress || 1.0f <= progress) {
                this.f33792t.setState(MotionLayout.TransitionState.FINISHED);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = motionEvent.getRawY() - this.f33791s;
        float rawX = motionEvent.getRawX() - this.f33790r;
        if (Math.abs((this.f33785m * rawX) + (this.f33786n * rawY)) > this.f33798z || this.f33787o) {
            float progress2 = this.f33792t.getProgress();
            if (!this.f33787o) {
                this.f33787o = true;
                this.f33792t.setProgress(progress2);
            }
            int i6 = this.f33776d;
            if (i6 != -1) {
                this.f33792t.m25847V(i6, progress2, this.f33780h, this.f33779g, this.f33788p);
            } else {
                float fMin2 = Math.min(this.f33792t.getWidth(), this.f33792t.getHeight());
                float[] fArr3 = this.f33788p;
                fArr3[1] = this.f33786n * fMin2;
                fArr3[0] = fMin2 * this.f33785m;
            }
            float f6 = this.f33785m;
            float[] fArr4 = this.f33788p;
            if (Math.abs(((f6 * fArr4[0]) + (this.f33786n * fArr4[1])) * this.f33796x) < 0.01d) {
                float[] fArr5 = this.f33788p;
                fArr5[0] = 0.01f;
                fArr5[1] = 0.01f;
            }
            float fMax = Math.max(Math.min(progress2 + (this.f33785m != 0.0f ? rawX / this.f33788p[0] : rawY / this.f33788p[1]), 1.0f), 0.0f);
            if (this.f33775c == 6) {
                fMax = Math.max(fMax, 0.01f);
            }
            if (this.f33775c == 7) {
                fMax = Math.min(fMax, 0.99f);
            }
            float progress3 = this.f33792t.getProgress();
            if (fMax != progress3) {
                if (progress3 == 0.0f || progress3 == 1.0f) {
                    this.f33792t.m25843P(progress3 == 0.0f);
                }
                this.f33792t.setProgress(fMax);
                motionTracker.mo25895d(1000);
                this.f33792t.f33607f = this.f33785m != 0.0f ? motionTracker.mo25896e() / this.f33788p[0] : motionTracker.mo25894c() / this.f33788p[1];
            } else {
                this.f33792t.f33607f = 0.0f;
            }
            this.f33790r = motionEvent.getRawX();
            this.f33791s = motionEvent.getRawY();
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0273  */
    /* JADX WARN: Code duplicated, block: B:58:0x0297  */
    /* JADX WARN: Code duplicated, block: B:61:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x02c3  */
    /* JADX INFO: renamed from: t */
    void m26039t(MotionEvent motionEvent, MotionLayout.MotionTracker motionTracker, int i3, MotionScene motionScene) {
        float left;
        float f3;
        int top;
        int bottom;
        int i4;
        float degrees;
        float f4;
        int i5;
        motionTracker.mo25893b(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f33790r = motionEvent.getRawX();
            this.f33791s = motionEvent.getRawY();
            this.f33787o = false;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            motionEvent.getRawY();
            motionEvent.getRawX();
            float width = this.f33792t.getWidth() / 2.0f;
            float height = this.f33792t.getHeight() / 2.0f;
            int i6 = this.f33783k;
            if (i6 != -1) {
                View viewFindViewById = this.f33792t.findViewById(i6);
                this.f33792t.getLocationOnScreen(this.f33789q);
                float left2 = this.f33789q[0] + ((viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f);
                height = ((viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f) + this.f33789q[1];
                width = left2;
            } else {
                int i7 = this.f33776d;
                if (i7 != -1) {
                    View viewFindViewById2 = this.f33792t.findViewById(this.f33792t.m25849X(i7).m25785h());
                    if (viewFindViewById2 == null) {
                        Log.e("TouchResponse", "could not find view to animate to");
                    } else {
                        this.f33792t.getLocationOnScreen(this.f33789q);
                        width = this.f33789q[0] + ((viewFindViewById2.getLeft() + viewFindViewById2.getRight()) / 2.0f);
                        height = this.f33789q[1] + ((viewFindViewById2.getTop() + viewFindViewById2.getBottom()) / 2.0f);
                    }
                }
            }
            float rawX = motionEvent.getRawX() - width;
            float rawY = motionEvent.getRawY() - height;
            double dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
            float fAtan2 = (float) (((dAtan2 - Math.atan2(this.f33791s - height, this.f33790r - width)) * 180.0d) / 3.141592653589793d);
            if (fAtan2 > 330.0f) {
                fAtan2 -= 360.0f;
            } else if (fAtan2 < -330.0f) {
                fAtan2 += 360.0f;
            }
            if (Math.abs(fAtan2) > 0.01d || this.f33787o) {
                float progress = this.f33792t.getProgress();
                if (!this.f33787o) {
                    this.f33787o = true;
                    this.f33792t.setProgress(progress);
                }
                int i8 = this.f33776d;
                if (i8 != -1) {
                    this.f33792t.m25847V(i8, progress, this.f33780h, this.f33779g, this.f33788p);
                    float[] fArr = this.f33788p;
                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                } else {
                    this.f33788p[1] = 360.0f;
                }
                float fMax = Math.max(Math.min(progress + ((fAtan2 * this.f33796x) / this.f33788p[1]), 1.0f), 0.0f);
                float progress2 = this.f33792t.getProgress();
                if (fMax != progress2) {
                    if (progress2 == 0.0f || progress2 == 1.0f) {
                        this.f33792t.m25843P(progress2 == 0.0f);
                    }
                    this.f33792t.setProgress(fMax);
                    motionTracker.mo25895d(1000);
                    float fMo25896e = motionTracker.mo25896e();
                    double dMo25894c = motionTracker.mo25894c();
                    double d3 = fMo25896e;
                    this.f33792t.f33607f = (float) Math.toDegrees((float) ((Math.hypot(dMo25894c, d3) * Math.sin(Math.atan2(dMo25894c, d3) - dAtan2)) / Math.hypot(rawX, rawY)));
                } else {
                    this.f33792t.f33607f = 0.0f;
                }
                this.f33790r = motionEvent.getRawX();
                this.f33791s = motionEvent.getRawY();
                return;
            }
            return;
        }
        this.f33787o = false;
        motionTracker.mo25895d(16);
        float fMo25896e2 = motionTracker.mo25896e();
        float fMo25894c = motionTracker.mo25894c();
        float progress3 = this.f33792t.getProgress();
        float width2 = this.f33792t.getWidth() / 2.0f;
        float height2 = this.f33792t.getHeight() / 2.0f;
        int i9 = this.f33783k;
        if (i9 == -1) {
            int i10 = this.f33776d;
            if (i10 != -1) {
                View viewFindViewById3 = this.f33792t.findViewById(this.f33792t.m25849X(i10).m25785h());
                this.f33792t.getLocationOnScreen(this.f33789q);
                left = this.f33789q[0] + ((viewFindViewById3.getLeft() + viewFindViewById3.getRight()) / 2.0f);
                f3 = this.f33789q[1];
                top = viewFindViewById3.getTop();
                bottom = viewFindViewById3.getBottom();
            }
            float rawX2 = motionEvent.getRawX() - width2;
            float rawY2 = motionEvent.getRawY() - height2;
            double degrees2 = Math.toDegrees(Math.atan2(rawY2, rawX2));
            i4 = this.f33776d;
            if (i4 != -1) {
                this.f33792t.m25847V(i4, progress3, this.f33780h, this.f33779g, this.f33788p);
                float[] fArr2 = this.f33788p;
                fArr2[1] = (float) Math.toDegrees(fArr2[1]);
            } else {
                this.f33788p[1] = 360.0f;
            }
            degrees = ((float) (Math.toDegrees(Math.atan2(fMo25894c + rawY2, fMo25896e2 + rawX2)) - degrees2)) * 62.5f;
            if (Float.isNaN(degrees)) {
                f4 = progress3;
            } else {
                f4 = (((degrees * 3.0f) * this.f33796x) / this.f33788p[1]) + progress3;
            }
            if (f4 != 0.0f || f4 == 1.0f || (i5 = this.f33775c) == 3) {
                if (0.0f < f4 || 1.0f <= f4) {
                    this.f33792t.setState(MotionLayout.TransitionState.FINISHED);
                }
                return;
            }
            float fAbs = (degrees * this.f33796x) / this.f33788p[1];
            float f5 = ((double) f4) < 0.5d ? 0.0f : 1.0f;
            if (i5 == 6) {
                if (progress3 + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f5 = 1.0f;
            }
            if (this.f33775c == 7) {
                if (progress3 + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f5 = 0.0f;
            }
            this.f33792t.m25858k0(this.f33775c, f5, fAbs * 3.0f);
            if (0.0f >= progress3 || 1.0f <= progress3) {
                this.f33792t.setState(MotionLayout.TransitionState.FINISHED);
                return;
            }
            return;
        }
        View viewFindViewById4 = this.f33792t.findViewById(i9);
        this.f33792t.getLocationOnScreen(this.f33789q);
        left = this.f33789q[0] + ((viewFindViewById4.getLeft() + viewFindViewById4.getRight()) / 2.0f);
        f3 = this.f33789q[1];
        top = viewFindViewById4.getTop();
        bottom = viewFindViewById4.getBottom();
        height2 = f3 + ((top + bottom) / 2.0f);
        width2 = left;
        float rawX3 = motionEvent.getRawX() - width2;
        float rawY3 = motionEvent.getRawY() - height2;
        double degrees3 = Math.toDegrees(Math.atan2(rawY3, rawX3));
        i4 = this.f33776d;
        if (i4 != -1) {
            this.f33792t.m25847V(i4, progress3, this.f33780h, this.f33779g, this.f33788p);
            float[] fArr3 = this.f33788p;
            fArr3[1] = (float) Math.toDegrees(fArr3[1]);
        } else {
            this.f33788p[1] = 360.0f;
        }
        degrees = ((float) (Math.toDegrees(Math.atan2(fMo25894c + rawY3, fMo25896e2 + rawX3)) - degrees3)) * 62.5f;
        if (Float.isNaN(degrees)) {
            f4 = (((degrees * 3.0f) * this.f33796x) / this.f33788p[1]) + progress3;
        } else {
            f4 = progress3;
        }
        if (f4 != 0.0f) {
        }
        if (0.0f < f4) {
        }
        this.f33792t.setState(MotionLayout.TransitionState.FINISHED);
    }

    public String toString() {
        if (Float.isNaN(this.f33785m)) {
            return "rotation";
        }
        return this.f33785m + " , " + this.f33786n;
    }

    /* JADX INFO: renamed from: u */
    void m26040u(float f3, float f4) {
        float progress = this.f33792t.getProgress();
        if (!this.f33787o) {
            this.f33787o = true;
            this.f33792t.setProgress(progress);
        }
        this.f33792t.m25847V(this.f33776d, progress, this.f33780h, this.f33779g, this.f33788p);
        float f5 = this.f33785m;
        float[] fArr = this.f33788p;
        if (Math.abs((f5 * fArr[0]) + (this.f33786n * fArr[1])) < 0.01d) {
            float[] fArr2 = this.f33788p;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f6 = this.f33785m;
        float fMax = Math.max(Math.min(progress + (f6 != 0.0f ? (f3 * f6) / this.f33788p[0] : (f4 * this.f33786n) / this.f33788p[1]), 1.0f), 0.0f);
        if (fMax != this.f33792t.getProgress()) {
            this.f33792t.setProgress(fMax);
        }
    }

    /* JADX INFO: renamed from: v */
    void m26041v(float f3, float f4) {
        this.f33787o = false;
        float progress = this.f33792t.getProgress();
        this.f33792t.m25847V(this.f33776d, progress, this.f33780h, this.f33779g, this.f33788p);
        float f5 = this.f33785m;
        float[] fArr = this.f33788p;
        float f6 = f5 != 0.0f ? (f3 * f5) / fArr[0] : (f4 * this.f33786n) / fArr[1];
        if (!Float.isNaN(f6)) {
            progress += f6 / 3.0f;
        }
        if (progress != 0.0f) {
            boolean z2 = progress != 1.0f;
            int i3 = this.f33775c;
            if ((i3 != 3) && z2) {
                this.f33792t.m25858k0(i3, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f6);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    void m26042w(float f3, float f4) {
        this.f33790r = f3;
        this.f33791s = f4;
    }

    /* JADX INFO: renamed from: x */
    public void m26043x(boolean z2) {
        if (z2) {
            float[][] fArr = f33766H;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = f33765G;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = f33766H;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = f33765G;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[] fArr5 = f33765G[this.f33773a];
        this.f33780h = fArr5[0];
        this.f33779g = fArr5[1];
        int i3 = this.f33774b;
        float[][] fArr6 = f33766H;
        if (i3 >= fArr6.length) {
            return;
        }
        float[] fArr7 = fArr6[i3];
        this.f33785m = fArr7[0];
        this.f33786n = fArr7[1];
    }

    /* JADX INFO: renamed from: y */
    public void m26044y(int i3) {
        this.f33775c = i3;
    }

    /* JADX INFO: renamed from: z */
    void m26045z(float f3, float f4) {
        this.f33790r = f3;
        this.f33791s = f4;
        this.f33787o = false;
    }
}
