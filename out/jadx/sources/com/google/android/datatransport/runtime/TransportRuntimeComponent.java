package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.Component;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import java.io.Closeable;
import java.io.IOException;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
@Component
abstract class TransportRuntimeComponent implements Closeable {

    /* JADX INFO: loaded from: classes.dex */
    @Component.Builder
    interface Builder {
        /* JADX INFO: renamed from: a */
        Builder mo66785a(Context context);

        TransportRuntimeComponent build();
    }

    TransportRuntimeComponent() {
    }

    /* JADX INFO: renamed from: a */
    abstract EventStore mo66788a();

    /* JADX INFO: renamed from: b */
    abstract TransportRuntime mo66789b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        mo66788a().close();
    }
}
