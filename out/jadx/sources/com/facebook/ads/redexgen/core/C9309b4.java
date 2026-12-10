package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import okio.Segment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b4 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9309b4 extends AbstractC726137 {
    public static String[] A01 = {"gP5iRBNUcEm4", "hagqDV25a6ynaoYCoJf0l9z0sKG8jhWl", "ooYhQl9ZMyV9UByvd6u2ZbJwINTXZRCk", "quE", "9rQMt62DD9QRN345Nnq0LTFFdDUm2qAK", "qEkkF74LDRYf2iXVehyp9KJG4XjlQH4Q", "6Z5psXCaQYJ6H", "E0d3lf1uFrHxpWzWCxHKFqknJeusaBoL"};
    public final /* synthetic */ C72963h A00;

    public C9309b4(C72963h c72963h) {
        this.A00 = c72963h;
    }

    private boolean A00() {
        return this.A00.A01 != null && this.A00.A01.A01() > 1;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC726137
    public final void A07(View view, AccessibilityEvent accessibilityEvent) {
        super.A07(view, accessibilityEvent);
        accessibilityEvent.setClassName(C72963h.class.getName());
        accessibilityEvent.setScrollable(A00());
        if (accessibilityEvent.getEventType() == 4096 && this.A00.A01 != null) {
            accessibilityEvent.setItemCount(this.A00.A01.A01());
            accessibilityEvent.setFromIndex(this.A00.A00);
            accessibilityEvent.setToIndex(this.A00.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC726137
    public final void A08(View view, C73073s c73073s) {
        super.A08(view, c73073s);
        c73073s.A0O(C72963h.class.getName());
        c73073s.A0R(A00());
        if (this.A00.canScrollHorizontally(1)) {
            if (A01[3].length() != 3) {
                throw new RuntimeException();
            }
            A01[1] = "jglgbim5NCizxs0Sda1mccX23gBCKHWl";
            c73073s.A0N(4096);
        }
        if (this.A00.canScrollHorizontally(-1)) {
            c73073s.A0N(Segment.SIZE);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC726137
    public final boolean A09(View view, int i3, Bundle bundle) {
        if (super.A09(view, i3, bundle)) {
            return true;
        }
        switch (i3) {
            case 4096:
                if (!this.A00.canScrollHorizontally(1)) {
                    return false;
                }
                this.A00.setCurrentItem(this.A00.A00 + 1);
                return true;
            case Segment.SIZE /* 8192 */:
                if (!this.A00.canScrollHorizontally(-1)) {
                    return false;
                }
                this.A00.setCurrentItem(this.A00.A00 - 1);
                return true;
            default:
                return false;
        }
    }
}
