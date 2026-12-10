package androidx.compose.foundation.lazy.grid;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "nestedPrefetchItemCount", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchStrategy;", "a", "(I)Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchStrategy;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LazyGridPrefetchStrategyKt {
    /* JADX INFO: renamed from: a */
    public static final LazyGridPrefetchStrategy m6027a(int i3) {
        return new DefaultLazyGridPrefetchStrategy(i3);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ LazyGridPrefetchStrategy m6028b(int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = 2;
        }
        return m6027a(i3);
    }
}
