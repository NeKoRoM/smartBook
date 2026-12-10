package com.bytedance.sdk.component.p138wN.AlY;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.p138wN.Wwa;
import com.bytedance.sdk.component.p138wN.p140tN.C6214tN;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.AlY.nc */
/* JADX INFO: loaded from: classes3.dex */
public class C6185nc extends YFl {
    /* JADX INFO: renamed from: Sg */
    private Bitmap m57705Sg(C6214tN c6214tN) {
        Collection<Wwa> collectionYFl = c6214tN.m57780qO().YFl();
        Bitmap bitmapYFl = null;
        if (collectionYFl == null) {
            return null;
        }
        Iterator<Wwa> it = collectionYFl.iterator();
        while (it.hasNext() && (bitmapYFl = it.next().YFl(c6214tN.mo57716wN())) == null) {
        }
        return bitmapYFl;
    }

    /* JADX INFO: renamed from: tN */
    private Bitmap m57706tN(C6214tN c6214tN) {
        return c6214tN.m57780qO().YFl(c6214tN.aIu()).YFl(c6214tN.mo57716wN());
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public String YFl() {
        return "memory_cache";
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public void YFl(C6214tN c6214tN) {
        Bitmap bitmapM57705Sg;
        int iYoT = c6214tN.YoT();
        if (iYoT == 2 || iYoT == 1) {
            bitmapM57705Sg = (c6214tN.wXo() || c6214tN.aIu().mo57719vc()) ? m57705Sg(c6214tN) : m57706tN(c6214tN);
        } else {
            bitmapM57705Sg = null;
        }
        if (bitmapM57705Sg == null) {
            c6214tN.YFl(new YoT());
        } else {
            c6214tN.YFl(new C6182GA(bitmapM57705Sg, null, false));
        }
    }
}
