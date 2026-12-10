package androidx.compose.p005ui.text.font;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.text.font.AsyncFontListLoader", m151441f = "FontListFontFamilyTypefaceAdapter.kt", m151442l = {304}, m151443m = "loadWithTimeoutOrNull$ui_text_release")
final class AsyncFontListLoader$loadWithTimeoutOrNull$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f30122l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f30123m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AsyncFontListLoader f30124n;

    /* JADX INFO: renamed from: o */
    int f30125o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncFontListLoader$loadWithTimeoutOrNull$1(AsyncFontListLoader asyncFontListLoader, Continuation continuation) {
        super(continuation);
        this.f30124n = asyncFontListLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f30123m = obj;
        this.f30125o |= Integer.MIN_VALUE;
        return this.f30124n.m22766m(null, this);
    }
}
