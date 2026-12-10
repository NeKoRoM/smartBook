package androidx.p504lifecycle;

import androidx.p504lifecycle.viewmodel.internal.ViewModelImpl;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0003J\u001d\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0010*\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Landroidx/lifecycle/ViewModel;", "", "<init>", "()V", "", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", C14170v8.h.f104159W, "Ljava/lang/AutoCloseable;", "closeable", "c", "(Ljava/lang/String;Ljava/lang/AutoCloseable;)V", "Ljava/io/Closeable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/Closeable;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "e", "(Ljava/lang/String;)Ljava/lang/AutoCloseable;", "Landroidx/lifecycle/viewmodel/internal/ViewModelImpl;", "Landroidx/lifecycle/viewmodel/internal/ViewModelImpl;", "impl", "lifecycle-viewmodel_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class ViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ViewModelImpl impl = new ViewModelImpl();

    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m31471b(Closeable closeable) {
        Intrinsics.m151744j(closeable, "closeable");
        ViewModelImpl viewModelImpl = this.impl;
        if (viewModelImpl != null) {
            viewModelImpl.m31569d(closeable);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m31472c(String key, AutoCloseable closeable) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(closeable, "closeable");
        ViewModelImpl viewModelImpl = this.impl;
        if (viewModelImpl != null) {
            viewModelImpl.m31570e(key, closeable);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m31473d() {
        ViewModelImpl viewModelImpl = this.impl;
        if (viewModelImpl != null) {
            viewModelImpl.m31571f();
        }
        mo31059f();
    }

    /* JADX INFO: renamed from: e */
    public final AutoCloseable m31474e(String key) {
        Intrinsics.m151744j(key, "key");
        ViewModelImpl viewModelImpl = this.impl;
        if (viewModelImpl != null) {
            return viewModelImpl.m31572h(key);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    protected void mo31059f() {
    }
}
