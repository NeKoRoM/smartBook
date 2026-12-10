package androidx.media3.datasource;

import androidx.media3.common.util.BitmapLoader;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class DataSourceBitmapLoader implements BitmapLoader {

    /* JADX INFO: renamed from: a */
    public static final Supplier f40066a = Suppliers.m79369a(new Supplier() { // from class: androidx.media3.datasource.b
        @Override // com.google.common.base.Supplier
        public final Object get() {
            return DataSourceBitmapLoader.m33118b();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ListeningExecutorService m33118b() {
        return MoreExecutors.m82165c(Executors.newSingleThreadExecutor());
    }
}
