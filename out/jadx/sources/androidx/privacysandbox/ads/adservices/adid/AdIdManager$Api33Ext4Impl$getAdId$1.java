package androidx.privacysandbox.ads.adservices.adid;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.privacysandbox.ads.adservices.adid.AdIdManager$Api33Ext4Impl", m151441f = "AdIdManager.kt", m151442l = {IronSourceConstants.RETRY_LIMIT}, m151443m = "getAdId")
final class AdIdManager$Api33Ext4Impl$getAdId$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f46202l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f46203m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AdIdManager.Api33Ext4Impl f46204n;

    /* JADX INFO: renamed from: o */
    int f46205o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdIdManager$Api33Ext4Impl$getAdId$1(AdIdManager.Api33Ext4Impl api33Ext4Impl, Continuation continuation) {
        super(continuation);
        this.f46204n = api33Ext4Impl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f46203m = obj;
        this.f46205o |= Integer.MIN_VALUE;
        return this.f46204n.mo39190a(this);
    }
}
