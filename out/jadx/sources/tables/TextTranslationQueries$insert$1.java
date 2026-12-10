package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.TextTranslationQueries", m151441f = "TextTranslationQueries.kt", m151442l = {123}, m151443m = "insert")
final class TextTranslationQueries$insert$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f195084l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f195085m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TextTranslationQueries f195086n;

    /* JADX INFO: renamed from: o */
    int f195087o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextTranslationQueries$insert$1(TextTranslationQueries textTranslationQueries, Continuation continuation) {
        super(continuation);
        this.f195086n = textTranslationQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f195085m = obj;
        this.f195087o |= Integer.MIN_VALUE;
        return this.f195086n.m168017M(null, null, null, null, 0L, this);
    }
}
