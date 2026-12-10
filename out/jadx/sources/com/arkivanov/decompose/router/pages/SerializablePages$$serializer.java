package com.arkivanov.decompose.router.pages;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0017\b\u0017\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001a\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\u00178VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"com/arkivanov/decompose/router/pages/SerializablePages.$serializer", "C", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/arkivanov/decompose/router/pages/SerializablePages;", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "typeSerial0", "(Lkotlinx/serialization/KSerializer;)V", "", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "a", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/arkivanov/decompose/router/pages/SerializablePages;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/encoding/Encoder;Lcom/arkivanov/decompose/router/pages/SerializablePages;)V", "typeParametersSerializers", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@Deprecated
public final class SerializablePages$$serializer<C> implements GeneratedSerializer<SerializablePages<? extends C>> {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ PluginGeneratedSerialDescriptor f61629a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ KSerializer f61630b;

    private SerializablePages$$serializer() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.arkivanov.decompose.router.pages.SerializablePages", this, 2);
        pluginGeneratedSerialDescriptor.m160241o("items", false);
        pluginGeneratedSerialDescriptor.m160241o("selectedIndex", false);
        this.f61629a = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SerializablePages$$serializer(KSerializer typeSerial0) {
        this();
        Intrinsics.m151744j(typeSerial0, "typeSerial0");
        this.f61630b = typeSerial0;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SerializablePages deserialize(Decoder decoder) {
        List list;
        int iMo159964f;
        int i3;
        Intrinsics.m151744j(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(descriptor);
        SerializationConstructorMarker serializationConstructorMarker = null;
        if (compositeDecoderMo159961b.mo159968k()) {
            list = (List) compositeDecoderMo159961b.mo159973p(descriptor, 0, new ArrayListSerializer(this.f61630b), null);
            iMo159964f = compositeDecoderMo159961b.mo159964f(descriptor, 1);
            i3 = 3;
        } else {
            list = null;
            int iMo159964f2 = 0;
            int i4 = 0;
            boolean z2 = true;
            while (z2) {
                int iMo39144w = compositeDecoderMo159961b.mo39144w(descriptor);
                if (iMo39144w == -1) {
                    z2 = false;
                } else if (iMo39144w == 0) {
                    list = (List) compositeDecoderMo159961b.mo159973p(descriptor, 0, new ArrayListSerializer(this.f61630b), list);
                    i4 |= 1;
                } else {
                    if (iMo39144w != 1) {
                        throw new UnknownFieldException(iMo39144w);
                    }
                    iMo159964f2 = compositeDecoderMo159961b.mo159964f(descriptor, 1);
                    i4 |= 2;
                }
            }
            iMo159964f = iMo159964f2;
            i3 = i4;
        }
        compositeDecoderMo159961b.mo159962c(descriptor);
        return new SerializablePages(i3, list, iMo159964f, serializationConstructorMarker);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, SerializablePages value) {
        Intrinsics.m151744j(encoder, "encoder");
        Intrinsics.m151744j(value, "value");
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(descriptor);
        SerializablePages.m54988c(value, compositeEncoderMo159989b, descriptor, this.f61630b);
        compositeEncoderMo159989b.mo159990c(descriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer[] childSerializers() {
        return new KSerializer[]{new ArrayListSerializer(this.f61630b), IntSerializer.f182680a};
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return this.f61629a;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer[] typeParametersSerializers() {
        return new KSerializer[]{this.f61630b};
    }
}
