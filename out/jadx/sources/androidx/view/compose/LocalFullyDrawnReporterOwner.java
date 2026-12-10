package androidx.view.compose;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.view.FullyDrawnReporterOwner;
import androidx.view.View;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00058G¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m150671d2 = {"Landroidx/activity/compose/LocalFullyDrawnReporterOwner;", "", "<init>", "()V", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/activity/FullyDrawnReporterOwner;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalFullyDrawnReporterOwner", "a", "(Landroidx/compose/runtime/Composer;I)Landroidx/activity/FullyDrawnReporterOwner;", "current", "activity-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LocalFullyDrawnReporterOwner {

    /* JADX INFO: renamed from: a */
    public static final LocalFullyDrawnReporterOwner f1512a = new LocalFullyDrawnReporterOwner();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final ProvidableCompositionLocal LocalFullyDrawnReporterOwner = CompositionLocalKt.m15172e(null, new Function0<FullyDrawnReporterOwner>() { // from class: androidx.activity.compose.LocalFullyDrawnReporterOwner$LocalFullyDrawnReporterOwner$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final FullyDrawnReporterOwner invoke() {
            return null;
        }
    }, 1, null);

    private LocalFullyDrawnReporterOwner() {
    }

    /* JADX INFO: renamed from: a */
    public final FullyDrawnReporterOwner m368a(Composer composer, int i3) {
        composer.mo14908K(540186968);
        FullyDrawnReporterOwner fullyDrawnReporterOwnerM346a = (FullyDrawnReporterOwner) composer.mo14900C(LocalFullyDrawnReporterOwner);
        composer.mo14908K(1606493384);
        if (fullyDrawnReporterOwnerM346a == null) {
            fullyDrawnReporterOwnerM346a = View.m346a((android.view.View) composer.mo14900C(AndroidCompositionLocals_androidKt.m21080k()));
        }
        composer.mo14919V();
        if (fullyDrawnReporterOwnerM346a == null) {
            Object baseContext = (Context) composer.mo14900C(AndroidCompositionLocals_androidKt.m21076g());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof FullyDrawnReporterOwner) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            fullyDrawnReporterOwnerM346a = (FullyDrawnReporterOwner) baseContext;
        }
        composer.mo14919V();
        return fullyDrawnReporterOwnerM346a;
    }
}
