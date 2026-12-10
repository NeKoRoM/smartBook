package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Optimizer;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes11.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean MEASURE = false;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.1.4";
    private static SharedValues sSharedValues;
    SparseArray<View> mChildrenByIds;
    private ArrayList<ConstraintHelper> mConstraintHelpers;
    protected ConstraintLayoutStates mConstraintLayoutSpec;
    private ConstraintSet mConstraintSet;
    private int mConstraintSetId;
    private ConstraintsChangedListener mConstraintsChangedListener;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected ConstraintWidgetContainer mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    Measurer mMeasurer;
    private Metrics mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<ConstraintWidget> mTempMapIdToWidget;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$1 */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class C19371 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f33990a;

        static {
            int[] iArr = new int[ConstraintWidget.DimensionBehaviour.values().length];
            f33990a = iArr;
            try {
                iArr[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33990a[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33990a[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33990a[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: A */
        public int f33991A;

        /* JADX INFO: renamed from: B */
        public int f33992B;

        /* JADX INFO: renamed from: C */
        public int f33993C;

        /* JADX INFO: renamed from: D */
        public int f33994D;

        /* JADX INFO: renamed from: E */
        boolean f33995E;

        /* JADX INFO: renamed from: F */
        boolean f33996F;

        /* JADX INFO: renamed from: G */
        public float f33997G;

        /* JADX INFO: renamed from: H */
        public float f33998H;

        /* JADX INFO: renamed from: I */
        public String f33999I;

        /* JADX INFO: renamed from: J */
        float f34000J;

        /* JADX INFO: renamed from: K */
        int f34001K;

        /* JADX INFO: renamed from: L */
        public float f34002L;

        /* JADX INFO: renamed from: M */
        public float f34003M;

        /* JADX INFO: renamed from: N */
        public int f34004N;

        /* JADX INFO: renamed from: O */
        public int f34005O;

        /* JADX INFO: renamed from: P */
        public int f34006P;

        /* JADX INFO: renamed from: Q */
        public int f34007Q;

        /* JADX INFO: renamed from: R */
        public int f34008R;

        /* JADX INFO: renamed from: S */
        public int f34009S;

        /* JADX INFO: renamed from: T */
        public int f34010T;

        /* JADX INFO: renamed from: U */
        public int f34011U;

        /* JADX INFO: renamed from: V */
        public float f34012V;

        /* JADX INFO: renamed from: W */
        public float f34013W;

        /* JADX INFO: renamed from: X */
        public int f34014X;

        /* JADX INFO: renamed from: Y */
        public int f34015Y;

        /* JADX INFO: renamed from: Z */
        public int f34016Z;

        /* JADX INFO: renamed from: a */
        public int f34017a;

        /* JADX INFO: renamed from: a0 */
        public boolean f34018a0;

        /* JADX INFO: renamed from: b */
        public int f34019b;

        /* JADX INFO: renamed from: b0 */
        public boolean f34020b0;

        /* JADX INFO: renamed from: c */
        public float f34021c;

        /* JADX INFO: renamed from: c0 */
        public String f34022c0;

        /* JADX INFO: renamed from: d */
        public boolean f34023d;

        /* JADX INFO: renamed from: d0 */
        public int f34024d0;

        /* JADX INFO: renamed from: e */
        public int f34025e;

        /* JADX INFO: renamed from: e0 */
        boolean f34026e0;

        /* JADX INFO: renamed from: f */
        public int f34027f;

        /* JADX INFO: renamed from: f0 */
        boolean f34028f0;

        /* JADX INFO: renamed from: g */
        public int f34029g;

        /* JADX INFO: renamed from: g0 */
        boolean f34030g0;

        /* JADX INFO: renamed from: h */
        public int f34031h;

        /* JADX INFO: renamed from: h0 */
        boolean f34032h0;

        /* JADX INFO: renamed from: i */
        public int f34033i;

        /* JADX INFO: renamed from: i0 */
        boolean f34034i0;

        /* JADX INFO: renamed from: j */
        public int f34035j;

        /* JADX INFO: renamed from: j0 */
        boolean f34036j0;

        /* JADX INFO: renamed from: k */
        public int f34037k;

        /* JADX INFO: renamed from: k0 */
        boolean f34038k0;

        /* JADX INFO: renamed from: l */
        public int f34039l;

        /* JADX INFO: renamed from: l0 */
        int f34040l0;

        /* JADX INFO: renamed from: m */
        public int f34041m;

        /* JADX INFO: renamed from: m0 */
        int f34042m0;

        /* JADX INFO: renamed from: n */
        public int f34043n;

        /* JADX INFO: renamed from: n0 */
        int f34044n0;

        /* JADX INFO: renamed from: o */
        public int f34045o;

        /* JADX INFO: renamed from: o0 */
        int f34046o0;

        /* JADX INFO: renamed from: p */
        public int f34047p;

        /* JADX INFO: renamed from: p0 */
        int f34048p0;

        /* JADX INFO: renamed from: q */
        public int f34049q;

        /* JADX INFO: renamed from: q0 */
        int f34050q0;

        /* JADX INFO: renamed from: r */
        public float f34051r;

        /* JADX INFO: renamed from: r0 */
        float f34052r0;

        /* JADX INFO: renamed from: s */
        public int f34053s;

        /* JADX INFO: renamed from: s0 */
        int f34054s0;

        /* JADX INFO: renamed from: t */
        public int f34055t;

        /* JADX INFO: renamed from: t0 */
        int f34056t0;

        /* JADX INFO: renamed from: u */
        public int f34057u;

        /* JADX INFO: renamed from: u0 */
        float f34058u0;

        /* JADX INFO: renamed from: v */
        public int f34059v;

        /* JADX INFO: renamed from: v0 */
        ConstraintWidget f34060v0;

        /* JADX INFO: renamed from: w */
        public int f34061w;

        /* JADX INFO: renamed from: w0 */
        public boolean f34062w0;

        /* JADX INFO: renamed from: x */
        public int f34063x;

        /* JADX INFO: renamed from: y */
        public int f34064y;

        /* JADX INFO: renamed from: z */
        public int f34065z;

        private static class Table {

            /* JADX INFO: renamed from: a */
            public static final SparseIntArray f34066a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f34066a = sparseIntArray;
                sparseIntArray.append(R.styleable.f34503W2, 64);
                sparseIntArray.append(R.styleable.f34847z2, 65);
                sparseIntArray.append(R.styleable.f34346I2, 8);
                sparseIntArray.append(R.styleable.f34358J2, 9);
                sparseIntArray.append(R.styleable.f34382L2, 10);
                sparseIntArray.append(R.styleable.f34393M2, 11);
                sparseIntArray.append(R.styleable.f34459S2, 12);
                sparseIntArray.append(R.styleable.f34448R2, 13);
                sparseIntArray.append(R.styleable.f34727p2, 14);
                sparseIntArray.append(R.styleable.f34715o2, 15);
                sparseIntArray.append(R.styleable.f34667k2, 16);
                sparseIntArray.append(R.styleable.f34691m2, 52);
                sparseIntArray.append(R.styleable.f34679l2, 53);
                sparseIntArray.append(R.styleable.f34739q2, 2);
                sparseIntArray.append(R.styleable.f34763s2, 3);
                sparseIntArray.append(R.styleable.f34751r2, 4);
                sparseIntArray.append(R.styleable.f34560b3, 49);
                sparseIntArray.append(R.styleable.f34572c3, 50);
                sparseIntArray.append(R.styleable.f34811w2, 5);
                sparseIntArray.append(R.styleable.f34823x2, 6);
                sparseIntArray.append(R.styleable.f34835y2, 7);
                sparseIntArray.append(R.styleable.f34607f2, 67);
                sparseIntArray.append(R.styleable.f34714o1, 1);
                sparseIntArray.append(R.styleable.f34404N2, 17);
                sparseIntArray.append(R.styleable.f34415O2, 18);
                sparseIntArray.append(R.styleable.f34799v2, 19);
                sparseIntArray.append(R.styleable.f34787u2, 20);
                sparseIntArray.append(R.styleable.f34620g3, 21);
                sparseIntArray.append(R.styleable.f34656j3, 22);
                sparseIntArray.append(R.styleable.f34632h3, 23);
                sparseIntArray.append(R.styleable.f34596e3, 24);
                sparseIntArray.append(R.styleable.f34644i3, 25);
                sparseIntArray.append(R.styleable.f34608f3, 26);
                sparseIntArray.append(R.styleable.f34584d3, 55);
                sparseIntArray.append(R.styleable.f34668k3, 54);
                sparseIntArray.append(R.styleable.f34298E2, 29);
                sparseIntArray.append(R.styleable.f34470T2, 30);
                sparseIntArray.append(R.styleable.f34775t2, 44);
                sparseIntArray.append(R.styleable.f34322G2, 45);
                sparseIntArray.append(R.styleable.f34492V2, 46);
                sparseIntArray.append(R.styleable.f34310F2, 47);
                sparseIntArray.append(R.styleable.f34481U2, 48);
                sparseIntArray.append(R.styleable.f34643i2, 27);
                sparseIntArray.append(R.styleable.f34631h2, 28);
                sparseIntArray.append(R.styleable.f34514X2, 31);
                sparseIntArray.append(R.styleable.f34250A2, 32);
                sparseIntArray.append(R.styleable.f34536Z2, 33);
                sparseIntArray.append(R.styleable.f34525Y2, 34);
                sparseIntArray.append(R.styleable.f34548a3, 35);
                sparseIntArray.append(R.styleable.f34274C2, 36);
                sparseIntArray.append(R.styleable.f34262B2, 37);
                sparseIntArray.append(R.styleable.f34286D2, 38);
                sparseIntArray.append(R.styleable.f34334H2, 39);
                sparseIntArray.append(R.styleable.f34437Q2, 40);
                sparseIntArray.append(R.styleable.f34370K2, 41);
                sparseIntArray.append(R.styleable.f34703n2, 42);
                sparseIntArray.append(R.styleable.f34655j2, 43);
                sparseIntArray.append(R.styleable.f34426P2, 51);
                sparseIntArray.append(R.styleable.f34692m3, 66);
            }
        }

        public LayoutParams(int i3, int i4) {
            super(i3, i4);
            this.f34017a = -1;
            this.f34019b = -1;
            this.f34021c = -1.0f;
            this.f34023d = true;
            this.f34025e = -1;
            this.f34027f = -1;
            this.f34029g = -1;
            this.f34031h = -1;
            this.f34033i = -1;
            this.f34035j = -1;
            this.f34037k = -1;
            this.f34039l = -1;
            this.f34041m = -1;
            this.f34043n = -1;
            this.f34045o = -1;
            this.f34047p = -1;
            this.f34049q = 0;
            this.f34051r = 0.0f;
            this.f34053s = -1;
            this.f34055t = -1;
            this.f34057u = -1;
            this.f34059v = -1;
            this.f34061w = Integer.MIN_VALUE;
            this.f34063x = Integer.MIN_VALUE;
            this.f34064y = Integer.MIN_VALUE;
            this.f34065z = Integer.MIN_VALUE;
            this.f33991A = Integer.MIN_VALUE;
            this.f33992B = Integer.MIN_VALUE;
            this.f33993C = Integer.MIN_VALUE;
            this.f33994D = 0;
            this.f33995E = true;
            this.f33996F = true;
            this.f33997G = 0.5f;
            this.f33998H = 0.5f;
            this.f33999I = null;
            this.f34000J = 0.0f;
            this.f34001K = 1;
            this.f34002L = -1.0f;
            this.f34003M = -1.0f;
            this.f34004N = 0;
            this.f34005O = 0;
            this.f34006P = 0;
            this.f34007Q = 0;
            this.f34008R = 0;
            this.f34009S = 0;
            this.f34010T = 0;
            this.f34011U = 0;
            this.f34012V = 1.0f;
            this.f34013W = 1.0f;
            this.f34014X = -1;
            this.f34015Y = -1;
            this.f34016Z = -1;
            this.f34018a0 = false;
            this.f34020b0 = false;
            this.f34022c0 = null;
            this.f34024d0 = 0;
            this.f34026e0 = true;
            this.f34028f0 = true;
            this.f34030g0 = false;
            this.f34032h0 = false;
            this.f34034i0 = false;
            this.f34036j0 = false;
            this.f34038k0 = false;
            this.f34040l0 = -1;
            this.f34042m0 = -1;
            this.f34044n0 = -1;
            this.f34046o0 = -1;
            this.f34048p0 = Integer.MIN_VALUE;
            this.f34050q0 = Integer.MIN_VALUE;
            this.f34052r0 = 0.5f;
            this.f34060v0 = new ConstraintWidget();
            this.f34062w0 = false;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f34017a = -1;
            this.f34019b = -1;
            this.f34021c = -1.0f;
            this.f34023d = true;
            this.f34025e = -1;
            this.f34027f = -1;
            this.f34029g = -1;
            this.f34031h = -1;
            this.f34033i = -1;
            this.f34035j = -1;
            this.f34037k = -1;
            this.f34039l = -1;
            this.f34041m = -1;
            this.f34043n = -1;
            this.f34045o = -1;
            this.f34047p = -1;
            this.f34049q = 0;
            this.f34051r = 0.0f;
            this.f34053s = -1;
            this.f34055t = -1;
            this.f34057u = -1;
            this.f34059v = -1;
            this.f34061w = Integer.MIN_VALUE;
            this.f34063x = Integer.MIN_VALUE;
            this.f34064y = Integer.MIN_VALUE;
            this.f34065z = Integer.MIN_VALUE;
            this.f33991A = Integer.MIN_VALUE;
            this.f33992B = Integer.MIN_VALUE;
            this.f33993C = Integer.MIN_VALUE;
            this.f33994D = 0;
            this.f33995E = true;
            this.f33996F = true;
            this.f33997G = 0.5f;
            this.f33998H = 0.5f;
            this.f33999I = null;
            this.f34000J = 0.0f;
            this.f34001K = 1;
            this.f34002L = -1.0f;
            this.f34003M = -1.0f;
            this.f34004N = 0;
            this.f34005O = 0;
            this.f34006P = 0;
            this.f34007Q = 0;
            this.f34008R = 0;
            this.f34009S = 0;
            this.f34010T = 0;
            this.f34011U = 0;
            this.f34012V = 1.0f;
            this.f34013W = 1.0f;
            this.f34014X = -1;
            this.f34015Y = -1;
            this.f34016Z = -1;
            this.f34018a0 = false;
            this.f34020b0 = false;
            this.f34022c0 = null;
            this.f34024d0 = 0;
            this.f34026e0 = true;
            this.f34028f0 = true;
            this.f34030g0 = false;
            this.f34032h0 = false;
            this.f34034i0 = false;
            this.f34036j0 = false;
            this.f34038k0 = false;
            this.f34040l0 = -1;
            this.f34042m0 = -1;
            this.f34044n0 = -1;
            this.f34046o0 = -1;
            this.f34048p0 = Integer.MIN_VALUE;
            this.f34050q0 = Integer.MIN_VALUE;
            this.f34052r0 = 0.5f;
            this.f34060v0 = new ConstraintWidget();
            this.f34062w0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f34702n1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                int i4 = Table.f34066a.get(index);
                switch (i4) {
                    case 1:
                        this.f34016Z = typedArrayObtainStyledAttributes.getInt(index, this.f34016Z);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f34047p);
                        this.f34047p = resourceId;
                        if (resourceId == -1) {
                            this.f34047p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f34049q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34049q);
                        break;
                    case 4:
                        float f3 = typedArrayObtainStyledAttributes.getFloat(index, this.f34051r) % 360.0f;
                        this.f34051r = f3;
                        if (f3 < 0.0f) {
                            this.f34051r = (360.0f - f3) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f34017a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f34017a);
                        break;
                    case 6:
                        this.f34019b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f34019b);
                        break;
                    case 7:
                        this.f34021c = typedArrayObtainStyledAttributes.getFloat(index, this.f34021c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f34025e);
                        this.f34025e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f34025e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f34027f);
                        this.f34027f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f34027f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f34029g);
                        this.f34029g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f34029g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f34031h);
                        this.f34031h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f34031h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f34033i);
                        this.f34033i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f34033i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f34035j);
                        this.f34035j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f34035j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f34037k);
                        this.f34037k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f34037k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f34039l);
                        this.f34039l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f34039l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f34041m);
                        this.f34041m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f34041m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f34053s);
                        this.f34053s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f34053s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f34055t);
                        this.f34055t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f34055t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f34057u);
                        this.f34057u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f34057u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f34059v);
                        this.f34059v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f34059v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f34061w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34061w);
                        break;
                    case 22:
                        this.f34063x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34063x);
                        break;
                    case 23:
                        this.f34064y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34064y);
                        break;
                    case 24:
                        this.f34065z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34065z);
                        break;
                    case 25:
                        this.f33991A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f33991A);
                        break;
                    case 26:
                        this.f33992B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f33992B);
                        break;
                    case 27:
                        this.f34018a0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f34018a0);
                        break;
                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                        this.f34020b0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f34020b0);
                        break;
                    case 29:
                        this.f33997G = typedArrayObtainStyledAttributes.getFloat(index, this.f33997G);
                        break;
                    case 30:
                        this.f33998H = typedArrayObtainStyledAttributes.getFloat(index, this.f33998H);
                        break;
                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                        int i5 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f34006P = i5;
                        if (i5 == 1) {
                            Log.e(ConstraintLayout.TAG, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case 32:
                        int i6 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f34007Q = i6;
                        if (i6 == 1) {
                            Log.e(ConstraintLayout.TAG, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.f34008R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34008R);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f34008R) == -2) {
                                this.f34008R = -2;
                            }
                        }
                        break;
                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        try {
                            this.f34010T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34010T);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f34010T) == -2) {
                                this.f34010T = -2;
                            }
                        }
                        break;
                    case C24020c9.f164483J /* 35 */:
                        this.f34012V = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f34012V));
                        this.f34006P = 2;
                        break;
                    case 36:
                        try {
                            this.f34009S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34009S);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f34009S) == -2) {
                                this.f34009S = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.f34011U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34011U);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f34011U) == -2) {
                                this.f34011U = -2;
                            }
                        }
                        break;
                    case C24020c9.f164484K /* 38 */:
                        this.f34013W = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f34013W));
                        this.f34007Q = 2;
                        break;
                    default:
                        switch (i4) {
                            case 44:
                                ConstraintSet.m26140K(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.f34002L = typedArrayObtainStyledAttributes.getFloat(index, this.f34002L);
                                break;
                            case 46:
                                this.f34003M = typedArrayObtainStyledAttributes.getFloat(index, this.f34003M);
                                break;
                            case 47:
                                this.f34004N = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f34005O = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f34014X = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f34014X);
                                break;
                            case 50:
                                this.f34015Y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f34015Y);
                                break;
                            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                this.f34022c0 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case IronSourceConstants.SET_USER_ID /* 52 */:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f34043n);
                                this.f34043n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f34043n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f34045o);
                                this.f34045o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f34045o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                this.f33994D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f33994D);
                                break;
                            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                this.f33993C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f33993C);
                                break;
                            default:
                                switch (i4) {
                                    case 64:
                                        ConstraintSet.m26138I(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.f33995E = true;
                                        break;
                                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                        ConstraintSet.m26138I(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.f33996F = true;
                                        break;
                                    case 66:
                                        this.f34024d0 = typedArrayObtainStyledAttributes.getInt(index, this.f34024d0);
                                        break;
                                    case 67:
                                        this.f34023d = typedArrayObtainStyledAttributes.getBoolean(index, this.f34023d);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            m26127c();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f34017a = -1;
            this.f34019b = -1;
            this.f34021c = -1.0f;
            this.f34023d = true;
            this.f34025e = -1;
            this.f34027f = -1;
            this.f34029g = -1;
            this.f34031h = -1;
            this.f34033i = -1;
            this.f34035j = -1;
            this.f34037k = -1;
            this.f34039l = -1;
            this.f34041m = -1;
            this.f34043n = -1;
            this.f34045o = -1;
            this.f34047p = -1;
            this.f34049q = 0;
            this.f34051r = 0.0f;
            this.f34053s = -1;
            this.f34055t = -1;
            this.f34057u = -1;
            this.f34059v = -1;
            this.f34061w = Integer.MIN_VALUE;
            this.f34063x = Integer.MIN_VALUE;
            this.f34064y = Integer.MIN_VALUE;
            this.f34065z = Integer.MIN_VALUE;
            this.f33991A = Integer.MIN_VALUE;
            this.f33992B = Integer.MIN_VALUE;
            this.f33993C = Integer.MIN_VALUE;
            this.f33994D = 0;
            this.f33995E = true;
            this.f33996F = true;
            this.f33997G = 0.5f;
            this.f33998H = 0.5f;
            this.f33999I = null;
            this.f34000J = 0.0f;
            this.f34001K = 1;
            this.f34002L = -1.0f;
            this.f34003M = -1.0f;
            this.f34004N = 0;
            this.f34005O = 0;
            this.f34006P = 0;
            this.f34007Q = 0;
            this.f34008R = 0;
            this.f34009S = 0;
            this.f34010T = 0;
            this.f34011U = 0;
            this.f34012V = 1.0f;
            this.f34013W = 1.0f;
            this.f34014X = -1;
            this.f34015Y = -1;
            this.f34016Z = -1;
            this.f34018a0 = false;
            this.f34020b0 = false;
            this.f34022c0 = null;
            this.f34024d0 = 0;
            this.f34026e0 = true;
            this.f34028f0 = true;
            this.f34030g0 = false;
            this.f34032h0 = false;
            this.f34034i0 = false;
            this.f34036j0 = false;
            this.f34038k0 = false;
            this.f34040l0 = -1;
            this.f34042m0 = -1;
            this.f34044n0 = -1;
            this.f34046o0 = -1;
            this.f34048p0 = Integer.MIN_VALUE;
            this.f34050q0 = Integer.MIN_VALUE;
            this.f34052r0 = 0.5f;
            this.f34060v0 = new ConstraintWidget();
            this.f34062w0 = false;
        }

        /* JADX INFO: renamed from: a */
        public String m26125a() {
            return this.f34022c0;
        }

        /* JADX INFO: renamed from: b */
        public ConstraintWidget m26126b() {
            return this.f34060v0;
        }

        /* JADX INFO: renamed from: c */
        public void m26127c() {
            this.f34032h0 = false;
            this.f34026e0 = true;
            this.f34028f0 = true;
            int i3 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i3 == -2 && this.f34018a0) {
                this.f34026e0 = false;
                if (this.f34006P == 0) {
                    this.f34006P = 1;
                }
            }
            int i4 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i4 == -2 && this.f34020b0) {
                this.f34028f0 = false;
                if (this.f34007Q == 0) {
                    this.f34007Q = 1;
                }
            }
            if (i3 == 0 || i3 == -1) {
                this.f34026e0 = false;
                if (i3 == 0 && this.f34006P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f34018a0 = true;
                }
            }
            if (i4 == 0 || i4 == -1) {
                this.f34028f0 = false;
                if (i4 == 0 && this.f34007Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f34020b0 = true;
                }
            }
            if (this.f34021c == -1.0f && this.f34017a == -1 && this.f34019b == -1) {
                return;
            }
            this.f34032h0 = true;
            this.f34026e0 = true;
            this.f34028f0 = true;
            if (!(this.f34060v0 instanceof androidx.constraintlayout.core.widgets.Guideline)) {
                this.f34060v0 = new androidx.constraintlayout.core.widgets.Guideline();
            }
            ((androidx.constraintlayout.core.widgets.Guideline) this.f34060v0).m25430H1(this.f34016Z);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004a  */
        /* JADX WARN: Code duplicated, block: B:20:0x0051  */
        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Code duplicated, block: B:26:0x005e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0064  */
        /* JADX WARN: Code duplicated, block: B:38:0x007a  */
        /* JADX WARN: Code duplicated, block: B:39:0x0082 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0084  */
        /* JADX WARN: Code duplicated, block: B:41:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x008d  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        public void resolveLayoutDirection(int i3) {
            int i4;
            int i5;
            int i6;
            int i7;
            int i8 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i9 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i3);
            boolean z2 = false;
            boolean z3 = 1 == getLayoutDirection();
            this.f34044n0 = -1;
            this.f34046o0 = -1;
            this.f34040l0 = -1;
            this.f34042m0 = -1;
            this.f34048p0 = this.f34061w;
            this.f34050q0 = this.f34064y;
            float f3 = this.f33997G;
            this.f34052r0 = f3;
            int i10 = this.f34017a;
            this.f34054s0 = i10;
            int i11 = this.f34019b;
            this.f34056t0 = i11;
            float f4 = this.f34021c;
            this.f34058u0 = f4;
            if (z3) {
                int i12 = this.f34053s;
                if (i12 != -1) {
                    this.f34044n0 = i12;
                } else {
                    int i13 = this.f34055t;
                    if (i13 != -1) {
                        this.f34046o0 = i13;
                    } else {
                        i4 = this.f34057u;
                        if (i4 != -1) {
                            this.f34042m0 = i4;
                            z2 = true;
                        }
                        i5 = this.f34059v;
                        if (i5 != -1) {
                            this.f34040l0 = i5;
                            z2 = true;
                        }
                        i6 = this.f33991A;
                        if (i6 != Integer.MIN_VALUE) {
                            this.f34050q0 = i6;
                        }
                        i7 = this.f33992B;
                        if (i7 != Integer.MIN_VALUE) {
                            this.f34048p0 = i7;
                        }
                        if (z2) {
                            this.f34052r0 = 1.0f - f3;
                        }
                        if (this.f34032h0 && this.f34016Z == 1 && this.f34023d) {
                            if (f4 != -1.0f) {
                                this.f34058u0 = 1.0f - f4;
                                this.f34054s0 = -1;
                                this.f34056t0 = -1;
                            } else if (i10 != -1) {
                                this.f34056t0 = i10;
                                this.f34054s0 = -1;
                                this.f34058u0 = -1.0f;
                            } else if (i11 != -1) {
                                this.f34054s0 = i11;
                                this.f34056t0 = -1;
                                this.f34058u0 = -1.0f;
                            }
                        }
                    }
                }
                z2 = true;
                i4 = this.f34057u;
                if (i4 != -1) {
                    this.f34042m0 = i4;
                    z2 = true;
                }
                i5 = this.f34059v;
                if (i5 != -1) {
                    this.f34040l0 = i5;
                    z2 = true;
                }
                i6 = this.f33991A;
                if (i6 != Integer.MIN_VALUE) {
                    this.f34050q0 = i6;
                }
                i7 = this.f33992B;
                if (i7 != Integer.MIN_VALUE) {
                    this.f34048p0 = i7;
                }
                if (z2) {
                    this.f34052r0 = 1.0f - f3;
                }
                if (this.f34032h0) {
                    if (f4 != -1.0f) {
                        this.f34058u0 = 1.0f - f4;
                        this.f34054s0 = -1;
                        this.f34056t0 = -1;
                    } else if (i10 != -1) {
                        this.f34056t0 = i10;
                        this.f34054s0 = -1;
                        this.f34058u0 = -1.0f;
                    } else if (i11 != -1) {
                        this.f34054s0 = i11;
                        this.f34056t0 = -1;
                        this.f34058u0 = -1.0f;
                    }
                }
            } else {
                int i14 = this.f34053s;
                if (i14 != -1) {
                    this.f34042m0 = i14;
                }
                int i15 = this.f34055t;
                if (i15 != -1) {
                    this.f34040l0 = i15;
                }
                int i16 = this.f34057u;
                if (i16 != -1) {
                    this.f34044n0 = i16;
                }
                int i17 = this.f34059v;
                if (i17 != -1) {
                    this.f34046o0 = i17;
                }
                int i18 = this.f33991A;
                if (i18 != Integer.MIN_VALUE) {
                    this.f34048p0 = i18;
                }
                int i19 = this.f33992B;
                if (i19 != Integer.MIN_VALUE) {
                    this.f34050q0 = i19;
                }
            }
            if (this.f34057u == -1 && this.f34059v == -1 && this.f34055t == -1 && this.f34053s == -1) {
                int i20 = this.f34029g;
                if (i20 != -1) {
                    this.f34044n0 = i20;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i9 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i9;
                    }
                } else {
                    int i21 = this.f34031h;
                    if (i21 != -1) {
                        this.f34046o0 = i21;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i9 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i9;
                        }
                    }
                }
                int i22 = this.f34025e;
                if (i22 != -1) {
                    this.f34040l0 = i22;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i8 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i8;
                    return;
                }
                int i23 = this.f34027f;
                if (i23 != -1) {
                    this.f34042m0 = i23;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i8 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i8;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    class Measurer implements BasicMeasure.Measurer {

        /* JADX INFO: renamed from: a */
        ConstraintLayout f34067a;

        /* JADX INFO: renamed from: b */
        int f34068b;

        /* JADX INFO: renamed from: c */
        int f34069c;

        /* JADX INFO: renamed from: d */
        int f34070d;

        /* JADX INFO: renamed from: e */
        int f34071e;

        /* JADX INFO: renamed from: f */
        int f34072f;

        /* JADX INFO: renamed from: g */
        int f34073g;

        public Measurer(ConstraintLayout constraintLayout) {
            this.f34067a = constraintLayout;
        }

        /* JADX INFO: renamed from: d */
        private boolean m26128d(int i3, int i4, int i5) {
            if (i3 == i4) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i3);
            View.MeasureSpec.getSize(i3);
            int mode2 = View.MeasureSpec.getMode(i4);
            int size = View.MeasureSpec.getSize(i4);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i5 == size;
            }
            return false;
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer
        /* JADX INFO: renamed from: a */
        public final void mo24114a() {
            int childCount = this.f34067a.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = this.f34067a.getChildAt(i3);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).m26211a(this.f34067a);
                }
            }
            int size = this.f34067a.mConstraintHelpers.size();
            if (size > 0) {
                for (int i4 = 0; i4 < size; i4++) {
                    ((ConstraintHelper) this.f34067a.mConstraintHelpers.get(i4)).m26116s(this.f34067a);
                }
            }
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer
        /* JADX INFO: renamed from: b */
        public final void mo24115b(ConstraintWidget constraintWidget, BasicMeasure.Measure measure) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i3;
            if (constraintWidget == null) {
                return;
            }
            if (constraintWidget.m25265Z() == 8 && !constraintWidget.m25298n0()) {
                measure.f33218e = 0;
                measure.f33219f = 0;
                measure.f33220g = 0;
                return;
            }
            if (constraintWidget.m25243N() == null) {
                return;
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = measure.f33214a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = measure.f33215b;
            int i4 = measure.f33216c;
            int i5 = measure.f33217d;
            int i6 = this.f34068b + this.f34069c;
            int i7 = this.f34070d;
            View view = (View) constraintWidget.m25316u();
            int[] iArr = C19371.f33990a;
            int i8 = iArr[dimensionBehaviour.ordinal()];
            if (i8 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
            } else if (i8 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f34072f, i7, -2);
            } else if (i8 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f34072f, i7 + constraintWidget.m25226D(), -1);
            } else if (i8 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f34072f, i7, -2);
                boolean z2 = constraintWidget.f33094w == 1;
                int i9 = measure.f33223j;
                if (i9 == BasicMeasure.Measure.f33212l || i9 == BasicMeasure.Measure.f33213m) {
                    boolean z3 = view.getMeasuredHeight() == constraintWidget.m25330z();
                    if (measure.f33223j == BasicMeasure.Measure.f33213m || !z2 || ((z2 && z3) || (view instanceof Placeholder) || constraintWidget.mo25183r0())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(constraintWidget.m25267a0(), 1073741824);
                    }
                }
            }
            int i10 = iArr[dimensionBehaviour2.ordinal()];
            if (i10 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
            } else if (i10 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f34073g, i6, -2);
            } else if (i10 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f34073g, i6 + constraintWidget.m25263Y(), -1);
            } else if (i10 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f34073g, i6, -2);
                boolean z4 = constraintWidget.f33096x == 1;
                int i11 = measure.f33223j;
                if (i11 == BasicMeasure.Measure.f33212l || i11 == BasicMeasure.Measure.f33213m) {
                    boolean z5 = view.getMeasuredWidth() == constraintWidget.m25267a0();
                    if (measure.f33223j == BasicMeasure.Measure.f33213m || !z4 || ((z4 && z5) || (view instanceof Placeholder) || constraintWidget.mo25184s0())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.m25330z(), 1073741824);
                    }
                }
            }
            ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget.m25243N();
            if (constraintWidgetContainer != null && Optimizer.m25439b(ConstraintLayout.this.mOptimizationLevel, 256) && view.getMeasuredWidth() == constraintWidget.m25267a0() && view.getMeasuredWidth() < constraintWidgetContainer.m25267a0() && view.getMeasuredHeight() == constraintWidget.m25330z() && view.getMeasuredHeight() < constraintWidgetContainer.m25330z() && view.getBaseline() == constraintWidget.m25309r() && !constraintWidget.m25307q0() && m26128d(constraintWidget.m25227E(), iMakeMeasureSpec, constraintWidget.m25267a0()) && m26128d(constraintWidget.m25228F(), iMakeMeasureSpec2, constraintWidget.m25330z())) {
                measure.f33218e = constraintWidget.m25267a0();
                measure.f33219f = constraintWidget.m25330z();
                measure.f33220g = constraintWidget.m25309r();
                return;
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z6 = dimensionBehaviour == dimensionBehaviour3;
            boolean z7 = dimensionBehaviour2 == dimensionBehaviour3;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            boolean z8 = dimensionBehaviour2 == dimensionBehaviour4 || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z9 = dimensionBehaviour == dimensionBehaviour4 || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED;
            boolean z10 = z6 && constraintWidget.f33061f0 > 0.0f;
            boolean z11 = z7 && constraintWidget.f33061f0 > 0.0f;
            if (view == null) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i12 = measure.f33223j;
            if (i12 != BasicMeasure.Measure.f33212l && i12 != BasicMeasure.Measure.f33213m && z6 && constraintWidget.f33094w == 0 && z7 && constraintWidget.f33096x == 0) {
                i3 = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof VirtualLayout) && (constraintWidget instanceof androidx.constraintlayout.core.widgets.VirtualLayout)) {
                    ((VirtualLayout) view).mo25566x((androidx.constraintlayout.core.widgets.VirtualLayout) constraintWidget, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                constraintWidget.m25272c1(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i13 = constraintWidget.f33100z;
                iMax = i13 > 0 ? Math.max(i13, measuredWidth) : measuredWidth;
                int i14 = constraintWidget.f33004A;
                if (i14 > 0) {
                    iMax = Math.min(i14, iMax);
                }
                int i15 = constraintWidget.f33008C;
                iMax2 = i15 > 0 ? Math.max(i15, measuredHeight) : measuredHeight;
                int i16 = constraintWidget.f33010D;
                if (i16 > 0) {
                    iMax2 = Math.min(i16, iMax2);
                }
                if (!Optimizer.m25439b(ConstraintLayout.this.mOptimizationLevel, 1)) {
                    if (z10 && z8) {
                        iMax = (int) ((iMax2 * constraintWidget.f33061f0) + 0.5f);
                    } else if (z11 && z9) {
                        iMax2 = (int) ((iMax / constraintWidget.f33061f0) + 0.5f);
                    }
                }
                if (measuredWidth != iMax || measuredHeight != iMax2) {
                    int iMakeMeasureSpec3 = measuredWidth != iMax ? View.MeasureSpec.makeMeasureSpec(iMax, 1073741824) : iMakeMeasureSpec;
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec3, iMakeMeasureSpec2);
                    constraintWidget.m25272c1(iMakeMeasureSpec3, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i3 = -1;
            }
            boolean z12 = baseline != i3;
            measure.f33222i = (iMax == measure.f33216c && iMax2 == measure.f33217d) ? false : true;
            if (layoutParams.f34030g0) {
                z12 = true;
            }
            if (z12 && baseline != -1 && constraintWidget.m25309r() != baseline) {
                measure.f33222i = true;
            }
            measure.f33218e = iMax;
            measure.f33219f = iMax2;
            measure.f33221h = z12;
            measure.f33220g = baseline;
        }

        /* JADX INFO: renamed from: c */
        public void m26129c(int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f34068b = i5;
            this.f34069c = i6;
            this.f34070d = i7;
            this.f34071e = i8;
            this.f34072f = i3;
            this.f34073g = i4;
        }
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new Measurer(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        m26120b(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new ConstraintWidgetContainer();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new Measurer(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        m26120b(attributeSet, i3, 0);
    }

    /* JADX INFO: renamed from: a */
    private final ConstraintWidget m26119a(int i3) {
        if (i3 == 0) {
            return this.mLayoutWidget;
        }
        View viewFindViewById = this.mChildrenByIds.get(i3);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i3)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.mLayoutWidget;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((LayoutParams) viewFindViewById.getLayoutParams()).f34060v0;
    }

    /* JADX INFO: renamed from: b */
    private void m26120b(AttributeSet attributeSet, int i3, int i4) {
        this.mLayoutWidget.m25234I0(this);
        this.mLayoutWidget.m25361e2(this.mMeasurer);
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.f34702n1, i3, i4);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == R.styleable.f34822x1) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == R.styleable.f34834y1) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == R.styleable.f34798v1) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == R.styleable.f34810w1) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == R.styleable.f34680l3) {
                    this.mOptimizationLevel = typedArrayObtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == R.styleable.f34619g2) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == R.styleable.f34369K1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        ConstraintSet constraintSet = new ConstraintSet();
                        this.mConstraintSet = constraintSet;
                        constraintSet.m26163F(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mLayoutWidget.m25362f2(this.mOptimizationLevel);
    }

    /* JADX INFO: renamed from: c */
    private void m26121c() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }

    /* JADX INFO: renamed from: d */
    private void m26122d() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ConstraintWidget viewWidget = getViewWidget(getChildAt(i3));
            if (viewWidget != null) {
                viewWidget.mo25326x0();
            }
        }
        if (zIsInEditMode) {
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    m26119a(childAt.getId()).m25236J0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.mConstraintSetId != -1) {
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt2 = getChildAt(i5);
                if (childAt2.getId() == this.mConstraintSetId && (childAt2 instanceof Constraints)) {
                    this.mConstraintSet = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        ConstraintSet constraintSet = this.mConstraintSet;
        if (constraintSet != null) {
            constraintSet.m26173k(this, true);
        }
        this.mLayoutWidget.m25462C1();
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.mConstraintHelpers.get(i6).m26117v(this);
            }
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt3 = getChildAt(i7);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).m26212b(this);
            }
        }
        this.mTempMapIdToWidget.clear();
        this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
        this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt4 = getChildAt(i8);
            this.mTempMapIdToWidget.put(childAt4.getId(), getViewWidget(childAt4));
        }
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt5 = getChildAt(i9);
            ConstraintWidget viewWidget2 = getViewWidget(childAt5);
            if (viewWidget2 != null) {
                LayoutParams layoutParams = (LayoutParams) childAt5.getLayoutParams();
                this.mLayoutWidget.m25463a(viewWidget2);
                applyConstraintsFromLayoutParams(zIsInEditMode, childAt5, viewWidget2, layoutParams, this.mTempMapIdToWidget);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m26123f(ConstraintWidget constraintWidget, LayoutParams layoutParams, SparseArray sparseArray, int i3, ConstraintAnchor.Type type) {
        View view = this.mChildrenByIds.get(i3);
        ConstraintWidget constraintWidget2 = (ConstraintWidget) sparseArray.get(i3);
        if (constraintWidget2 == null || view == null || !(view.getLayoutParams() instanceof LayoutParams)) {
            return;
        }
        layoutParams.f34030g0 = true;
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.BASELINE;
        if (type == type2) {
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            layoutParams2.f34030g0 = true;
            layoutParams2.f34060v0.m25252R0(true);
        }
        constraintWidget.mo25306q(type2).m25191b(constraintWidget2.mo25306q(type), layoutParams.f33994D, layoutParams.f33993C, true);
        constraintWidget.m25252R0(true);
        constraintWidget.mo25306q(ConstraintAnchor.Type.TOP).m25206q();
        constraintWidget.mo25306q(ConstraintAnchor.Type.BOTTOM).m25206q();
    }

    /* JADX INFO: renamed from: g */
    private boolean m26124g() {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            if (getChildAt(i3).isLayoutRequested()) {
                z2 = true;
                break;
            }
        }
        if (z2) {
            m26122d();
        }
        return z2;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static SharedValues getSharedValues() {
        if (sSharedValues == null) {
            sSharedValues = new SharedValues();
        }
        return sSharedValues;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void applyConstraintsFromLayoutParams(boolean z2, View view, ConstraintWidget constraintWidget, LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        ConstraintWidget constraintWidget4;
        ConstraintWidget constraintWidget5;
        int i3;
        layoutParams.m26127c();
        layoutParams.f34062w0 = false;
        constraintWidget.m25308q1(view.getVisibility());
        if (layoutParams.f34036j0) {
            constraintWidget.m25268a1(true);
            constraintWidget.m25308q1(8);
        }
        constraintWidget.m25234I0(view);
        if (view instanceof ConstraintHelper) {
            ((ConstraintHelper) view).mo25565q(constraintWidget, this.mLayoutWidget.m25357Y1());
        }
        if (layoutParams.f34032h0) {
            androidx.constraintlayout.core.widgets.Guideline guideline = (androidx.constraintlayout.core.widgets.Guideline) constraintWidget;
            int i4 = layoutParams.f34054s0;
            int i5 = layoutParams.f34056t0;
            float f3 = layoutParams.f34058u0;
            if (f3 != -1.0f) {
                guideline.m25429G1(f3);
                return;
            } else if (i4 != -1) {
                guideline.m25427E1(i4);
                return;
            } else {
                if (i5 != -1) {
                    guideline.m25428F1(i5);
                    return;
                }
                return;
            }
        }
        int i6 = layoutParams.f34040l0;
        int i7 = layoutParams.f34042m0;
        int i8 = layoutParams.f34044n0;
        int i9 = layoutParams.f34046o0;
        int i10 = layoutParams.f34048p0;
        int i11 = layoutParams.f34050q0;
        float f4 = layoutParams.f34052r0;
        int i12 = layoutParams.f34047p;
        if (i12 != -1) {
            ConstraintWidget constraintWidget6 = sparseArray.get(i12);
            if (constraintWidget6 != null) {
                constraintWidget.m25295m(constraintWidget6, layoutParams.f34051r, layoutParams.f34049q);
            }
        } else {
            if (i6 != -1) {
                ConstraintWidget constraintWidget7 = sparseArray.get(i6);
                if (constraintWidget7 != null) {
                    ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
                    constraintWidget.m25285i0(type, constraintWidget7, type, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i10);
                }
            } else if (i7 != -1 && (constraintWidget2 = sparseArray.get(i7)) != null) {
                constraintWidget.m25285i0(ConstraintAnchor.Type.LEFT, constraintWidget2, ConstraintAnchor.Type.RIGHT, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i10);
            }
            if (i8 != -1) {
                ConstraintWidget constraintWidget8 = sparseArray.get(i8);
                if (constraintWidget8 != null) {
                    constraintWidget.m25285i0(ConstraintAnchor.Type.RIGHT, constraintWidget8, ConstraintAnchor.Type.LEFT, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i11);
                }
            } else if (i9 != -1 && (constraintWidget3 = sparseArray.get(i9)) != null) {
                ConstraintAnchor.Type type2 = ConstraintAnchor.Type.RIGHT;
                constraintWidget.m25285i0(type2, constraintWidget3, type2, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i11);
            }
            int i13 = layoutParams.f34033i;
            if (i13 != -1) {
                ConstraintWidget constraintWidget9 = sparseArray.get(i13);
                if (constraintWidget9 != null) {
                    ConstraintAnchor.Type type3 = ConstraintAnchor.Type.TOP;
                    constraintWidget.m25285i0(type3, constraintWidget9, type3, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.f34063x);
                }
            } else {
                int i14 = layoutParams.f34035j;
                if (i14 != -1 && (constraintWidget4 = sparseArray.get(i14)) != null) {
                    constraintWidget.m25285i0(ConstraintAnchor.Type.TOP, constraintWidget4, ConstraintAnchor.Type.BOTTOM, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.f34063x);
                }
            }
            int i15 = layoutParams.f34037k;
            if (i15 != -1) {
                ConstraintWidget constraintWidget10 = sparseArray.get(i15);
                if (constraintWidget10 != null) {
                    constraintWidget.m25285i0(ConstraintAnchor.Type.BOTTOM, constraintWidget10, ConstraintAnchor.Type.TOP, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.f34065z);
                }
            } else {
                int i16 = layoutParams.f34039l;
                if (i16 != -1 && (constraintWidget5 = sparseArray.get(i16)) != null) {
                    ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
                    constraintWidget.m25285i0(type4, constraintWidget5, type4, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.f34065z);
                }
            }
            int i17 = layoutParams.f34041m;
            if (i17 != -1) {
                m26123f(constraintWidget, layoutParams, sparseArray, i17, ConstraintAnchor.Type.BASELINE);
            } else {
                int i18 = layoutParams.f34043n;
                if (i18 != -1) {
                    m26123f(constraintWidget, layoutParams, sparseArray, i18, ConstraintAnchor.Type.TOP);
                } else {
                    int i19 = layoutParams.f34045o;
                    if (i19 != -1) {
                        m26123f(constraintWidget, layoutParams, sparseArray, i19, ConstraintAnchor.Type.BOTTOM);
                    }
                }
            }
            if (f4 >= 0.0f) {
                constraintWidget.m25254T0(f4);
            }
            float f5 = layoutParams.f33998H;
            if (f5 >= 0.0f) {
                constraintWidget.m25291k1(f5);
            }
        }
        if (z2 && ((i3 = layoutParams.f34014X) != -1 || layoutParams.f34015Y != -1)) {
            constraintWidget.m25286i1(i3, layoutParams.f34015Y);
        }
        if (layoutParams.f34026e0) {
            constraintWidget.m25260W0(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget.m25310r1(((ViewGroup.MarginLayoutParams) layoutParams).width);
            if (((ViewGroup.MarginLayoutParams) layoutParams).width == -2) {
                constraintWidget.m25260W0(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams).width == -1) {
            if (layoutParams.f34018a0) {
                constraintWidget.m25260W0(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                constraintWidget.m25260W0(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            }
            constraintWidget.mo25306q(ConstraintAnchor.Type.LEFT).f32990g = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            constraintWidget.mo25306q(ConstraintAnchor.Type.RIGHT).f32990g = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            constraintWidget.m25260W0(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget.m25310r1(0);
        }
        if (layoutParams.f34028f0) {
            constraintWidget.m25299n1(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget.m25253S0(((ViewGroup.MarginLayoutParams) layoutParams).height);
            if (((ViewGroup.MarginLayoutParams) layoutParams).height == -2) {
                constraintWidget.m25299n1(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams).height == -1) {
            if (layoutParams.f34020b0) {
                constraintWidget.m25299n1(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                constraintWidget.m25299n1(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            }
            constraintWidget.mo25306q(ConstraintAnchor.Type.TOP).f32990g = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            constraintWidget.mo25306q(ConstraintAnchor.Type.BOTTOM).f32990g = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        } else {
            constraintWidget.m25299n1(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget.m25253S0(0);
        }
        constraintWidget.m25238K0(layoutParams.f33999I);
        constraintWidget.m25264Y0(layoutParams.f34002L);
        constraintWidget.m25305p1(layoutParams.f34003M);
        constraintWidget.m25256U0(layoutParams.f34004N);
        constraintWidget.m25294l1(layoutParams.f34005O);
        constraintWidget.m25312s1(layoutParams.f34024d0);
        constraintWidget.m25262X0(layoutParams.f34006P, layoutParams.f34008R, layoutParams.f34010T, layoutParams.f34012V);
        constraintWidget.m25302o1(layoutParams.f34007Q, layoutParams.f34009S, layoutParams.f34011U, layoutParams.f34013W);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i3 = 0; i3 < size; i3++) {
                this.mConstraintHelpers.get(i3).mo25571t(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(StringUtils.COMMA);
                    if (strArrSplit.length == 4) {
                        int i5 = Integer.parseInt(strArrSplit[0]);
                        int i6 = Integer.parseInt(strArrSplit[1]);
                        int i7 = Integer.parseInt(strArrSplit[2]);
                        int i8 = (int) ((i5 / 1080.0f) * width);
                        int i9 = (int) ((i6 / 1920.0f) * height);
                        int i10 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f3 = i8;
                        float f4 = i9;
                        float f5 = i8 + ((int) ((i7 / 1080.0f) * width));
                        canvas.drawLine(f3, f4, f5, f4, paint);
                        float f6 = i9 + i10;
                        canvas.drawLine(f5, f4, f5, f6, paint);
                        canvas.drawLine(f5, f6, f3, f6, paint);
                        canvas.drawLine(f3, f6, f3, f4, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f3, f4, f5, f6, paint);
                        canvas.drawLine(f3, f6, f5, f4, paint);
                    }
                }
            }
        }
    }

    public void fillMetrics(Metrics metrics) {
        this.mMetrics = metrics;
        this.mLayoutWidget.m25349Q1(metrics);
    }

    @Override // android.view.View
    public void forceLayout() {
        m26121c();
        super.forceLayout();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public Object getDesignInformation(int i3, Object obj) {
        if (i3 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.mDesignIds;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.m25351S1();
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        if (this.mLayoutWidget.f33078o == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.mLayoutWidget.f33078o = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.mLayoutWidget.f33078o = "parent";
            }
        }
        if (this.mLayoutWidget.m25319v() == null) {
            ConstraintWidgetContainer constraintWidgetContainer = this.mLayoutWidget;
            constraintWidgetContainer.m25236J0(constraintWidgetContainer.f33078o);
            Log.v(TAG, " setDebugName " + this.mLayoutWidget.m25319v());
        }
        for (ConstraintWidget constraintWidget : this.mLayoutWidget.m25465z1()) {
            View view = (View) constraintWidget.m25316u();
            if (view != null) {
                if (constraintWidget.f33078o == null && (id = view.getId()) != -1) {
                    constraintWidget.f33078o = getContext().getResources().getResourceEntryName(id);
                }
                if (constraintWidget.m25319v() == null) {
                    constraintWidget.m25236J0(constraintWidget.f33078o);
                    Log.v(TAG, " setDebugName " + constraintWidget.m25319v());
                }
            }
        }
        this.mLayoutWidget.mo25251R(sb);
        return sb.toString();
    }

    public View getViewById(int i3) {
        return this.mChildrenByIds.get(i3);
    }

    public final ConstraintWidget getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof LayoutParams) {
            return ((LayoutParams) view.getLayoutParams()).f34060v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof LayoutParams) {
            return ((LayoutParams) view.getLayoutParams()).f34060v0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isRtl() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public void loadLayoutDescription(int i3) {
        if (i3 == 0) {
            this.mConstraintLayoutSpec = null;
            return;
        }
        try {
            this.mConstraintLayoutSpec = new ConstraintLayoutStates(getContext(), this, i3);
        } catch (Resources.NotFoundException unused) {
            this.mConstraintLayoutSpec = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = layoutParams.f34060v0;
            if ((childAt.getVisibility() != 8 || layoutParams.f34032h0 || layoutParams.f34034i0 || layoutParams.f34038k0 || zIsInEditMode) && !layoutParams.f34036j0) {
                int iM25269b0 = constraintWidget.m25269b0();
                int iM25271c0 = constraintWidget.m25271c0();
                int iM25267a0 = constraintWidget.m25267a0() + iM25269b0;
                int iM25330z = constraintWidget.m25330z() + iM25271c0;
                childAt.layout(iM25269b0, iM25271c0, iM25267a0, iM25330z);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iM25269b0, iM25271c0, iM25267a0, iM25330z);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i8 = 0; i8 < size; i8++) {
                this.mConstraintHelpers.get(i8).mo25570r(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        if (this.mOnMeasureWidthMeasureSpec == i3) {
            int i5 = this.mOnMeasureHeightMeasureSpec;
        }
        if (!this.mDirtyHierarchy) {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                if (getChildAt(i6).isLayoutRequested()) {
                    this.mDirtyHierarchy = true;
                    break;
                }
            }
        }
        this.mOnMeasureWidthMeasureSpec = i3;
        this.mOnMeasureHeightMeasureSpec = i4;
        this.mLayoutWidget.m25364h2(isRtl());
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            if (m26124g()) {
                this.mLayoutWidget.m25366j2();
            }
        }
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i3, i4);
        resolveMeasuredDimension(i3, i4, this.mLayoutWidget.m25267a0(), this.mLayoutWidget.m25330z(), this.mLayoutWidget.m25358Z1(), this.mLayoutWidget.m25356X1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof androidx.constraintlayout.core.widgets.Guideline)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            androidx.constraintlayout.core.widgets.Guideline guideline = new androidx.constraintlayout.core.widgets.Guideline();
            layoutParams.f34060v0 = guideline;
            layoutParams.f34032h0 = true;
            guideline.m25430H1(layoutParams.f34016Z);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.m26118w();
            ((LayoutParams) view.getLayoutParams()).f34034i0 = true;
            if (!this.mConstraintHelpers.contains(constraintHelper)) {
                this.mConstraintHelpers.add(constraintHelper);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        this.mLayoutWidget.m25461B1(getViewWidget(view));
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = true;
    }

    protected void parseLayoutDescription(int i3) {
        this.mConstraintLayoutSpec = new ConstraintLayoutStates(getContext(), this, i3);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        m26121c();
        super.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void resolveMeasuredDimension(int i3, int i4, int i5, int i6, boolean z2, boolean z3) {
        Measurer measurer = this.mMeasurer;
        int i7 = measurer.f34071e;
        int iResolveSizeAndState = View.resolveSizeAndState(i5 + measurer.f34070d, i3, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i6 + i7, i4, 0) & 16777215;
        int iMin = Math.min(this.mMaxWidth, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.mMaxHeight, iResolveSizeAndState2);
        if (z2) {
            iMin |= 16777216;
        }
        if (z3) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.mLastMeasureWidth = iMin;
        this.mLastMeasureHeight = iMin2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void resolveSystem(ConstraintWidgetContainer constraintWidgetContainer, int i3, int i4, int i5) {
        int iMax;
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i5);
        int iMax2 = Math.max(0, getPaddingTop());
        int iMax3 = Math.max(0, getPaddingBottom());
        int i6 = iMax2 + iMax3;
        int paddingWidth = getPaddingWidth();
        this.mMeasurer.m26129c(i4, i5, iMax2, iMax3, paddingWidth, i6);
        int iMax4 = Math.max(0, getPaddingStart());
        int iMax5 = Math.max(0, getPaddingEnd());
        if (iMax4 > 0 || iMax5 > 0) {
            iMax = isRtl() ? iMax5 : iMax4;
        } else {
            iMax = Math.max(0, getPaddingLeft());
        }
        int i7 = size - paddingWidth;
        int i8 = size2 - i6;
        setSelfDimensionBehaviour(constraintWidgetContainer, mode, i7, mode2, i8);
        constraintWidgetContainer.m25359a2(i3, mode, i7, mode2, i8, this.mLastMeasureWidth, this.mLastMeasureHeight, iMax, iMax2);
    }

    public void setConstraintSet(ConstraintSet constraintSet) {
        this.mConstraintSet = constraintSet;
    }

    public void setDesignInformation(int i3, Object obj, Object obj2) {
        if (i3 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.mDesignIds.put(strSubstring, num);
        }
    }

    @Override // android.view.View
    public void setId(int i3) {
        this.mChildrenByIds.remove(getId());
        super.setId(i3);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i3) {
        if (i3 == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i3;
        requestLayout();
    }

    public void setMaxWidth(int i3) {
        if (i3 == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i3;
        requestLayout();
    }

    public void setMinHeight(int i3) {
        if (i3 == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i3;
        requestLayout();
    }

    public void setMinWidth(int i3) {
        if (i3 == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i3;
        requestLayout();
    }

    public void setOnConstraintsChanged(ConstraintsChangedListener constraintsChangedListener) {
        this.mConstraintsChangedListener = constraintsChangedListener;
        ConstraintLayoutStates constraintLayoutStates = this.mConstraintLayoutSpec;
        if (constraintLayoutStates != null) {
            constraintLayoutStates.m26132c(constraintsChangedListener);
        }
    }

    public void setOptimizationLevel(int i3) {
        this.mOptimizationLevel = i3;
        this.mLayoutWidget.m25362f2(i3);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
      0x003e: PHI (r2v4 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) = 
      (r2v3 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour)
      (r2v0 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour)
     binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    protected void setSelfDimensionBehaviour(ConstraintWidgetContainer constraintWidgetContainer, int i3, int i4, int i5, int i6) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        Measurer measurer = this.mMeasurer;
        int i7 = measurer.f34071e;
        int i8 = measurer.f34070d;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        int childCount = getChildCount();
        if (i3 == Integer.MIN_VALUE) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i4 = Math.max(0, this.mMinWidth);
            }
        } else if (i3 == 0) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            i4 = childCount == 0 ? Math.max(0, this.mMinWidth) : 0;
        } else if (i3 != 1073741824) {
            dimensionBehaviour = dimensionBehaviour2;
        } else {
            i4 = Math.min(this.mMaxWidth - i8, i4);
            dimensionBehaviour = dimensionBehaviour2;
        }
        if (i5 == Integer.MIN_VALUE) {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i6 = Math.max(0, this.mMinHeight);
            }
        } else if (i5 == 0) {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i6 = Math.max(0, this.mMinHeight);
            } else {
                i6 = 0;
            }
        } else if (i5 != 1073741824) {
            i6 = 0;
        } else {
            i6 = Math.min(this.mMaxHeight - i7, i6);
        }
        if (i4 != constraintWidgetContainer.m25267a0() || i6 != constraintWidgetContainer.m25330z()) {
            constraintWidgetContainer.m25355W1();
        }
        constraintWidgetContainer.m25315t1(0);
        constraintWidgetContainer.m25318u1(0);
        constraintWidgetContainer.m25277e1(this.mMaxWidth - i8);
        constraintWidgetContainer.m25274d1(this.mMaxHeight - i7);
        constraintWidgetContainer.m25284h1(0);
        constraintWidgetContainer.m25282g1(0);
        constraintWidgetContainer.m25260W0(dimensionBehaviour);
        constraintWidgetContainer.m25310r1(i4);
        constraintWidgetContainer.m25299n1(dimensionBehaviour2);
        constraintWidgetContainer.m25253S0(i6);
        constraintWidgetContainer.m25284h1(this.mMinWidth - i8);
        constraintWidgetContainer.m25282g1(this.mMinHeight - i7);
    }

    public void setState(int i3, int i4, int i5) {
        ConstraintLayoutStates constraintLayoutStates = this.mConstraintLayoutSpec;
        if (constraintLayoutStates != null) {
            constraintLayoutStates.m26133d(i3, i4, i5);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
