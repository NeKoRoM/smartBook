package androidx.compose.p005ui.text.font;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.text.font.AsyncFontListLoader", m151441f = "FontListFontFamilyTypefaceAdapter.kt", m151442l = {272, 285}, m151443m = "load")
final class AsyncFontListLoader$load$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f30111l;

    /* JADX INFO: renamed from: m */
    Object f30112m;

    /* JADX INFO: renamed from: n */
    Object f30113n;

    /* JADX INFO: renamed from: o */
    int f30114o;

    /* JADX INFO: renamed from: p */
    int f30115p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f30116q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ AsyncFontListLoader f30117r;

    /* JADX INFO: renamed from: s */
    int f30118s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncFontListLoader$load$1(AsyncFontListLoader asyncFontListLoader, Continuation continuation) {
        super(continuation);
        this.f30117r = asyncFontListLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f30116q = obj;
        this.f30118s |= Integer.MIN_VALUE;
        return this.f30117r.m22765l(this);
    }
}
