package com.arkivanov.essenty.statekeeper;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"com/arkivanov/essenty/statekeeper/DefaultStateKeeperDispatcher.SavedState.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/arkivanov/essenty/statekeeper/DefaultStateKeeperDispatcher$SavedState;", "<init>", "()V", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "a", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/arkivanov/essenty/statekeeper/DefaultStateKeeperDispatcher$SavedState;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/encoding/Encoder;Lcom/arkivanov/essenty/statekeeper/DefaultStateKeeperDispatcher$SavedState;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "state-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@Deprecated
public final class DefaultStateKeeperDispatcher$SavedState$$serializer implements GeneratedSerializer<DefaultStateKeeperDispatcher.SavedState> {

    /* JADX INFO: renamed from: a */
    public static final DefaultStateKeeperDispatcher$SavedState$$serializer f61817a;

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ PluginGeneratedSerialDescriptor f61818b;

    static {
        DefaultStateKeeperDispatcher$SavedState$$serializer defaultStateKeeperDispatcher$SavedState$$serializer = new DefaultStateKeeperDispatcher$SavedState$$serializer();
        f61817a = defaultStateKeeperDispatcher$SavedState$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.arkivanov.essenty.statekeeper.DefaultStateKeeperDispatcher.SavedState", defaultStateKeeperDispatcher$SavedState$$serializer, 1);
        pluginGeneratedSerialDescriptor.m160241o("map", false);
        f61818b = pluginGeneratedSerialDescriptor;
    }

    private DefaultStateKeeperDispatcher$SavedState$$serializer() {
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DefaultStateKeeperDispatcher.SavedState deserialize(Decoder decoder) {
        Map map;
        Intrinsics.m151744j(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(descriptor);
        KSerializer[] kSerializerArr = DefaultStateKeeperDispatcher.SavedState.f61815b;
        int i3 = 1;
        if (compositeDecoderMo159961b.mo159968k()) {
            map = (Map) compositeDecoderMo159961b.mo159973p(descriptor, 0, kSerializerArr[0], null);
        } else {
            Map map2 = null;
            boolean z2 = true;
            int i4 = 0;
            while (z2) {
                int iMo39144w = compositeDecoderMo159961b.mo39144w(descriptor);
                if (iMo39144w == -1) {
                    z2 = false;
                } else {
                    if (iMo39144w != 0) {
                        throw new UnknownFieldException(iMo39144w);
                    }
                    map2 = (Map) compositeDecoderMo159961b.mo159973p(descriptor, 0, kSerializerArr[0], map2);
                    i4 = 1;
                }
            }
            map = map2;
            i3 = i4;
        }
        compositeDecoderMo159961b.mo159962c(descriptor);
        return new DefaultStateKeeperDispatcher.SavedState(i3, map, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, DefaultStateKeeperDispatcher.SavedState value) {
        Intrinsics.m151744j(encoder, "encoder");
        Intrinsics.m151744j(value, "value");
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(descriptor);
        compositeEncoderMo159989b.mo159986F(descriptor, 0, DefaultStateKeeperDispatcher.SavedState.f61815b[0], value.map);
        compositeEncoderMo159989b.mo159990c(descriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer[] childSerializers() {
        return new KSerializer[]{DefaultStateKeeperDispatcher.SavedState.f61815b[0]};
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return f61818b;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.m160118a(this);
    }
}
