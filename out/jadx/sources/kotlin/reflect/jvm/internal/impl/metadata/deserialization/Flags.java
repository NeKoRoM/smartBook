package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;

/* JADX INFO: loaded from: classes8.dex */
public class Flags {

    /* JADX INFO: renamed from: A */
    public static final BooleanFlagField f178575A;

    /* JADX INFO: renamed from: B */
    public static final BooleanFlagField f178576B;

    /* JADX INFO: renamed from: C */
    public static final BooleanFlagField f178577C;

    /* JADX INFO: renamed from: D */
    public static final BooleanFlagField f178578D;

    /* JADX INFO: renamed from: E */
    public static final BooleanFlagField f178579E;

    /* JADX INFO: renamed from: F */
    public static final BooleanFlagField f178580F;

    /* JADX INFO: renamed from: G */
    public static final BooleanFlagField f178581G;

    /* JADX INFO: renamed from: H */
    public static final BooleanFlagField f178582H;

    /* JADX INFO: renamed from: I */
    public static final BooleanFlagField f178583I;

    /* JADX INFO: renamed from: J */
    public static final BooleanFlagField f178584J;

    /* JADX INFO: renamed from: K */
    public static final BooleanFlagField f178585K;

    /* JADX INFO: renamed from: L */
    public static final BooleanFlagField f178586L;

    /* JADX INFO: renamed from: M */
    public static final BooleanFlagField f178587M;

    /* JADX INFO: renamed from: N */
    public static final BooleanFlagField f178588N;

    /* JADX INFO: renamed from: O */
    public static final BooleanFlagField f178589O;

    /* JADX INFO: renamed from: a */
    public static final BooleanFlagField f178590a;

    /* JADX INFO: renamed from: b */
    public static final BooleanFlagField f178591b;

    /* JADX INFO: renamed from: c */
    public static final BooleanFlagField f178592c;

    /* JADX INFO: renamed from: d */
    public static final FlagField f178593d;

    /* JADX INFO: renamed from: e */
    public static final FlagField f178594e;

    /* JADX INFO: renamed from: f */
    public static final FlagField f178595f;

    /* JADX INFO: renamed from: g */
    public static final BooleanFlagField f178596g;

    /* JADX INFO: renamed from: h */
    public static final BooleanFlagField f178597h;

    /* JADX INFO: renamed from: i */
    public static final BooleanFlagField f178598i;

    /* JADX INFO: renamed from: j */
    public static final BooleanFlagField f178599j;

    /* JADX INFO: renamed from: k */
    public static final BooleanFlagField f178600k;

    /* JADX INFO: renamed from: l */
    public static final BooleanFlagField f178601l;

    /* JADX INFO: renamed from: m */
    public static final BooleanFlagField f178602m;

    /* JADX INFO: renamed from: n */
    public static final BooleanFlagField f178603n;

    /* JADX INFO: renamed from: o */
    public static final FlagField f178604o;

    /* JADX INFO: renamed from: p */
    public static final BooleanFlagField f178605p;

    /* JADX INFO: renamed from: q */
    public static final BooleanFlagField f178606q;

    /* JADX INFO: renamed from: r */
    public static final BooleanFlagField f178607r;

    /* JADX INFO: renamed from: s */
    public static final BooleanFlagField f178608s;

    /* JADX INFO: renamed from: t */
    public static final BooleanFlagField f178609t;

    /* JADX INFO: renamed from: u */
    public static final BooleanFlagField f178610u;

    /* JADX INFO: renamed from: v */
    public static final BooleanFlagField f178611v;

    /* JADX INFO: renamed from: w */
    public static final BooleanFlagField f178612w;

    /* JADX INFO: renamed from: x */
    public static final BooleanFlagField f178613x;

    /* JADX INFO: renamed from: y */
    public static final BooleanFlagField f178614y;

    /* JADX INFO: renamed from: z */
    public static final BooleanFlagField f178615z;

    /* JADX INFO: loaded from: classes4.dex */
    public static class BooleanFlagField extends FlagField<Boolean> {
        public BooleanFlagField(int i3) {
            super(i3, 1);
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Boolean mo155380d(int i3) {
            return Boolean.valueOf((i3 & (1 << this.f178617a)) != 0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int mo155381e(Boolean bool) {
            if (bool.booleanValue()) {
                return 1 << this.f178617a;
            }
            return 0;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class EnumLiteFlagField<E extends Internal.EnumLite> extends FlagField<E> {

        /* JADX INFO: renamed from: c */
        private final Internal.EnumLite[] f178616c;

        public EnumLiteFlagField(int i3, Internal.EnumLite[] enumLiteArr) {
            super(i3, m155385g(enumLiteArr));
            this.f178616c = enumLiteArr;
        }

        /* JADX INFO: renamed from: f */
        private static /* synthetic */ void m155384f(int i3) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
        }

        /* JADX INFO: renamed from: g */
        private static int m155385g(Object[] objArr) {
            if (objArr == null) {
                m155384f(0);
            }
            int length = objArr.length - 1;
            if (length == 0) {
                return 1;
            }
            for (int i3 = 31; i3 >= 0; i3--) {
                if (((1 << i3) & length) != 0) {
                    return i3 + 1;
                }
            }
            throw new IllegalStateException("Empty enum: " + objArr.getClass());
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Internal.EnumLite mo155380d(int i3) {
            int i4 = (1 << this.f178618b) - 1;
            int i5 = this.f178617a;
            int i6 = (i3 & (i4 << i5)) >> i5;
            for (Internal.EnumLite enumLite : this.f178616c) {
                if (enumLite.getNumber() == i6) {
                    return enumLite;
                }
            }
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public int mo155381e(Internal.EnumLite enumLite) {
            return enumLite.getNumber() << this.f178617a;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static abstract class FlagField<E> {

        /* JADX INFO: renamed from: a */
        public final int f178617a;

        /* JADX INFO: renamed from: b */
        public final int f178618b;

        private FlagField(int i3, int i4) {
            this.f178617a = i3;
            this.f178618b = i4;
        }

        /* JADX INFO: renamed from: a */
        public static FlagField m155388a(FlagField flagField, Internal.EnumLite[] enumLiteArr) {
            return new EnumLiteFlagField(flagField.f178617a + flagField.f178618b, enumLiteArr);
        }

        /* JADX INFO: renamed from: b */
        public static BooleanFlagField m155389b(FlagField flagField) {
            return new BooleanFlagField(flagField.f178617a + flagField.f178618b);
        }

        /* JADX INFO: renamed from: c */
        public static BooleanFlagField m155390c() {
            return new BooleanFlagField(0);
        }

        /* JADX INFO: renamed from: d */
        public abstract Object mo155380d(int i3);

        /* JADX INFO: renamed from: e */
        public abstract int mo155381e(Object obj);
    }

    static {
        BooleanFlagField booleanFlagFieldM155390c = FlagField.m155390c();
        f178590a = booleanFlagFieldM155390c;
        f178591b = FlagField.m155389b(booleanFlagFieldM155390c);
        BooleanFlagField booleanFlagFieldM155390c2 = FlagField.m155390c();
        f178592c = booleanFlagFieldM155390c2;
        FlagField flagFieldM155388a = FlagField.m155388a(booleanFlagFieldM155390c2, ProtoBuf.Visibility.values());
        f178593d = flagFieldM155388a;
        FlagField flagFieldM155388a2 = FlagField.m155388a(flagFieldM155388a, ProtoBuf.Modality.values());
        f178594e = flagFieldM155388a2;
        FlagField flagFieldM155388a3 = FlagField.m155388a(flagFieldM155388a2, ProtoBuf.Class.Kind.values());
        f178595f = flagFieldM155388a3;
        BooleanFlagField booleanFlagFieldM155389b = FlagField.m155389b(flagFieldM155388a3);
        f178596g = booleanFlagFieldM155389b;
        BooleanFlagField booleanFlagFieldM155389b2 = FlagField.m155389b(booleanFlagFieldM155389b);
        f178597h = booleanFlagFieldM155389b2;
        BooleanFlagField booleanFlagFieldM155389b3 = FlagField.m155389b(booleanFlagFieldM155389b2);
        f178598i = booleanFlagFieldM155389b3;
        BooleanFlagField booleanFlagFieldM155389b4 = FlagField.m155389b(booleanFlagFieldM155389b3);
        f178599j = booleanFlagFieldM155389b4;
        BooleanFlagField booleanFlagFieldM155389b5 = FlagField.m155389b(booleanFlagFieldM155389b4);
        f178600k = booleanFlagFieldM155389b5;
        f178601l = FlagField.m155389b(booleanFlagFieldM155389b5);
        BooleanFlagField booleanFlagFieldM155389b6 = FlagField.m155389b(flagFieldM155388a);
        f178602m = booleanFlagFieldM155389b6;
        f178603n = FlagField.m155389b(booleanFlagFieldM155389b6);
        FlagField flagFieldM155388a4 = FlagField.m155388a(flagFieldM155388a2, ProtoBuf.MemberKind.values());
        f178604o = flagFieldM155388a4;
        BooleanFlagField booleanFlagFieldM155389b7 = FlagField.m155389b(flagFieldM155388a4);
        f178605p = booleanFlagFieldM155389b7;
        BooleanFlagField booleanFlagFieldM155389b8 = FlagField.m155389b(booleanFlagFieldM155389b7);
        f178606q = booleanFlagFieldM155389b8;
        BooleanFlagField booleanFlagFieldM155389b9 = FlagField.m155389b(booleanFlagFieldM155389b8);
        f178607r = booleanFlagFieldM155389b9;
        BooleanFlagField booleanFlagFieldM155389b10 = FlagField.m155389b(booleanFlagFieldM155389b9);
        f178608s = booleanFlagFieldM155389b10;
        BooleanFlagField booleanFlagFieldM155389b11 = FlagField.m155389b(booleanFlagFieldM155389b10);
        f178609t = booleanFlagFieldM155389b11;
        BooleanFlagField booleanFlagFieldM155389b12 = FlagField.m155389b(booleanFlagFieldM155389b11);
        f178610u = booleanFlagFieldM155389b12;
        BooleanFlagField booleanFlagFieldM155389b13 = FlagField.m155389b(booleanFlagFieldM155389b12);
        f178611v = booleanFlagFieldM155389b13;
        f178612w = FlagField.m155389b(booleanFlagFieldM155389b13);
        BooleanFlagField booleanFlagFieldM155389b14 = FlagField.m155389b(flagFieldM155388a4);
        f178613x = booleanFlagFieldM155389b14;
        BooleanFlagField booleanFlagFieldM155389b15 = FlagField.m155389b(booleanFlagFieldM155389b14);
        f178614y = booleanFlagFieldM155389b15;
        BooleanFlagField booleanFlagFieldM155389b16 = FlagField.m155389b(booleanFlagFieldM155389b15);
        f178615z = booleanFlagFieldM155389b16;
        BooleanFlagField booleanFlagFieldM155389b17 = FlagField.m155389b(booleanFlagFieldM155389b16);
        f178575A = booleanFlagFieldM155389b17;
        BooleanFlagField booleanFlagFieldM155389b18 = FlagField.m155389b(booleanFlagFieldM155389b17);
        f178576B = booleanFlagFieldM155389b18;
        BooleanFlagField booleanFlagFieldM155389b19 = FlagField.m155389b(booleanFlagFieldM155389b18);
        f178577C = booleanFlagFieldM155389b19;
        BooleanFlagField booleanFlagFieldM155389b20 = FlagField.m155389b(booleanFlagFieldM155389b19);
        f178578D = booleanFlagFieldM155389b20;
        BooleanFlagField booleanFlagFieldM155389b21 = FlagField.m155389b(booleanFlagFieldM155389b20);
        f178579E = booleanFlagFieldM155389b21;
        f178580F = FlagField.m155389b(booleanFlagFieldM155389b21);
        BooleanFlagField booleanFlagFieldM155389b22 = FlagField.m155389b(booleanFlagFieldM155390c2);
        f178581G = booleanFlagFieldM155389b22;
        BooleanFlagField booleanFlagFieldM155389b23 = FlagField.m155389b(booleanFlagFieldM155389b22);
        f178582H = booleanFlagFieldM155389b23;
        f178583I = FlagField.m155389b(booleanFlagFieldM155389b23);
        BooleanFlagField booleanFlagFieldM155389b24 = FlagField.m155389b(flagFieldM155388a2);
        f178584J = booleanFlagFieldM155389b24;
        BooleanFlagField booleanFlagFieldM155389b25 = FlagField.m155389b(booleanFlagFieldM155389b24);
        f178585K = booleanFlagFieldM155389b25;
        f178586L = FlagField.m155389b(booleanFlagFieldM155389b25);
        BooleanFlagField booleanFlagFieldM155390c3 = FlagField.m155390c();
        f178587M = booleanFlagFieldM155390c3;
        f178588N = FlagField.m155389b(booleanFlagFieldM155390c3);
        f178589O = FlagField.m155390c();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m155378a(int i3) {
        Object[] objArr = new Object[3];
        if (i3 == 1) {
            objArr[0] = "modality";
        } else if (i3 == 2) {
            objArr[0] = "kind";
        } else if (i3 == 5) {
            objArr[0] = "modality";
        } else if (i3 == 6) {
            objArr[0] = "memberKind";
        } else if (i3 == 8) {
            objArr[0] = "modality";
        } else if (i3 == 9) {
            objArr[0] = "memberKind";
        } else if (i3 != 11) {
            objArr[0] = "visibility";
        } else {
            objArr[0] = "modality";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch (i3) {
            case 3:
                objArr[2] = "getConstructorFlags";
                break;
            case 4:
            case 5:
            case 6:
                objArr[2] = "getFunctionFlags";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "getPropertyFlags";
                break;
            case 10:
            case 11:
                objArr[2] = "getAccessorFlags";
                break;
            default:
                objArr[2] = "getClassFlags";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: b */
    public static int m155379b(boolean z2, ProtoBuf.Visibility visibility, ProtoBuf.Modality modality, boolean z3, boolean z4, boolean z5) {
        if (visibility == null) {
            m155378a(10);
        }
        if (modality == null) {
            m155378a(11);
        }
        return f178592c.mo155381e(Boolean.valueOf(z2)) | f178594e.mo155381e(modality) | f178593d.mo155381e(visibility) | f178584J.mo155381e(Boolean.valueOf(z3)) | f178585K.mo155381e(Boolean.valueOf(z4)) | f178586L.mo155381e(Boolean.valueOf(z5));
    }
}
