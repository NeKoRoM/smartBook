package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.applovin.impl.fa */
/* JADX INFO: loaded from: classes11.dex */
public final class C4356fa implements InterfaceC4823p7 {

    /* JADX INFO: renamed from: l */
    private static final float[] f54391l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a */
    private final C5214vp f54392a;

    /* JADX INFO: renamed from: b */
    private final C4177ah f54393b;

    /* JADX INFO: renamed from: e */
    private final C5278xf f54396e;

    /* JADX INFO: renamed from: f */
    private b f54397f;

    /* JADX INFO: renamed from: g */
    private long f54398g;

    /* JADX INFO: renamed from: h */
    private String f54399h;

    /* JADX INFO: renamed from: i */
    private InterfaceC4883qo f54400i;

    /* JADX INFO: renamed from: j */
    private boolean f54401j;

    /* JADX INFO: renamed from: c */
    private final boolean[] f54394c = new boolean[4];

    /* JADX INFO: renamed from: d */
    private final a f54395d = new a(128);

    /* JADX INFO: renamed from: k */
    private long f54402k = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: com.applovin.impl.fa$a */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class a {

        /* JADX INFO: renamed from: f */
        private static final byte[] f54403f = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        private boolean f54404a;

        /* JADX INFO: renamed from: b */
        private int f54405b;

        /* JADX INFO: renamed from: c */
        public int f54406c;

        /* JADX INFO: renamed from: d */
        public int f54407d;

        /* JADX INFO: renamed from: e */
        public byte[] f54408e;

        public a(int i3) {
            this.f54408e = new byte[i3];
        }

        /* JADX INFO: renamed from: a */
        public void m47795a() {
            this.f54404a = false;
            this.f54406c = 0;
            this.f54405b = 0;
        }

        /* JADX INFO: renamed from: a */
        public void m47796a(byte[] bArr, int i3, int i4) {
            if (this.f54404a) {
                int i5 = i4 - i3;
                byte[] bArr2 = this.f54408e;
                int length = bArr2.length;
                int i6 = this.f54406c + i5;
                if (length < i6) {
                    this.f54408e = Arrays.copyOf(bArr2, i6 * 2);
                }
                System.arraycopy(bArr, i3, this.f54408e, this.f54406c, i5);
                this.f54406c += i5;
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m47797a(int i3, int i4) {
            int i5 = this.f54405b;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            if (i5 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i3 == 179 || i3 == 181) {
                                this.f54406c -= i4;
                                this.f54404a = false;
                                return true;
                            }
                        } else if ((i3 & PsExtractor.VIDEO_STREAM_MASK) != 32) {
                            AbstractC4791oc.m50452d("H263Reader", "Unexpected start code value");
                            m47795a();
                        } else {
                            this.f54407d = this.f54406c;
                            this.f54405b = 4;
                        }
                    } else if (i3 > 31) {
                        AbstractC4791oc.m50452d("H263Reader", "Unexpected start code value");
                        m47795a();
                    } else {
                        this.f54405b = 3;
                    }
                } else if (i3 != 181) {
                    AbstractC4791oc.m50452d("H263Reader", "Unexpected start code value");
                    m47795a();
                } else {
                    this.f54405b = 2;
                }
            } else if (i3 == 176) {
                this.f54405b = 1;
                this.f54404a = true;
            }
            byte[] bArr = f54403f;
            m47796a(bArr, 0, bArr.length);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.fa$b */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final InterfaceC4883qo f54409a;

        /* JADX INFO: renamed from: b */
        private boolean f54410b;

        /* JADX INFO: renamed from: c */
        private boolean f54411c;

        /* JADX INFO: renamed from: d */
        private boolean f54412d;

        /* JADX INFO: renamed from: e */
        private int f54413e;

        /* JADX INFO: renamed from: f */
        private int f54414f;

        /* JADX INFO: renamed from: g */
        private long f54415g;

        /* JADX INFO: renamed from: h */
        private long f54416h;

        public b(InterfaceC4883qo interfaceC4883qo) {
            this.f54409a = interfaceC4883qo;
        }

        /* JADX INFO: renamed from: a */
        public void m47798a() {
            this.f54410b = false;
            this.f54411c = false;
            this.f54412d = false;
            this.f54413e = -1;
        }

        /* JADX INFO: renamed from: a */
        public void m47799a(int i3, long j3) {
            this.f54413e = i3;
            this.f54412d = false;
            this.f54410b = i3 == 182 || i3 == 179;
            this.f54411c = i3 == 182;
            this.f54414f = 0;
            this.f54416h = j3;
        }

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
        /* JADX INFO: renamed from: a */
        public void m47800a(long j3, int i3, boolean z2) {
            if (this.f54413e == 182 && z2 && this.f54410b) {
                long j4 = this.f54416h;
                if (j4 != C16907C.TIME_UNSET) {
                    this.f54409a.mo46617a(j4, this.f54412d ? 1 : 0, (int) (j3 - this.f54415g), i3, null);
                }
            }
            if (this.f54413e != 179) {
                this.f54415g = j3;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m47801a(byte[] bArr, int i3, int i4) {
            if (this.f54411c) {
                int i5 = this.f54414f;
                int i6 = (i3 + 1) - i5;
                if (i6 >= i4) {
                    this.f54414f = i5 + (i4 - i3);
                } else {
                    this.f54412d = ((bArr[i6] & 192) >> 6) == 0;
                    this.f54411c = false;
                }
            }
        }
    }

    C4356fa(C5214vp c5214vp) {
        this.f54392a = c5214vp;
        if (c5214vp != null) {
            this.f54396e = new C5278xf(178, 128);
            this.f54393b = new C4177ah();
        } else {
            this.f54396e = null;
            this.f54393b = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static C4318e9 m47794a(a aVar, int i3, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f54408e, aVar.f54406c);
        C5353zg c5353zg = new C5353zg(bArrCopyOf);
        c5353zg.m54484e(i3);
        c5353zg.m54484e(4);
        c5353zg.m54486g();
        c5353zg.m54482d(8);
        if (c5353zg.m54485f()) {
            c5353zg.m54482d(4);
            c5353zg.m54482d(3);
        }
        int iM54469a = c5353zg.m54469a(4);
        float f3 = 1.0f;
        if (iM54469a == 15) {
            int iM54469a2 = c5353zg.m54469a(8);
            int iM54469a3 = c5353zg.m54469a(8);
            if (iM54469a3 == 0) {
                AbstractC4791oc.m50452d("H263Reader", "Invalid aspect ratio");
            } else {
                f3 = iM54469a2 / iM54469a3;
            }
        } else {
            float[] fArr = f54391l;
            if (iM54469a < fArr.length) {
                f3 = fArr[iM54469a];
            } else {
                AbstractC4791oc.m50452d("H263Reader", "Invalid aspect ratio");
            }
        }
        if (c5353zg.m54485f()) {
            c5353zg.m54482d(2);
            c5353zg.m54482d(1);
            if (c5353zg.m54485f()) {
                c5353zg.m54482d(15);
                c5353zg.m54486g();
                c5353zg.m54482d(15);
                c5353zg.m54486g();
                c5353zg.m54482d(15);
                c5353zg.m54486g();
                c5353zg.m54482d(3);
                c5353zg.m54482d(11);
                c5353zg.m54486g();
                c5353zg.m54482d(15);
                c5353zg.m54486g();
            }
        }
        if (c5353zg.m54469a(2) != 0) {
            AbstractC4791oc.m50452d("H263Reader", "Unhandled video object layer shape");
        }
        c5353zg.m54486g();
        int iM54469a4 = c5353zg.m54469a(16);
        c5353zg.m54486g();
        if (c5353zg.m54485f()) {
            if (iM54469a4 == 0) {
                AbstractC4791oc.m50452d("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i4 = 0;
                for (int i5 = iM54469a4 - 1; i5 > 0; i5 >>= 1) {
                    i4++;
                }
                c5353zg.m54482d(i4);
            }
        }
        c5353zg.m54486g();
        int iM54469a5 = c5353zg.m54469a(13);
        c5353zg.m54486g();
        int iM54469a6 = c5353zg.m54469a(13);
        c5353zg.m54486g();
        c5353zg.m54486g();
        return new C4318e9.b().m47554c(str).m47560f(MimeTypes.VIDEO_MP4V).m47571q(iM54469a5).m47561g(iM54469a6).m47550b(f3).m47547a(Collections.singletonList(bArrCopyOf)).m47549a();
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45850a() {
        AbstractC5315yf.m54160a(this.f54394c);
        this.f54395d.m47795a();
        b bVar = this.f54397f;
        if (bVar != null) {
            bVar.m47798a();
        }
        C5278xf c5278xf = this.f54396e;
        if (c5278xf != null) {
            c5278xf.m53846b();
        }
        this.f54398g = 0L;
        this.f54402k = C16907C.TIME_UNSET;
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45851a(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f54402k = j3;
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45852a(C4177ah c4177ah) {
        AbstractC4198b1.m46368b(this.f54397f);
        AbstractC4198b1.m46368b(this.f54400i);
        int iM46088d = c4177ah.m46088d();
        int iM46090e = c4177ah.m46090e();
        byte[] bArrM46087c = c4177ah.m46087c();
        this.f54398g += (long) c4177ah.m46076a();
        this.f54400i.mo46618a(c4177ah, c4177ah.m46076a());
        while (true) {
            int iM54157a = AbstractC5315yf.m54157a(bArrM46087c, iM46088d, iM46090e, this.f54394c);
            if (iM54157a == iM46090e) {
                break;
            }
            int i3 = iM54157a + 3;
            int i4 = c4177ah.m46087c()[i3] & 255;
            int i5 = iM54157a - iM46088d;
            int i6 = 0;
            if (!this.f54401j) {
                if (i5 > 0) {
                    this.f54395d.m47796a(bArrM46087c, iM46088d, iM54157a);
                }
                if (this.f54395d.m47797a(i4, i5 < 0 ? -i5 : 0)) {
                    InterfaceC4883qo interfaceC4883qo = this.f54400i;
                    a aVar = this.f54395d;
                    interfaceC4883qo.mo46621a(m47794a(aVar, aVar.f54407d, (String) AbstractC4198b1.m46363a((Object) this.f54399h)));
                    this.f54401j = true;
                }
            }
            this.f54397f.m47801a(bArrM46087c, iM46088d, iM54157a);
            C5278xf c5278xf = this.f54396e;
            if (c5278xf != null) {
                if (i5 > 0) {
                    c5278xf.m53843a(bArrM46087c, iM46088d, iM54157a);
                } else {
                    i6 = -i5;
                }
                if (this.f54396e.m53845a(i6)) {
                    C5278xf c5278xf2 = this.f54396e;
                    ((C4177ah) AbstractC5288xp.m53932a(this.f54393b)).m46082a(this.f54396e.f60434d, AbstractC5315yf.m54164c(c5278xf2.f60434d, c5278xf2.f60435e));
                    ((C5214vp) AbstractC5288xp.m53932a(this.f54392a)).m53225a(this.f54402k, this.f54393b);
                }
                if (i4 == 178 && c4177ah.m46087c()[iM54157a + 2] == 1) {
                    this.f54396e.m53847b(i4);
                }
            }
            int i7 = iM46090e - iM54157a;
            this.f54397f.m47800a(this.f54398g - ((long) i7), i7, this.f54401j);
            this.f54397f.m47799a(i4, this.f54402k);
            iM46088d = i3;
        }
        if (!this.f54401j) {
            this.f54395d.m47796a(bArrM46087c, iM46088d, iM46090e);
        }
        this.f54397f.m47801a(bArrM46087c, iM46088d, iM46090e);
        C5278xf c5278xf3 = this.f54396e;
        if (c5278xf3 != null) {
            c5278xf3.m53843a(bArrM46087c, iM46088d, iM46090e);
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45853a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        dVar.m47383a();
        this.f54399h = dVar.m47384b();
        InterfaceC4883qo interfaceC4883qoMo46151a = interfaceC4575l8.mo46151a(dVar.m47385c(), 2);
        this.f54400i = interfaceC4883qoMo46151a;
        this.f54397f = new b(interfaceC4883qoMo46151a);
        C5214vp c5214vp = this.f54392a;
        if (c5214vp != null) {
            c5214vp.m53226a(interfaceC4575l8, dVar);
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: b */
    public void mo45854b() {
    }
}
