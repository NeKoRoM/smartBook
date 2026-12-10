package com.google.firebase.remoteconfig.interop.rollouts;

import com.google.auto.value.AutoValue;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
@Encodable
public abstract class RolloutAssignment {

    /* JADX INFO: renamed from: a */
    public static final DataEncoder f92073a = new JsonDataEncoderBuilder().m84971i(AutoRolloutAssignmentEncoder.f92054a).m84970h();

    /* JADX INFO: loaded from: classes7.dex */
    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract RolloutAssignment mo86650a();

        /* JADX INFO: renamed from: b */
        public abstract Builder mo86651b(String str);

        /* JADX INFO: renamed from: c */
        public abstract Builder mo86652c(String str);

        /* JADX INFO: renamed from: d */
        public abstract Builder mo86653d(String str);

        /* JADX INFO: renamed from: e */
        public abstract Builder mo86654e(long j3);

        /* JADX INFO: renamed from: f */
        public abstract Builder mo86655f(String str);
    }

    /* JADX INFO: renamed from: a */
    public static Builder m86657a() {
        return new AutoValue_RolloutAssignment.Builder();
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo86645b();

    /* JADX INFO: renamed from: c */
    public abstract String mo86646c();

    /* JADX INFO: renamed from: d */
    public abstract String mo86647d();

    /* JADX INFO: renamed from: e */
    public abstract long mo86648e();

    /* JADX INFO: renamed from: f */
    public abstract String mo86649f();
}
