package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes10.dex */
public final class TypeMappingMode {

    /* JADX INFO: renamed from: k */
    public static final Companion f177935k = new Companion(null);

    /* JADX INFO: renamed from: l */
    public static final TypeMappingMode f177936l;

    /* JADX INFO: renamed from: m */
    public static final TypeMappingMode f177937m;

    /* JADX INFO: renamed from: n */
    public static final TypeMappingMode f177938n;

    /* JADX INFO: renamed from: o */
    public static final TypeMappingMode f177939o;

    /* JADX INFO: renamed from: p */
    public static final TypeMappingMode f177940p;

    /* JADX INFO: renamed from: q */
    public static final TypeMappingMode f177941q;

    /* JADX INFO: renamed from: r */
    public static final TypeMappingMode f177942r;

    /* JADX INFO: renamed from: s */
    public static final TypeMappingMode f177943s;

    /* JADX INFO: renamed from: t */
    public static final TypeMappingMode f177944t;

    /* JADX INFO: renamed from: a */
    private final boolean f177945a;

    /* JADX INFO: renamed from: b */
    private final boolean f177946b;

    /* JADX INFO: renamed from: c */
    private final boolean f177947c;

    /* JADX INFO: renamed from: d */
    private final boolean f177948d;

    /* JADX INFO: renamed from: e */
    private final boolean f177949e;

    /* JADX INFO: renamed from: f */
    private final TypeMappingMode f177950f;

    /* JADX INFO: renamed from: g */
    private final boolean f177951g;

    /* JADX INFO: renamed from: h */
    private final TypeMappingMode f177952h;

    /* JADX INFO: renamed from: i */
    private final TypeMappingMode f177953i;

    /* JADX INFO: renamed from: j */
    private final boolean f177954j;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f177955a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f177955a = iArr;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        TypeMappingMode typeMappingMode = null;
        boolean z6 = false;
        TypeMappingMode typeMappingMode2 = null;
        TypeMappingMode typeMappingMode3 = null;
        boolean z7 = false;
        TypeMappingMode typeMappingMode4 = new TypeMappingMode(z2, false, z3, z4, z5, typeMappingMode, z6, typeMappingMode2, typeMappingMode3, z7, 1023, defaultConstructorMarker);
        f177936l = typeMappingMode4;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        TypeMappingMode typeMappingMode5 = null;
        TypeMappingMode typeMappingMode6 = null;
        boolean z14 = true;
        TypeMappingMode typeMappingMode7 = new TypeMappingMode(z8, z9, z10, z11, z12, null, z13, typeMappingMode5, typeMappingMode6, z14, 511, defaultConstructorMarker2);
        f177937m = typeMappingMode7;
        f177938n = new TypeMappingMode(z2, true, z3, z4, z5, typeMappingMode, z6, typeMappingMode2, typeMappingMode3, z7, 1021, defaultConstructorMarker);
        int i3 = 988;
        f177939o = new TypeMappingMode(z2, false, z3, z4, z5, typeMappingMode4, z6, typeMappingMode2, typeMappingMode3, z7, i3, defaultConstructorMarker);
        f177940p = new TypeMappingMode(z8, z9, z10, z11, z12, typeMappingMode7, z13, typeMappingMode5, typeMappingMode6, z14, 476, defaultConstructorMarker2);
        f177941q = new TypeMappingMode(z2, true, z3, z4, z5, typeMappingMode4, z6, typeMappingMode2, typeMappingMode3, z7, i3, defaultConstructorMarker);
        boolean z15 = false;
        boolean z16 = true;
        f177942r = new TypeMappingMode(z2, z15, z3, z16, z5, typeMappingMode4, z6, typeMappingMode2, typeMappingMode3, z7, 983, defaultConstructorMarker);
        f177943s = new TypeMappingMode(z2, z15, z3, z16, z5, typeMappingMode4, z6, typeMappingMode2, typeMappingMode3, z7, 919, defaultConstructorMarker);
        f177944t = new TypeMappingMode(z2, z15, true, false, z5, typeMappingMode4, z6, typeMappingMode2, typeMappingMode3, z7, 984, defaultConstructorMarker);
    }

    public TypeMappingMode(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, TypeMappingMode typeMappingMode, boolean z7, TypeMappingMode typeMappingMode2, TypeMappingMode typeMappingMode3, boolean z8) {
        this.f177945a = z2;
        this.f177946b = z3;
        this.f177947c = z4;
        this.f177948d = z5;
        this.f177949e = z6;
        this.f177950f = typeMappingMode;
        this.f177951g = z7;
        this.f177952h = typeMappingMode2;
        this.f177953i = typeMappingMode3;
        this.f177954j = z8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TypeMappingMode(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, TypeMappingMode typeMappingMode, boolean z7, TypeMappingMode typeMappingMode2, TypeMappingMode typeMappingMode3, boolean z8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z9 = (i3 & 1) != 0 ? true : z2;
        boolean z10 = (i3 & 2) != 0 ? true : z3;
        boolean z11 = (i3 & 4) != 0 ? false : z4;
        boolean z12 = (i3 & 8) != 0 ? false : z5;
        boolean z13 = (i3 & 16) != 0 ? false : z6;
        TypeMappingMode typeMappingMode4 = (i3 & 32) != 0 ? null : typeMappingMode;
        this(z9, z10, z11, z12, z13, typeMappingMode4, (i3 & 64) == 0 ? z7 : true, (i3 & 128) != 0 ? typeMappingMode4 : typeMappingMode2, (i3 & 256) != 0 ? typeMappingMode4 : typeMappingMode3, (i3 & 512) == 0 ? z8 : false);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m154225a() {
        return this.f177951g;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m154226b() {
        return this.f177954j;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m154227c() {
        return this.f177946b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m154228d() {
        return this.f177945a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m154229e() {
        return this.f177947c;
    }

    /* JADX INFO: renamed from: f */
    public final TypeMappingMode m154230f(Variance effectiveVariance, boolean z2) {
        Intrinsics.m151744j(effectiveVariance, "effectiveVariance");
        if (!z2 || !this.f177947c) {
            int i3 = WhenMappings.f177955a[effectiveVariance.ordinal()];
            if (i3 == 1) {
                TypeMappingMode typeMappingMode = this.f177952h;
                if (typeMappingMode != null) {
                    return typeMappingMode;
                }
            } else if (i3 != 2) {
                TypeMappingMode typeMappingMode2 = this.f177950f;
                if (typeMappingMode2 != null) {
                    return typeMappingMode2;
                }
            } else {
                TypeMappingMode typeMappingMode3 = this.f177953i;
                if (typeMappingMode3 != null) {
                    return typeMappingMode3;
                }
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final TypeMappingMode m154231g() {
        return new TypeMappingMode(this.f177945a, true, this.f177947c, this.f177948d, this.f177949e, this.f177950f, this.f177951g, this.f177952h, this.f177953i, false, 512, null);
    }
}
