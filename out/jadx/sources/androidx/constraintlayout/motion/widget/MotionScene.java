package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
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
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.StateSet;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes13.dex */
public class MotionScene {

    /* JADX INFO: renamed from: a */
    private final MotionLayout f33722a;

    /* JADX INFO: renamed from: n */
    private MotionEvent f33735n;

    /* JADX INFO: renamed from: q */
    private MotionLayout.MotionTracker f33738q;

    /* JADX INFO: renamed from: r */
    private boolean f33739r;

    /* JADX INFO: renamed from: s */
    final ViewTransitionController f33740s;

    /* JADX INFO: renamed from: t */
    float f33741t;

    /* JADX INFO: renamed from: u */
    float f33742u;

    /* JADX INFO: renamed from: b */
    StateSet f33723b = null;

    /* JADX INFO: renamed from: c */
    Transition f33724c = null;

    /* JADX INFO: renamed from: d */
    private boolean f33725d = false;

    /* JADX INFO: renamed from: e */
    private ArrayList f33726e = new ArrayList();

    /* JADX INFO: renamed from: f */
    private Transition f33727f = null;

    /* JADX INFO: renamed from: g */
    private ArrayList f33728g = new ArrayList();

    /* JADX INFO: renamed from: h */
    private SparseArray f33729h = new SparseArray();

    /* JADX INFO: renamed from: i */
    private HashMap f33730i = new HashMap();

    /* JADX INFO: renamed from: j */
    private SparseIntArray f33731j = new SparseIntArray();

    /* JADX INFO: renamed from: k */
    private boolean f33732k = false;

    /* JADX INFO: renamed from: l */
    private int f33733l = CommonGatewayClient.CODE_400;

    /* JADX INFO: renamed from: m */
    private int f33734m = 0;

    /* JADX INFO: renamed from: o */
    private boolean f33736o = false;

    /* JADX INFO: renamed from: p */
    private boolean f33737p = false;

    /* JADX INFO: loaded from: classes7.dex */
    public static class Transition {

        /* JADX INFO: renamed from: a */
        private int f33744a;

        /* JADX INFO: renamed from: b */
        private boolean f33745b;

        /* JADX INFO: renamed from: c */
        private int f33746c;

        /* JADX INFO: renamed from: d */
        private int f33747d;

        /* JADX INFO: renamed from: e */
        private int f33748e;

        /* JADX INFO: renamed from: f */
        private String f33749f;

        /* JADX INFO: renamed from: g */
        private int f33750g;

        /* JADX INFO: renamed from: h */
        private int f33751h;

        /* JADX INFO: renamed from: i */
        private float f33752i;

        /* JADX INFO: renamed from: j */
        private final MotionScene f33753j;

        /* JADX INFO: renamed from: k */
        private ArrayList f33754k;

        /* JADX INFO: renamed from: l */
        private TouchResponse f33755l;

        /* JADX INFO: renamed from: m */
        private ArrayList f33756m;

        /* JADX INFO: renamed from: n */
        private int f33757n;

        /* JADX INFO: renamed from: o */
        private boolean f33758o;

        /* JADX INFO: renamed from: p */
        private int f33759p;

        /* JADX INFO: renamed from: q */
        private int f33760q;

        /* JADX INFO: renamed from: r */
        private int f33761r;

        /* JADX INFO: loaded from: classes.dex */
        public static class TransitionOnClick implements View.OnClickListener {

            /* JADX INFO: renamed from: b */
            private final Transition f33762b;

            /* JADX INFO: renamed from: c */
            int f33763c;

            /* JADX INFO: renamed from: d */
            int f33764d;

            public TransitionOnClick(Context context, Transition transition, XmlPullParser xmlPullParser) {
                this.f33763c = -1;
                this.f33764d = 17;
                this.f33762b = transition;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.f34476T8);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i3 = 0; i3 < indexCount; i3++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i3);
                    if (index == R.styleable.f34498V8) {
                        this.f33763c = typedArrayObtainStyledAttributes.getResourceId(index, this.f33763c);
                    } else if (index == R.styleable.f34487U8) {
                        this.f33764d = typedArrayObtainStyledAttributes.getInt(index, this.f33764d);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            /* JADX INFO: renamed from: a */
            public void m26016a(MotionLayout motionLayout, int i3, Transition transition) {
                int i4 = this.f33763c;
                View viewFindViewById = motionLayout;
                if (i4 != -1) {
                    viewFindViewById = motionLayout.findViewById(i4);
                }
                if (viewFindViewById == null) {
                    Log.e("MotionScene", "OnClick could not find id " + this.f33763c);
                    return;
                }
                int i5 = transition.f33747d;
                int i6 = transition.f33746c;
                if (i5 == -1) {
                    viewFindViewById.setOnClickListener(this);
                    return;
                }
                int i7 = this.f33764d;
                boolean z2 = false;
                boolean z3 = ((i7 & 1) != 0 && i3 == i5) | ((i7 & 1) != 0 && i3 == i5) | ((i7 & 256) != 0 && i3 == i5) | ((i7 & 16) != 0 && i3 == i6);
                if ((i7 & 4096) != 0 && i3 == i6) {
                    z2 = true;
                }
                if (z3 || z2) {
                    viewFindViewById.setOnClickListener(this);
                }
            }

            /* JADX INFO: renamed from: b */
            boolean m26017b(Transition transition, MotionLayout motionLayout) {
                Transition transition2 = this.f33762b;
                if (transition2 == transition) {
                    return true;
                }
                int i3 = transition2.f33746c;
                int i4 = this.f33762b.f33747d;
                if (i4 == -1) {
                    return motionLayout.f33611h != i3;
                }
                int i5 = motionLayout.f33611h;
                return i5 == i4 || i5 == i3;
            }

            /* JADX INFO: renamed from: c */
            public void m26018c(MotionLayout motionLayout) {
                int i3 = this.f33763c;
                if (i3 == -1) {
                    return;
                }
                View viewFindViewById = motionLayout.findViewById(i3);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(null);
                    return;
                }
                Log.e("MotionScene", " (*)  could not find id " + this.f33763c);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.f33762b.f33753j.f33722a;
                if (motionLayout.m25852b0()) {
                    if (this.f33762b.f33747d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.m25862o0(this.f33762b.f33746c);
                            return;
                        }
                        Transition transition = new Transition(this.f33762b.f33753j, this.f33762b);
                        transition.f33747d = currentState;
                        transition.f33746c = this.f33762b.f33746c;
                        motionLayout.setTransition(transition);
                        motionLayout.m25859l0();
                        return;
                    }
                    Transition transition2 = this.f33762b.f33753j.f33724c;
                    int i3 = this.f33764d;
                    boolean z2 = false;
                    boolean z3 = ((i3 & 1) == 0 && (i3 & 256) == 0) ? false : true;
                    boolean z4 = ((i3 & 16) == 0 && (i3 & 4096) == 0) ? false : true;
                    if (z3 && z4) {
                        Transition transition3 = this.f33762b.f33753j.f33724c;
                        Transition transition4 = this.f33762b;
                        if (transition3 != transition4) {
                            motionLayout.setTransition(transition4);
                        }
                        if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                            z2 = z3;
                            z4 = false;
                        }
                    } else {
                        z2 = z3;
                    }
                    if (m26017b(transition2, motionLayout)) {
                        if (z2 && (this.f33764d & 1) != 0) {
                            motionLayout.setTransition(this.f33762b);
                            motionLayout.m25859l0();
                            return;
                        }
                        if (z4 && (this.f33764d & 16) != 0) {
                            motionLayout.setTransition(this.f33762b);
                            motionLayout.m25861n0();
                        } else if (z2 && (this.f33764d & 256) != 0) {
                            motionLayout.setTransition(this.f33762b);
                            motionLayout.setProgress(1.0f);
                        } else {
                            if (!z4 || (this.f33764d & 4096) == 0) {
                                return;
                            }
                            motionLayout.setTransition(this.f33762b);
                            motionLayout.setProgress(0.0f);
                        }
                    }
                }
            }
        }

        public Transition(int i3, MotionScene motionScene, int i4, int i5) {
            this.f33744a = -1;
            this.f33745b = false;
            this.f33746c = -1;
            this.f33747d = -1;
            this.f33748e = 0;
            this.f33749f = null;
            this.f33750g = -1;
            this.f33751h = CommonGatewayClient.CODE_400;
            this.f33752i = 0.0f;
            this.f33754k = new ArrayList();
            this.f33755l = null;
            this.f33756m = new ArrayList();
            this.f33757n = 0;
            this.f33758o = false;
            this.f33759p = -1;
            this.f33760q = 0;
            this.f33761r = 0;
            this.f33744a = i3;
            this.f33753j = motionScene;
            this.f33747d = i4;
            this.f33746c = i5;
            this.f33751h = motionScene.f33733l;
            this.f33760q = motionScene.f33734m;
        }

        Transition(MotionScene motionScene, Context context, XmlPullParser xmlPullParser) {
            this.f33744a = -1;
            this.f33745b = false;
            this.f33746c = -1;
            this.f33747d = -1;
            this.f33748e = 0;
            this.f33749f = null;
            this.f33750g = -1;
            this.f33751h = CommonGatewayClient.CODE_400;
            this.f33752i = 0.0f;
            this.f33754k = new ArrayList();
            this.f33755l = null;
            this.f33756m = new ArrayList();
            this.f33757n = 0;
            this.f33758o = false;
            this.f33759p = -1;
            this.f33760q = 0;
            this.f33761r = 0;
            this.f33751h = motionScene.f33733l;
            this.f33760q = motionScene.f33734m;
            this.f33753j = motionScene;
            m26001w(motionScene, context, Xml.asAttributeSet(xmlPullParser));
        }

        Transition(MotionScene motionScene, Transition transition) {
            this.f33744a = -1;
            this.f33745b = false;
            this.f33746c = -1;
            this.f33747d = -1;
            this.f33748e = 0;
            this.f33749f = null;
            this.f33750g = -1;
            this.f33751h = CommonGatewayClient.CODE_400;
            this.f33752i = 0.0f;
            this.f33754k = new ArrayList();
            this.f33755l = null;
            this.f33756m = new ArrayList();
            this.f33757n = 0;
            this.f33758o = false;
            this.f33759p = -1;
            this.f33760q = 0;
            this.f33761r = 0;
            this.f33753j = motionScene;
            this.f33751h = motionScene.f33733l;
            if (transition != null) {
                this.f33759p = transition.f33759p;
                this.f33748e = transition.f33748e;
                this.f33749f = transition.f33749f;
                this.f33750g = transition.f33750g;
                this.f33751h = transition.f33751h;
                this.f33754k = transition.f33754k;
                this.f33752i = transition.f33752i;
                this.f33760q = transition.f33760q;
            }
        }

        /* JADX INFO: renamed from: v */
        private void m26000v(MotionScene motionScene, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArray.getIndex(i3);
                if (index == R.styleable.f34567ba) {
                    this.f33746c = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f33746c);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        ConstraintSet constraintSet = new ConstraintSet();
                        constraintSet.m26163F(context, this.f33746c);
                        motionScene.f33729h.append(this.f33746c, constraintSet);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.f33746c = motionScene.m25930M(context, this.f33746c);
                    }
                } else if (index == R.styleable.f34579ca) {
                    this.f33747d = typedArray.getResourceId(index, this.f33747d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.f33747d);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName2)) {
                        ConstraintSet constraintSet2 = new ConstraintSet();
                        constraintSet2.m26163F(context, this.f33747d);
                        motionScene.f33729h.append(this.f33747d, constraintSet2);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.f33747d = motionScene.m25930M(context, this.f33747d);
                    }
                } else if (index == R.styleable.f34615fa) {
                    int i4 = typedArray.peekValue(index).type;
                    if (i4 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.f33750g = resourceId;
                        if (resourceId != -1) {
                            this.f33748e = -2;
                        }
                    } else if (i4 == 3) {
                        String string = typedArray.getString(index);
                        this.f33749f = string;
                        if (string != null) {
                            if (string.indexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) > 0) {
                                this.f33750g = typedArray.getResourceId(index, -1);
                                this.f33748e = -2;
                            } else {
                                this.f33748e = -1;
                            }
                        }
                    } else {
                        this.f33748e = typedArray.getInteger(index, this.f33748e);
                    }
                } else if (index == R.styleable.f34591da) {
                    int i5 = typedArray.getInt(index, this.f33751h);
                    this.f33751h = i5;
                    if (i5 < 8) {
                        this.f33751h = 8;
                    }
                } else if (index == R.styleable.f34639ha) {
                    this.f33752i = typedArray.getFloat(index, this.f33752i);
                } else if (index == R.styleable.f34555aa) {
                    this.f33757n = typedArray.getInteger(index, this.f33757n);
                } else if (index == R.styleable.f34543Z9) {
                    this.f33744a = typedArray.getResourceId(index, this.f33744a);
                } else if (index == R.styleable.f34651ia) {
                    this.f33758o = typedArray.getBoolean(index, this.f33758o);
                } else if (index == R.styleable.f34627ga) {
                    this.f33759p = typedArray.getInteger(index, -1);
                } else if (index == R.styleable.f34603ea) {
                    this.f33760q = typedArray.getInteger(index, 0);
                } else if (index == R.styleable.f34663ja) {
                    this.f33761r = typedArray.getInteger(index, 0);
                }
            }
            if (this.f33747d == -1) {
                this.f33745b = true;
            }
        }

        /* JADX INFO: renamed from: w */
        private void m26001w(MotionScene motionScene, Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f34532Y9);
            m26000v(motionScene, context, typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: A */
        public int m26002A() {
            return this.f33747d;
        }

        /* JADX INFO: renamed from: B */
        public TouchResponse m26003B() {
            return this.f33755l;
        }

        /* JADX INFO: renamed from: C */
        public boolean m26004C() {
            return !this.f33758o;
        }

        /* JADX INFO: renamed from: D */
        public boolean m26005D(int i3) {
            return (i3 & this.f33761r) != 0;
        }

        /* JADX INFO: renamed from: E */
        public void m26006E(int i3) {
            this.f33751h = Math.max(i3, 8);
        }

        /* JADX INFO: renamed from: F */
        public void m26007F(boolean z2) {
            this.f33758o = !z2;
        }

        /* JADX INFO: renamed from: G */
        public void m26008G(int i3, String str, int i4) {
            this.f33748e = i3;
            this.f33749f = str;
            this.f33750g = i4;
        }

        /* JADX INFO: renamed from: H */
        public void m26009H(int i3) {
            TouchResponse touchResponseM26003B = m26003B();
            if (touchResponseM26003B != null) {
                touchResponseM26003B.m26044y(i3);
            }
        }

        /* JADX INFO: renamed from: I */
        public void m26010I(int i3) {
            this.f33759p = i3;
        }

        /* JADX INFO: renamed from: t */
        public void m26011t(KeyFrames keyFrames) {
            this.f33754k.add(keyFrames);
        }

        /* JADX INFO: renamed from: u */
        public void m26012u(Context context, XmlPullParser xmlPullParser) {
            this.f33756m.add(new TransitionOnClick(context, this, xmlPullParser));
        }

        /* JADX INFO: renamed from: x */
        public int m26013x() {
            return this.f33757n;
        }

        /* JADX INFO: renamed from: y */
        public int m26014y() {
            return this.f33746c;
        }

        /* JADX INFO: renamed from: z */
        public int m26015z() {
            return this.f33760q;
        }
    }

    MotionScene(Context context, MotionLayout motionLayout, int i3) {
        this.f33722a = motionLayout;
        this.f33740s = new ViewTransitionController(motionLayout);
        m25928K(context, i3);
        this.f33729h.put(R.id.f34245a, new ConstraintSet());
        this.f33730i.put("motion_base", Integer.valueOf(R.id.f34245a));
    }

    /* JADX INFO: renamed from: I */
    private boolean m25926I(int i3) {
        int i4 = this.f33731j.get(i3);
        int size = this.f33731j.size();
        while (i4 > 0) {
            if (i4 == i3) {
                return true;
            }
            int i5 = size - 1;
            if (size < 0) {
                return true;
            }
            i4 = this.f33731j.get(i4);
            size = i5;
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    private boolean m25927J() {
        return this.f33738q != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:51:0x00ab  */
    /* JADX INFO: renamed from: K */
    private void m25928K(Context context, int i3) {
        XmlResourceParser xml = context.getResources().getXml(i3);
        try {
            int eventType = xml.getEventType();
            Transition transition = null;
            while (true) {
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    if (this.f33732k) {
                        System.out.println("parsing = " + name);
                    }
                    switch (name) {
                        case "MotionScene":
                            m25932O(context, xml);
                            break;
                        case "Transition":
                            ArrayList arrayList = this.f33726e;
                            transition = new Transition(this, context, xml);
                            arrayList.add(transition);
                            if (this.f33724c == null && !transition.f33745b) {
                                this.f33724c = transition;
                                if (transition.f33755l != null) {
                                    this.f33724c.f33755l.m26043x(this.f33739r);
                                }
                            }
                            if (!transition.f33745b) {
                                break;
                            } else {
                                if (transition.f33746c == -1) {
                                    this.f33727f = transition;
                                } else {
                                    this.f33728g.add(transition);
                                }
                                this.f33726e.remove(transition);
                                break;
                            }
                            break;
                        case "OnSwipe":
                            if (transition == null) {
                                Log.v("MotionScene", " OnSwipe (" + context.getResources().getResourceEntryName(i3) + ".xml:" + xml.getLineNumber() + ")");
                            }
                            if (transition == null) {
                                break;
                            } else {
                                transition.f33755l = new TouchResponse(context, this.f33722a, xml);
                                break;
                            }
                            break;
                        case "OnClick":
                            if (transition == null) {
                                break;
                            } else {
                                transition.m26012u(context, xml);
                                break;
                            }
                            break;
                        case "StateSet":
                            this.f33723b = new StateSet(context, xml);
                            break;
                        case "ConstraintSet":
                            m25929L(context, xml);
                            break;
                        case "include":
                        case "Include":
                            m25931N(context, xml);
                            break;
                        case "KeyFrameSet":
                            KeyFrames keyFrames = new KeyFrames(context, xml);
                            if (transition == null) {
                                break;
                            } else {
                                transition.f33754k.add(keyFrames);
                                break;
                            }
                            break;
                        case "ViewTransition":
                            this.f33740s.m26067a(new ViewTransition(context, xml));
                            break;
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        } catch (XmlPullParserException e4) {
            e4.printStackTrace();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX WARN: Code duplicated, block: B:9:0x0046  */
    /* JADX INFO: renamed from: L */
    private int m25929L(Context context, XmlPullParser xmlPullParser) {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.m26167T(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int iM25940r = -1;
        int iM25940r2 = -1;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeName = xmlPullParser.getAttributeName(i3);
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            if (this.f33732k) {
                System.out.println("id string = " + attributeValue);
            }
            attributeName.hashCode();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iM25940r2 = m25940r(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        constraintSet.f34098d = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.hashCode();
                        switch (attributeValue) {
                            case "x_left":
                                constraintSet.f34098d = 4;
                                break;
                            case "left":
                                constraintSet.f34098d = 2;
                                break;
                            case "none":
                                constraintSet.f34098d = 0;
                                break;
                            case "right":
                                constraintSet.f34098d = 1;
                                break;
                            case "x_right":
                                constraintSet.f34098d = 3;
                                break;
                        }
                        break;
                    }
                    break;
                case "id":
                    iM25940r = m25940r(context, attributeValue);
                    this.f33730i.put(m25935a0(attributeValue), Integer.valueOf(iM25940r));
                    constraintSet.f34096b = Debug.m25600c(context, iM25940r);
                    break;
                default:
                    break;
            }
        }
        if (iM25940r != -1) {
            if (this.f33722a.f33645y != 0) {
                constraintSet.m26168U(true);
            }
            constraintSet.m26164G(context, xmlPullParser);
            if (iM25940r2 != -1) {
                this.f33731j.put(iM25940r, iM25940r2);
            }
            this.f33729h.put(iM25940r, constraintSet);
        }
        return iM25940r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public int m25930M(Context context, int i3) {
        XmlResourceParser xml = context.getResources().getXml(i3);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return m25929L(context, xml);
                }
            }
            return -1;
        } catch (IOException e3) {
            e3.printStackTrace();
            return -1;
        } catch (XmlPullParserException e4) {
            e4.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: N */
    private void m25931N(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.f34366Ja);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == R.styleable.f34378Ka) {
                m25930M(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: O */
    private void m25932O(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.f34432P8);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == R.styleable.f34443Q8) {
                int i4 = typedArrayObtainStyledAttributes.getInt(index, this.f33733l);
                this.f33733l = i4;
                if (i4 < 8) {
                    this.f33733l = 8;
                }
            } else if (index == R.styleable.f34454R8) {
                this.f33734m = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: S */
    private void m25933S(int i3, MotionLayout motionLayout) {
        ConstraintSet constraintSet = (ConstraintSet) this.f33729h.get(i3);
        constraintSet.f34097c = constraintSet.f34096b;
        int i4 = this.f33731j.get(i3);
        if (i4 > 0) {
            m25933S(i4, motionLayout);
            ConstraintSet constraintSet2 = (ConstraintSet) this.f33729h.get(i4);
            if (constraintSet2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + Debug.m25600c(this.f33722a.getContext(), i4));
                return;
            }
            constraintSet.f34097c += UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + constraintSet2.f34097c;
            constraintSet.m26166O(constraintSet2);
        } else {
            constraintSet.f34097c += "  layout";
            constraintSet.m26165N(motionLayout);
        }
        constraintSet.m26170h(constraintSet);
    }

    /* JADX INFO: renamed from: a0 */
    public static String m25935a0(String str) {
        if (str == null) {
            return "";
        }
        int iIndexOf = str.indexOf(47);
        return iIndexOf < 0 ? str : str.substring(iIndexOf + 1);
    }

    /* JADX INFO: renamed from: r */
    private int m25940r(Context context, String str) {
        int identifier;
        if (str.contains(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
            if (this.f33732k) {
                System.out.println("id getMap res = " + identifier);
            }
        } else {
            identifier = -1;
        }
        if (identifier != -1) {
            return identifier;
        }
        if (str.length() > 1) {
            return Integer.parseInt(str.substring(1));
        }
        Log.e("MotionScene", "error in parsing id");
        return identifier;
    }

    /* JADX INFO: renamed from: y */
    private int m25941y(int i3) {
        int iM26217c;
        StateSet stateSet = this.f33723b;
        return (stateSet == null || (iM26217c = stateSet.m26217c(i3, -1, -1)) == -1) ? i3 : iM26217c;
    }

    /* JADX INFO: renamed from: A */
    float m25942A() {
        Transition transition = this.f33724c;
        if (transition == null || transition.f33755l == null) {
            return 0.0f;
        }
        return this.f33724c.f33755l.m26031l();
    }

    /* JADX INFO: renamed from: B */
    float m25943B() {
        Transition transition = this.f33724c;
        if (transition == null || transition.f33755l == null) {
            return 0.0f;
        }
        return this.f33724c.f33755l.m26032m();
    }

    /* JADX INFO: renamed from: C */
    float m25944C() {
        Transition transition = this.f33724c;
        if (transition == null || transition.f33755l == null) {
            return 0.0f;
        }
        return this.f33724c.f33755l.m26033n();
    }

    /* JADX INFO: renamed from: D */
    float m25945D() {
        Transition transition = this.f33724c;
        if (transition == null || transition.f33755l == null) {
            return 0.0f;
        }
        return this.f33724c.f33755l.m26034o();
    }

    /* JADX INFO: renamed from: E */
    public float m25946E() {
        Transition transition = this.f33724c;
        if (transition != null) {
            return transition.f33752i;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: F */
    int m25947F() {
        Transition transition = this.f33724c;
        if (transition == null) {
            return -1;
        }
        return transition.f33747d;
    }

    /* JADX INFO: renamed from: G */
    public Transition m25948G(int i3) {
        for (Transition transition : this.f33726e) {
            if (transition.f33744a == i3) {
                return transition;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public List m25949H(int i3) {
        int iM25941y = m25941y(i3);
        ArrayList arrayList = new ArrayList();
        for (Transition transition : this.f33726e) {
            if (transition.f33747d == iM25941y || transition.f33746c == iM25941y) {
                arrayList.add(transition);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: P */
    void m25950P(float f3, float f4) {
        Transition transition = this.f33724c;
        if (transition == null || transition.f33755l == null) {
            return;
        }
        this.f33724c.f33755l.m26040u(f3, f4);
    }

    /* JADX INFO: renamed from: Q */
    void m25951Q(float f3, float f4) {
        Transition transition = this.f33724c;
        if (transition == null || transition.f33755l == null) {
            return;
        }
        this.f33724c.f33755l.m26041v(f3, f4);
    }

    /* JADX INFO: renamed from: R */
    void m25952R(MotionEvent motionEvent, int i3, MotionLayout motionLayout) {
        MotionLayout.MotionTracker motionTracker;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f33738q == null) {
            this.f33738q = this.f33722a.m25853c0();
        }
        this.f33738q.mo25893b(motionEvent);
        if (i3 != -1) {
            int action = motionEvent.getAction();
            boolean z2 = false;
            if (action == 0) {
                this.f33741t = motionEvent.getRawX();
                this.f33742u = motionEvent.getRawY();
                this.f33735n = motionEvent;
                this.f33736o = false;
                if (this.f33724c.f33755l != null) {
                    RectF rectFM26025f = this.f33724c.f33755l.m26025f(this.f33722a, rectF);
                    if (rectFM26025f != null && !rectFM26025f.contains(this.f33735n.getX(), this.f33735n.getY())) {
                        this.f33735n = null;
                        this.f33736o = true;
                        return;
                    }
                    RectF rectFM26035p = this.f33724c.f33755l.m26035p(this.f33722a, rectF);
                    if (rectFM26035p == null || rectFM26035p.contains(this.f33735n.getX(), this.f33735n.getY())) {
                        this.f33737p = false;
                    } else {
                        this.f33737p = true;
                    }
                    this.f33724c.f33755l.m26042w(this.f33741t, this.f33742u);
                    return;
                }
                return;
            }
            if (action == 2 && !this.f33736o) {
                float rawY = motionEvent.getRawY() - this.f33742u;
                float rawX = motionEvent.getRawX() - this.f33741t;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.f33735n) == null) {
                    return;
                }
                Transition transitionM25965i = m25965i(i3, rawX, rawY, motionEvent2);
                if (transitionM25965i != null) {
                    motionLayout.setTransition(transitionM25965i);
                    RectF rectFM26035p2 = this.f33724c.f33755l.m26035p(this.f33722a, rectF);
                    if (rectFM26035p2 != null && !rectFM26035p2.contains(this.f33735n.getX(), this.f33735n.getY())) {
                        z2 = true;
                    }
                    this.f33737p = z2;
                    this.f33724c.f33755l.m26045z(this.f33741t, this.f33742u);
                }
            }
        }
        if (this.f33736o) {
            return;
        }
        Transition transition = this.f33724c;
        if (transition != null && transition.f33755l != null && !this.f33737p) {
            this.f33724c.f33755l.m26038s(motionEvent, this.f33738q, i3, this);
        }
        this.f33741t = motionEvent.getRawX();
        this.f33742u = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (motionTracker = this.f33738q) == null) {
            return;
        }
        motionTracker.mo25892a();
        this.f33738q = null;
        int i4 = motionLayout.f33611h;
        if (i4 != -1) {
            m25964h(motionLayout, i4);
        }
    }

    /* JADX INFO: renamed from: T */
    void m25953T(MotionLayout motionLayout) {
        for (int i3 = 0; i3 < this.f33729h.size(); i3++) {
            int iKeyAt = this.f33729h.keyAt(i3);
            if (m25926I(iKeyAt)) {
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            m25933S(iKeyAt, motionLayout);
        }
    }

    /* JADX INFO: renamed from: U */
    public void m25954U(int i3, ConstraintSet constraintSet) {
        this.f33729h.put(i3, constraintSet);
    }

    /* JADX INFO: renamed from: V */
    public void m25955V(int i3) {
        Transition transition = this.f33724c;
        if (transition != null) {
            transition.m26006E(i3);
        } else {
            this.f33733l = i3;
        }
    }

    /* JADX INFO: renamed from: W */
    public void m25956W(boolean z2) {
        this.f33739r = z2;
        Transition transition = this.f33724c;
        if (transition == null || transition.f33755l == null) {
            return;
        }
        this.f33724c.f33755l.m26043x(this.f33739r);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0039  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:48:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0075 A[SYNTHETIC] */
    /* JADX INFO: renamed from: X */
    void m25957X(int i3, int i4) {
        int iM26217c;
        int iM26217c2;
        Transition transition;
        Iterator it;
        Transition transition2;
        Transition transition3;
        Transition transition4;
        StateSet stateSet = this.f33723b;
        if (stateSet != null) {
            iM26217c = stateSet.m26217c(i3, -1, -1);
            if (iM26217c == -1) {
                iM26217c = i3;
            }
            iM26217c2 = this.f33723b.m26217c(i4, -1, -1);
            if (iM26217c2 == -1) {
            }
            transition = this.f33724c;
            if (transition == null && transition.f33746c == i4 && this.f33724c.f33747d == i3) {
                return;
            }
            it = this.f33726e.iterator();
            while (true) {
                if (it.hasNext()) {
                    transition2 = this.f33727f;
                    for (Transition transition5 : this.f33728g) {
                        if (transition5.f33746c == i4) {
                            transition2 = transition5;
                        }
                    }
                    transition3 = new Transition(this, transition2);
                    transition3.f33747d = iM26217c;
                    transition3.f33746c = iM26217c2;
                    if (iM26217c != -1) {
                        this.f33726e.add(transition3);
                    }
                    this.f33724c = transition3;
                    return;
                }
                transition4 = (Transition) it.next();
                if ((transition4.f33746c != iM26217c2 && transition4.f33747d == iM26217c) || (transition4.f33746c == i4 && transition4.f33747d == i3)) {
                    break;
                }
            }
            this.f33724c = transition4;
            if (transition4 != null || transition4.f33755l == null) {
            }
            this.f33724c.f33755l.m26043x(this.f33739r);
            return;
        }
        iM26217c = i3;
        iM26217c2 = i4;
        transition = this.f33724c;
        if (transition == null) {
        }
        it = this.f33726e.iterator();
        while (true) {
            if (it.hasNext()) {
                transition2 = this.f33727f;
                while (r3.hasNext()) {
                    if (transition5.f33746c == i4) {
                        transition2 = transition5;
                    }
                }
                transition3 = new Transition(this, transition2);
                transition3.f33747d = iM26217c;
                transition3.f33746c = iM26217c2;
                if (iM26217c != -1) {
                    this.f33726e.add(transition3);
                }
                this.f33724c = transition3;
                return;
            }
            transition4 = (Transition) it.next();
            if (transition4.f33746c != iM26217c2) {
            }
        }
        this.f33724c = transition4;
        if (transition4 != null) {
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m25958Y(Transition transition) {
        this.f33724c = transition;
        if (transition == null || transition.f33755l == null) {
            return;
        }
        this.f33724c.f33755l.m26043x(this.f33739r);
    }

    /* JADX INFO: renamed from: Z */
    void m25959Z() {
        Transition transition = this.f33724c;
        if (transition == null || transition.f33755l == null) {
            return;
        }
        this.f33724c.f33755l.m26021A();
    }

    /* JADX INFO: renamed from: b0 */
    boolean m25960b0() {
        Iterator it = this.f33726e.iterator();
        while (it.hasNext()) {
            if (((Transition) it.next()).f33755l != null) {
                return true;
            }
        }
        Transition transition = this.f33724c;
        return (transition == null || transition.f33755l == null) ? false : true;
    }

    /* JADX INFO: renamed from: c0 */
    public void m25961c0(int i3, View... viewArr) {
        this.f33740s.m26074i(i3, viewArr);
    }

    /* JADX INFO: renamed from: f */
    public void m25962f(MotionLayout motionLayout, int i3) {
        for (Transition transition : this.f33726e) {
            if (transition.f33756m.size() > 0) {
                Iterator it = transition.f33756m.iterator();
                while (it.hasNext()) {
                    ((Transition.TransitionOnClick) it.next()).m26018c(motionLayout);
                }
            }
        }
        for (Transition transition2 : this.f33728g) {
            if (transition2.f33756m.size() > 0) {
                Iterator it2 = transition2.f33756m.iterator();
                while (it2.hasNext()) {
                    ((Transition.TransitionOnClick) it2.next()).m26018c(motionLayout);
                }
            }
        }
        for (Transition transition3 : this.f33726e) {
            if (transition3.f33756m.size() > 0) {
                Iterator it3 = transition3.f33756m.iterator();
                while (it3.hasNext()) {
                    ((Transition.TransitionOnClick) it3.next()).m26016a(motionLayout, i3, transition3);
                }
            }
        }
        for (Transition transition4 : this.f33728g) {
            if (transition4.f33756m.size() > 0) {
                Iterator it4 = transition4.f33756m.iterator();
                while (it4.hasNext()) {
                    ((Transition.TransitionOnClick) it4.next()).m26016a(motionLayout, i3, transition4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m25963g(int i3, MotionController motionController) {
        return this.f33740s.m26070d(i3, motionController);
    }

    /* JADX INFO: renamed from: h */
    boolean m25964h(MotionLayout motionLayout, int i3) {
        Transition transition;
        if (m25927J() || this.f33725d) {
            return false;
        }
        for (Transition transition2 : this.f33726e) {
            if (transition2.f33757n != 0 && ((transition = this.f33724c) != transition2 || !transition.m26005D(2))) {
                if (i3 == transition2.f33747d && (transition2.f33757n == 4 || transition2.f33757n == 2)) {
                    MotionLayout.TransitionState transitionState = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState);
                    motionLayout.setTransition(transition2);
                    if (transition2.f33757n == 4) {
                        motionLayout.m25859l0();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.m25844Q(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState);
                        motionLayout.m25854d0();
                    }
                    return true;
                }
                if (i3 == transition2.f33746c && (transition2.f33757n == 3 || transition2.f33757n == 1)) {
                    MotionLayout.TransitionState transitionState2 = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState2);
                    motionLayout.setTransition(transition2);
                    if (transition2.f33757n == 3) {
                        motionLayout.m25861n0();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.m25844Q(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState2);
                        motionLayout.m25854d0();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public Transition m25965i(int i3, float f3, float f4, MotionEvent motionEvent) {
        if (i3 == -1) {
            return this.f33724c;
        }
        List<Transition> listM25949H = m25949H(i3);
        RectF rectF = new RectF();
        float f5 = 0.0f;
        Transition transition = null;
        for (Transition transition2 : listM25949H) {
            if (!transition2.f33758o && transition2.f33755l != null) {
                transition2.f33755l.m26043x(this.f33739r);
                RectF rectFM26035p = transition2.f33755l.m26035p(this.f33722a, rectF);
                if (rectFM26035p == null || motionEvent == null || rectFM26035p.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF rectFM26025f = transition2.f33755l.m26025f(this.f33722a, rectF);
                    if (rectFM26025f == null || motionEvent == null || rectFM26025f.contains(motionEvent.getX(), motionEvent.getY())) {
                        float fM26022a = transition2.f33755l.m26022a(f3, f4);
                        if (transition2.f33755l.f33784l && motionEvent != null) {
                            float x2 = motionEvent.getX() - transition2.f33755l.f33781i;
                            float y2 = motionEvent.getY() - transition2.f33755l.f33782j;
                            fM26022a = ((float) (Math.atan2(f4 + y2, f3 + x2) - Math.atan2(x2, y2))) * 10.0f;
                        }
                        float f6 = fM26022a * (transition2.f33746c == i3 ? -1.0f : 1.1f);
                        if (f6 > f5) {
                            transition = transition2;
                            f5 = f6;
                        }
                    }
                }
            }
        }
        return transition;
    }

    /* JADX INFO: renamed from: j */
    public int m25966j() {
        Transition transition = this.f33724c;
        if (transition != null) {
            return transition.f33759p;
        }
        return -1;
    }

    /* JADX INFO: renamed from: k */
    int m25967k() {
        Transition transition = this.f33724c;
        if (transition == null || transition.f33755l == null) {
            return 0;
        }
        return this.f33724c.f33755l.m26023d();
    }

    /* JADX INFO: renamed from: l */
    ConstraintSet m25968l(int i3) {
        return m25969m(i3, -1, -1);
    }

    /* JADX INFO: renamed from: m */
    ConstraintSet m25969m(int i3, int i4, int i5) {
        int iM26217c;
        if (this.f33732k) {
            PrintStream printStream = System.out;
            printStream.println("id " + i3);
            printStream.println("size " + this.f33729h.size());
        }
        StateSet stateSet = this.f33723b;
        if (stateSet != null && (iM26217c = stateSet.m26217c(i3, i4, i5)) != -1) {
            i3 = iM26217c;
        }
        if (this.f33729h.get(i3) != null) {
            return (ConstraintSet) this.f33729h.get(i3);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + Debug.m25600c(this.f33722a.getContext(), i3) + " In MotionScene");
        SparseArray sparseArray = this.f33729h;
        return (ConstraintSet) sparseArray.get(sparseArray.keyAt(0));
    }

    /* JADX INFO: renamed from: n */
    public int[] m25970n() {
        int size = this.f33729h.size();
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = this.f33729h.keyAt(i3);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: o */
    public ArrayList m25971o() {
        return this.f33726e;
    }

    /* JADX INFO: renamed from: p */
    public int m25972p() {
        Transition transition = this.f33724c;
        return transition != null ? transition.f33751h : this.f33733l;
    }

    /* JADX INFO: renamed from: q */
    int m25973q() {
        Transition transition = this.f33724c;
        if (transition == null) {
            return -1;
        }
        return transition.f33746c;
    }

    /* JADX INFO: renamed from: s */
    public Interpolator m25974s() {
        int i3 = this.f33724c.f33748e;
        if (i3 == -2) {
            return AnimationUtils.loadInterpolator(this.f33722a.getContext(), this.f33724c.f33750g);
        }
        if (i3 == -1) {
            final Easing easingM24647c = Easing.m24647c(this.f33724c.f33749f);
            return new Interpolator(this) { // from class: androidx.constraintlayout.motion.widget.MotionScene.1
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

    /* JADX INFO: renamed from: t */
    public void m25975t(MotionController motionController) {
        Transition transition = this.f33724c;
        if (transition != null) {
            Iterator it = transition.f33754k.iterator();
            while (it.hasNext()) {
                ((KeyFrames) it.next()).m25694b(motionController);
            }
        } else {
            Transition transition2 = this.f33727f;
            if (transition2 != null) {
                Iterator it2 = transition2.f33754k.iterator();
                while (it2.hasNext()) {
                    ((KeyFrames) it2.next()).m25694b(motionController);
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    float m25976u() {
        Transition transition = this.f33724c;
        if (transition == null || transition.f33755l == null) {
            return 0.0f;
        }
        return this.f33724c.f33755l.m26026g();
    }

    /* JADX INFO: renamed from: v */
    float m25977v() {
        Transition transition = this.f33724c;
        if (transition == null || transition.f33755l == null) {
            return 0.0f;
        }
        return this.f33724c.f33755l.m26027h();
    }

    /* JADX INFO: renamed from: w */
    boolean m25978w() {
        Transition transition = this.f33724c;
        if (transition == null || transition.f33755l == null) {
            return false;
        }
        return this.f33724c.f33755l.m26028i();
    }

    /* JADX INFO: renamed from: x */
    float m25979x(float f3, float f4) {
        Transition transition = this.f33724c;
        if (transition == null || transition.f33755l == null) {
            return 0.0f;
        }
        return this.f33724c.f33755l.m26029j(f3, f4);
    }

    /* JADX INFO: renamed from: z */
    int m25980z() {
        Transition transition = this.f33724c;
        if (transition == null || transition.f33755l == null) {
            return 0;
        }
        return this.f33724c.f33755l.m26030k();
    }
}
