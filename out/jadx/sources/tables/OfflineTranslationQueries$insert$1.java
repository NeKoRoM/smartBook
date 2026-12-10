package tables;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.OfflineTranslationQueries", m151441f = "OfflineTranslationQueries.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_SPLICE_INFO}, m151443m = "insert")
final class OfflineTranslationQueries$insert$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194920l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194921m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ OfflineTranslationQueries f194922n;

    /* JADX INFO: renamed from: o */
    int f194923o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineTranslationQueries$insert$1(OfflineTranslationQueries offlineTranslationQueries, Continuation continuation) {
        super(continuation);
        this.f194922n = offlineTranslationQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194921m = obj;
        this.f194923o |= Integer.MIN_VALUE;
        return this.f194922n.m167765N(null, null, null, null, this);
    }
}
