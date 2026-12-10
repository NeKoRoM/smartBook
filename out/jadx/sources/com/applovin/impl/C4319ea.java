package com.applovin.impl;

import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.applovin.impl.ea */
/* JADX INFO: loaded from: classes11.dex */
public final class C4319ea implements InterfaceC4823p7 {

    /* JADX INFO: renamed from: q */
    private static final double[] f54191q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a */
    private String f54192a;

    /* JADX INFO: renamed from: b */
    private InterfaceC4883qo f54193b;

    /* JADX INFO: renamed from: c */
    private final C5214vp f54194c;

    /* JADX INFO: renamed from: d */
    private final C4177ah f54195d;

    /* JADX INFO: renamed from: e */
    private final C5278xf f54196e;

    /* JADX INFO: renamed from: f */
    private final boolean[] f54197f;

    /* JADX INFO: renamed from: g */
    private final a f54198g;

    /* JADX INFO: renamed from: h */
    private long f54199h;

    /* JADX INFO: renamed from: i */
    private boolean f54200i;

    /* JADX INFO: renamed from: j */
    private boolean f54201j;

    /* JADX INFO: renamed from: k */
    private long f54202k;

    /* JADX INFO: renamed from: l */
    private long f54203l;

    /* JADX INFO: renamed from: m */
    private long f54204m;

    /* JADX INFO: renamed from: n */
    private long f54205n;

    /* JADX INFO: renamed from: o */
    private boolean f54206o;

    /* JADX INFO: renamed from: p */
    private boolean f54207p;

    /* JADX INFO: renamed from: com.applovin.impl.ea$a */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class a {

        /* JADX INFO: renamed from: e */
        private static final byte[] f54208e = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        private boolean f54209a;

        /* JADX INFO: renamed from: b */
        public int f54210b;

        /* JADX INFO: renamed from: c */
        public int f54211c;

        /* JADX INFO: renamed from: d */
        public byte[] f54212d;

        public a(int i3) {
            this.f54212d = new byte[i3];
        }

        /* JADX INFO: renamed from: a */
        public void m47573a() {
            this.f54209a = false;
            this.f54210b = 0;
            this.f54211c = 0;
        }

        /* JADX INFO: renamed from: a */
        public void m47574a(byte[] bArr, int i3, int i4) {
            if (this.f54209a) {
                int i5 = i4 - i3;
                byte[] bArr2 = this.f54212d;
                int length = bArr2.length;
                int i6 = this.f54210b + i5;
                if (length < i6) {
                    this.f54212d = Arrays.copyOf(bArr2, i6 * 2);
                }
                System.arraycopy(bArr, i3, this.f54212d, this.f54210b, i5);
                this.f54210b += i5;
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m47575a(int i3, int i4) {
            if (this.f54209a) {
                int i5 = this.f54210b - i4;
                this.f54210b = i5;
                if (this.f54211c != 0 || i3 != 181) {
                    this.f54209a = false;
                    return true;
                }
                this.f54211c = i5;
            } else if (i3 == 179) {
                this.f54209a = true;
            }
            byte[] bArr = f54208e;
            m47574a(bArr, 0, bArr.length);
            return false;
        }
    }

    public C4319ea() {
        this(null);
    }

    C4319ea(C5214vp c5214vp) {
        this.f54194c = c5214vp;
        this.f54197f = new boolean[4];
        this.f54198g = new a(128);
        if (c5214vp != null) {
            this.f54196e = new C5278xf(178, 128);
            this.f54195d = new C4177ah();
        } else {
            this.f54196e = null;
            this.f54195d = null;
        }
        this.f54203l = C16907C.TIME_UNSET;
        this.f54205n = C16907C.TIME_UNSET;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX WARN: Code duplicated, block: B:20:0x0099  */
    /* JADX INFO: renamed from: a */
    private static Pair m47572a(a aVar, String str) {
        float f3;
        int i3;
        float f4;
        int i4;
        long j3;
        double[] dArr;
        double d3;
        int i5;
        int i6;
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f54212d, aVar.f54210b);
        int i7 = bArrCopyOf[4] & 255;
        byte b3 = bArrCopyOf[5];
        int i8 = (i7 << 4) | ((b3 & 255) >> 4);
        int i9 = ((b3 & Ascii.f52489SI) << 8) | (bArrCopyOf[6] & 255);
        int i10 = (bArrCopyOf[7] & 240) >> 4;
        if (i10 == 2) {
            f3 = i9 * 4;
            i3 = i8 * 3;
        } else {
            if (i10 != 3) {
                if (i10 != 4) {
                    f4 = 1.0f;
                } else {
                    f3 = i9 * 121;
                    i3 = i8 * 100;
                }
                C4318e9 c4318e9M47549a = new C4318e9.b().m47554c(str).m47560f(MimeTypes.VIDEO_MPEG2).m47571q(i8).m47561g(i9).m47550b(f4).m47547a(Collections.singletonList(bArrCopyOf)).m47549a();
                i4 = (bArrCopyOf[7] & Ascii.f52489SI) - 1;
                if (i4 >= 0) {
                    dArr = f54191q;
                    if (i4 < dArr.length) {
                        d3 = dArr[i4];
                        byte b4 = bArrCopyOf[aVar.f54211c + 9];
                        i5 = (b4 & 96) >> 5;
                        i6 = b4 & Ascii.f52492US;
                        if (i5 != i6) {
                            d3 *= (((double) i5) + 1.0d) / ((double) (i6 + 1));
                        }
                        j3 = (long) (1000000.0d / d3);
                    } else {
                        j3 = 0;
                    }
                } else {
                    j3 = 0;
                }
                return Pair.create(c4318e9M47549a, Long.valueOf(j3));
            }
            f3 = i9 * 16;
            i3 = i8 * 9;
        }
        f4 = f3 / i3;
        C4318e9 c4318e9M47549a2 = new C4318e9.b().m47554c(str).m47560f(MimeTypes.VIDEO_MPEG2).m47571q(i8).m47561g(i9).m47550b(f4).m47547a(Collections.singletonList(bArrCopyOf)).m47549a();
        i4 = (bArrCopyOf[7] & Ascii.f52489SI) - 1;
        if (i4 >= 0) {
            dArr = f54191q;
            if (i4 < dArr.length) {
                d3 = dArr[i4];
                byte b5 = bArrCopyOf[aVar.f54211c + 9];
                i5 = (b5 & 96) >> 5;
                i6 = b5 & Ascii.f52492US;
                if (i5 != i6) {
                    d3 *= (((double) i5) + 1.0d) / ((double) (i6 + 1));
                }
                j3 = (long) (1000000.0d / d3);
            } else {
                j3 = 0;
            }
        } else {
            j3 = 0;
        }
        return Pair.create(c4318e9M47549a2, Long.valueOf(j3));
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45850a() {
        AbstractC5315yf.m54160a(this.f54197f);
        this.f54198g.m47573a();
        C5278xf c5278xf = this.f54196e;
        if (c5278xf != null) {
            c5278xf.m53846b();
        }
        this.f54199h = 0L;
        this.f54200i = false;
        this.f54203l = C16907C.TIME_UNSET;
        this.f54205n = C16907C.TIME_UNSET;
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45851a(long j3, int i3) {
        this.f54203l = j3;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0112  */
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
    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45852a(C4177ah c4177ah) {
        int i3;
        AbstractC4198b1.m46368b(this.f54193b);
        int iM46088d = c4177ah.m46088d();
        int iM46090e = c4177ah.m46090e();
        byte[] bArrM46087c = c4177ah.m46087c();
        this.f54199h += (long) c4177ah.m46076a();
        this.f54193b.mo46618a(c4177ah, c4177ah.m46076a());
        while (true) {
            int iM54157a = AbstractC5315yf.m54157a(bArrM46087c, iM46088d, iM46090e, this.f54197f);
            if (iM54157a == iM46090e) {
                break;
            }
            int i4 = iM54157a + 3;
            int i5 = c4177ah.m46087c()[i4] & 255;
            int i6 = iM54157a - iM46088d;
            if (!this.f54201j) {
                if (i6 > 0) {
                    this.f54198g.m47574a(bArrM46087c, iM46088d, iM54157a);
                }
                if (this.f54198g.m47575a(i5, i6 < 0 ? -i6 : 0)) {
                    Pair pairM47572a = m47572a(this.f54198g, (String) AbstractC4198b1.m46363a((Object) this.f54192a));
                    this.f54193b.mo46621a((C4318e9) pairM47572a.first);
                    this.f54202k = ((Long) pairM47572a.second).longValue();
                    this.f54201j = true;
                }
            }
            C5278xf c5278xf = this.f54196e;
            if (c5278xf != null) {
                if (i6 > 0) {
                    c5278xf.m53843a(bArrM46087c, iM46088d, iM54157a);
                    i3 = 0;
                } else {
                    i3 = -i6;
                }
                if (this.f54196e.m53845a(i3)) {
                    C5278xf c5278xf2 = this.f54196e;
                    ((C4177ah) AbstractC5288xp.m53932a(this.f54195d)).m46082a(this.f54196e.f60434d, AbstractC5315yf.m54164c(c5278xf2.f60434d, c5278xf2.f60435e));
                    ((C5214vp) AbstractC5288xp.m53932a(this.f54194c)).m53225a(this.f54205n, this.f54195d);
                }
                if (i5 == 178 && c4177ah.m46087c()[iM54157a + 2] == 1) {
                    this.f54196e.m53847b(i5);
                }
            }
            if (i5 == 0 || i5 == 179) {
                int i7 = iM46090e - iM54157a;
                if (this.f54207p && this.f54201j) {
                    long j3 = this.f54205n;
                    if (j3 != C16907C.TIME_UNSET) {
                        this.f54193b.mo46617a(j3, this.f54206o ? 1 : 0, ((int) (this.f54199h - this.f54204m)) - i7, i7, null);
                    }
                }
                if (!this.f54200i || this.f54207p) {
                    this.f54204m = this.f54199h - ((long) i7);
                    long j4 = this.f54203l;
                    if (j4 == C16907C.TIME_UNSET) {
                        long j5 = this.f54205n;
                        j4 = j5 != C16907C.TIME_UNSET ? j5 + this.f54202k : -9223372036854775807L;
                    }
                    this.f54205n = j4;
                    this.f54206o = false;
                    this.f54203l = C16907C.TIME_UNSET;
                    this.f54200i = true;
                }
                this.f54207p = i5 == 0;
            } else if (i5 == 184) {
                this.f54206o = true;
            }
            iM46088d = i4;
        }
        if (!this.f54201j) {
            this.f54198g.m47574a(bArrM46087c, iM46088d, iM46090e);
        }
        C5278xf c5278xf3 = this.f54196e;
        if (c5278xf3 != null) {
            c5278xf3.m53843a(bArrM46087c, iM46088d, iM46090e);
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45853a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        dVar.m47383a();
        this.f54192a = dVar.m47384b();
        this.f54193b = interfaceC4575l8.mo46151a(dVar.m47385c(), 2);
        C5214vp c5214vp = this.f54194c;
        if (c5214vp != null) {
            c5214vp.m53226a(interfaceC4575l8, dVar);
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: b */
    public void mo45854b() {
    }
}
