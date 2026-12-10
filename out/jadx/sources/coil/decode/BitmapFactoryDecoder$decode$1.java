package coil.decode;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "coil.decode.BitmapFactoryDecoder", m151441f = "BitmapFactoryDecoder.kt", m151442l = {232, 46}, m151443m = "decode")
final class BitmapFactoryDecoder$decode$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f49922l;

    /* JADX INFO: renamed from: m */
    Object f49923m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f49924n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ BitmapFactoryDecoder f49925o;

    /* JADX INFO: renamed from: p */
    int f49926p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BitmapFactoryDecoder$decode$1(BitmapFactoryDecoder bitmapFactoryDecoder, Continuation continuation) {
        super(continuation);
        this.f49925o = bitmapFactoryDecoder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f49924n = obj;
        this.f49926p |= Integer.MIN_VALUE;
        return this.f49925o.mo42870a(this);
    }
}
