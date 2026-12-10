package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes9.dex */
@AutoValue
abstract class SendRequest {

    /* JADX INFO: loaded from: classes2.dex */
    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract SendRequest mo66771a();

        /* JADX INFO: renamed from: b */
        abstract Builder mo66772b(Encoding encoding);

        /* JADX INFO: renamed from: c */
        abstract Builder mo66773c(Event event);

        /* JADX INFO: renamed from: d */
        abstract Builder mo66774d(Transformer transformer);

        /* JADX INFO: renamed from: e */
        public abstract Builder mo66775e(TransportContext transportContext);

        /* JADX INFO: renamed from: f */
        public abstract Builder mo66776f(String str);
    }

    SendRequest() {
    }

    /* JADX INFO: renamed from: a */
    public static Builder m66809a() {
        return new AutoValue_SendRequest.Builder();
    }

    /* JADX INFO: renamed from: b */
    public abstract Encoding mo66766b();

    /* JADX INFO: renamed from: c */
    abstract Event mo66767c();

    /* JADX INFO: renamed from: d */
    public byte[] m66810d() {
        return (byte[]) mo66768e().apply(mo66767c().mo66578c());
    }

    /* JADX INFO: renamed from: e */
    abstract Transformer mo66768e();

    /* JADX INFO: renamed from: f */
    public abstract TransportContext mo66769f();

    /* JADX INFO: renamed from: g */
    public abstract String mo66770g();
}
