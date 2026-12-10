package com.yandex.div.internal.viewpool.optimization;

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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"com/yandex/div/internal/viewpool/optimization/PerformanceDependentSession.Detailed.ViewObtainment.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$Detailed$ViewObtainment;", "<init>", "()V", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "a", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$Detailed$ViewObtainment;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/encoding/Encoder;Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$Detailed$ViewObtainment;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@Deprecated
public final class PerformanceDependentSession$Detailed$ViewObtainment$$serializer implements GeneratedSerializer<PerformanceDependentSession.Detailed.ViewObtainment> {

    /* JADX INFO: renamed from: a */
    public static final PerformanceDependentSession$Detailed$ViewObtainment$$serializer f135807a;

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ PluginGeneratedSerialDescriptor f135808b;

    static {
        PerformanceDependentSession$Detailed$ViewObtainment$$serializer performanceDependentSession$Detailed$ViewObtainment$$serializer = new PerformanceDependentSession$Detailed$ViewObtainment$$serializer();
        f135807a = performanceDependentSession$Detailed$ViewObtainment$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.yandex.div.internal.viewpool.optimization.PerformanceDependentSession.Detailed.ViewObtainment", performanceDependentSession$Detailed$ViewObtainment$$serializer, 4);
        pluginGeneratedSerialDescriptor.m160241o("obtainmentTime", false);
        pluginGeneratedSerialDescriptor.m160241o("obtainmentDuration", false);
        pluginGeneratedSerialDescriptor.m160241o("availableViews", false);
        pluginGeneratedSerialDescriptor.m160241o("isObtainedWithBlock", false);
        f135808b = pluginGeneratedSerialDescriptor;
    }

    private PerformanceDependentSession$Detailed$ViewObtainment$$serializer() {
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public PerformanceDependentSession.Detailed.ViewObtainment deserialize(Decoder decoder) {
        int iMo159964f;
        boolean zMo159956C;
        int i3;
        long j3;
        long j4;
        Intrinsics.m151744j(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(descriptor);
        if (compositeDecoderMo159961b.mo159968k()) {
            long jMo159963e = compositeDecoderMo159961b.mo159963e(descriptor, 0);
            long jMo159963e2 = compositeDecoderMo159961b.mo159963e(descriptor, 1);
            iMo159964f = compositeDecoderMo159961b.mo159964f(descriptor, 2);
            zMo159956C = compositeDecoderMo159961b.mo159956C(descriptor, 3);
            j3 = jMo159963e;
            j4 = jMo159963e2;
            i3 = 15;
        } else {
            long jMo159963e3 = 0;
            long jMo159963e4 = 0;
            int iMo159964f2 = 0;
            boolean zMo159956C2 = false;
            int i4 = 0;
            boolean z2 = true;
            while (z2) {
                int iMo39144w = compositeDecoderMo159961b.mo39144w(descriptor);
                if (iMo39144w == -1) {
                    z2 = false;
                } else if (iMo39144w == 0) {
                    jMo159963e3 = compositeDecoderMo159961b.mo159963e(descriptor, 0);
                    i4 |= 1;
                } else if (iMo39144w == 1) {
                    jMo159963e4 = compositeDecoderMo159961b.mo159963e(descriptor, 1);
                    i4 |= 2;
                } else if (iMo39144w == 2) {
                    iMo159964f2 = compositeDecoderMo159961b.mo159964f(descriptor, 2);
                    i4 |= 4;
                } else {
                    if (iMo39144w != 3) {
                        throw new UnknownFieldException(iMo39144w);
                    }
                    zMo159956C2 = compositeDecoderMo159961b.mo159956C(descriptor, 3);
                    i4 |= 8;
                }
            }
            iMo159964f = iMo159964f2;
            zMo159956C = zMo159956C2;
            i3 = i4;
            j3 = jMo159963e3;
            j4 = jMo159963e4;
        }
        compositeDecoderMo159961b.mo159962c(descriptor);
        return new PerformanceDependentSession.Detailed.ViewObtainment(i3, j3, j4, iMo159964f, zMo159956C, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, PerformanceDependentSession.Detailed.ViewObtainment value) {
        Intrinsics.m151744j(encoder, "encoder");
        Intrinsics.m151744j(value, "value");
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(descriptor);
        PerformanceDependentSession.Detailed.ViewObtainment.m123655c(value, compositeEncoderMo159989b, descriptor);
        compositeEncoderMo159989b.mo159990c(descriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer[] childSerializers() {
        LongSerializer longSerializer = LongSerializer.f182693a;
        return new KSerializer[]{longSerializer, longSerializer, IntSerializer.f182680a, BooleanSerializer.f182624a};
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return f135808b;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.m160118a(this);
    }
}
