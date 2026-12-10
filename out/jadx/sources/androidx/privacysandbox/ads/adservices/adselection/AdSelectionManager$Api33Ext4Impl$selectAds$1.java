package androidx.privacysandbox.ads.adservices.adselection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl", m151441f = "AdSelectionManager.kt", m151442l = {92}, m151443m = "selectAds")
final class AdSelectionManager$Api33Ext4Impl$selectAds$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f46215l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f46216m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AdSelectionManager.Api33Ext4Impl f46217n;

    /* JADX INFO: renamed from: o */
    int f46218o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdSelectionManager$Api33Ext4Impl$selectAds$1(AdSelectionManager.Api33Ext4Impl api33Ext4Impl, Continuation continuation) {
        super(continuation);
        this.f46217n = api33Ext4Impl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f46216m = obj;
        this.f46218o |= Integer.MIN_VALUE;
        return this.f46217n.mo39206b(null, this);
    }
}
