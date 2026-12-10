package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.monetization.ads.exo.metadata.Metadata;
import com.monetization.ads.exo.metadata.dvbsi.AppInfoTable;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xc */
/* JADX INFO: loaded from: classes5.dex */
public final class C22739xc extends yr1 {
    @Override // com.yandex.mobile.ads.impl.yr1
    @Nullable
    /* JADX INFO: renamed from: a */
    protected final Metadata mo116276a(mv0 mv0Var, ByteBuffer byteBuffer) {
        if (byteBuffer.get() != 116) {
            return null;
        }
        ba1 ba1Var = new ba1(byteBuffer.limit(), byteBuffer.array());
        ba1Var.m134274d(12);
        int iM134273d = (ba1Var.m134273d() + ba1Var.m134269b(12)) - 4;
        ba1Var.m134274d(44);
        ba1Var.m134276e(ba1Var.m134269b(12));
        ba1Var.m134274d(16);
        ArrayList arrayList = new ArrayList();
        while (ba1Var.m134273d() < iM134273d) {
            ba1Var.m134274d(48);
            int iM134269b = ba1Var.m134269b(8);
            ba1Var.m134274d(4);
            int iM134273d2 = ba1Var.m134273d() + ba1Var.m134269b(12);
            String strM134264a = null;
            String strM134264a2 = null;
            while (ba1Var.m134273d() < iM134273d2) {
                int iM134269b2 = ba1Var.m134269b(8);
                int iM134269b3 = ba1Var.m134269b(8);
                int iM134273d3 = ba1Var.m134273d() + iM134269b3;
                if (iM134269b2 == 2) {
                    int iM134269b4 = ba1Var.m134269b(16);
                    ba1Var.m134274d(8);
                    if (iM134269b4 == 3) {
                        while (ba1Var.m134273d() < iM134273d3) {
                            strM134264a = ba1Var.m134264a(ba1Var.m134269b(8), C21557em.f152017a);
                            int iM134269b5 = ba1Var.m134269b(8);
                            for (int i3 = 0; i3 < iM134269b5; i3++) {
                                ba1Var.m134276e(ba1Var.m134269b(8));
                            }
                        }
                    }
                } else if (iM134269b2 == 21) {
                    strM134264a2 = ba1Var.m134264a(iM134269b3, C21557em.f152017a);
                }
                ba1Var.m134272c(iM134273d3 * 8);
            }
            ba1Var.m134272c(iM134273d2 * 8);
            if (strM134264a != null && strM134264a2 != null) {
                arrayList.add(new AppInfoTable(iM134269b, strM134264a.concat(strM134264a2)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }
}
