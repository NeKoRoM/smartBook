package androidx.compose.p005ui.platform;

import android.view.View;
import androidx.compose.p005ui.InternalComposeUiApi;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"Landroidx/compose/ui/platform/WindowRecomposerPolicy;", "", "<init>", "()V", "Landroid/view/View;", "rootView", "Landroidx/compose/runtime/Recomposer;", "a", "(Landroid/view/View;)Landroidx/compose/runtime/Recomposer;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/ui/platform/WindowRecomposerFactory;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/concurrent/atomic/AtomicReference;", "factory", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@InternalComposeUiApi
public final class WindowRecomposerPolicy {

    /* JADX INFO: renamed from: a */
    public static final WindowRecomposerPolicy f29342a = new WindowRecomposerPolicy();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final AtomicReference factory = new AtomicReference(WindowRecomposerFactory.INSTANCE.m21454c());

    /* JADX INFO: renamed from: c */
    public static final int f29344c = 8;

    private WindowRecomposerPolicy() {
    }

    /* JADX INFO: renamed from: a */
    public final Recomposer m21455a(View rootView) {
        Recomposer recomposerMo21451a = ((WindowRecomposerFactory) factory.get()).mo21451a(rootView);
        WindowRecomposer_androidKt.m21464i(rootView, recomposerMo21451a);
        final Job jobM158294d = BuildersKt__Builders_commonKt.m158294d(GlobalScope.f180758b, HandlerDispatcherKt.m158681d(rootView.getHandler(), "windowRecomposer cleanup").mo158676G0(), null, new C1689xbfd085b3(recomposerMo21451a, rootView, null), 2, null);
        rootView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v2) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v2) {
                v2.removeOnAttachStateChangeListener(this);
                Job.DefaultImpls.m158513a(jobM158294d, null, 1, null);
            }
        });
        return recomposerMo21451a;
    }
}
