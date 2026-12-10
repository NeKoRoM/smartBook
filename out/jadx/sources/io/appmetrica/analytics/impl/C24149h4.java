package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.h4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C24149h4 {

    /* JADX INFO: renamed from: a */
    public final IdentifiersResult f164942a;

    /* JADX INFO: renamed from: b */
    public final IdentifiersResult f164943b;

    /* JADX INFO: renamed from: c */
    public final IdentifiersResult f164944c;

    /* JADX INFO: renamed from: d */
    public final IdentifiersResult f164945d;

    /* JADX INFO: renamed from: e */
    public final IdentifiersResult f164946e;

    /* JADX INFO: renamed from: f */
    public final IdentifiersResult f164947f;

    /* JADX INFO: renamed from: g */
    public final IdentifiersResult f164948g;

    /* JADX INFO: renamed from: h */
    public final IdentifiersResult f164949h;

    /* JADX INFO: renamed from: i */
    public final IdentifiersResult f164950i;

    /* JADX INFO: renamed from: j */
    public final IdentifiersResult f164951j;

    /* JADX INFO: renamed from: k */
    public final IdentifiersResult f164952k;

    /* JADX INFO: renamed from: l */
    public final long f164953l;

    /* JADX INFO: renamed from: m */
    public final long f164954m;

    /* JADX INFO: renamed from: n */
    public final C23774S9 f164955n;

    /* JADX INFO: renamed from: o */
    public final Bundle f164956o;

    public C24149h4(IdentifiersResult identifiersResult, IdentifiersResult identifiersResult2, IdentifiersResult identifiersResult3, IdentifiersResult identifiersResult4, IdentifiersResult identifiersResult5, IdentifiersResult identifiersResult6, IdentifiersResult identifiersResult7, IdentifiersResult identifiersResult8, IdentifiersResult identifiersResult9, IdentifiersResult identifiersResult10, IdentifiersResult identifiersResult11, long j3, long j4, C23774S9 c23774s9, Bundle bundle) {
        this.f164942a = identifiersResult;
        this.f164943b = identifiersResult2;
        this.f164944c = identifiersResult3;
        this.f164945d = identifiersResult4;
        this.f164946e = identifiersResult5;
        this.f164947f = identifiersResult6;
        this.f164948g = identifiersResult7;
        this.f164949h = identifiersResult8;
        this.f164950i = identifiersResult9;
        this.f164951j = identifiersResult10;
        this.f164952k = identifiersResult11;
        this.f164953l = j3;
        this.f164954m = j4;
        this.f164955n = c23774s9;
        this.f164956o = bundle;
    }

    /* JADX INFO: renamed from: a */
    public static C23774S9 m145234a(Bundle bundle) {
        Parcelable parcelable;
        Bundle bundle2 = bundle.getBundle("features");
        ClassLoader classLoader = C23774S9.class.getClassLoader();
        if (bundle2 == null) {
            parcelable = null;
        } else {
            bundle2.setClassLoader(classLoader);
            parcelable = bundle2.getParcelable("value");
        }
        C23774S9 c23774s9 = (C23774S9) parcelable;
        return c23774s9 == null ? new C23774S9(null, IdentifierStatus.UNKNOWN, "bundle serialization error") : c23774s9;
    }

    /* JADX INFO: renamed from: a */
    public static C23774S9 m145235a(Boolean bool) {
        boolean z2 = bool != null;
        return new C23774S9(bool, z2 ? IdentifierStatus.OK : IdentifierStatus.UNKNOWN, z2 ? null : "no identifier in startup state");
    }

    /* JADX INFO: renamed from: a */
    public static IdentifiersResult m145236a(Bundle bundle, String str) {
        Parcelable parcelable;
        Bundle bundle2 = bundle.getBundle(str);
        ClassLoader classLoader = IdentifiersResult.class.getClassLoader();
        if (bundle2 == null) {
            parcelable = null;
        } else {
            bundle2.setClassLoader(classLoader);
            parcelable = bundle2.getParcelable("value");
        }
        IdentifiersResult identifiersResult = (IdentifiersResult) parcelable;
        return identifiersResult == null ? new IdentifiersResult(null, IdentifierStatus.UNKNOWN, "bundle serialization error") : identifiersResult;
    }

    /* JADX INFO: renamed from: a */
    public static IdentifiersResult m145237a(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        return new IdentifiersResult(str, zIsEmpty ? IdentifierStatus.UNKNOWN : IdentifierStatus.OK, zIsEmpty ? "no identifier in startup state" : null);
    }

    /* JADX INFO: renamed from: b */
    public final void m145238b(Bundle bundle) {
        IdentifiersResult identifiersResult = this.f164942a;
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("value", identifiersResult);
        bundle.putBundle("Uuid", bundle2);
        IdentifiersResult identifiersResult2 = this.f164943b;
        Bundle bundle3 = new Bundle();
        bundle3.putParcelable("value", identifiersResult2);
        bundle.putBundle("DeviceId", bundle3);
        IdentifiersResult identifiersResult3 = this.f164944c;
        Bundle bundle4 = new Bundle();
        bundle4.putParcelable("value", identifiersResult3);
        bundle.putBundle("DeviceIdHash", bundle4);
        IdentifiersResult identifiersResult4 = this.f164945d;
        Bundle bundle5 = new Bundle();
        bundle5.putParcelable("value", identifiersResult4);
        bundle.putBundle("AdUrlReport", bundle5);
        IdentifiersResult identifiersResult5 = this.f164946e;
        Bundle bundle6 = new Bundle();
        bundle6.putParcelable("value", identifiersResult5);
        bundle.putBundle("AdUrlGet", bundle6);
        IdentifiersResult identifiersResult6 = this.f164947f;
        Bundle bundle7 = new Bundle();
        bundle7.putParcelable("value", identifiersResult6);
        bundle.putBundle("Clids", bundle7);
        IdentifiersResult identifiersResult7 = this.f164948g;
        Bundle bundle8 = new Bundle();
        bundle8.putParcelable("value", identifiersResult7);
        bundle.putBundle("RequestClids", bundle8);
        IdentifiersResult identifiersResult8 = this.f164949h;
        Bundle bundle9 = new Bundle();
        bundle9.putParcelable("value", identifiersResult8);
        bundle.putBundle(IronSourceConstants.TYPE_GAID, bundle9);
        IdentifiersResult identifiersResult9 = this.f164950i;
        Bundle bundle10 = new Bundle();
        bundle10.putParcelable("value", identifiersResult9);
        bundle.putBundle("HOAID", bundle10);
        IdentifiersResult identifiersResult10 = this.f164951j;
        Bundle bundle11 = new Bundle();
        bundle11.putParcelable("value", identifiersResult10);
        bundle.putBundle("YANDEX_ADV_ID", bundle11);
        IdentifiersResult identifiersResult11 = this.f164952k;
        Bundle bundle12 = new Bundle();
        bundle12.putParcelable("value", identifiersResult11);
        bundle.putBundle("CUSTOM_SDK_HOSTS", bundle12);
        bundle.putLong("ServerTimeOffset", this.f164953l);
        bundle.putLong("NextStartupTime", this.f164954m);
        C23774S9 c23774s9 = this.f164955n;
        Bundle bundle13 = new Bundle();
        bundle13.putParcelable("value", c23774s9);
        bundle.putBundle("features", bundle13);
        bundle.putBundle("module_configs", C24235ka.f165164C.m145381m().m143958h());
    }

    public final String toString() {
        return "ClientIdentifiersHolder{mUuidData=" + this.f164942a + ", mDeviceIdData=" + this.f164943b + ", mDeviceIdHashData=" + this.f164944c + ", mReportAdUrlData=" + this.f164945d + ", mGetAdUrlData=" + this.f164946e + ", mResponseClidsData=" + this.f164947f + ", mClientClidsForRequestData=" + this.f164948g + ", mGaidData=" + this.f164949h + ", mHoaidData=" + this.f164950i + ", yandexAdvIdData=" + this.f164951j + ", customSdkHostsData=" + this.f164952k + ", mServerTimeOffset=" + this.f164953l + ", nextStartupTime=" + this.f164954m + ", features=" + this.f164955n + ", modulesConfig=" + this.f164956o + '}';
    }
}
