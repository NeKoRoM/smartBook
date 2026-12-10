package com.yandex.mobile.ads.impl;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes11.dex */
public final class ab0 implements p10 {

    /* JADX INFO: renamed from: q */
    private static final double[] f149860q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a */
    private String f149861a;

    /* JADX INFO: renamed from: b */
    private ty1 f149862b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final t12 f149863c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final ca1 f149864d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final cz0 f149865e;

    /* JADX INFO: renamed from: f */
    private final boolean[] f149866f = new boolean[4];

    /* JADX INFO: renamed from: g */
    private final C21257a f149867g = new C21257a();

    /* JADX INFO: renamed from: h */
    private long f149868h;

    /* JADX INFO: renamed from: i */
    private boolean f149869i;

    /* JADX INFO: renamed from: j */
    private boolean f149870j;

    /* JADX INFO: renamed from: k */
    private long f149871k;

    /* JADX INFO: renamed from: l */
    private long f149872l;

    /* JADX INFO: renamed from: m */
    private long f149873m;

    /* JADX INFO: renamed from: n */
    private long f149874n;

    /* JADX INFO: renamed from: o */
    private boolean f149875o;

    /* JADX INFO: renamed from: p */
    private boolean f149876p;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ab0$a */
    private static final class C21257a {

        /* JADX INFO: renamed from: e */
        private static final byte[] f149877e = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        private boolean f149878a;

        /* JADX INFO: renamed from: b */
        public int f149879b;

        /* JADX INFO: renamed from: c */
        public int f149880c;

        /* JADX INFO: renamed from: d */
        public byte[] f149881d = new byte[128];

        /* JADX INFO: renamed from: a */
        public final void m133900a(byte[] bArr, int i3, int i4) {
            if (this.f149878a) {
                int i5 = i4 - i3;
                byte[] bArr2 = this.f149881d;
                int length = bArr2.length;
                int i6 = this.f149879b + i5;
                if (length < i6) {
                    this.f149881d = Arrays.copyOf(bArr2, i6 * 2);
                }
                System.arraycopy(bArr, i3, this.f149881d, this.f149879b, i5);
                this.f149879b += i5;
            }
        }
    }

    ab0(@Nullable t12 t12Var) {
        this.f149863c = t12Var;
        if (t12Var != null) {
            this.f149865e = new cz0(178);
            this.f149864d = new ca1();
        } else {
            this.f149865e = null;
            this.f149864d = null;
        }
        this.f149872l = C16907C.TIME_UNSET;
        this.f149874n = C16907C.TIME_UNSET;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133892a() {
        dz0.m135617a(this.f149866f);
        C21257a c21257a = this.f149867g;
        c21257a.f149878a = false;
        c21257a.f149879b = 0;
        c21257a.f149880c = 0;
        cz0 cz0Var = this.f149865e;
        if (cz0Var != null) {
            cz0Var.m135168b();
        }
        this.f149868h = 0L;
        this.f149869i = false;
        this.f149872l = C16907C.TIME_UNSET;
        this.f149874n = C16907C.TIME_UNSET;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133893a(int i3, long j3) {
        this.f149872l = j3;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0125  */
    /* JADX WARN: Code duplicated, block: B:57:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0163  */
    /* JADX WARN: Code duplicated, block: B:59:0x0168  */
    /* JADX WARN: Code duplicated, block: B:62:0x0171  */
    /* JADX WARN: Code duplicated, block: B:65:0x0193  */
    /* JADX WARN: Code duplicated, block: B:67:0x019f  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:83:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:95:0x0203  */
    /* JADX WARN: Code duplicated, block: B:96:0x0207  */
    /* JADX WARN: Code duplicated, block: B:99:0x0214  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133894a(ca1 ca1Var) {
        cz0 cz0Var;
        int i3;
        long j3;
        boolean z2;
        long j4;
        long j5;
        int i4;
        float f3;
        long j6;
        float f4;
        int i5;
        int i6 = 4;
        if (this.f149862b == null) {
            throw new IllegalStateException();
        }
        int iM134763d = ca1Var.m134763d();
        int iM134765e = ca1Var.m134765e();
        byte[] bArrM134762c = ca1Var.m134762c();
        this.f149868h += (long) ca1Var.m134753a();
        this.f149862b.mo136064a(ca1Var.m134753a(), ca1Var);
        while (true) {
            int iM135615a = dz0.m135615a(bArrM134762c, iM134763d, iM134765e, this.f149866f);
            if (iM135615a == iM134765e) {
                break;
            }
            int i7 = iM135615a + 3;
            int i8 = ca1Var.m134762c()[i7] & 255;
            int i9 = iM135615a - iM134763d;
            if (this.f149870j) {
                i7 = i7;
            } else {
                if (i9 > 0) {
                    this.f149867g.m133900a(bArrM134762c, iM134763d, iM135615a);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                C21257a c21257a = this.f149867g;
                if (c21257a.f149878a) {
                    int i11 = c21257a.f149879b - i10;
                    c21257a.f149879b = i11;
                    if (c21257a.f149880c == 0 && i8 == 181) {
                        c21257a.f149880c = i11;
                        i7 = i7;
                    } else {
                        c21257a.f149878a = false;
                        String str = this.f149861a;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf(c21257a.f149881d, c21257a.f149879b);
                        int i12 = bArrCopyOf[i6] & 255;
                        byte b3 = bArrCopyOf[5];
                        int i13 = ((b3 & 255) >> i6) | (i12 << i6);
                        int i14 = ((b3 & Ascii.f52489SI) << 8) | (bArrCopyOf[6] & 255);
                        int i15 = (bArrCopyOf[7] & 240) >> i6;
                        if (i15 != 2) {
                            if (i15 == 3) {
                                f4 = i14 * 16;
                                i5 = i13 * 9;
                            } else if (i15 != i6) {
                                f3 = 1.0f;
                            } else {
                                f4 = i14 * 121;
                                i5 = i13 * 100;
                            }
                            f3 = f4 / i5;
                        } else {
                            f3 = (i14 * 4) / (i13 * 3);
                        }
                        k80 k80VarM138026a = new k80.C21912a().m138031b(str).m138037e(MimeTypes.VIDEO_MPEG2).m138047o(i13).m138038f(i14).m138029b(f3).m138024a(Collections.singletonList(bArrCopyOf)).m138026a();
                        int i16 = (bArrCopyOf[7] & Ascii.f52489SI) - 1;
                        if (i16 >= 0) {
                            double[] dArr = f149860q;
                            if (i16 < 8) {
                                double d3 = dArr[i16];
                                byte b4 = bArrCopyOf[c21257a.f149880c + 9];
                                int i17 = (b4 & 96) >> 5;
                                int i18 = b4 & Ascii.f52492US;
                                if (i17 != i18) {
                                    d3 *= (((double) i17) + 1.0d) / ((double) (i18 + 1));
                                }
                                j6 = (long) (1000000.0d / d3);
                            } else {
                                i7 = i7;
                                j6 = 0;
                            }
                        } else {
                            i7 = i7;
                            j6 = 0;
                        }
                        Pair pairCreate = Pair.create(k80VarM138026a, Long.valueOf(j6));
                        this.f149862b.mo136066a((k80) pairCreate.first);
                        this.f149871k = ((Long) pairCreate.second).longValue();
                        this.f149870j = true;
                    }
                } else {
                    i7 = i7;
                    if (i8 == 179) {
                        c21257a.f149878a = true;
                    }
                }
                c21257a.m133900a(C21257a.f149877e, 0, 3);
                cz0Var = this.f149865e;
                if (cz0Var == null) {
                    if (i9 > 0) {
                        cz0Var.m135165a(bArrM134762c, iM134763d, iM135615a);
                        i4 = 0;
                    } else {
                        i4 = -i9;
                    }
                    if (this.f149865e.m135167a(i4)) {
                        cz0 cz0Var2 = this.f149865e;
                        int iM135614a = dz0.m135614a(cz0Var2.f151224e, cz0Var2.f151223d);
                        ca1 ca1Var2 = this.f149864d;
                        int i19 = u12.f159069a;
                        ca1Var2.m134756a(iM135614a, this.f149865e.f151223d);
                        this.f149863c.m140929a(this.f149874n, this.f149864d);
                    }
                    if (i8 == 178) {
                        if (ca1Var.m134762c()[iM135615a + 2] == 1) {
                            this.f149865e.m135169b(i8);
                        }
                    }
                }
                if (i8 != 0 || i8 == 179) {
                    i3 = iM134765e - iM135615a;
                    if (this.f149876p && this.f149870j) {
                        j5 = this.f149874n;
                        if (j5 != C16907C.TIME_UNSET) {
                            this.f149862b.mo136065a(j5, this.f149875o ? 1 : 0, ((int) (this.f149868h - this.f149873m)) - i3, i3, null);
                        }
                    }
                    if (this.f149869i || this.f149876p) {
                        this.f149873m = this.f149868h - ((long) i3);
                        j3 = this.f149872l;
                        if (j3 == C16907C.TIME_UNSET) {
                            j4 = this.f149874n;
                            if (j4 != C16907C.TIME_UNSET) {
                                j3 = j4 + this.f149871k;
                            } else {
                                j3 = -9223372036854775807L;
                            }
                        }
                        this.f149874n = j3;
                        z2 = false;
                        this.f149875o = false;
                        this.f149872l = C16907C.TIME_UNSET;
                        this.f149869i = true;
                    } else {
                        z2 = false;
                    }
                    if (i8 == 0) {
                        z2 = true;
                    }
                    this.f149876p = z2;
                } else if (i8 == 184) {
                    this.f149875o = true;
                }
                iM134763d = i7;
                i6 = 4;
            }
            cz0Var = this.f149865e;
            if (cz0Var == null) {
                if (i9 > 0) {
                    cz0Var.m135165a(bArrM134762c, iM134763d, iM135615a);
                    i4 = 0;
                } else {
                    i4 = -i9;
                }
                if (this.f149865e.m135167a(i4)) {
                    cz0 cz0Var3 = this.f149865e;
                    int iM135614a2 = dz0.m135614a(cz0Var3.f151224e, cz0Var3.f151223d);
                    ca1 ca1Var3 = this.f149864d;
                    int i110 = u12.f159069a;
                    ca1Var3.m134756a(iM135614a2, this.f149865e.f151223d);
                    this.f149863c.m140929a(this.f149874n, this.f149864d);
                }
                if (i8 == 178) {
                    if (ca1Var.m134762c()[iM135615a + 2] == 1) {
                        this.f149865e.m135169b(i8);
                    }
                }
            }
            if (i8 != 0) {
                i3 = iM134765e - iM135615a;
                if (this.f149876p) {
                    j5 = this.f149874n;
                    if (j5 != C16907C.TIME_UNSET) {
                        this.f149862b.mo136065a(j5, this.f149875o ? 1 : 0, ((int) (this.f149868h - this.f149873m)) - i3, i3, null);
                    }
                }
                if (this.f149869i) {
                    this.f149873m = this.f149868h - ((long) i3);
                    j3 = this.f149872l;
                    if (j3 == C16907C.TIME_UNSET) {
                        j4 = this.f149874n;
                        if (j4 != C16907C.TIME_UNSET) {
                            j3 = j4 + this.f149871k;
                        } else {
                            j3 = -9223372036854775807L;
                        }
                    }
                    this.f149874n = j3;
                    z2 = false;
                    this.f149875o = false;
                    this.f149872l = C16907C.TIME_UNSET;
                    this.f149869i = true;
                } else {
                    this.f149873m = this.f149868h - ((long) i3);
                    j3 = this.f149872l;
                    if (j3 == C16907C.TIME_UNSET) {
                        j4 = this.f149874n;
                        if (j4 != C16907C.TIME_UNSET) {
                            j3 = j4 + this.f149871k;
                        } else {
                            j3 = -9223372036854775807L;
                        }
                    }
                    this.f149874n = j3;
                    z2 = false;
                    this.f149875o = false;
                    this.f149872l = C16907C.TIME_UNSET;
                    this.f149869i = true;
                }
                if (i8 == 0) {
                    z2 = true;
                }
                this.f149876p = z2;
            } else {
                i3 = iM134765e - iM135615a;
                if (this.f149876p) {
                    j5 = this.f149874n;
                    if (j5 != C16907C.TIME_UNSET) {
                        this.f149862b.mo136065a(j5, this.f149875o ? 1 : 0, ((int) (this.f149868h - this.f149873m)) - i3, i3, null);
                    }
                }
                if (this.f149869i) {
                    this.f149873m = this.f149868h - ((long) i3);
                    j3 = this.f149872l;
                    if (j3 == C16907C.TIME_UNSET) {
                        j4 = this.f149874n;
                        if (j4 != C16907C.TIME_UNSET) {
                            j3 = j4 + this.f149871k;
                        } else {
                            j3 = -9223372036854775807L;
                        }
                    }
                    this.f149874n = j3;
                    z2 = false;
                    this.f149875o = false;
                    this.f149872l = C16907C.TIME_UNSET;
                    this.f149869i = true;
                } else {
                    this.f149873m = this.f149868h - ((long) i3);
                    j3 = this.f149872l;
                    if (j3 == C16907C.TIME_UNSET) {
                        j4 = this.f149874n;
                        if (j4 != C16907C.TIME_UNSET) {
                            j3 = j4 + this.f149871k;
                        } else {
                            j3 = -9223372036854775807L;
                        }
                    }
                    this.f149874n = j3;
                    z2 = false;
                    this.f149875o = false;
                    this.f149872l = C16907C.TIME_UNSET;
                    this.f149869i = true;
                }
                if (i8 == 0) {
                    z2 = true;
                }
                this.f149876p = z2;
            }
            iM134763d = i7;
            i6 = 4;
        }
        if (!this.f149870j) {
            this.f149867g.m133900a(bArrM134762c, iM134763d, iM134765e);
        }
        cz0 cz0Var4 = this.f149865e;
        if (cz0Var4 != null) {
            cz0Var4.m135165a(bArrM134762c, iM134763d, iM134765e);
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133895a(i40 i40Var, g02.C21638d c21638d) {
        c21638d.m136512a();
        this.f149861a = c21638d.m136513b();
        this.f149862b = i40Var.mo135627a(c21638d.m136514c(), 2);
        t12 t12Var = this.f149863c;
        if (t12Var != null) {
            t12Var.m140930a(i40Var, c21638d);
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: b */
    public final void mo133896b() {
    }
}
