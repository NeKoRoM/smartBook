package androidx.loader.app;

import android.os.Bundle;
import androidx.loader.content.Loader;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelStoreOwner;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LoaderManager {

    /* JADX INFO: loaded from: classes12.dex */
    public interface LoaderCallbacks<D> {
        Loader onCreateLoader(int i3, Bundle bundle);

        void onLoadFinished(Loader loader, Object obj);

        void onLoaderReset(Loader loader);
    }

    /* JADX INFO: renamed from: b */
    public static LoaderManager m31579b(LifecycleOwner lifecycleOwner) {
        return new LoaderManagerImpl(lifecycleOwner, ((ViewModelStoreOwner) lifecycleOwner).getViewModelStore());
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo31580a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* JADX INFO: renamed from: c */
    public abstract Loader mo31581c(int i3, Bundle bundle, LoaderCallbacks loaderCallbacks);

    /* JADX INFO: renamed from: d */
    public abstract void mo31582d();
}
