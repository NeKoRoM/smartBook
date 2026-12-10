package io.ktor.utils.p391io;

import com.google.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.utils.io.ChannelLittleEndianKt", m151441f = "ChannelLittleEndian.kt", m151442l = {DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER}, m151443m = "readIntLittleEndian")
final class ChannelLittleEndianKt$readIntLittleEndian$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f169999l;

    /* JADX INFO: renamed from: m */
    int f170000m;

    ChannelLittleEndianKt$readIntLittleEndian$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169999l = obj;
        this.f170000m |= Integer.MIN_VALUE;
        return ChannelLittleEndianKt.m148644f(null, this);
    }
}
