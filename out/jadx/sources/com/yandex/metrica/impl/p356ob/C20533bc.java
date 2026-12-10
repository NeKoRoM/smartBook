package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bc */
/* JADX INFO: loaded from: classes4.dex */
public class C20533bc {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final C20505ac f147087a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final EnumC20605e1 f147088b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final String f147089c;

    public C20533bc() {
        this(null, EnumC20605e1.UNKNOWN, "identifier info has never been updated");
    }

    public C20533bc(@Nullable C20505ac c20505ac, @NonNull EnumC20605e1 enumC20605e1, @Nullable String str) {
        this.f147087a = c20505ac;
        this.f147088b = enumC20605e1;
        this.f147089c = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m131858a() {
        C20505ac c20505ac = this.f147087a;
        return (c20505ac == null || TextUtils.isEmpty(c20505ac.f146999b)) ? false : true;
    }

    public String toString() {
        return "AdTrackingInfoResult{mAdTrackingInfo=" + this.f147087a + ", mStatus=" + this.f147088b + ", mErrorExplanation='" + this.f147089c + "'}";
    }
}
