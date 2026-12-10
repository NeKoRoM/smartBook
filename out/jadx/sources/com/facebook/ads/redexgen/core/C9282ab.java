package com.facebook.ads.redexgen.core;

import android.view.View;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ab */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9282ab implements InterfaceC8409MR {
    public static String[] A01 = {"8tOzOPKLz5DDIwqC88XBXxH90bmVDotF", "YCktuRbEMhZaz9U821mncTHWO05lwCqY", "Eq7g3criU65KDBPK", "XEHycrxPk7FQv1FkL381pmPNBNbKujpl", "niYnM4G6gzmxtC7fq", "sRQOtQAi", "8G5qrnHnaOtx52JqPPi", "6arHmIfqlBfM2iqNpfy3RxuQJelIt1eI"};
    public final WeakReference<C74025Q> A00;

    public C9282ab(C74025Q c74025q) {
        this.A00 = new WeakReference<>(c74025q);
    }

    private void A00(C74025Q c74025q) {
        C8658QS c8658qsA07 = c74025q.A07();
        if (c8658qsA07 != null && c74025q.A04() != null) {
            c74025q.A04().bringChildToFront(c8658qsA07);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8409MR
    public void A3p(View view, int i3, RelativeLayout.LayoutParams layoutParams) {
        C74025Q c74025q = this.A00.get();
        if (c74025q != null && c74025q.A04() != null) {
            c74025q.A04().addView(view, i3, layoutParams);
            A00(c74025q);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8409MR
    public void A3q(View view, RelativeLayout.LayoutParams layoutParams) {
        C74025Q c74025q = this.A00.get();
        if (c74025q != null && c74025q.A04() != null) {
            c74025q.A04().addView(view, layoutParams);
            A00(c74025q);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8409MR
    public void A4P(String str) {
        if (this.A00.get() != null) {
            this.A00.get().A0C(str);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8409MR
    public void A4Q(String str, C76048v c76048v) {
        if (this.A00.get() != null) {
            this.A00.get().A0E(str, c76048v);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8409MR
    public void A9l(String str, C71661Z c71661z) {
        if (this.A00.get() != null) {
            WeakReference<C74025Q> weakReference = this.A00;
            if (A01[4].length() == 0) {
                throw new RuntimeException();
            }
            A01[2] = "IO1gKUYJJG6YtU6JnI8y";
            weakReference.get().A0D(str, c71661z);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8409MR
    public void ABR(int i3) {
        C74025Q activityApi = this.A00.get();
        if (activityApi != null) {
            activityApi.finish(i3);
        }
    }
}
