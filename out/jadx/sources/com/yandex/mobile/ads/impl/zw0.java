package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.monetization.ads.exo.metadata.Metadata;
import com.monetization.ads.exo.metadata.id3.MlltFrame;
import com.monetization.ads.exo.metadata.id3.TextInformationFrame;
import java.io.EOFException;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public final class zw0 implements g40 {

    /* JADX INFO: renamed from: u */
    private static final le0.InterfaceC21989a f162043u;

    /* JADX INFO: renamed from: a */
    private final int f162044a;

    /* JADX INFO: renamed from: b */
    private final long f162045b;

    /* JADX INFO: renamed from: c */
    private final ca1 f162046c;

    /* JADX INFO: renamed from: d */
    private final ex0.C21573a f162047d;

    /* JADX INFO: renamed from: e */
    private final ha0 f162048e;

    /* JADX INFO: renamed from: f */
    private final me0 f162049f;

    /* JADX INFO: renamed from: g */
    private final f10 f162050g;

    /* JADX INFO: renamed from: h */
    private i40 f162051h;

    /* JADX INFO: renamed from: i */
    private ty1 f162052i;

    /* JADX INFO: renamed from: j */
    private ty1 f162053j;

    /* JADX INFO: renamed from: k */
    private int f162054k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private Metadata f162055l;

    /* JADX INFO: renamed from: m */
    private long f162056m;

    /* JADX INFO: renamed from: n */
    private long f162057n;

    /* JADX INFO: renamed from: o */
    private long f162058o;

    /* JADX INFO: renamed from: p */
    private int f162059p;

    /* JADX INFO: renamed from: q */
    private oq1 f162060q;

    /* JADX INFO: renamed from: r */
    private boolean f162061r;

    /* JADX INFO: renamed from: s */
    private boolean f162062s;

    /* JADX INFO: renamed from: t */
    private long f162063t;

    static {
        new k40() { // from class: com.yandex.mobile.ads.impl.xz2
            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public final g40[] mo134005a() {
                return zw0.m143637b();
            }

            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public /* synthetic */ g40[] mo134006a(Uri uri, Map map) {
                return gm2.m136768a(this, uri, map);
            }
        };
        f162043u = new le0.InterfaceC21989a() { // from class: com.yandex.mobile.ads.impl.yz2
            @Override // com.yandex.mobile.ads.impl.le0.InterfaceC21989a
            /* JADX INFO: renamed from: a */
            public final boolean mo134979a(int i3, int i4, int i5, int i6, int i7) {
                return zw0.m143633a(i3, i4, i5, i6, i7);
            }
        };
    }

    public zw0() {
        this(0);
    }

    public zw0(int i3) {
        this((Object) null);
    }

    public zw0(Object obj) {
        this.f162044a = 0;
        this.f162045b = C16907C.TIME_UNSET;
        this.f162046c = new ca1(10);
        this.f162047d = new ex0.C21573a();
        this.f162048e = new ha0();
        this.f162056m = C16907C.TIME_UNSET;
        this.f162049f = new me0();
        f10 f10Var = new f10();
        this.f162050g = f10Var;
        this.f162053j = f10Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m143633a(int i3, int i4, int i5, int i6, int i7) {
        return (i4 == 67 && i5 == 79 && i6 == 77 && (i7 == 77 || i3 == 2)) || (i4 == 77 && i5 == 76 && i6 == 76 && (i7 == 84 || i3 == 2));
    }

    /* JADX INFO: renamed from: a */
    private boolean m143634a(C21435cx c21435cx) throws IOException {
        oq1 oq1Var = this.f162060q;
        if (oq1Var != null) {
            long jMo135682a = oq1Var.mo135682a();
            if (jMo135682a != -1 && c21435cx.mo135109d() > jMo135682a - 4) {
                return true;
            }
        }
        try {
            return !c21435cx.mo135105b(this.f162046c.m134762c(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m143635a(C21435cx c21435cx, boolean z2) throws IOException {
        int i3;
        int iMo135109d;
        int iM136014a;
        int i4 = z2 ? 32768 : 131072;
        c21435cx.mo135108c();
        if (c21435cx.mo135097a() == 0) {
            Metadata metadataM138850a = this.f162049f.m138850a(c21435cx, (this.f162044a & 8) == 0 ? null : f162043u);
            this.f162055l = metadataM138850a;
            if (metadataM138850a != null) {
                this.f162048e.m136933a(metadataM138850a);
            }
            iMo135109d = (int) c21435cx.mo135109d();
            if (!z2) {
                c21435cx.mo135098a(iMo135109d);
            }
            i3 = 0;
        } else {
            i3 = 0;
            iMo135109d = 0;
        }
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (m143634a(c21435cx)) {
                if (i5 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.f162046c.m134766e(0);
            int iM134770h = this.f162046c.m134770h();
            if ((i3 == 0 || ((-128000) & iM134770h) == (((long) i3) & (-128000))) && (iM136014a = ex0.m136014a(iM134770h)) != -1) {
                i5++;
                if (i5 != 1) {
                    if (i5 == 4) {
                        break;
                    }
                } else {
                    this.f162047d.m136023a(iM134770h);
                    i3 = iM134770h;
                }
                c21435cx.m135100a(false, iM136014a - 4);
            } else {
                int i7 = i6 + 1;
                if (i6 == i4) {
                    if (z2) {
                        return false;
                    }
                    throw ga1.m136630a("Searched too many bytes.", (Exception) null);
                }
                if (z2) {
                    c21435cx.mo135108c();
                    c21435cx.m135100a(false, iMo135109d + i7);
                } else {
                    c21435cx.mo135098a(1);
                }
                i6 = i7;
                i3 = 0;
                i5 = 0;
            }
        }
        if (z2) {
            c21435cx.mo135098a(iMo135109d + i6);
        } else {
            c21435cx.mo135108c();
        }
        this.f162054k = i3;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ g40[] m143637b() {
        return new g40[]{new zw0()};
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:108:0x020a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0210  */
    /* JADX WARN: Code duplicated, block: B:111:0x0213  */
    /* JADX WARN: Code duplicated, block: B:115:0x0283  */
    /* JADX WARN: Code duplicated, block: B:116:0x0285  */
    /* JADX WARN: Code duplicated, block: B:118:0x0299  */
    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    /* JADX WARN: Code duplicated, block: B:120:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    /* JADX WARN: Code duplicated, block: B:147:0x0361  */
    /* JADX WARN: Code duplicated, block: B:149:0x036c  */
    /* JADX WARN: Code duplicated, block: B:150:0x036f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0377  */
    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    /* JADX WARN: Code duplicated, block: B:165:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    /* JADX WARN: Code duplicated, block: B:170:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:51:0x0105  */
    /* JADX WARN: Code duplicated, block: B:57:0x0144  */
    /* JADX WARN: Code duplicated, block: B:59:0x014b  */
    /* JADX WARN: Code duplicated, block: B:63:0x015c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0164  */
    /* JADX WARN: Code duplicated, block: B:71:0x0186 A[LOOP:0: B:58:0x0149->B:71:0x0186, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x0189 A[EDGE_INSN: B:72:0x0189->B:73:0x018a BREAK  A[LOOP:0: B:58:0x0149->B:71:0x0186]] */
    /* JADX WARN: Code duplicated, block: B:75:0x018e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0195  */
    /* JADX WARN: Code duplicated, block: B:78:0x019a  */
    /* JADX WARN: Code duplicated, block: B:80:0x019e  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e0 A[EDGE_INSN: B:94:0x01e0->B:81:0x01a2 BREAK  A[LOOP:2: B:87:0x01bf->B:93:0x01de]] */
    /* JADX WARN: Code duplicated, block: B:96:0x01f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f6 A[DONT_INVERT] */
    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        int i3;
        C21435cx c21435cx;
        long jMo135097a;
        long j3;
        int iMo136067b;
        int i4;
        C21435cx c21435cx2;
        int iM134770h;
        ca1 ca1Var;
        C21435cx c21435cx3;
        ex0.C21573a c21573a;
        int i5;
        int iM134770h2;
        C21435cx c21435cx4;
        oq1 oq1VarM142708a;
        ha0 ha0Var;
        ha0 ha0Var2;
        int i6;
        int i7;
        Metadata metadata;
        long jMo135097a2;
        zv0 zv0VarM143630a;
        boolean z2;
        oq1 c22014lp;
        Metadata metadata2;
        long jM141286a;
        int iM116246c;
        int i8;
        Metadata.Entry entryM116243a;
        TextInformationFrame textInformationFrame;
        long jMo133865c;
        long jMo135682a;
        Metadata metadata3;
        int iM116246c2;
        int i9;
        Metadata.Entry entryM116243a2;
        int iM116246c3;
        int i10;
        long jM141286a2;
        Metadata.Entry entryM116243a3;
        TextInformationFrame textInformationFrame2;
        if (this.f162052i == null) {
            throw new IllegalStateException();
        }
        int i11 = u12.f159069a;
        int i12 = 0;
        if (this.f162054k == 0) {
            try {
                m143635a((C21435cx) h40Var, false);
                if (this.f162060q == null) {
                    ca1Var = new ca1(this.f162047d.f152192c);
                    c21435cx3 = (C21435cx) h40Var;
                    c21435cx3.mo135105b(ca1Var.m134762c(), 0, this.f162047d.f152192c, false);
                    c21573a = this.f162047d;
                    if ((c21573a.f152190a & 1) != 0) {
                        if (c21573a.f152194e != 1) {
                            i5 = 36;
                        } else {
                            i5 = 21;
                        }
                    } else if (c21573a.f152194e != 1) {
                        i5 = 21;
                    } else {
                        i5 = 13;
                    }
                    if (ca1Var.m134765e() >= i5 + 4) {
                        ca1Var.m134766e(i5);
                        iM134770h2 = ca1Var.m134770h();
                        if (iM134770h2 != 1483304551 && iM134770h2 != 1231971951) {
                            if (ca1Var.m134765e() >= 40) {
                                ca1Var.m134766e(36);
                                if (ca1Var.m134770h() == 1447187017) {
                                    iM134770h2 = 1447187017;
                                } else {
                                    iM134770h2 = 0;
                                }
                            } else {
                                iM134770h2 = 0;
                            }
                        }
                    } else if (ca1Var.m134765e() >= 40) {
                        ca1Var.m134766e(36);
                        if (ca1Var.m134770h() == 1447187017) {
                            iM134770h2 = 1447187017;
                        } else {
                            iM134770h2 = 0;
                        }
                    } else {
                        iM134770h2 = 0;
                    }
                    if (iM134770h2 != 1483304551 || iM134770h2 == 1231971951) {
                        c21435cx4 = c21435cx3;
                        oq1VarM142708a = xc2.m142708a(c21435cx4.mo135102b(), c21435cx4.mo135097a(), this.f162047d, ca1Var);
                        if (oq1VarM142708a != null) {
                            ha0Var = this.f162048e;
                            if (ha0Var.f153124a != -1 || ha0Var.f153125b == -1) {
                                c21435cx4.mo135108c();
                                c21435cx4.m135100a(false, i5 + 141);
                                c21435cx4.mo135105b(this.f162046c.m134762c(), 0, 3, false);
                                this.f162046c.m134766e(0);
                                ha0Var2 = this.f162048e;
                                int iM134785w = this.f162046c.m134785w();
                                ha0Var2.getClass();
                                i6 = iM134785w >> 12;
                                i7 = iM134785w & 4095;
                                if (i6 <= 0 || i7 > 0) {
                                    ha0Var2.f153124a = i6;
                                    ha0Var2.f153125b = i7;
                                }
                            }
                        }
                        c21435cx4.mo135098a(this.f162047d.f152192c);
                        if (oq1VarM142708a != null && !oq1VarM142708a.mo133864b() && iM134770h2 == 1231971951) {
                            c21435cx4.mo135105b(this.f162046c.m134762c(), 0, 4, false);
                            this.f162046c.m134766e(0);
                            this.f162047d.m136023a(this.f162046c.m134770h());
                            oq1VarM142708a = new C22014lp(c21435cx4.mo135102b(), c21435cx4.mo135097a(), this.f162047d, false);
                        }
                    } else if (iM134770h2 == 1447187017) {
                        c21435cx4 = c21435cx3;
                        oq1VarM142708a = e32.m135681a(c21435cx3.mo135102b(), c21435cx3.mo135097a(), this.f162047d, ca1Var);
                        c21435cx4.mo135098a(this.f162047d.f152192c);
                    } else {
                        c21435cx4 = c21435cx3;
                        c21435cx4.mo135108c();
                        oq1VarM142708a = null;
                    }
                    metadata = this.f162055l;
                    jMo135097a2 = c21435cx4.mo135097a();
                    if (metadata != null) {
                        zv0VarM143630a = null;
                        break;
                    }
                    iM116246c2 = metadata.m116246c();
                    i9 = 0;
                    while (true) {
                        if (i9 < iM116246c2) {
                            zv0VarM143630a = null;
                            break;
                        }
                        entryM116243a2 = metadata.m116243a(i9);
                        if (entryM116243a2 instanceof MlltFrame) {
                            MlltFrame mlltFrame = (MlltFrame) entryM116243a2;
                            iM116246c3 = metadata.m116246c();
                            i10 = 0;
                            while (true) {
                                if (i10 < iM116246c3) {
                                    jM141286a2 = C16907C.TIME_UNSET;
                                    break;
                                }
                                entryM116243a3 = metadata.m116243a(i10);
                                if (entryM116243a3 instanceof TextInformationFrame) {
                                    textInformationFrame2 = (TextInformationFrame) entryM116243a3;
                                    if (textInformationFrame2.f127545b.equals("TLEN")) {
                                        jM141286a2 = u12.m141286a(Long.parseLong(textInformationFrame2.f127557d));
                                        break;
                                    }
                                }
                                i10++;
                            }
                            zv0VarM143630a = zv0.m143630a(jMo135097a2, mlltFrame, jM141286a2);
                            break;
                        }
                        i9++;
                    }
                    if (this.f162061r) {
                        c22014lp = new oq1.C22205a();
                    } else {
                        if ((this.f162044a & 4) != 0) {
                            if (zv0VarM143630a != null) {
                                jM141286a = zv0VarM143630a.mo133865c();
                            } else {
                                if (oq1VarM142708a != null) {
                                    metadata2 = this.f162055l;
                                    if (metadata2 != null) {
                                        jM141286a = C16907C.TIME_UNSET;
                                        break;
                                    }
                                    iM116246c = metadata2.m116246c();
                                    i8 = 0;
                                    while (true) {
                                        if (i8 < iM116246c) {
                                            jM141286a = C16907C.TIME_UNSET;
                                            break;
                                        }
                                        entryM116243a = metadata2.m116243a(i8);
                                        if (entryM116243a instanceof TextInformationFrame) {
                                            textInformationFrame = (TextInformationFrame) entryM116243a;
                                            if (textInformationFrame.f127545b.equals("TLEN")) {
                                                jM141286a = u12.m141286a(Long.parseLong(textInformationFrame.f127557d));
                                                break;
                                            }
                                        }
                                        i8++;
                                    }
                                } else {
                                    jMo133865c = oq1VarM142708a.mo133865c();
                                    jMo135682a = oq1VarM142708a.mo135682a();
                                }
                                oq1VarM142708a = new og0(jMo133865c, c21435cx4.mo135097a(), jMo135682a);
                            }
                            jMo133865c = jM141286a;
                            jMo135682a = -1;
                            oq1VarM142708a = new og0(jMo133865c, c21435cx4.mo135097a(), jMo135682a);
                        } else if (zv0VarM143630a != null) {
                            oq1VarM142708a = zv0VarM143630a;
                        } else if (oq1VarM142708a == null) {
                            oq1VarM142708a = null;
                        }
                        if (oq1VarM142708a == null && (oq1VarM142708a.mo133864b() || (this.f162044a & 1) == 0)) {
                            c22014lp = oq1VarM142708a;
                        } else {
                            if ((this.f162044a & 2) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c21435cx4.mo135105b(this.f162046c.m134762c(), 0, 4, false);
                            this.f162046c.m134766e(0);
                            this.f162047d.m136023a(this.f162046c.m134770h());
                            c22014lp = new C22014lp(c21435cx4.mo135102b(), c21435cx4.mo135097a(), this.f162047d, z2);
                        }
                    }
                    this.f162060q = c22014lp;
                    this.f162051h.mo135629a(c22014lp);
                    ty1 ty1Var = this.f162053j;
                    k80.C21912a c21912aM138036e = new k80.C21912a().m138037e(this.f162047d.f152191b).m138040h(4096).m138032c(this.f162047d.f152194e).m138044l(this.f162047d.f152193d).m138034d(this.f162048e.f153124a).m138036e(this.f162048e.f153125b);
                    if ((this.f162044a & 8) != 0) {
                        metadata3 = null;
                    } else {
                        metadata3 = this.f162055l;
                    }
                    ty1Var.mo136066a(c21912aM138036e.m138021a(metadata3).m138026a());
                    this.f162058o = c21435cx4.mo135097a();
                } else if (this.f162058o != 0) {
                    c21435cx = (C21435cx) h40Var;
                    jMo135097a = c21435cx.mo135097a();
                    j3 = this.f162058o;
                    if (jMo135097a < j3) {
                        c21435cx.mo135098a((int) (j3 - jMo135097a));
                    }
                }
                if (this.f162059p == 0) {
                    c21435cx2 = (C21435cx) h40Var;
                    c21435cx2.mo135108c();
                    if (m143634a(c21435cx2)) {
                        i3 = -1;
                        i12 = -1;
                    } else {
                        this.f162046c.m134766e(0);
                        iM134770h = this.f162046c.m134770h();
                        if (((-128000) & iM134770h) == (((long) this.f162054k) & (-128000)) || ex0.m136014a(iM134770h) == -1) {
                            c21435cx2.mo135098a(1);
                            this.f162054k = 0;
                        } else {
                            this.f162047d.m136023a(iM134770h);
                            if (this.f162056m == C16907C.TIME_UNSET) {
                                this.f162056m = this.f162060q.mo135683a(c21435cx2.mo135097a());
                                if (this.f162045b != C16907C.TIME_UNSET) {
                                    this.f162056m = (this.f162045b - this.f162060q.mo135683a(0L)) + this.f162056m;
                                }
                            }
                            ex0.C21573a c21573a2 = this.f162047d;
                            this.f162059p = c21573a2.f152192c;
                            oq1 oq1Var = this.f162060q;
                            if (oq1Var instanceof og0) {
                                og0 og0Var = (og0) oq1Var;
                                og0Var.m139430a((((this.f162057n + ((long) c21573a2.f152196g)) * 1000000) / ((long) c21573a2.f152193d)) + this.f162056m, c21435cx2.mo135097a() + ((long) this.f162047d.f152192c));
                                if (this.f162062s && og0Var.m139431c(this.f162063t)) {
                                    this.f162062s = false;
                                    this.f162053j = this.f162052i;
                                }
                            }
                            iMo136067b = this.f162053j.mo136067b(h40Var, this.f162059p, true);
                            if (iMo136067b == -1) {
                                i3 = -1;
                                i12 = -1;
                            } else {
                                i4 = this.f162059p - iMo136067b;
                                this.f162059p = i4;
                                if (i4 <= 0) {
                                    ty1 ty1Var2 = this.f162053j;
                                    long j4 = this.f162057n;
                                    long j5 = this.f162056m;
                                    ex0.C21573a c21573a3 = this.f162047d;
                                    ty1Var2.mo136065a(((j4 * 1000000) / ((long) c21573a3.f152193d)) + j5, 1, c21573a3.f152192c, 0, null);
                                    this.f162057n += (long) this.f162047d.f152196g;
                                    this.f162059p = 0;
                                }
                            }
                        }
                        i3 = -1;
                    }
                } else {
                    iMo136067b = this.f162053j.mo136067b(h40Var, this.f162059p, true);
                    if (iMo136067b == -1) {
                        i3 = -1;
                        i12 = -1;
                    } else {
                        i4 = this.f162059p - iMo136067b;
                        this.f162059p = i4;
                        if (i4 <= 0) {
                            ty1 ty1Var3 = this.f162053j;
                            long j6 = this.f162057n;
                            long j7 = this.f162056m;
                            ex0.C21573a c21573a4 = this.f162047d;
                            ty1Var3.mo136065a(((j6 * 1000000) / ((long) c21573a4.f152193d)) + j7, 1, c21573a4.f152192c, 0, null);
                            this.f162057n += (long) this.f162047d.f152196g;
                            this.f162059p = 0;
                        }
                        i3 = -1;
                    }
                }
            } catch (EOFException unused) {
            }
        } else {
            if (this.f162060q == null) {
                ca1Var = new ca1(this.f162047d.f152192c);
                c21435cx3 = (C21435cx) h40Var;
                c21435cx3.mo135105b(ca1Var.m134762c(), 0, this.f162047d.f152192c, false);
                c21573a = this.f162047d;
                if ((c21573a.f152190a & 1) != 0) {
                    if (c21573a.f152194e != 1) {
                        i5 = 36;
                    } else {
                        i5 = 21;
                    }
                } else if (c21573a.f152194e != 1) {
                    i5 = 21;
                } else {
                    i5 = 13;
                }
                if (ca1Var.m134765e() >= i5 + 4) {
                    ca1Var.m134766e(i5);
                    iM134770h2 = ca1Var.m134770h();
                    if (iM134770h2 != 1483304551) {
                        if (ca1Var.m134765e() >= 40) {
                            ca1Var.m134766e(36);
                            if (ca1Var.m134770h() == 1447187017) {
                                iM134770h2 = 1447187017;
                            } else {
                                iM134770h2 = 0;
                            }
                        } else {
                            iM134770h2 = 0;
                        }
                    }
                } else if (ca1Var.m134765e() >= 40) {
                    ca1Var.m134766e(36);
                    if (ca1Var.m134770h() == 1447187017) {
                        iM134770h2 = 1447187017;
                    } else {
                        iM134770h2 = 0;
                    }
                } else {
                    iM134770h2 = 0;
                }
                if (iM134770h2 != 1483304551) {
                    c21435cx4 = c21435cx3;
                    oq1VarM142708a = xc2.m142708a(c21435cx4.mo135102b(), c21435cx4.mo135097a(), this.f162047d, ca1Var);
                    if (oq1VarM142708a != null) {
                        ha0Var = this.f162048e;
                        if (ha0Var.f153124a != -1) {
                            c21435cx4.mo135108c();
                            c21435cx4.m135100a(false, i5 + 141);
                            c21435cx4.mo135105b(this.f162046c.m134762c(), 0, 3, false);
                            this.f162046c.m134766e(0);
                            ha0Var2 = this.f162048e;
                            int iM134785w2 = this.f162046c.m134785w();
                            ha0Var2.getClass();
                            i6 = iM134785w2 >> 12;
                            i7 = iM134785w2 & 4095;
                            if (i6 <= 0) {
                                ha0Var2.f153124a = i6;
                                ha0Var2.f153125b = i7;
                            } else {
                                ha0Var2.f153124a = i6;
                                ha0Var2.f153125b = i7;
                            }
                        } else {
                            c21435cx4.mo135108c();
                            c21435cx4.m135100a(false, i5 + 141);
                            c21435cx4.mo135105b(this.f162046c.m134762c(), 0, 3, false);
                            this.f162046c.m134766e(0);
                            ha0Var2 = this.f162048e;
                            int iM134785w3 = this.f162046c.m134785w();
                            ha0Var2.getClass();
                            i6 = iM134785w3 >> 12;
                            i7 = iM134785w3 & 4095;
                            if (i6 <= 0) {
                                ha0Var2.f153124a = i6;
                                ha0Var2.f153125b = i7;
                            } else {
                                ha0Var2.f153124a = i6;
                                ha0Var2.f153125b = i7;
                            }
                        }
                    }
                    c21435cx4.mo135098a(this.f162047d.f152192c);
                    if (oq1VarM142708a != null) {
                        c21435cx4.mo135105b(this.f162046c.m134762c(), 0, 4, false);
                        this.f162046c.m134766e(0);
                        this.f162047d.m136023a(this.f162046c.m134770h());
                        oq1VarM142708a = new C22014lp(c21435cx4.mo135102b(), c21435cx4.mo135097a(), this.f162047d, false);
                    }
                } else {
                    c21435cx4 = c21435cx3;
                    oq1VarM142708a = xc2.m142708a(c21435cx4.mo135102b(), c21435cx4.mo135097a(), this.f162047d, ca1Var);
                    if (oq1VarM142708a != null) {
                        ha0Var = this.f162048e;
                        if (ha0Var.f153124a != -1) {
                            c21435cx4.mo135108c();
                            c21435cx4.m135100a(false, i5 + 141);
                            c21435cx4.mo135105b(this.f162046c.m134762c(), 0, 3, false);
                            this.f162046c.m134766e(0);
                            ha0Var2 = this.f162048e;
                            int iM134785w4 = this.f162046c.m134785w();
                            ha0Var2.getClass();
                            i6 = iM134785w4 >> 12;
                            i7 = iM134785w4 & 4095;
                            if (i6 <= 0) {
                                ha0Var2.f153124a = i6;
                                ha0Var2.f153125b = i7;
                            } else {
                                ha0Var2.f153124a = i6;
                                ha0Var2.f153125b = i7;
                            }
                        } else {
                            c21435cx4.mo135108c();
                            c21435cx4.m135100a(false, i5 + 141);
                            c21435cx4.mo135105b(this.f162046c.m134762c(), 0, 3, false);
                            this.f162046c.m134766e(0);
                            ha0Var2 = this.f162048e;
                            int iM134785w5 = this.f162046c.m134785w();
                            ha0Var2.getClass();
                            i6 = iM134785w5 >> 12;
                            i7 = iM134785w5 & 4095;
                            if (i6 <= 0) {
                                ha0Var2.f153124a = i6;
                                ha0Var2.f153125b = i7;
                            } else {
                                ha0Var2.f153124a = i6;
                                ha0Var2.f153125b = i7;
                            }
                        }
                    }
                    c21435cx4.mo135098a(this.f162047d.f152192c);
                    if (oq1VarM142708a != null) {
                        c21435cx4.mo135105b(this.f162046c.m134762c(), 0, 4, false);
                        this.f162046c.m134766e(0);
                        this.f162047d.m136023a(this.f162046c.m134770h());
                        oq1VarM142708a = new C22014lp(c21435cx4.mo135102b(), c21435cx4.mo135097a(), this.f162047d, false);
                    }
                }
                metadata = this.f162055l;
                jMo135097a2 = c21435cx4.mo135097a();
                if (metadata != null) {
                    zv0VarM143630a = null;
                    break;
                }
                iM116246c2 = metadata.m116246c();
                i9 = 0;
                while (true) {
                    if (i9 < iM116246c2) {
                        zv0VarM143630a = null;
                        break;
                    }
                    entryM116243a2 = metadata.m116243a(i9);
                    if (entryM116243a2 instanceof MlltFrame) {
                        MlltFrame mlltFrame2 = (MlltFrame) entryM116243a2;
                        iM116246c3 = metadata.m116246c();
                        i10 = 0;
                        while (true) {
                            if (i10 < iM116246c3) {
                                jM141286a2 = C16907C.TIME_UNSET;
                                break;
                            }
                            entryM116243a3 = metadata.m116243a(i10);
                            if (entryM116243a3 instanceof TextInformationFrame) {
                                textInformationFrame2 = (TextInformationFrame) entryM116243a3;
                                if (textInformationFrame2.f127545b.equals("TLEN")) {
                                    jM141286a2 = u12.m141286a(Long.parseLong(textInformationFrame2.f127557d));
                                    break;
                                }
                            }
                            i10++;
                        }
                        zv0VarM143630a = zv0.m143630a(jMo135097a2, mlltFrame2, jM141286a2);
                        break;
                    }
                    i9++;
                }
                if (this.f162061r) {
                    c22014lp = new oq1.C22205a();
                } else {
                    if ((this.f162044a & 4) != 0) {
                        if (zv0VarM143630a != null) {
                            jM141286a = zv0VarM143630a.mo133865c();
                        } else {
                            if (oq1VarM142708a != null) {
                                metadata2 = this.f162055l;
                                if (metadata2 != null) {
                                    jM141286a = C16907C.TIME_UNSET;
                                    break;
                                }
                                iM116246c = metadata2.m116246c();
                                i8 = 0;
                                while (true) {
                                    if (i8 < iM116246c) {
                                        jM141286a = C16907C.TIME_UNSET;
                                        break;
                                    }
                                    entryM116243a = metadata2.m116243a(i8);
                                    if (entryM116243a instanceof TextInformationFrame) {
                                        textInformationFrame = (TextInformationFrame) entryM116243a;
                                        if (textInformationFrame.f127545b.equals("TLEN")) {
                                            jM141286a = u12.m141286a(Long.parseLong(textInformationFrame.f127557d));
                                            break;
                                        }
                                    }
                                    i8++;
                                }
                            } else {
                                jMo133865c = oq1VarM142708a.mo133865c();
                                jMo135682a = oq1VarM142708a.mo135682a();
                            }
                            oq1VarM142708a = new og0(jMo133865c, c21435cx4.mo135097a(), jMo135682a);
                        }
                        jMo133865c = jM141286a;
                        jMo135682a = -1;
                        oq1VarM142708a = new og0(jMo133865c, c21435cx4.mo135097a(), jMo135682a);
                    } else if (zv0VarM143630a != null) {
                        oq1VarM142708a = zv0VarM143630a;
                    } else if (oq1VarM142708a == null) {
                        oq1VarM142708a = null;
                    }
                    if (oq1VarM142708a == null) {
                        if ((this.f162044a & 2) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c21435cx4.mo135105b(this.f162046c.m134762c(), 0, 4, false);
                        this.f162046c.m134766e(0);
                        this.f162047d.m136023a(this.f162046c.m134770h());
                        c22014lp = new C22014lp(c21435cx4.mo135102b(), c21435cx4.mo135097a(), this.f162047d, z2);
                    } else {
                        if ((this.f162044a & 2) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c21435cx4.mo135105b(this.f162046c.m134762c(), 0, 4, false);
                        this.f162046c.m134766e(0);
                        this.f162047d.m136023a(this.f162046c.m134770h());
                        c22014lp = new C22014lp(c21435cx4.mo135102b(), c21435cx4.mo135097a(), this.f162047d, z2);
                    }
                }
                this.f162060q = c22014lp;
                this.f162051h.mo135629a(c22014lp);
                ty1 ty1Var4 = this.f162053j;
                k80.C21912a c21912aM138036e2 = new k80.C21912a().m138037e(this.f162047d.f152191b).m138040h(4096).m138032c(this.f162047d.f152194e).m138044l(this.f162047d.f152193d).m138034d(this.f162048e.f153124a).m138036e(this.f162048e.f153125b);
                if ((this.f162044a & 8) != 0) {
                    metadata3 = null;
                } else {
                    metadata3 = this.f162055l;
                }
                ty1Var4.mo136066a(c21912aM138036e2.m138021a(metadata3).m138026a());
                this.f162058o = c21435cx4.mo135097a();
            } else if (this.f162058o != 0) {
                c21435cx = (C21435cx) h40Var;
                jMo135097a = c21435cx.mo135097a();
                j3 = this.f162058o;
                if (jMo135097a < j3) {
                    c21435cx.mo135098a((int) (j3 - jMo135097a));
                }
            }
            if (this.f162059p == 0) {
                c21435cx2 = (C21435cx) h40Var;
                c21435cx2.mo135108c();
                if (m143634a(c21435cx2)) {
                    i3 = -1;
                    i12 = -1;
                } else {
                    this.f162046c.m134766e(0);
                    iM134770h = this.f162046c.m134770h();
                    if (((-128000) & iM134770h) == (((long) this.f162054k) & (-128000))) {
                    }
                    c21435cx2.mo135098a(1);
                    this.f162054k = 0;
                    i3 = -1;
                }
            } else {
                iMo136067b = this.f162053j.mo136067b(h40Var, this.f162059p, true);
                if (iMo136067b == -1) {
                    i3 = -1;
                    i12 = -1;
                } else {
                    i4 = this.f162059p - iMo136067b;
                    this.f162059p = i4;
                    if (i4 <= 0) {
                        ty1 ty1Var5 = this.f162053j;
                        long j8 = this.f162057n;
                        long j9 = this.f162056m;
                        ex0.C21573a c21573a5 = this.f162047d;
                        ty1Var5.mo136065a(((j8 * 1000000) / ((long) c21573a5.f152193d)) + j9, 1, c21573a5.f152192c, 0, null);
                        this.f162057n += (long) this.f162047d.f152196g;
                        this.f162059p = 0;
                    }
                    i3 = -1;
                }
            }
        }
        if (i12 == i3) {
            oq1 oq1Var2 = this.f162060q;
            if (oq1Var2 instanceof og0) {
                long j10 = ((this.f162057n * 1000000) / ((long) this.f162047d.f152193d)) + this.f162056m;
                if (oq1Var2.mo133865c() != j10) {
                    ((og0) this.f162060q).m139432d(j10);
                    this.f162051h.mo135629a(this.f162060q);
                }
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: a */
    public final void m143639a() {
        this.f162061r = true;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        this.f162054k = 0;
        this.f162056m = C16907C.TIME_UNSET;
        this.f162057n = 0L;
        this.f162059p = 0;
        this.f162063t = j4;
        oq1 oq1Var = this.f162060q;
        if (!(oq1Var instanceof og0) || ((og0) oq1Var).m139431c(j4)) {
            return;
        }
        this.f162062s = true;
        this.f162053j = this.f162050g;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        this.f162051h = i40Var;
        ty1 ty1VarMo135627a = i40Var.mo135627a(0, 1);
        this.f162052i = ty1VarMo135627a;
        this.f162053j = ty1VarMo135627a;
        this.f162051h.mo135628a();
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        return m143635a((C21435cx) h40Var, true);
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
