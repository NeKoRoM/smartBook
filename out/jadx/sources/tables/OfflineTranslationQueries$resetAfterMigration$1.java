package tables;

import io.appmetrica.analytics.BuildConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.OfflineTranslationQueries", m151441f = "OfflineTranslationQueries.kt", m151442l = {BuildConfig.API_LEVEL}, m151443m = "resetAfterMigration")
final class OfflineTranslationQueries$resetAfterMigration$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194924l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194925m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ OfflineTranslationQueries f194926n;

    /* JADX INFO: renamed from: o */
    int f194927o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineTranslationQueries$resetAfterMigration$1(OfflineTranslationQueries offlineTranslationQueries, Continuation continuation) {
        super(continuation);
        this.f194926n = offlineTranslationQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194925m = obj;
        this.f194927o |= Integer.MIN_VALUE;
        return this.f194926n.m167769W(null, this);
    }
}
