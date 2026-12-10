package androidx.compose.runtime;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\"\u0011\u0010\t\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0011\u0010\r\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"", "c", "()V", "Landroidx/compose/runtime/CompositionContext;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/CompositionContext;", "Landroidx/compose/runtime/RecomposeScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/RecomposeScope;", "currentRecomposeScope", "", "a", "(Landroidx/compose/runtime/Composer;I)I", "currentCompositeKeyHash", "runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ComposablesKt {
    /* JADX INFO: renamed from: a */
    public static final int m14891a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(524444915, i3, -1, "androidx.compose.runtime.<get-currentCompositeKeyHash> (Composables.kt:228)");
        }
        int iMo14917T = composer.mo14917T();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return iMo14917T;
    }

    /* JADX INFO: renamed from: b */
    public static final RecomposeScope m14892b(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(394957799, i3, -1, "androidx.compose.runtime.<get-currentRecomposeScope> (Composables.kt:196)");
        }
        RecomposeScope recomposeScopeMo14906I = composer.mo14906I();
        if (recomposeScopeMo14906I == null) {
            throw new IllegalStateException("no recompose scope found");
        }
        composer.mo14932m(recomposeScopeMo14906I);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return recomposeScopeMo14906I;
    }

    /* JADX INFO: renamed from: c */
    public static final void m14893c() {
        throw new IllegalStateException("Invalid applier");
    }

    /* JADX INFO: renamed from: d */
    public static final CompositionContext m14894d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1165786124, i3, -1, "androidx.compose.runtime.rememberCompositionContext (Composables.kt:484)");
        }
        CompositionContext compositionContextMo14934o = composer.mo14934o();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return compositionContextMo14934o;
    }
}
