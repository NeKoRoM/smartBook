package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ah */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9288ah extends AbstractC726137 {
    public static String[] A01 = {"TEi6qE8rkCQGgGy4v7NzSxsVq0pzva7O", "YDOvw0rnr4UKw3Mnxoslotwc24p8", "a0zjiBNZeYiCSuvwyHtYeell8KyTQ5xY", "ogjV6WpDB35FLp8RKY", "WANqVRIVKxhPnPWopei7e1k0CZWy62T", "aZZWj5Yt51SqLR33GVZjsdPHZCc7cpWa", "7MlacYU9Pwo9bfliYZC3slRrct3tH7Ko", "0XE4m45s2Z74YdVCvJuFI2R02XTQtmXa"};
    public final C9287ag A00;

    public C9288ah(C9287ag c9287ag) {
        this.A00 = c9287ag;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC726137
    public final void A08(View view, C73073s c73073s) {
        super.A08(view, c73073s);
        if (!this.A00.A0B() && this.A00.A01.getLayoutManager() != null) {
            AbstractC73644o layoutManager = this.A00.A01.getLayoutManager();
            if (A01[1].length() != 28) {
                throw new RuntimeException();
            }
            A01[4] = "lLG2rM4BR6TSMRI6WEis0bH1e3aTZeM";
            layoutManager.A1C(view, c73073s);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC726137
    public final boolean A09(View view, int i3, Bundle bundle) {
        if (super.A09(view, i3, bundle)) {
            return true;
        }
        if (!this.A00.A0B() && this.A00.A01.getLayoutManager() != null) {
            return this.A00.A01.getLayoutManager().A1X(view, i3, bundle);
        }
        return false;
    }
}
