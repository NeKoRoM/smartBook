package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.NativeAd;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aR */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9272aR implements InterfaceC8594PQ {
    public static String[] A03 = {"nDiRY7f5TVWQOdU6I2mqi9PFa0bJ0VdN", "dUUtDl8unUO3GnPy3lwgtNvfo3F9XuVE", "auWwlwtRUPVHuGctx8NQwZ9fHxwXm1Rl", "TBzFY5XPxTfovmrmdBuO6vWMd6W8Cva2", "LKANgRtOSZEoLNHfrBEFH87LShAEPYie", "UCBlHB7WfBTqWuynAgT0g", "VPae1XPQy5IfYkfssFJoJg5Ye50RabOh", "Wz70ndlImsTWQI2daID25L24SXF8SnWJ"};
    public final /* synthetic */ NativeAd A00;
    public final /* synthetic */ C9267aM A01;
    public final /* synthetic */ C9007W7 A02;

    public C9272aR(C9267aM c9267aM, C9007W7 c9007w7, NativeAd nativeAd) {
        this.A01 = c9267aM;
        this.A02 = c9007w7;
        this.A00 = nativeAd;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8594PQ
    public final void A9k() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8594PQ
    public final void ABp(C7755BN c7755bn) {
        new Handler(Looper.getMainLooper()).postDelayed(new C9273aS(this, c7755bn), 1L);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8594PQ
    public final void AC4() {
        if (this.A01.A0A != null) {
            C7755BN c7755bn = this.A01.A0A;
            String[] strArr = A03;
            if (strArr[4].charAt(31) == strArr[0].charAt(31)) {
                throw new RuntimeException();
            }
            A03[1] = "TOeEN4NbTJF6yCcoA7wHZFJASn52oXHD";
            c7755bn.A08();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8594PQ
    public final void ADo(View view, MotionEvent motionEvent) throws Throwable {
        this.A02.A19().A06(this.A01.A07, motionEvent, view, view);
        if (motionEvent.getAction() == 1 && !this.A01.A0J(this.A00) && this.A02.A12() != null) {
            this.A02.A12().onClick(view);
        }
    }
}
