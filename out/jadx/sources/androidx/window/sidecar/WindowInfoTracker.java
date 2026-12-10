package androidx.window.sidecar;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.window.extensions.layout.WindowLayoutComponent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\bJ\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m150671d2 = {"Landroidx/window/layout/WindowInfoTracker;", "", "Landroid/app/Activity;", "activity", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/window/layout/WindowLayoutInfo;", "a", "(Landroid/app/Activity;)Lkotlinx/coroutines/flow/Flow;", "Companion", "window_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public interface WindowInfoTracker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f48610a;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Landroidx/window/layout/WindowInfoTracker$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/window/layout/WindowInfoTracker;", "a", "(Landroid/content/Context;)Landroidx/window/layout/WindowInfoTracker;", "Landroidx/window/layout/WindowBackend;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Landroidx/window/layout/WindowBackend;", "", "Z", "DEBUG", "", "c", "Ljava/lang/String;", "TAG", "Landroidx/window/layout/WindowInfoTrackerDecorator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/window/layout/WindowInfoTrackerDecorator;", "decorator", "window_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final boolean DEBUG = false;

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f48610a = new Companion();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final String TAG = Reflection.m151767b(WindowInfoTracker.class).mo151714I();

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static WindowInfoTrackerDecorator decorator = EmptyDecorator.f48536a;

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final WindowInfoTracker m41781a(Context context) {
            Intrinsics.m151744j(context, "context");
            return decorator.mo41693a(new WindowInfoTrackerImpl(WindowMetricsCalculatorCompat.f48629a, m41782b(context)));
        }

        /* JADX INFO: renamed from: b */
        public final WindowBackend m41782b(Context context) {
            Intrinsics.m151744j(context, "context");
            ExtensionWindowLayoutInfoBackend extensionWindowLayoutInfoBackend = null;
            try {
                WindowLayoutComponent windowLayoutComponentM41735m = SafeWindowLayoutComponentProvider.f48566a.m41735m();
                if (windowLayoutComponentM41735m != null) {
                    extensionWindowLayoutInfoBackend = new ExtensionWindowLayoutInfoBackend(windowLayoutComponentM41735m);
                }
            } catch (Throwable unused) {
                if (DEBUG) {
                    Log.d(TAG, "Failed to load WindowExtensions");
                }
            }
            return extensionWindowLayoutInfoBackend == null ? SidecarWindowBackend.INSTANCE.m41771a(context) : extensionWindowLayoutInfoBackend;
        }
    }

    /* JADX INFO: renamed from: a */
    Flow mo41780a(Activity activity);
}
