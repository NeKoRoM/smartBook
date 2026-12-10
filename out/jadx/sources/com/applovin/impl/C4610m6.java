package com.applovin.impl;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.m6 */
/* JADX INFO: loaded from: classes11.dex */
public final class C4610m6 implements InterfaceC4297dp.c {

    /* JADX INFO: renamed from: a */
    private final int f56263a;

    /* JADX INFO: renamed from: b */
    private final List f56264b;

    public C4610m6(int i3) {
        this(i3, AbstractC4283db.m47271h());
    }

    public C4610m6(int i3, List list) {
        this.f56263a = i3;
        this.f56264b = list;
    }

    /* JADX INFO: renamed from: a */
    private C4761nj m49663a(InterfaceC4297dp.b bVar) {
        return new C4761nj(m49666c(bVar));
    }

    /* JADX INFO: renamed from: a */
    private boolean m49664a(int i3) {
        return (i3 & this.f56263a) != 0;
    }

    /* JADX INFO: renamed from: b */
    private C5214vp m49665b(InterfaceC4297dp.b bVar) {
        return new C5214vp(m49666c(bVar));
    }

    /* JADX INFO: renamed from: c */
    private List m49666c(InterfaceC4297dp.b bVar) {
        String str;
        int i3;
        if (m49664a(32)) {
            return this.f56264b;
        }
        C4177ah c4177ah = new C4177ah(bVar.f54031d);
        List arrayList = this.f56264b;
        while (c4177ah.m46076a() > 0) {
            int iM46111w = c4177ah.m46111w();
            int iM46088d = c4177ah.m46088d() + c4177ah.m46111w();
            if (iM46111w == 134) {
                arrayList = new ArrayList();
                int iM46111w2 = c4177ah.m46111w() & 31;
                for (int i4 = 0; i4 < iM46111w2; i4++) {
                    String strM46086c = c4177ah.m46086c(3);
                    int iM46111w3 = c4177ah.m46111w();
                    boolean z2 = (iM46111w3 & 128) != 0;
                    if (z2) {
                        i3 = iM46111w3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i3 = 1;
                    }
                    byte bM46111w = (byte) c4177ah.m46111w();
                    c4177ah.m46095g(1);
                    arrayList.add(new C4318e9.b().m47560f(str).m47558e(strM46086c).m47541a(i3).m47547a(z2 ? AbstractC4782o3.m50360a((bM46111w & 64) != 0) : null).m47549a());
                }
            }
            c4177ah.m46093f(iM46088d);
        }
        return arrayList;
    }

    @Override // com.applovin.impl.InterfaceC4297dp.c
    /* JADX INFO: renamed from: a */
    public SparseArray mo47380a() {
        return new SparseArray();
    }

    @Override // com.applovin.impl.InterfaceC4297dp.c
    /* JADX INFO: renamed from: a */
    public InterfaceC4297dp mo47381a(int i3, InterfaceC4297dp.b bVar) {
        if (i3 == 2) {
            return new C4474ih(new C4319ea(m49665b(bVar)));
        }
        if (i3 == 3 || i3 == 4) {
            return new C4474ih(new C4911rf(bVar.f54029b));
        }
        if (i3 == 21) {
            return new C4474ih(new C5347za());
        }
        if (i3 == 27) {
            if (m49664a(4)) {
                return null;
            }
            return new C4474ih(new C4393ga(m49663a(bVar), m49664a(1), m49664a(8)));
        }
        if (i3 == 36) {
            return new C4474ih(new C4430ha(m49663a(bVar)));
        }
        if (i3 == 89) {
            return new C4474ih(new C4574l7(bVar.f54030c));
        }
        if (i3 != 138) {
            if (i3 == 172) {
                return new C4474ih(new C4603m(bVar.f54029b));
            }
            if (i3 == 257) {
                return new C4439hj(new C4289dh("application/vnd.dvb.ait"));
            }
            if (i3 != 129) {
                if (i3 != 130) {
                    if (i3 == 134) {
                        if (m49664a(16)) {
                            return null;
                        }
                        return new C4439hj(new C4289dh(MimeTypes.APPLICATION_SCTE35));
                    }
                    if (i3 != 135) {
                        switch (i3) {
                            case 15:
                                if (m49664a(2)) {
                                    return null;
                                }
                                return new C4474ih(new C4530k0(false, bVar.f54029b));
                            case 16:
                                return new C4474ih(new C4356fa(m49665b(bVar)));
                            case 17:
                                if (m49664a(2)) {
                                    return null;
                                }
                                return new C4474ih(new C4131ac(bVar.f54029b));
                            default:
                                return null;
                        }
                    }
                } else if (!m49664a(64)) {
                    return null;
                }
            }
            return new C4474ih(new C4492j(bVar.f54029b));
        }
        return new C4474ih(new C4279d7(bVar.f54029b));
    }
}
