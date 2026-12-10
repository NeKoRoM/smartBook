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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"com/arkivanov/decompose/router/pages/PagesSavedNavState.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/arkivanov/decompose/router/pages/PagesSavedNavState;", "<init>", "()V", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "a", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/arkivanov/decompose/router/pages/PagesSavedNavState;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/encoding/Encoder;Lcom/arkivanov/decompose/router/pages/PagesSavedNavState;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@Deprecated
public final class PagesSavedNavState$$serializer implements GeneratedSerializer<PagesSavedNavState> {

    /* JADX INFO: renamed from: a */
    public static final PagesSavedNavState$$serializer f61624a;

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ PluginGeneratedSerialDescriptor f61625b;

    static {
        PagesSavedNavState$$serializer pagesSavedNavState$$serializer = new PagesSavedNavState$$serializer();
        f61624a = pagesSavedNavState$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.arkivanov.decompose.router.pages.PagesSavedNavState", pagesSavedNavState$$serializer, 2);
        pluginGeneratedSerialDescriptor.m160241o("configurations", false);
        pluginGeneratedSerialDescriptor.m160241o("selectedIndex", false);
        f61625b = pluginGeneratedSerialDescriptor;
    }

    private PagesSavedNavState$$serializer() {
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public PagesSavedNavState deserialize(Decoder decoder) {
        List list;
        int iMo159964f;
        int i3;
        Intrinsics.m151744j(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(descriptor);
        KSerializer[] kSerializerArr = PagesSavedNavState.f61621c;
        if (compositeDecoderMo159961b.mo159968k()) {
            list = (List) compositeDecoderMo159961b.mo159973p(descriptor, 0, kSerializerArr[0], null);
            iMo159964f = compositeDecoderMo159961b.mo159964f(descriptor, 1);
            i3 = 3;
        } else {
            List list2 = null;
            int iMo159964f2 = 0;
            int i4 = 0;
            boolean z2 = true;
            while (z2) {
                int iMo39144w = compositeDecoderMo159961b.mo39144w(descriptor);
                if (iMo39144w == -1) {
                    z2 = false;
                } else if (iMo39144w == 0) {
                    list2 = (List) compositeDecoderMo159961b.mo159973p(descriptor, 0, kSerializerArr[0], list2);
                    i4 |= 1;
                } else {
                    if (iMo39144w != 1) {
                        throw new UnknownFieldException(iMo39144w);
                    }
                    iMo159964f2 = compositeDecoderMo159961b.mo159964f(descriptor, 1);
                    i4 |= 2;
                }
            }
            list = list2;
            iMo159964f = iMo159964f2;
            i3 = i4;
        }
        compositeDecoderMo159961b.mo159962c(descriptor);
        return new PagesSavedNavState(i3, list, iMo159964f, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, PagesSavedNavState value) {
        Intrinsics.m151744j(encoder, "encoder");
        Intrinsics.m151744j(value, "value");
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(descriptor);
        PagesSavedNavState.m54985b(value, compositeEncoderMo159989b, descriptor);
        compositeEncoderMo159989b.mo159990c(descriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer[] childSerializers() {
        return new KSerializer[]{PagesSavedNavState.f61621c[0], IntSerializer.f182680a};
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return f61625b;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.m160118a(this);
    }
}
