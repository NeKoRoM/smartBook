package com.facebook.ads.redexgen.core;

import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.OI */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8524OI {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.3n] */
    public static C73023n A00(final C8554Om c8554Om, final C9007W7 c9007w7, final String str, final C7777Bl c7777Bl) {
        final boolean z2 = true;
        return new C7767BZ(c8554Om, c9007w7, z2, str, c7777Bl) { // from class: com.facebook.ads.redexgen.X.3n
            public ViewOnClickListenerC8921Ui A00;
            public C8650QK A01;
            public final InterfaceC8208J7 A02 = this.A0I.A05().A01().A09();
            public final C9007W7 A03;
            public final C7777Bl A04;
            public final String A05;
            public static String[] A06 = {CampaignEx.JSON_KEY_AD_Q, "A73Xi2G3GXsP7eqOYxzIEC2a49UqAHwv", "tzkKnItTrh", "5yGem34VUXIU78ICazF0QaKYuuceWMlm", "d26mhKEOwDnFCjn", "V", "vFFUszWLQFPwstqQ2PhnuKwIvdRc", "cQLhl1S6XoLnT945hQssVDVRJiee0FVC"};
            public static final int A08 = (int) (AbstractC8345LP.A02 * (-4.0f));
            public static final int A07 = (int) (AbstractC8345LP.A02 * 6.0f);

            {
                this.A03 = c9007w7;
                this.A05 = str;
                this.A04 = c7777Bl;
                this.A03.A1K(this);
            }

            @Override // com.facebook.ads.redexgen.core.AbstractC8901UO
            public void setupNativeCtaExtension(C8650QK c8650qk) {
                C71601T c71601tA1Q;
                this.A01 = c8650qk;
                int iA0O = C8187Im.A0O(this.A0I.A05());
                C71551O c71551oA01 = this.A03.A0z().A1O().A01();
                C9237Zs c9237ZsA05 = this.A0I.A05();
                String strA0Y = this.A03.A0z().A0Y();
                InterfaceC8208J7 interfaceC8208J7 = this.A02;
                InterfaceC8409MR dummyListener = C8502Nw.getDummyListener();
                C8738Rk c8738RkA0b = this.A04.A0b();
                C8377Lv c8377LvA19 = this.A03.A19();
                if (this.A03.A0z() == null) {
                    c71601tA1Q = null;
                } else {
                    c71601tA1Q = this.A03.A0z().A1Q();
                }
                this.A00 = new ViewOnClickListenerC8921Ui(c9237ZsA05, strA0Y, c71551oA01, interfaceC8208J7, dummyListener, c8738RkA0b, c8377LvA19, c71601tA1Q);
                this.A00.setCta(c8650qk.A03().A0G(), this.A05, new HashMap());
                this.A03.A1K(this.A00);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                if (iA0O == 1) {
                    layoutParams.addRule(12);
                    String[] strArr = A06;
                    String str2 = strArr[5];
                    String str3 = strArr[0];
                    int length = str2.length();
                    int extensionVariant = str3.length();
                    if (length != extensionVariant) {
                        throw new RuntimeException();
                    }
                    A06[4] = "cEnNLXyXCc05OsZ";
                    AbstractC8385M3.A0P(this.A00, A07, 5, c71551oA01.A09(false));
                    ((C7767BZ) this).A06.addView(this.A00, layoutParams);
                    return;
                }
                if (iA0O == 2) {
                    layoutParams.addRule(3, ((C7767BZ) this).A06.getId());
                    int extensionVariant2 = A08;
                    layoutParams.setMargins(0, extensionVariant2, 0, 0);
                    addView(this.A00, 0, layoutParams);
                    ((C7767BZ) this).A06.bringToFront();
                }
            }
        };
    }
}
