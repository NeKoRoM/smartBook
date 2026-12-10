package androidx.compose.foundation.lazy.grid;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "currentLineSpan", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "a", "(I)J", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyGridSpanKt {
    /* JADX INFO: renamed from: a */
    public static final long m6043a(int i3) {
        if (i3 > 0) {
            return GridItemSpan.m5912b(i3);
        }
        throw new IllegalArgumentException("The span value should be higher than 0");
    }
}
