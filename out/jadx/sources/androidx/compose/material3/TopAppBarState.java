package androidx.compose.material3;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u001cB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R+\u0010\u000f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR+\u0010\u0012\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\nR$\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0017\u0010\u000eR\u0011\u0010\u0019\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\t\u0010\fR\u0011\u0010\u001b\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\f¨\u0006\u001d"}, m150671d2 = {"Landroidx/compose/material3/TopAppBarState;", "", "", "initialHeightOffsetLimit", "initialHeightOffset", "initialContentOffset", "<init>", "(FFF)V", "<set-?>", "a", "Landroidx/compose/runtime/MutableFloatState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()F", "h", "(F)V", "heightOffsetLimit", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "contentOffset", "Landroidx/compose/runtime/MutableFloatState;", "c", "_heightOffset", "newOffset", "g", "heightOffset", "collapsedFraction", "e", "overlappedFraction", "Companion", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@SourceDebugExtension
public final class TopAppBarState {

    /* JADX INFO: renamed from: e */
    private static final Saver f21935e = ListSaverKt.m16547a(new Function2<SaverScope, TopAppBarState, List<? extends Float>>() { // from class: androidx.compose.material3.TopAppBarState$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke(SaverScope saverScope, TopAppBarState topAppBarState) {
            return CollectionsKt.m151045q(Float.valueOf(topAppBarState.m13436d()), Float.valueOf(topAppBarState.m13435c()), Float.valueOf(topAppBarState.m13434b()));
        }
    }, new Function1<List<? extends Float>, TopAppBarState>() { // from class: androidx.compose.material3.TopAppBarState$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TopAppBarState invoke(List list) {
            return new TopAppBarState(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue(), ((Number) list.get(2)).floatValue());
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableFloatState heightOffsetLimit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableFloatState contentOffset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private MutableFloatState _heightOffset;

    public TopAppBarState(float f3, float f4, float f5) {
        this.heightOffsetLimit = PrimitiveSnapshotStateKt.m15370a(f3);
        this.contentOffset = PrimitiveSnapshotStateKt.m15370a(f5);
        this._heightOffset = PrimitiveSnapshotStateKt.m15370a(f4);
    }

    /* JADX INFO: renamed from: a */
    public final float m13433a() {
        if (m13436d() == 0.0f) {
            return 0.0f;
        }
        return m13435c() / m13436d();
    }

    /* JADX INFO: renamed from: b */
    public final float m13434b() {
        return this.contentOffset.mo15227c();
    }

    /* JADX INFO: renamed from: c */
    public final float m13435c() {
        return this._heightOffset.mo15227c();
    }

    /* JADX INFO: renamed from: d */
    public final float m13436d() {
        return this.heightOffsetLimit.mo15227c();
    }

    /* JADX INFO: renamed from: e */
    public final float m13437e() {
        if (m13436d() == 0.0f) {
            return 0.0f;
        }
        return 1 - (RangesKt.m151911l(m13436d() - m13434b(), m13436d(), 0.0f) / m13436d());
    }

    /* JADX INFO: renamed from: f */
    public final void m13438f(float f3) {
        this.contentOffset.mo15325o(f3);
    }

    /* JADX INFO: renamed from: g */
    public final void m13439g(float f3) {
        this._heightOffset.mo15325o(RangesKt.m151911l(f3, m13436d(), 0.0f));
    }

    /* JADX INFO: renamed from: h */
    public final void m13440h(float f3) {
        this.heightOffsetLimit.mo15325o(f3);
    }
}
