package org.jetbrains.compose.resources;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.StringResourcesKt", m151441f = "StringResources.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_HDMV_DTS}, m151443m = "loadString")
final class StringResourcesKt$loadString$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f186171l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f186172m;

    /* JADX INFO: renamed from: n */
    int f186173n;

    StringResourcesKt$loadString$2(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f186172m = obj;
        this.f186173n |= Integer.MIN_VALUE;
        return StringResourcesKt.m163711d(null, null, null, null, this);
    }
}
