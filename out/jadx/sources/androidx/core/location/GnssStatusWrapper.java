package androidx.core.location;

import android.location.GnssStatus;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi
@RestrictTo
class GnssStatusWrapper extends GnssStatusCompat {

    /* JADX INFO: renamed from: a */
    private final GnssStatus f35581a;

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static float m27291a(GnssStatus gnssStatus, int i3) {
            return gnssStatus.getCarrierFrequencyHz(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static boolean m27292b(GnssStatus gnssStatus, int i3) {
            return gnssStatus.hasCarrierFrequencyHz(i3);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    static class Api30Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static float m27293a(GnssStatus gnssStatus, int i3) {
            return gnssStatus.getBasebandCn0DbHz(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static boolean m27294b(GnssStatus gnssStatus, int i3) {
            return gnssStatus.hasBasebandCn0DbHz(i3);
        }
    }

    GnssStatusWrapper(Object obj) {
        this.f35581a = AbstractC1969b.m27396a(Preconditions.m27670h(AbstractC1969b.m27396a(obj)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GnssStatusWrapper) {
            return this.f35581a.equals(((GnssStatusWrapper) obj).f35581a);
        }
        return false;
    }

    public int hashCode() {
        return this.f35581a.hashCode();
    }
}
