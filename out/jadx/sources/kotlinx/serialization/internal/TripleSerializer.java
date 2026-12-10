package kotlinx.serialization.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00050\u0004B1\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ)\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ1\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u001a\u0010!\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m150671d2 = {"Lkotlinx/serialization/internal/TripleSerializer;", "A", "B", "C", "Lkotlinx/serialization/KSerializer;", "Lkotlin/Triple;", "aSerializer", "bSerializer", "cSerializer", "<init>", "(Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;)V", "Lkotlinx/serialization/encoding/CompositeDecoder;", "composite", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/encoding/CompositeDecoder;)Lkotlin/Triple;", "c", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "f", "(Lkotlinx/serialization/encoding/Encoder;Lkotlin/Triple;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "e", "(Lkotlinx/serialization/encoding/Decoder;)Lkotlin/Triple;", "a", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "kotlinx-serialization-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@PublishedApi
public final class TripleSerializer<A, B, C> implements KSerializer<Triple<? extends A, ? extends B, ? extends C>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final KSerializer aSerializer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final KSerializer bSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final KSerializer cSerializer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final SerialDescriptor descriptor;

    public TripleSerializer(KSerializer aSerializer, KSerializer bSerializer, KSerializer cSerializer) {
        Intrinsics.m151744j(aSerializer, "aSerializer");
        Intrinsics.m151744j(bSerializer, "bSerializer");
        Intrinsics.m151744j(cSerializer, "cSerializer");
        this.aSerializer = aSerializer;
        this.bSerializer = bSerializer;
        this.cSerializer = cSerializer;
        this.descriptor = SerialDescriptorsKt.m159950c("kotlin.Triple", new SerialDescriptor[0], new Function1() { // from class: kotlinx.serialization.internal.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripleSerializer.m160325d(this.f182801b, (ClassSerialDescriptorBuilder) obj);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private final Triple m160323b(CompositeDecoder composite) {
        Object objM160013c = CompositeDecoder.DefaultImpls.m160013c(composite, getDescriptor(), 0, this.aSerializer, null, 8, null);
        Object objM160013c2 = CompositeDecoder.DefaultImpls.m160013c(composite, getDescriptor(), 1, this.bSerializer, null, 8, null);
        Object objM160013c3 = CompositeDecoder.DefaultImpls.m160013c(composite, getDescriptor(), 2, this.cSerializer, null, 8, null);
        composite.mo159962c(getDescriptor());
        return new Triple(objM160013c, objM160013c2, objM160013c3);
    }

    /* JADX INFO: renamed from: c */
    private final Triple m160324c(CompositeDecoder composite) {
        Object objM160013c = TuplesKt.f182756a;
        Object objM160013c2 = TuplesKt.f182756a;
        Object objM160013c3 = TuplesKt.f182756a;
        while (true) {
            int iMo39144w = composite.mo39144w(getDescriptor());
            if (iMo39144w == -1) {
                composite.mo159962c(getDescriptor());
                if (objM160013c == TuplesKt.f182756a) {
                    throw new SerializationException("Element 'first' is missing");
                }
                if (objM160013c2 == TuplesKt.f182756a) {
                    throw new SerializationException("Element 'second' is missing");
                }
                if (objM160013c3 != TuplesKt.f182756a) {
                    return new Triple(objM160013c, objM160013c2, objM160013c3);
                }
                throw new SerializationException("Element 'third' is missing");
            }
            if (iMo39144w == 0) {
                objM160013c = CompositeDecoder.DefaultImpls.m160013c(composite, getDescriptor(), 0, this.aSerializer, null, 8, null);
            } else if (iMo39144w == 1) {
                objM160013c2 = CompositeDecoder.DefaultImpls.m160013c(composite, getDescriptor(), 1, this.bSerializer, null, 8, null);
            } else {
                if (iMo39144w != 2) {
                    throw new SerializationException("Unexpected index " + iMo39144w);
                }
                objM160013c3 = CompositeDecoder.DefaultImpls.m160013c(composite, getDescriptor(), 2, this.cSerializer, null, 8, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Unit m160325d(TripleSerializer this$0, ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        ClassSerialDescriptorBuilder.m159924b(buildClassSerialDescriptor, "first", this$0.aSerializer.getDescriptor(), null, false, 12, null);
        ClassSerialDescriptorBuilder.m159924b(buildClassSerialDescriptor, "second", this$0.bSerializer.getDescriptor(), null, false, 12, null);
        ClassSerialDescriptorBuilder.m159924b(buildClassSerialDescriptor, "third", this$0.cSerializer.getDescriptor(), null, false, 12, null);
        return Unit.f175455a;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Triple deserialize(Decoder decoder) {
        Intrinsics.m151744j(decoder, "decoder");
        CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(getDescriptor());
        return compositeDecoderMo159961b.mo159968k() ? m160323b(compositeDecoderMo159961b) : m160324c(compositeDecoderMo159961b);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, Triple value) {
        Intrinsics.m151744j(encoder, "encoder");
        Intrinsics.m151744j(value, "value");
        CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(getDescriptor());
        compositeEncoderMo159989b.mo159986F(getDescriptor(), 0, this.aSerializer, value.m150701f());
        compositeEncoderMo159989b.mo159986F(getDescriptor(), 1, this.bSerializer, value.m150702g());
        compositeEncoderMo159989b.mo159986F(getDescriptor(), 2, this.cSerializer, value.m150703i());
        compositeEncoderMo159989b.mo159990c(getDescriptor());
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return this.descriptor;
    }
}
