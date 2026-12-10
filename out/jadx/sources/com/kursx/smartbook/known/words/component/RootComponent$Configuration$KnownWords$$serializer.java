package com.kursx.smartbook.known.words.component;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"com/kursx/smartbook/known/words/component/RootComponent.Configuration.KnownWords.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration$KnownWords;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/encoding/Encoder;Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration$KnownWords;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "a", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kursx/smartbook/known/words/component/RootComponent$Configuration$KnownWords;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@Deprecated
public /* synthetic */ class RootComponent$Configuration$KnownWords$$serializer implements GeneratedSerializer<RootComponent.Configuration.KnownWords> {

    /* JADX INFO: renamed from: a */
    public static final RootComponent$Configuration$KnownWords$$serializer f110790a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final SerialDescriptor descriptor;

    /* JADX INFO: renamed from: c */
    public static final int f110792c;

    static {
        RootComponent$Configuration$KnownWords$$serializer rootComponent$Configuration$KnownWords$$serializer = new RootComponent$Configuration$KnownWords$$serializer();
        f110790a = rootComponent$Configuration$KnownWords$$serializer;
        f110792c = 8;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.kursx.smartbook.known.words.component.RootComponent.Configuration.KnownWords", rootComponent$Configuration$KnownWords$$serializer, 1);
        pluginGeneratedSerialDescriptor.m160241o("language", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private RootComponent$Configuration$KnownWords$$serializer() {
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final RootComponent.Configuration.KnownWords deserialize(Decoder decoder) {
        String str;
        Intrinsics.m151744j(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(serialDescriptor);
        int i3 = 1;
        if (compositeDecoderMo159961b.mo159968k()) {
            str = (String) compositeDecoderMo159961b.mo159967j(serialDescriptor, 0, StringSerializer.f182747a, null);
        } else {
            str = null;
            boolean z2 = true;
            int i4 = 0;
            while (z2) {
                int iMo39144w = compositeDecoderMo159961b.mo39144w(serialDescriptor);
                if (iMo39144w == -1) {
                    z2 = false;
                } else {
                    if (iMo39144w != 0) {
                        throw new UnknownFieldException(iMo39144w);
                    }
                    str = (String) compositeDecoderMo159961b.mo159967j(serialDescriptor, 0, StringSerializer.f182747a, str);
                    i4 = 1;
                }
            }
            i3 = i4;
        }
        compositeDecoderMo159961b.mo159962c(serialDescriptor);
        return new RootComponent.Configuration.KnownWords(i3, str, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void serialize(Encoder encoder, RootComponent.Configuration.KnownWords value) {
        Intrinsics.m151744j(encoder, "encoder");
        Intrinsics.m151744j(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(serialDescriptor);
        RootComponent.Configuration.KnownWords.m103805f(value, compositeEncoderMo159989b, serialDescriptor);
        compositeEncoderMo159989b.mo159990c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.m159916u(StringSerializer.f182747a)};
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.m160118a(this);
    }
}
