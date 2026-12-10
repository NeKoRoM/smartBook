package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.BitmapLoader;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class DataSourceBitmapLoader implements BitmapLoader {

    /* JADX INFO: renamed from: a */
    public static final Supplier f80027a = Suppliers.m79369a(new Supplier() { // from class: com.google.android.exoplayer2.upstream.e
        @Override // com.google.common.base.Supplier
        public final Object get() {
            return DataSourceBitmapLoader.m73283b();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ListeningExecutorService m73283b() {
        return MoreExecutors.m82165c(Executors.newSingleThreadExecutor());
    }
}
