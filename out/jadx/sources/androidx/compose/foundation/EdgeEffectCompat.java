package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\t*\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u0010*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u0010*\u00020\u00062\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0018\u001a\u00020\t*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/foundation/EdgeEffectCompat;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/widget/EdgeEffect;", "a", "(Landroid/content/Context;)Landroid/widget/EdgeEffect;", "", "deltaDistance", "displacement", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/widget/EdgeEffect;FF)F", "", "velocity", "", "c", "(Landroid/widget/EdgeEffect;I)V", "delta", "e", "(Landroid/widget/EdgeEffect;F)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/widget/EdgeEffect;)F", "distanceCompat", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class EdgeEffectCompat {

    /* JADX INFO: renamed from: a */
    public static final EdgeEffectCompat f5772a = new EdgeEffectCompat();

    private EdgeEffectCompat() {
    }

    /* JADX INFO: renamed from: a */
    public final EdgeEffect m4016a(Context context) {
        return Build.VERSION.SDK_INT >= 31 ? Api31Impl.f5494a.m3846a(context, null) : new GlowEdgeEffectCompat(context);
    }

    /* JADX INFO: renamed from: b */
    public final float m4017b(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return Api31Impl.f5494a.m3847b(edgeEffect);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: c */
    public final void m4018c(EdgeEffect edgeEffect, int i3) {
        if (Build.VERSION.SDK_INT >= 31) {
            edgeEffect.onAbsorb(i3);
        } else if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(i3);
        }
    }

    /* JADX INFO: renamed from: d */
    public final float m4019d(EdgeEffect edgeEffect, float f3, float f4) {
        if (Build.VERSION.SDK_INT >= 31) {
            return Api31Impl.f5494a.m3848c(edgeEffect, f3, f4);
        }
        edgeEffect.onPull(f3, f4);
        return f3;
    }

    /* JADX INFO: renamed from: e */
    public final void m4020e(EdgeEffect edgeEffect, float f3) {
        if (edgeEffect instanceof GlowEdgeEffectCompat) {
            ((GlowEdgeEffectCompat) edgeEffect).m4080a(f3);
        } else {
            edgeEffect.onRelease();
        }
    }
}
