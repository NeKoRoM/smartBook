package com.facebook.ads.redexgen.core;

import android.graphics.drawable.ColorDrawable;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.PN */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8591PN {
    public static AbstractC7757BP A00(final C8554Om c8554Om, int i3, final String str, final C8846TV c8846tv) {
        if (i3 == 1) {
            return new AbstractC7757BP(c8554Om, str, c8846tv) { // from class: com.facebook.ads.redexgen.X.3Q
                public static final int A00 = (int) (AbstractC8345LP.A02 * 20.0f);
                public static final int A01 = (int) (AbstractC8345LP.A02 * 16.0f);

                @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
                public final boolean A01() {
                    return false;
                }

                @Override // com.facebook.ads.redexgen.core.AbstractC7757BP
                public final void A1A(C9237Zs c9237Zs) {
                    C8542Oa titleDescContainer = getTitleDescContainer();
                    titleDescContainer.setAlignment(3);
                    titleDescContainer.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
                    titleDescContainer.setPadding(0, 0, 0, A00);
                    getCtaButton().setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
                    LinearLayout linearLayout = new LinearLayout(c9237Zs);
                    AbstractC8385M3.A0S(linearLayout, new ColorDrawable(-1));
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                    layoutParams.addRule(3, getMediaContainer().getId());
                    linearLayout.setLayoutParams(layoutParams);
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(A01, A01, A01, A01);
                    linearLayout.addView(titleDescContainer);
                    linearLayout.addView(getCtaButton());
                    addView(getMediaContainer());
                    addView(linearLayout);
                }
            };
        }
        return new AbstractC7757BP(c8554Om, str, c8846tv) { // from class: com.facebook.ads.redexgen.X.3b
            public static final int A00 = (int) (AbstractC8345LP.A02 * 12.0f);

            @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
            public final boolean A00() {
                return false;
            }

            @Override // com.facebook.ads.redexgen.core.AbstractC7757BP, com.facebook.ads.redexgen.core.AbstractC8550Oi
            public final boolean A0C() {
                return false;
            }

            @Override // com.facebook.ads.redexgen.core.AbstractC7757BP
            public final void A1A(C9237Zs c9237Zs) {
                C8542Oa titleDescContainer = getTitleDescContainer();
                titleDescContainer.setAlignment(3);
                RelativeLayout.LayoutParams adTitleAndDescriptionLayoutParams = new RelativeLayout.LayoutParams(-1, -2);
                adTitleAndDescriptionLayoutParams.addRule(8, getMediaContainer().getId());
                titleDescContainer.setLayoutParams(adTitleAndDescriptionLayoutParams);
                titleDescContainer.setPadding(A00, A00, A00, A00);
                AbstractC8385M3.A0R(titleDescContainer, getAdContextWrapper());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(3, getMediaContainer().getId());
                getCtaButton().setLayoutParams(layoutParams);
                addView(getMediaContainer());
                addView(titleDescContainer);
                addView(getCtaButton());
            }
        };
    }
}
