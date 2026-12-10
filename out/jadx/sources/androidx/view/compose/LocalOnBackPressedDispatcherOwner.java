package androidx.view.compose;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.view.C28412ViewTreeOnBackPressedDispatcherOwner;
import androidx.view.OnBackPressedDispatcherOwner;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00058G¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m150671d2 = {"Landroidx/activity/compose/LocalOnBackPressedDispatcherOwner;", "", "<init>", "()V", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/activity/OnBackPressedDispatcherOwner;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalOnBackPressedDispatcherOwner", "a", "(Landroidx/compose/runtime/Composer;I)Landroidx/activity/OnBackPressedDispatcherOwner;", "current", "activity-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LocalOnBackPressedDispatcherOwner {

    /* JADX INFO: renamed from: a */
    public static final LocalOnBackPressedDispatcherOwner f1515a = new LocalOnBackPressedDispatcherOwner();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final ProvidableCompositionLocal LocalOnBackPressedDispatcherOwner = CompositionLocalKt.m15172e(null, new Function0<OnBackPressedDispatcherOwner>() { // from class: androidx.activity.compose.LocalOnBackPressedDispatcherOwner$LocalOnBackPressedDispatcherOwner$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final OnBackPressedDispatcherOwner invoke() {
            return null;
        }
    }, 1, null);

    private LocalOnBackPressedDispatcherOwner() {
    }

    /* JADX INFO: renamed from: a */
    public final OnBackPressedDispatcherOwner m370a(Composer composer, int i3) {
        composer.mo14908K(-2068013981);
        OnBackPressedDispatcherOwner onBackPressedDispatcherOwnerM350a = (OnBackPressedDispatcherOwner) composer.mo14900C(LocalOnBackPressedDispatcherOwner);
        composer.mo14908K(1680121597);
        if (onBackPressedDispatcherOwnerM350a == null) {
            onBackPressedDispatcherOwnerM350a = C28412ViewTreeOnBackPressedDispatcherOwner.m350a((View) composer.mo14900C(AndroidCompositionLocals_androidKt.m21080k()));
        }
        composer.mo14919V();
        if (onBackPressedDispatcherOwnerM350a == null) {
            Object baseContext = (Context) composer.mo14900C(AndroidCompositionLocals_androidKt.m21076g());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof OnBackPressedDispatcherOwner) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            onBackPressedDispatcherOwnerM350a = (OnBackPressedDispatcherOwner) baseContext;
        }
        composer.mo14919V();
        return onBackPressedDispatcherOwnerM350a;
    }
}
