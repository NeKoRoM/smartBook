package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Sl */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC23786Sl {
    /* JADX INFO: renamed from: a */
    public final ProtobufStateStorage<Object> m144573a(@NonNull Context context) {
        return mo144352a(context, mo144353c(context));
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public abstract ProtobufStateStorage<Object> mo144352a(@NonNull Context context, @NonNull IBinaryDataHelper iBinaryDataHelper);

    /* JADX INFO: renamed from: b */
    public final ProtobufStateStorage<Object> m144574b(@NonNull Context context) {
        return mo144352a(context, mo144354d(context));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public abstract IBinaryDataHelper mo144353c(@NonNull Context context);

    @NonNull
    /* JADX INFO: renamed from: d */
    public abstract IBinaryDataHelper mo144354d(@NonNull Context context);
}
