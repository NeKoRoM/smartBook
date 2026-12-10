package com.facebook.ads.redexgen.core;

import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7V */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C75197V extends AbstractC8802Sm {
    public static String[] A04 = {"hk0dnqphYZ0B2FA2HHbeoaEOUC9cHUBv", "tTD1hmxYdA3U5n9t8Z20NsAIS", "BfpeWRttIDT9n", "BdF5VvNpfNEd8dAFz8yBB3tju8j2QPKu", "opIRFI8OjkHX6xnIsWRzCqWD0", "Ob0oYr4gU4dgC4EVWukqT8XlG8BtSCcB", "HPuRIIJ62FmEL4YF0ip1f4WrSa12U9bK", "7SB"};
    public final ImageView A00;
    public final C9237Zs A01;
    public final AbstractC76068x<C76369R> A02;
    public final AbstractC76068x<C8789SZ> A03;

    public C75197V(C9237Zs c9237Zs) {
        super(c9237Zs);
        this.A03 = new C8496Nq(this);
        this.A02 = new C8461NH(this);
        this.A01 = c9237Zs;
        this.A00 = new ImageView(c9237Zs);
        this.A00.setScaleType(ImageView.ScaleType.FIT_CENTER);
        AbstractC8385M3.A0M(this.A00, -16777216);
        this.A00.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8802Sm
    public final void A07() {
        super.A07();
        if (getVideoView() != null) {
            C76058w<AbstractC76068x, C76048v> eventBus = getVideoView().getEventBus();
            AbstractC76068x[] abstractC76068xArr = new AbstractC76068x[2];
            String[] strArr = A04;
            if (strArr[3].charAt(25) != strArr[5].charAt(25)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[7] = "Nqq";
            strArr2[2] = "4efeQvUmAeHBj";
            abstractC76068xArr[0] = this.A03;
            abstractC76068xArr[1] = this.A02;
            eventBus.A03(abstractC76068xArr);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8802Sm
    public final void A08() {
        if (getVideoView() != null) {
            getVideoView().getEventBus().A04(this.A02, this.A03);
        }
        super.A08();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        this.A00.layout(0, 0, i5 - i3, i6 - i4);
    }

    public void setImage(String str) {
        setImage(str, null);
    }

    public void setImage(String str, InterfaceC8513O7 interfaceC8513O7) {
        if (str == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        AsyncTaskC8926Un downloadImageTask = new AsyncTaskC8926Un(this.A00, this.A01).A04();
        if (interfaceC8513O7 != null) {
            downloadImageTask.A06(interfaceC8513O7);
        }
        downloadImageTask.A07(str);
    }
}
