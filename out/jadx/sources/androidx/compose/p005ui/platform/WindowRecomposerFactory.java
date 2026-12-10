package androidx.compose.p005ui.platform;

import android.view.View;
import androidx.compose.p005ui.InternalComposeUiApi;
import androidx.compose.runtime.Recomposer;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bç\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/platform/WindowRecomposerFactory;", "", "Landroid/view/View;", "windowRootView", "Landroidx/compose/runtime/Recomposer;", "a", "(Landroid/view/View;)Landroidx/compose/runtime/Recomposer;", "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@InternalComposeUiApi
public interface WindowRecomposerFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f29340a;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\u00020\u00048\u0006¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/platform/WindowRecomposerFactory$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/platform/WindowRecomposerFactory;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/platform/WindowRecomposerFactory;", "c", "()Landroidx/compose/ui/platform/WindowRecomposerFactory;", "getLifecycleAware$annotations", "LifecycleAware", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f29340a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final WindowRecomposerFactory LifecycleAware = new WindowRecomposerFactory() { // from class: androidx.compose.ui.platform.v0
            @Override // androidx.compose.p005ui.platform.WindowRecomposerFactory
            /* JADX INFO: renamed from: a */
            public final Recomposer mo21451a(View view) {
                return WindowRecomposerFactory.Companion.m21453b(view);
            }
        };

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static final Recomposer m21453b(View view) {
            return WindowRecomposer_androidKt.m21458c(view, null, null, 3, null);
        }

        /* JADX INFO: renamed from: c */
        public final WindowRecomposerFactory m21454c() {
            return LifecycleAware;
        }
    }

    /* JADX INFO: renamed from: a */
    Recomposer mo21451a(View windowRootView);
}
