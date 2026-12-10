package androidx.core.content;

import android.content.LocusId;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes.dex */
public final class LocusIdCompat {

    /* JADX INFO: renamed from: a */
    private final String f35382a;

    /* JADX INFO: renamed from: b */
    private final LocusId f35383b;

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static class Api29Impl {
        /* JADX INFO: renamed from: a */
        static LocusId m26922a(String str) {
            return new LocusId(str);
        }

        /* JADX INFO: renamed from: b */
        static String m26923b(LocusId locusId) {
            return locusId.getId();
        }
    }

    public LocusIdCompat(String str) {
        this.f35382a = (String) Preconditions.m27674l(str, "id cannot be empty");
        if (Build.VERSION.SDK_INT >= 29) {
            this.f35383b = Api29Impl.m26922a(str);
        } else {
            this.f35383b = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m26919a() {
        return this.f35382a.length() + "_chars";
    }

    /* JADX INFO: renamed from: c */
    public static LocusIdCompat m26920c(LocusId locusId) {
        Preconditions.m27671i(locusId, "locusId cannot be null");
        return new LocusIdCompat((String) Preconditions.m27674l(Api29Impl.m26923b(locusId), "id cannot be empty"));
    }

    /* JADX INFO: renamed from: b */
    public LocusId m26921b() {
        return this.f35383b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LocusIdCompat.class != obj.getClass()) {
            return false;
        }
        LocusIdCompat locusIdCompat = (LocusIdCompat) obj;
        String str = this.f35382a;
        if (str == null) {
            return locusIdCompat.f35382a == null;
        }
        return str.equals(locusIdCompat.f35382a);
    }

    public int hashCode() {
        String str = this.f35382a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LocusIdCompat[" + m26919a() + C14170v8.i.f104248e;
    }
}
