package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.OfflineTranslationQueries", m151441f = "OfflineTranslationQueries.kt", m151442l = {97}, m151443m = "clear")
final class OfflineTranslationQueries$clear$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194912l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194913m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ OfflineTranslationQueries f194914n;

    /* JADX INFO: renamed from: o */
    int f194915o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineTranslationQueries$clear$1(OfflineTranslationQueries offlineTranslationQueries, Continuation continuation) {
        super(continuation);
        this.f194914n = offlineTranslationQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194913m = obj;
        this.f194915o |= Integer.MIN_VALUE;
        return this.f194914n.m167762G(this);
    }
}
