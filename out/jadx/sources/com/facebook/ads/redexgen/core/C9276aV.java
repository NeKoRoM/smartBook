package com.facebook.ads.redexgen.core;

import android.os.Build;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aV */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9276aV extends AbstractC71210q {
    public static byte[] A03;
    public static String[] A04 = {"G2rh", "Fb5x", "6CyVQJjLjUxkB4NOtEwwqOuY7kB2daf", "v2svMG5ZVzKjVXyH1MXvdM9krQWCKsNq", "oRWr7RpHwOoI3beQIRyDA09DO9LlUwST", "SjgxBMhR0kRV74MEQavsGpgIJGrbvWLl", "8l9W", "lapvzpZuNASF"};
    public View A00;
    public final C74015P A01;
    public final C7941Ei A02;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 16);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        byte[] bArr = {69, 103, 104, 104, 105, 114, 38, 118, 116, 99, 117, 99, 104, 114, 38, 104, 115, 106, 106, 38, 103, 98, 80, 111, 99, 113};
        if (A04[7].length() == 31) {
            throw new RuntimeException();
        }
        A04[0] = "ScK1";
        A03 = bArr;
    }

    static {
        A03();
    }

    public C9276aV(C74015P c74015p) {
        this.A02 = c74015p.A09();
        this.A01 = c74015p;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0C() {
        this.A02.A0E().A4A();
        AbstractC8285KP.A00(new C9278aX(this));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0D() {
        this.A02.A0E().A4D();
        AbstractC8285KP.A00(new C9277aW(this));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0E(View view) {
        if (view != null) {
            C7941Ei c7941Ei = this.A02;
            String[] strArr = A04;
            if (strArr[6].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A04[0] = "eqHc";
            c7941Ei.A0E().A4C();
            this.A00 = view;
            this.A01.A07().removeAllViews();
            this.A01.A07().addView(this.A00);
            if ((this.A00 instanceof C8928Up) || (this.A00 instanceof C8430Mm)) {
                AbstractC8248Jn.A01(this.A01.A05(), this.A00, this.A01.A0A());
            }
            C8002Fj controller = this.A01.A08();
            if (controller != null) {
                controller.A0K();
            }
            AbstractC8285KP.A00(new C9279aY(this));
            this.A01.A0B(this.A01.A07(), this.A00);
            if (Build.VERSION.SDK_INT >= 18 && C8187Im.A16(this.A01.A07().getContext())) {
                final C8512O6 c8512o6 = new C8512O6();
                this.A01.A0D(c8512o6);
                c8512o6.A0C(this.A01.getPlacementId());
                c8512o6.A0B(this.A01.A07().getContext().getPackageName());
                if (this.A01.A08() != null && this.A01.A08().A0I() != null) {
                    c8512o6.A09(this.A01.A08().A0I().A0C());
                }
                if (this.A00 instanceof C8928Up) {
                    c8512o6.A0A(((C8928Up) this.A00).getViewabilityChecker());
                }
                this.A00.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.facebook.ads.redexgen.X.5X
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        if (this.A00.A00 != null) {
                            c8512o6.setBounds(0, 0, this.A00.A00.getWidth(), this.A00.A00.getHeight());
                            c8512o6.A0D(!c8512o6.A0E());
                        }
                        return true;
                    }
                });
                this.A00.getOverlay().add(c8512o6);
                return;
            }
            return;
        }
        throw new IllegalStateException(A02(0, 26, 22));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0F(InterfaceC71200p interfaceC71200p) {
        this.A02.A0E().A4B(this.A01.A08() != null);
        if (this.A01.A08() != null) {
            this.A01.A08().A0L();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0G(C8242Jg c8242Jg) {
        this.A02.A0E().A38(C8376Lu.A01(this.A01.A04()), c8242Jg.A03().getErrorCode(), c8242Jg.A04());
        AbstractC8285KP.A00(new C9280aZ(this, c8242Jg));
    }
}
