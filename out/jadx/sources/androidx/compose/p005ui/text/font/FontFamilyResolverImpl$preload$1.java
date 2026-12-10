package androidx.compose.p005ui.text.font;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.text.font.FontFamilyResolverImpl", m151441f = "FontFamilyResolver.kt", m151442l = {45}, m151443m = "preload")
final class FontFamilyResolverImpl$preload$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f30166l;

    /* JADX INFO: renamed from: m */
    Object f30167m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f30168n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FontFamilyResolverImpl f30169o;

    /* JADX INFO: renamed from: p */
    int f30170p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontFamilyResolverImpl$preload$1(FontFamilyResolverImpl fontFamilyResolverImpl, Continuation continuation) {
        super(continuation);
        this.f30169o = fontFamilyResolverImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f30168n = obj;
        this.f30170p |= Integer.MIN_VALUE;
        return this.f30169o.m22805g(null, this);
    }
}
