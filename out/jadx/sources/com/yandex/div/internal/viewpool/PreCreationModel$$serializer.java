package com.yandex.div.internal.viewpool;

import com.applovin.sdk.AppLovinMediationProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"com/yandex/div/internal/viewpool/PreCreationModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/yandex/div/internal/viewpool/PreCreationModel;", "<init>", "()V", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "a", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/yandex/div/internal/viewpool/PreCreationModel;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/encoding/Encoder;Lcom/yandex/div/internal/viewpool/PreCreationModel;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@Deprecated
public final class PreCreationModel$$serializer implements GeneratedSerializer<PreCreationModel> {

    /* JADX INFO: renamed from: a */
    public static final PreCreationModel$$serializer f135751a;

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ PluginGeneratedSerialDescriptor f135752b;

    static {
        PreCreationModel$$serializer preCreationModel$$serializer = new PreCreationModel$$serializer();
        f135751a = preCreationModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.yandex.div.internal.viewpool.PreCreationModel", preCreationModel$$serializer, 3);
        pluginGeneratedSerialDescriptor.m160241o("capacity", false);
        pluginGeneratedSerialDescriptor.m160241o("min", true);
        pluginGeneratedSerialDescriptor.m160241o(AppLovinMediationProvider.MAX, true);
        f135752b = pluginGeneratedSerialDescriptor;
    }

    private PreCreationModel$$serializer() {
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public PreCreationModel deserialize(Decoder decoder) {
        int i3;
        int iMo159964f;
        int i4;
        int i5;
        Intrinsics.m151744j(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(descriptor);
        if (compositeDecoderMo159961b.mo159968k()) {
            int iMo159964f2 = compositeDecoderMo159961b.mo159964f(descriptor, 0);
            int iMo159964f3 = compositeDecoderMo159961b.mo159964f(descriptor, 1);
            i3 = iMo159964f2;
            iMo159964f = compositeDecoderMo159961b.mo159964f(descriptor, 2);
            i4 = iMo159964f3;
            i5 = 7;
        } else {
            int iMo159964f4 = 0;
            int iMo159964f5 = 0;
            int iMo159964f6 = 0;
            int i6 = 0;
            boolean z2 = true;
            while (z2) {
                int iMo39144w = compositeDecoderMo159961b.mo39144w(descriptor);
                if (iMo39144w == -1) {
                    z2 = false;
                } else if (iMo39144w == 0) {
                    iMo159964f4 = compositeDecoderMo159961b.mo159964f(descriptor, 0);
                    i6 |= 1;
                } else if (iMo39144w == 1) {
                    iMo159964f6 = compositeDecoderMo159961b.mo159964f(descriptor, 1);
                    i6 |= 2;
                } else {
                    if (iMo39144w != 2) {
                        throw new UnknownFieldException(iMo39144w);
                    }
                    iMo159964f5 = compositeDecoderMo159961b.mo159964f(descriptor, 2);
                    i6 |= 4;
                }
            }
            i3 = iMo159964f4;
            iMo159964f = iMo159964f5;
            i4 = iMo159964f6;
            i5 = i6;
        }
        compositeDecoderMo159961b.mo159962c(descriptor);
        return new PreCreationModel(i5, i3, i4, iMo159964f, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, PreCreationModel value) {
        Intrinsics.m151744j(encoder, "encoder");
        Intrinsics.m151744j(value, "value");
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(descriptor);
        PreCreationModel.m123588f(value, compositeEncoderMo159989b, descriptor);
        compositeEncoderMo159989b.mo159990c(descriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer[] childSerializers() {
        IntSerializer intSerializer = IntSerializer.f182680a;
        return new KSerializer[]{intSerializer, intSerializer, intSerializer};
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return f135752b;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.m160118a(this);
    }
}
