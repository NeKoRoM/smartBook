package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class ViewTransition {

    /* JADX INFO: renamed from: w */
    private static String f33799w = "ViewTransition";

    /* JADX INFO: renamed from: a */
    private int f33800a;

    /* JADX INFO: renamed from: e */
    int f33804e;

    /* JADX INFO: renamed from: f */
    KeyFrames f33805f;

    /* JADX INFO: renamed from: g */
    ConstraintSet.Constraint f33806g;

    /* JADX INFO: renamed from: j */
    private int f33809j;

    /* JADX INFO: renamed from: k */
    private String f33810k;

    /* JADX INFO: renamed from: o */
    Context f33814o;

    /* JADX INFO: renamed from: b */
    private int f33801b = -1;

    /* JADX INFO: renamed from: c */
    private boolean f33802c = false;

    /* JADX INFO: renamed from: d */
    private int f33803d = 0;

    /* JADX INFO: renamed from: h */
    private int f33807h = -1;

    /* JADX INFO: renamed from: i */
    private int f33808i = -1;

    /* JADX INFO: renamed from: l */
    private int f33811l = 0;

    /* JADX INFO: renamed from: m */
    private String f33812m = null;

    /* JADX INFO: renamed from: n */
    private int f33813n = -1;

    /* JADX INFO: renamed from: p */
    private int f33815p = -1;

    /* JADX INFO: renamed from: q */
    private int f33816q = -1;

    /* JADX INFO: renamed from: r */
    private int f33817r = -1;

    /* JADX INFO: renamed from: s */
    private int f33818s = -1;

    /* JADX INFO: renamed from: t */
    private int f33819t = -1;

    /* JADX INFO: renamed from: u */
    private int f33820u = -1;

    /* JADX INFO: renamed from: v */
    private int f33821v = -1;

    /* JADX INFO: loaded from: classes9.dex */
    static class Animate {

        /* JADX INFO: renamed from: a */
        private final int f33823a;

        /* JADX INFO: renamed from: b */
        private final int f33824b;

        /* JADX INFO: renamed from: c */
        long f33825c;

        /* JADX INFO: renamed from: d */
        MotionController f33826d;

        /* JADX INFO: renamed from: e */
        int f33827e;

        /* JADX INFO: renamed from: f */
        int f33828f;

        /* JADX INFO: renamed from: h */
        ViewTransitionController f33830h;

        /* JADX INFO: renamed from: i */
        Interpolator f33831i;

        /* JADX INFO: renamed from: k */
        float f33833k;

        /* JADX INFO: renamed from: l */
        float f33834l;

        /* JADX INFO: renamed from: m */
        long f33835m;

        /* JADX INFO: renamed from: o */
        boolean f33837o;

        /* JADX INFO: renamed from: g */
        KeyCache f33829g = new KeyCache();

        /* JADX INFO: renamed from: j */
        boolean f33832j = false;

        /* JADX INFO: renamed from: n */
        Rect f33836n = new Rect();

        Animate(ViewTransitionController viewTransitionController, MotionController motionController, int i3, int i4, int i5, Interpolator interpolator, int i6, int i7) {
            this.f33837o = false;
            this.f33830h = viewTransitionController;
            this.f33826d = motionController;
            this.f33827e = i3;
            this.f33828f = i4;
            long jNanoTime = System.nanoTime();
            this.f33825c = jNanoTime;
            this.f33835m = jNanoTime;
            this.f33830h.m26068b(this);
            this.f33831i = interpolator;
            this.f33823a = i6;
            this.f33824b = i7;
            if (i5 == 3) {
                this.f33837o = true;
            }
            this.f33834l = i3 == 0 ? Float.MAX_VALUE : 1.0f / i3;
            m26060a();
        }

        /* JADX INFO: renamed from: a */
        void m26060a() {
            if (this.f33832j) {
                m26062c();
            } else {
                m26061b();
            }
        }

        /* JADX INFO: renamed from: b */
        void m26061b() {
            long jNanoTime = System.nanoTime();
            long j3 = jNanoTime - this.f33835m;
            this.f33835m = jNanoTime;
            float f3 = this.f33833k + (((float) (j3 * 1.0E-6d)) * this.f33834l);
            this.f33833k = f3;
            if (f3 >= 1.0f) {
                this.f33833k = 1.0f;
            }
            Interpolator interpolator = this.f33831i;
            float interpolation = interpolator == null ? this.f33833k : interpolator.getInterpolation(this.f33833k);
            MotionController motionController = this.f33826d;
            boolean zM25798x = motionController.m25798x(motionController.f33541b, interpolation, jNanoTime, this.f33829g);
            if (this.f33833k >= 1.0f) {
                if (this.f33823a != -1) {
                    this.f33826d.m25797v().setTag(this.f33823a, Long.valueOf(System.nanoTime()));
                }
                if (this.f33824b != -1) {
                    this.f33826d.m25797v().setTag(this.f33824b, null);
                }
                if (!this.f33837o) {
                    this.f33830h.m26072g(this);
                }
            }
            if (this.f33833k < 1.0f || zM25798x) {
                this.f33830h.m26071e();
            }
        }

        /* JADX INFO: renamed from: c */
        void m26062c() {
            long jNanoTime = System.nanoTime();
            long j3 = jNanoTime - this.f33835m;
            this.f33835m = jNanoTime;
            float f3 = this.f33833k - (((float) (j3 * 1.0E-6d)) * this.f33834l);
            this.f33833k = f3;
            if (f3 < 0.0f) {
                this.f33833k = 0.0f;
            }
            Interpolator interpolator = this.f33831i;
            float interpolation = interpolator == null ? this.f33833k : interpolator.getInterpolation(this.f33833k);
            MotionController motionController = this.f33826d;
            boolean zM25798x = motionController.m25798x(motionController.f33541b, interpolation, jNanoTime, this.f33829g);
            if (this.f33833k <= 0.0f) {
                if (this.f33823a != -1) {
                    this.f33826d.m25797v().setTag(this.f33823a, Long.valueOf(System.nanoTime()));
                }
                if (this.f33824b != -1) {
                    this.f33826d.m25797v().setTag(this.f33824b, null);
                }
                this.f33830h.m26072g(this);
            }
            if (this.f33833k > 0.0f || zM25798x) {
                this.f33830h.m26071e();
            }
        }

        /* JADX INFO: renamed from: d */
        public void m26063d(int i3, float f3, float f4) {
            if (i3 == 1) {
                if (this.f33832j) {
                    return;
                }
                m26064e(true);
            } else {
                if (i3 != 2) {
                    return;
                }
                this.f33826d.m25797v().getHitRect(this.f33836n);
                if (this.f33836n.contains((int) f3, (int) f4) || this.f33832j) {
                    return;
                }
                m26064e(true);
            }
        }

        /* JADX INFO: renamed from: e */
        void m26064e(boolean z2) {
            int i3;
            this.f33832j = z2;
            if (z2 && (i3 = this.f33828f) != -1) {
                this.f33834l = i3 == 0 ? Float.MAX_VALUE : 1.0f / i3;
            }
            this.f33830h.m26071e();
            this.f33835m = System.nanoTime();
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    ViewTransition(Context context, XmlPullParser xmlPullParser) {
        byte b3;
        this.f33814o = context;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                b3 = -1;
                            } else {
                                b3 = 2;
                            }
                            break;
                        case -1239391468:
                            if (!name.equals("KeyFrameSet")) {
                                b3 = -1;
                            } else {
                                b3 = 1;
                            }
                            break;
                        case 61998586:
                            if (!name.equals("ViewTransition")) {
                                b3 = -1;
                            } else {
                                b3 = 0;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                b3 = -1;
                            } else {
                                b3 = 4;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                b3 = -1;
                            } else {
                                b3 = 3;
                            }
                            break;
                        default:
                            b3 = -1;
                            break;
                    }
                    if (b3 == 0) {
                        m26048l(context, xmlPullParser);
                    } else if (b3 == 1) {
                        this.f33805f = new KeyFrames(context, xmlPullParser);
                    } else if (b3 == 2) {
                        this.f33806g = ConstraintSet.m26154m(context, xmlPullParser);
                    } else if (b3 == 3 || b3 == 4) {
                        ConstraintAttribute.m26096i(context, xmlPullParser, this.f33806g.f34108g);
                    } else {
                        Log.e(f33799w, Debug.m25598a() + " unknown tag " + name);
                        Log.e(f33799w, ".xml:" + xmlPullParser.getLineNumber());
                    }
                } else if (eventType == 3 && "ViewTransition".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        } catch (XmlPullParserException e4) {
            e4.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void m26047j(View[] viewArr) {
        if (this.f33815p != -1) {
            for (View view : viewArr) {
                view.setTag(this.f33815p, Long.valueOf(System.nanoTime()));
            }
        }
        if (this.f33816q != -1) {
            for (View view2 : viewArr) {
                view2.setTag(this.f33816q, null);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m26048l(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.f34783ta);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == R.styleable.f34795ua) {
                this.f33800a = typedArrayObtainStyledAttributes.getResourceId(index, this.f33800a);
            } else if (index == R.styleable.f34282Ca) {
                if (MotionLayout.f33571E0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f33809j);
                    this.f33809j = resourceId;
                    if (resourceId == -1) {
                        this.f33810k = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.f33810k = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.f33809j = typedArrayObtainStyledAttributes.getResourceId(index, this.f33809j);
                }
            } else if (index == R.styleable.f34294Da) {
                this.f33801b = typedArrayObtainStyledAttributes.getInt(index, this.f33801b);
            } else if (index == R.styleable.f34330Ga) {
                this.f33802c = typedArrayObtainStyledAttributes.getBoolean(index, this.f33802c);
            } else if (index == R.styleable.f34306Ea) {
                this.f33803d = typedArrayObtainStyledAttributes.getInt(index, this.f33803d);
            } else if (index == R.styleable.f34843ya) {
                this.f33807h = typedArrayObtainStyledAttributes.getInt(index, this.f33807h);
            } else if (index == R.styleable.f34342Ha) {
                this.f33808i = typedArrayObtainStyledAttributes.getInt(index, this.f33808i);
            } else if (index == R.styleable.f34354Ia) {
                this.f33804e = typedArrayObtainStyledAttributes.getInt(index, this.f33804e);
            } else if (index == R.styleable.f34270Ba) {
                int i4 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i4 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f33813n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f33811l = -2;
                    }
                } else if (i4 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f33812m = string;
                    if (string == null || string.indexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) <= 0) {
                        this.f33811l = -1;
                    } else {
                        this.f33813n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f33811l = -2;
                    }
                } else {
                    this.f33811l = typedArrayObtainStyledAttributes.getInteger(index, this.f33811l);
                }
            } else if (index == R.styleable.f34318Fa) {
                this.f33815p = typedArrayObtainStyledAttributes.getResourceId(index, this.f33815p);
            } else if (index == R.styleable.f34831xa) {
                this.f33816q = typedArrayObtainStyledAttributes.getResourceId(index, this.f33816q);
            } else if (index == R.styleable.f34258Aa) {
                this.f33817r = typedArrayObtainStyledAttributes.getResourceId(index, this.f33817r);
            } else if (index == R.styleable.f34855za) {
                this.f33818s = typedArrayObtainStyledAttributes.getResourceId(index, this.f33818s);
            } else if (index == R.styleable.f34819wa) {
                this.f33820u = typedArrayObtainStyledAttributes.getResourceId(index, this.f33820u);
            } else if (index == R.styleable.f34807va) {
                this.f33819t = typedArrayObtainStyledAttributes.getInteger(index, this.f33819t);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: n */
    private void m26049n(MotionScene.Transition transition, View view) {
        int i3 = this.f33807h;
        if (i3 != -1) {
            transition.m26006E(i3);
        }
        transition.m26010I(this.f33803d);
        transition.m26008G(this.f33811l, this.f33812m, this.f33813n);
        int id = view.getId();
        KeyFrames keyFrames = this.f33805f;
        if (keyFrames != null) {
            ArrayList arrayListM25696d = keyFrames.m25696d(-1);
            KeyFrames keyFrames2 = new KeyFrames();
            Iterator it = arrayListM25696d.iterator();
            while (it.hasNext()) {
                keyFrames2.m25695c(((Key) it.next()).clone().m25614i(id));
            }
            transition.m26011t(keyFrames2);
        }
    }

    /* JADX INFO: renamed from: b */
    void m26050b(ViewTransitionController viewTransitionController, MotionLayout motionLayout, View view) {
        MotionController motionController = new MotionController(view);
        motionController.m25770B(view);
        this.f33805f.m25693a(motionController);
        motionController.m25777I(motionLayout.getWidth(), motionLayout.getHeight(), this.f33807h, System.nanoTime());
        new Animate(viewTransitionController, motionController, this.f33807h, this.f33808i, this.f33801b, m26054f(motionLayout.getContext()), this.f33815p, this.f33816q);
    }

    /* JADX INFO: renamed from: c */
    void m26051c(ViewTransitionController viewTransitionController, MotionLayout motionLayout, int i3, ConstraintSet constraintSet, final View... viewArr) {
        if (this.f33802c) {
            return;
        }
        int i4 = this.f33804e;
        if (i4 == 2) {
            m26050b(viewTransitionController, motionLayout, viewArr[0]);
            return;
        }
        if (i4 == 1) {
            for (int i5 : motionLayout.getConstraintSetIds()) {
                if (i5 != i3) {
                    ConstraintSet constraintSetM25848W = motionLayout.m25848W(i5);
                    for (View view : viewArr) {
                        ConstraintSet.Constraint constraintM26184z = constraintSetM25848W.m26184z(view.getId());
                        ConstraintSet.Constraint constraint = this.f33806g;
                        if (constraint != null) {
                            constraint.m26191d(constraintM26184z);
                            constraintM26184z.f34108g.putAll(this.f33806g.f34108g);
                        }
                    }
                }
            }
        }
        ConstraintSet constraintSet2 = new ConstraintSet();
        constraintSet2.m26178q(constraintSet);
        for (View view2 : viewArr) {
            ConstraintSet.Constraint constraintM26184z2 = constraintSet2.m26184z(view2.getId());
            ConstraintSet.Constraint constraint2 = this.f33806g;
            if (constraint2 != null) {
                constraint2.m26191d(constraintM26184z2);
                constraintM26184z2.f34108g.putAll(this.f33806g.f34108g);
            }
        }
        motionLayout.m25867t0(i3, constraintSet2);
        motionLayout.m25867t0(R.id.f34246b, constraintSet);
        motionLayout.setState(R.id.f34246b, -1, -1);
        MotionScene.Transition transition = new MotionScene.Transition(-1, motionLayout.f33600b, R.id.f34246b, i3);
        for (View view3 : viewArr) {
            m26049n(transition, view3);
        }
        motionLayout.setTransition(transition);
        motionLayout.m25860m0(new Runnable() { // from class: androidx.constraintlayout.motion.widget.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f33849b.m26047j(viewArr);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    boolean m26052d(View view) {
        int i3 = this.f33817r;
        boolean z2 = i3 == -1 || view.getTag(i3) != null;
        int i4 = this.f33818s;
        return z2 && (i4 == -1 || view.getTag(i4) == null);
    }

    /* JADX INFO: renamed from: e */
    int m26053e() {
        return this.f33800a;
    }

    /* JADX INFO: renamed from: f */
    Interpolator m26054f(Context context) {
        int i3 = this.f33811l;
        if (i3 == -2) {
            return AnimationUtils.loadInterpolator(context, this.f33813n);
        }
        if (i3 == -1) {
            final Easing easingM24647c = Easing.m24647c(this.f33812m);
            return new Interpolator(this) { // from class: androidx.constraintlayout.motion.widget.ViewTransition.1
                @Override // android.animation.TimeInterpolator
                public float getInterpolation(float f3) {
                    return (float) easingM24647c.mo24648a(f3);
                }
            };
        }
        if (i3 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i3 == 1) {
            return new AccelerateInterpolator();
        }
        if (i3 == 2) {
            return new DecelerateInterpolator();
        }
        if (i3 == 4) {
            return new BounceInterpolator();
        }
        if (i3 == 5) {
            return new OvershootInterpolator();
        }
        if (i3 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    /* JADX INFO: renamed from: g */
    public int m26055g() {
        return this.f33819t;
    }

    /* JADX INFO: renamed from: h */
    public int m26056h() {
        return this.f33820u;
    }

    /* JADX INFO: renamed from: i */
    public int m26057i() {
        return this.f33801b;
    }

    /* JADX INFO: renamed from: k */
    boolean m26058k(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f33809j == -1 && this.f33810k == null) || !m26052d(view)) {
            return false;
        }
        if (view.getId() == this.f33809j) {
            return true;
        }
        return this.f33810k != null && (view.getLayoutParams() instanceof ConstraintLayout.LayoutParams) && (str = ((ConstraintLayout.LayoutParams) view.getLayoutParams()).f34022c0) != null && str.matches(this.f33810k);
    }

    /* JADX INFO: renamed from: m */
    boolean m26059m(int i3) {
        int i4 = this.f33801b;
        if (i4 == 1) {
            return i3 == 0;
        }
        if (i4 == 2) {
            return i3 == 1;
        }
        return i4 == 3 && i3 == 0;
    }

    public String toString() {
        return "ViewTransition(" + Debug.m25600c(this.f33814o, this.f33800a) + ")";
    }
}
