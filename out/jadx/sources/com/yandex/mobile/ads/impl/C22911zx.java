package com.yandex.mobile.ads.impl;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zx */
/* JADX INFO: loaded from: classes4.dex */
public final class C22911zx implements g02.InterfaceC21637c {

    /* JADX INFO: renamed from: a */
    private final int f162065a;

    /* JADX INFO: renamed from: b */
    private final List<k80> f162066b;

    public C22911zx() {
        this(yf0.m143224h());
    }

    public C22911zx(List list) {
        this.f162065a = 0;
        this.f162066b = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX INFO: renamed from: a */
    private List<k80> m143641a(g02.C21636b c21636b) {
        String str;
        int i3;
        if (m143642a(32)) {
            return this.f162066b;
        }
        ca1 ca1Var = new ca1(c21636b.f152589c);
        ArrayList arrayList = this.f162066b;
        while (ca1Var.m134753a() > 0) {
            int iM134782t = ca1Var.m134782t();
            int iM134763d = ca1Var.m134763d() + ca1Var.m134782t();
            if (iM134782t == 134) {
                arrayList = new ArrayList();
                int iM134782t2 = ca1Var.m134782t() & 31;
                for (int i4 = 0; i4 < iM134782t2; i4++) {
                    String strM134754a = ca1Var.m134754a(3, C21557em.f152019c);
                    int iM134782t3 = ca1Var.m134782t();
                    boolean z2 = (iM134782t3 & 128) != 0;
                    if (z2) {
                        i3 = iM134782t3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i3 = 1;
                    }
                    byte bM134782t = (byte) ca1Var.m134782t();
                    ca1Var.m134768f(1);
                    arrayList.add(new k80.C21912a().m138037e(str).m138035d(strM134754a).m138018a(i3).m138024a(z2 ? Collections.singletonList((bM134782t & 64) != 0 ? new byte[]{1} : new byte[]{0}) : null).m138026a());
                }
            }
            ca1Var.m134766e(iM134763d);
            arrayList = arrayList;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private boolean m143642a(int i3) {
        return (i3 & this.f162065a) != 0;
    }

    @Override // com.yandex.mobile.ads.impl.g02.InterfaceC21637c
    /* JADX INFO: renamed from: a */
    public final SparseArray<g02> mo136510a() {
        return new SparseArray<>();
    }

    @Override // com.yandex.mobile.ads.impl.g02.InterfaceC21637c
    @Nullable
    /* JADX INFO: renamed from: a */
    public final g02 mo136511a(int i3, g02.C21636b c21636b) {
        if (i3 != 2) {
            if (i3 == 3 || i3 == 4) {
                return new xa1(new dx0(c21636b.f152587a));
            }
            if (i3 == 21) {
                return new xa1(new ne0());
            }
            if (i3 == 27) {
                if (m143642a(4)) {
                    return null;
                }
                return new xa1(new cb0(new qq1(m143641a(c21636b)), m143642a(1), m143642a(8)));
            }
            if (i3 == 36) {
                return new xa1(new db0(new qq1(m143641a(c21636b))));
            }
            if (i3 == 89) {
                return new xa1(new l10(c21636b.f152588b));
            }
            if (i3 != 138) {
                if (i3 == 172) {
                    return new xa1(new C22597v(c21636b.f152587a));
                }
                if (i3 == 257) {
                    return new kq1(new na1("application/vnd.dvb.ait"));
                }
                if (i3 == 134) {
                    if (m143642a(16)) {
                        return null;
                    }
                    return new kq1(new na1(MimeTypes.APPLICATION_SCTE35));
                }
                if (i3 != 135) {
                    switch (i3) {
                        case 15:
                            if (m143642a(2)) {
                                return null;
                            }
                            return new xa1(new C21458da(c21636b.f152587a, false));
                        case 16:
                            return new xa1(new bb0(new t12(m143641a(c21636b))));
                        case 17:
                            if (m143642a(2)) {
                                return null;
                            }
                            return new xa1(new om0(c21636b.f152587a));
                        default:
                            switch (i3) {
                                case 128:
                                    break;
                                case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                                    break;
                                case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                                    if (!m143642a(64)) {
                                        return null;
                                    }
                                    break;
                                default:
                                    return null;
                            }
                            break;
                    }
                }
                return new xa1(new C22415s(c21636b.f152587a));
            }
            return new xa1(new c10(c21636b.f152587a));
        }
        return new xa1(new ab0(new t12(m143641a(c21636b))));
    }
}
