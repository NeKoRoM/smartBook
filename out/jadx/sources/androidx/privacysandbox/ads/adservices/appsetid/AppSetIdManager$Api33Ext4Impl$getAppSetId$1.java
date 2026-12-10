package androidx.privacysandbox.ads.adservices.appsetid;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManager$Api33Ext4Impl", m151441f = "AppSetIdManager.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "getAppSetId")
final class AppSetIdManager$Api33Ext4Impl$getAppSetId$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f46228l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f46229m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AppSetIdManager.Api33Ext4Impl f46230n;

    /* JADX INFO: renamed from: o */
    int f46231o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppSetIdManager$Api33Ext4Impl$getAppSetId$1(AppSetIdManager.Api33Ext4Impl api33Ext4Impl, Continuation continuation) {
        super(continuation);
        this.f46230n = api33Ext4Impl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f46229m = obj;
        this.f46231o |= Integer.MIN_VALUE;
        return this.f46230n.mo39236a(this);
    }
}
