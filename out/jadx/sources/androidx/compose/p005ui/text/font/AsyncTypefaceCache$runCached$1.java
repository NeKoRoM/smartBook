package androidx.compose.p005ui.text.font;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.text.font.AsyncTypefaceCache", m151441f = "FontListFontFamilyTypefaceAdapter.kt", m151442l = {398}, m151443m = "runCached")
final class AsyncTypefaceCache$runCached$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f30136l;

    /* JADX INFO: renamed from: m */
    Object f30137m;

    /* JADX INFO: renamed from: n */
    boolean f30138n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f30139o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AsyncTypefaceCache f30140p;

    /* JADX INFO: renamed from: q */
    int f30141q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTypefaceCache$runCached$1(AsyncTypefaceCache asyncTypefaceCache, Continuation continuation) {
        super(continuation);
        this.f30140p = asyncTypefaceCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f30139o = obj;
        this.f30141q |= Integer.MIN_VALUE;
        return this.f30140p.m22773g(null, null, false, null, this);
    }
}
