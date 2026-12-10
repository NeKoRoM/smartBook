package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.NV */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8475NV implements View.OnClickListener {
    public static String[] A03 = {"qTn7FHoQ", "BapBypyKyXgi02nUaikHNoU7eY2sLlHG", "hAbogJy7", "1kKCdLvWKNxoPSiH", "Xjk6qTkQoY8vuVUP", "RHy2P55wnjv0LaFNgRpD8dXF", "4s2GzZI6q8xqZAbl0Skgz3P6Lr2GKXBU", "B9Ul8cdGX1dUct8fF9ORVNarLvr0UfHM"};
    public final /* synthetic */ C72252W A00;
    public final /* synthetic */ C8462NI A01;
    public final /* synthetic */ C8476NW A02;

    public ViewOnClickListenerC8475NV(C8476NW c8476nw, C8462NI c8462ni, C72252W c72252w) {
        this.A02 = c8476nw;
        this.A01 = c8462ni;
        this.A00 = c72252w;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A01.A01();
            this.A02.A02.ACt(this.A00);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
            String[] strArr = A03;
            if (strArr[3].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[3] = "Wxfvm9MNAlg6MGh9";
            strArr2[4] = "9MWDJcBk5PnwUytH";
        }
    }
}
