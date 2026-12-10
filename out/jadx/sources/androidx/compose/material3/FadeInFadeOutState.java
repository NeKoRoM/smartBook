package androidx.compose.material3;

import androidx.compose.runtime.RecomposeScope;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR.\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0019\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/material3/FadeInFadeOutState;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "<init>", "()V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)V", "current", "", "Landroidx/compose/material3/FadeInFadeOutAnimationItem;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "items", "Landroidx/compose/runtime/RecomposeScope;", "c", "Landroidx/compose/runtime/RecomposeScope;", "()Landroidx/compose/runtime/RecomposeScope;", "e", "(Landroidx/compose/runtime/RecomposeScope;)V", "scope", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class FadeInFadeOutState<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Object current = new Object();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List items = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private RecomposeScope scope;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Object getCurrent() {
        return this.current;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final RecomposeScope getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: d */
    public final void m11781d(Object obj) {
        this.current = obj;
    }

    /* JADX INFO: renamed from: e */
    public final void m11782e(RecomposeScope recomposeScope) {
        this.scope = recomposeScope;
    }
}
