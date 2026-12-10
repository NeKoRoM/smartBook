package androidx.compose.runtime.internal;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImpl;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u001d\u0010\u000b\u001a\u00020\n*\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"", "bits", "slot", "a", "(II)I", "g", "(I)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/RecomposeScope;", "other", "", "f", "(Landroidx/compose/runtime/RecomposeScope;Landroidx/compose/runtime/RecomposeScope;)Z", "Landroidx/compose/runtime/Composer;", "composer", C14170v8.h.f104159W, "tracked", "", "block", "Landroidx/compose/runtime/internal/ComposableLambda;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/Composer;IZLjava/lang/Object;)Landroidx/compose/runtime/internal/ComposableLambda;", "c", "(IZLjava/lang/Object;)Landroidx/compose/runtime/internal/ComposableLambda;", "e", "(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;", "Ljava/lang/Object;", "lambdaKey", "runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ComposableLambdaKt {

    /* JADX INFO: renamed from: a */
    private static final Object f25651a = new Object();

    /* JADX INFO: renamed from: a */
    public static final int m16512a(int i3, int i4) {
        return i3 << (((i4 % 10) * 3) + 1);
    }

    /* JADX INFO: renamed from: b */
    public static final ComposableLambda m16513b(Composer composer, int i3, boolean z2, Object obj) {
        ComposableLambdaImpl composableLambdaImpl;
        composer.mo14913P(Integer.rotateLeft(i3, 1), f25651a);
        Object objMo14909L = composer.mo14909L();
        if (objMo14909L == Composer.INSTANCE.m14946a()) {
            composableLambdaImpl = new ComposableLambdaImpl(i3, z2, obj);
            composer.mo14902E(composableLambdaImpl);
        } else {
            Intrinsics.m151742h(objMo14909L, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            composableLambdaImpl = (ComposableLambdaImpl) objMo14909L;
            composableLambdaImpl.m16472R(obj);
        }
        composer.mo14918U();
        return composableLambdaImpl;
    }

    /* JADX INFO: renamed from: c */
    public static final ComposableLambda m16514c(int i3, boolean z2, Object obj) {
        return new ComposableLambdaImpl(i3, z2, obj);
    }

    /* JADX INFO: renamed from: d */
    public static final int m16515d(int i3) {
        return m16512a(2, i3);
    }

    /* JADX INFO: renamed from: e */
    public static final ComposableLambda m16516e(int i3, boolean z2, Object obj, Composer composer, int i4) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1573003438, i4, -1, "androidx.compose.runtime.internal.rememberComposableLambda (ComposableLambda.kt:628)");
        }
        Object objMo14909L = composer.mo14909L();
        if (objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new ComposableLambdaImpl(i3, z2, obj);
            composer.mo14902E(objMo14909L);
        }
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) objMo14909L;
        composableLambdaImpl.m16472R(obj);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return composableLambdaImpl;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m16517f(RecomposeScope recomposeScope, RecomposeScope recomposeScope2) {
        if (recomposeScope != null) {
            if ((recomposeScope instanceof RecomposeScopeImpl) && (recomposeScope2 instanceof RecomposeScopeImpl)) {
                RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) recomposeScope;
                if (!recomposeScopeImpl.m15421r() || Intrinsics.m151739e(recomposeScope, recomposeScope2) || Intrinsics.m151739e(recomposeScopeImpl.getAnchor(), ((RecomposeScopeImpl) recomposeScope2).getAnchor())) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static final int m16518g(int i3) {
        return m16512a(1, i3);
    }
}
