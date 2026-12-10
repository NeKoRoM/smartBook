package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class ComplianceData {

    /* JADX INFO: loaded from: classes9.dex */
    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract ComplianceData mo66663a();

        /* JADX INFO: renamed from: b */
        public abstract Builder mo66664b(ExternalPrivacyContext externalPrivacyContext);

        /* JADX INFO: renamed from: c */
        public abstract Builder mo66665c(ProductIdOrigin productIdOrigin);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public enum ProductIdOrigin {
        NOT_SET(0),
        EVENT_OVERRIDE(5);


        /* JADX INFO: renamed from: f */
        private static final SparseArray f72898f;

        /* JADX INFO: renamed from: b */
        private final int f72900b;

        static {
            ProductIdOrigin productIdOrigin = NOT_SET;
            ProductIdOrigin productIdOrigin2 = EVENT_OVERRIDE;
            SparseArray sparseArray = new SparseArray();
            f72898f = sparseArray;
            sparseArray.put(0, productIdOrigin);
            sparseArray.put(5, productIdOrigin2);
        }

        ProductIdOrigin(int i3) {
            this.f72900b = i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Builder m66720a() {
        return new AutoValue_ComplianceData.Builder();
    }

    /* JADX INFO: renamed from: b */
    public abstract ExternalPrivacyContext mo66661b();

    /* JADX INFO: renamed from: c */
    public abstract ProductIdOrigin mo66662c();
}
