package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes7.dex */
@AutoValue
public abstract class CreationContext {
    /* JADX INFO: renamed from: a */
    public static CreationContext m66843a(Context context, Clock clock, Clock clock2, String str) {
        return new AutoValue_CreationContext(context, clock, clock2, str);
    }

    /* JADX INFO: renamed from: b */
    public abstract Context mo66834b();

    /* JADX INFO: renamed from: c */
    public abstract String mo66835c();

    /* JADX INFO: renamed from: d */
    public abstract Clock mo66836d();

    /* JADX INFO: renamed from: e */
    public abstract Clock mo66837e();
}
