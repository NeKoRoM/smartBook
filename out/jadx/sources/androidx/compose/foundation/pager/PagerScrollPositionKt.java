package androidx.compose.foundation.pager;

import kotlin.Metadata;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/foundation/pager/PagerState;", "", "a", "(Landroidx/compose/foundation/pager/PagerState;)J", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PagerScrollPositionKt {
    /* JADX INFO: renamed from: a */
    public static final long m6717a(PagerState pagerState) {
        return (((long) pagerState.m6772u()) * ((long) pagerState.m6751G())) + MathKt.m151833f(pagerState.m6773v() * pagerState.m6751G());
    }
}
