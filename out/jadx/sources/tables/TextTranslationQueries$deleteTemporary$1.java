package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.TextTranslationQueries", m151441f = "TextTranslationQueries.kt", m151442l = {102}, m151443m = "deleteTemporary")
final class TextTranslationQueries$deleteTemporary$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f195080l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f195081m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TextTranslationQueries f195082n;

    /* JADX INFO: renamed from: o */
    int f195083o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextTranslationQueries$deleteTemporary$1(TextTranslationQueries textTranslationQueries, Continuation continuation) {
        super(continuation);
        this.f195082n = textTranslationQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f195081m = obj;
        this.f195083o |= Integer.MIN_VALUE;
        return this.f195082n.m168012C(this);
    }
}
