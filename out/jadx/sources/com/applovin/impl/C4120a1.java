package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Charsets;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.applovin.impl.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4120a1 extends AbstractC4292dk {
    /* JADX INFO: renamed from: a */
    private static C4175af m45731a(C5353zg c5353zg) {
        c5353zg.m54482d(12);
        int iM54481d = (c5353zg.m54481d() + c5353zg.m54469a(12)) - 4;
        c5353zg.m54482d(44);
        c5353zg.m54484e(c5353zg.m54469a(12));
        c5353zg.m54482d(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM54470a = null;
            if (c5353zg.m54481d() >= iM54481d) {
                break;
            }
            c5353zg.m54482d(48);
            int iM54469a = c5353zg.m54469a(8);
            c5353zg.m54482d(4);
            int iM54481d2 = c5353zg.m54481d() + c5353zg.m54469a(12);
            String strM54470a2 = null;
            while (c5353zg.m54481d() < iM54481d2) {
                int iM54469a2 = c5353zg.m54469a(8);
                int iM54469a3 = c5353zg.m54469a(8);
                int iM54481d3 = c5353zg.m54481d() + iM54469a3;
                if (iM54469a2 == 2) {
                    int iM54469a4 = c5353zg.m54469a(16);
                    c5353zg.m54482d(8);
                    if (iM54469a4 == 3) {
                        while (c5353zg.m54481d() < iM54481d3) {
                            strM54470a = c5353zg.m54470a(c5353zg.m54469a(8), Charsets.US_ASCII);
                            int iM54469a5 = c5353zg.m54469a(8);
                            for (int i3 = 0; i3 < iM54469a5; i3++) {
                                c5353zg.m54484e(c5353zg.m54469a(8));
                            }
                        }
                    }
                } else if (iM54469a2 == 21) {
                    strM54470a2 = c5353zg.m54470a(iM54469a3, Charsets.US_ASCII);
                }
                c5353zg.m54480c(iM54481d3 * 8);
            }
            c5353zg.m54480c(iM54481d2 * 8);
            if (strM54470a != null && strM54470a2 != null) {
                arrayList.add(new C5337z0(iM54469a, strM54470a + strM54470a2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C4175af(arrayList);
    }

    @Override // com.applovin.impl.AbstractC4292dk
    /* JADX INFO: renamed from: a */
    protected C4175af mo45732a(C4287df c4287df, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return m45731a(new C5353zg(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
