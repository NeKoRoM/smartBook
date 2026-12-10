package com.arkivanov.essenty.statekeeper;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001cJ\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m150671d2 = {"Lcom/arkivanov/essenty/statekeeper/PolymorphicSerializer;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;", "Lkotlin/reflect/KClass;", "a", "Lkotlin/reflect/KClass;", "baseClass", "Lkotlinx/serialization/modules/SerializersModule;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/serialization/modules/SerializersModule;", "module", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "c", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "ContextualSerialDescriptor", "state-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@ExperimentalSerializationApi
@SourceDebugExtension
final class PolymorphicSerializer<T> implements KSerializer<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final KClass baseClass;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SerializersModule module;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SerialDescriptor descriptor;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010!\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, m150671d2 = {"Lcom/arkivanov/essenty/statekeeper/PolymorphicSerializer$ContextualSerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "<init>", "()V", "", "index", "", "a", "(I)Ljava/lang/Void;", "", "", "g", "(I)Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "name", "c", "(Ljava/lang/String;)I", "f", "(I)Ljava/lang/String;", "", "i", "(I)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "e", "()I", "elementsCount", "Lkotlinx/serialization/descriptors/SerialKind;", "Lkotlinx/serialization/descriptors/SerialKind;", "getKind", "()Lkotlinx/serialization/descriptors/SerialKind;", "kind", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "serialName", "state-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    static final class ContextualSerialDescriptor implements SerialDescriptor {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final int elementsCount = 0;

        /* JADX INFO: renamed from: a */
        public static final ContextualSerialDescriptor f61824a = new ContextualSerialDescriptor();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final SerialKind kind = SerialKind.CONTEXTUAL.f182608a;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final String serialName = "Value";

        private ContextualSerialDescriptor() {
        }

        /* JADX INFO: renamed from: a */
        private final Void m55166a(int index) {
            throw new IndexOutOfBoundsException("Element at index " + index + " not found");
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        /* JADX INFO: renamed from: b */
        public boolean mo55167b() {
            return SerialDescriptor.DefaultImpls.m159937c(this);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        /* JADX INFO: renamed from: c */
        public int mo55168c(String name) {
            Intrinsics.m151744j(name, "name");
            return -3;
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        /* JADX INFO: renamed from: d */
        public SerialDescriptor mo55169d(int index) {
            m55166a(index);
            throw new KotlinNothingValueException();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        /* JADX INFO: renamed from: e */
        public int getElementsCount() {
            return elementsCount;
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        /* JADX INFO: renamed from: f */
        public String mo55171f(int index) {
            m55166a(index);
            throw new KotlinNothingValueException();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        /* JADX INFO: renamed from: g */
        public List mo55172g(int index) {
            m55166a(index);
            throw new KotlinNothingValueException();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public List getAnnotations() {
            return SerialDescriptor.DefaultImpls.m159935a(this);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public SerialKind getKind() {
            return kind;
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        /* JADX INFO: renamed from: h */
        public String getSerialName() {
            return serialName;
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        /* JADX INFO: renamed from: i */
        public boolean mo55174i(int index) {
            m55166a(index);
            throw new KotlinNothingValueException();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        /* JADX INFO: renamed from: isInline */
        public boolean getIsInline() {
            return SerialDescriptor.DefaultImpls.m159936b(this);
        }
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public Object deserialize(Decoder decoder) {
        Intrinsics.m151744j(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(descriptor);
        Object objM160013c = null;
        String strMo159966i = null;
        while (true) {
            int iMo39144w = compositeDecoderMo159961b.mo39144w(getDescriptor());
            if (iMo39144w == -1) {
                if (objM160013c == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                compositeDecoderMo159961b.mo159962c(descriptor);
                return objM160013c;
            }
            if (iMo39144w == 0) {
                strMo159966i = compositeDecoderMo159961b.mo159966i(getDescriptor(), iMo39144w);
            } else {
                if (iMo39144w != 1) {
                    throw new IllegalStateException(("Unsupported index: " + iMo39144w).toString());
                }
                if (strMo159966i == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                DeserializationStrategy deserializationStrategyMo160764e = this.module.mo160764e(this.baseClass, strMo159966i);
                if (deserializationStrategyMo160764e == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                objM160013c = CompositeDecoder.DefaultImpls.m160013c(compositeDecoderMo159961b, getDescriptor(), 1, deserializationStrategyMo160764e, null, 8, null);
            }
        }
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return this.descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, Object value) {
        Intrinsics.m151744j(encoder, "encoder");
        Intrinsics.m151744j(value, "value");
        SerializationStrategy serializationStrategyMo160765f = this.module.mo160765f(this.baseClass, value);
        if (serializationStrategyMo160765f == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(descriptor);
        compositeEncoderMo159989b.mo160001p(getDescriptor(), 0, serializationStrategyMo160765f.getDescriptor().getSerialName());
        compositeEncoderMo159989b.mo159986F(getDescriptor(), 1, serializationStrategyMo160765f, value);
        compositeEncoderMo159989b.mo159990c(descriptor);
    }
}
