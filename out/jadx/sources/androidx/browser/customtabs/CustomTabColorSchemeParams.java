package androidx.browser.customtabs;

import android.os.Bundle;

/* JADX INFO: loaded from: classes12.dex */
public final class CustomTabColorSchemeParams {

    /* JADX INFO: renamed from: a */
    public final Integer f3688a;

    /* JADX INFO: renamed from: b */
    public final Integer f3689b;

    /* JADX INFO: renamed from: c */
    public final Integer f3690c;

    /* JADX INFO: renamed from: d */
    public final Integer f3691d;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private Integer f3692a;

        /* JADX INFO: renamed from: b */
        private Integer f3693b;

        /* JADX INFO: renamed from: c */
        private Integer f3694c;

        /* JADX INFO: renamed from: d */
        private Integer f3695d;

        /* JADX INFO: renamed from: a */
        public CustomTabColorSchemeParams m1994a() {
            return new CustomTabColorSchemeParams(this.f3692a, this.f3693b, this.f3694c, this.f3695d);
        }

        /* JADX INFO: renamed from: b */
        public Builder m1995b(int i3) {
            this.f3692a = Integer.valueOf(i3 | (-16777216));
            return this;
        }
    }

    CustomTabColorSchemeParams(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f3688a = num;
        this.f3689b = num2;
        this.f3690c = num3;
        this.f3691d = num4;
    }

    /* JADX INFO: renamed from: a */
    Bundle m1993a() {
        Bundle bundle = new Bundle();
        Integer num = this.f3688a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f3689b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f3690c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f3691d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
