package com.yandex.mobile.ads.impl;

import kotlin.Deprecated;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Serializable
public final class qe1 {

    @NotNull
    public static final C22315b Companion = new C22315b(0);

    /* JADX INFO: renamed from: d */
    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f157274d = {re1.Companion.serializer(), null, null};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final re1 f157275a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f157276b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final Integer f157277c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qe1$a */
    /* JADX INFO: loaded from: classes11.dex */
    @Deprecated
    public static final class C22314a implements GeneratedSerializer<qe1> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C22314a f157278a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f157279b;

        static {
            C22314a c22314a = new C22314a();
            f157278a = c22314a;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.monetization.ads.base.model.mediation.prefetch.PrefetchedMediationResult", c22314a, 3);
            pluginGeneratedSerialDescriptor.m160241o("status", false);
            pluginGeneratedSerialDescriptor.m160241o("error_message", false);
            pluginGeneratedSerialDescriptor.m160241o("status_code", false);
            f157279b = pluginGeneratedSerialDescriptor;
        }

        private C22314a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{qe1.f157274d[0], BuiltinSerializersKt.m159916u(StringSerializer.f182747a), BuiltinSerializersKt.m159916u(IntSerializer.f182680a)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            re1 re1Var;
            String str;
            Integer num;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f157279b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            KSerializer[] kSerializerArr = qe1.f157274d;
            re1 re1Var2 = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                re1Var = (re1) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 0, kSerializerArr[0], null);
                str = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, StringSerializer.f182747a, null);
                num = (Integer) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 2, IntSerializer.f182680a, null);
                i3 = 7;
            } else {
                String str2 = null;
                Integer num2 = null;
                int i4 = 0;
                boolean z2 = true;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z2 = false;
                    } else if (iMo39144w == 0) {
                        re1Var2 = (re1) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 0, kSerializerArr[0], re1Var2);
                        i4 |= 1;
                    } else if (iMo39144w == 1) {
                        str2 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, StringSerializer.f182747a, str2);
                        i4 |= 2;
                    } else {
                        if (iMo39144w != 2) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        num2 = (Integer) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 2, IntSerializer.f182680a, num2);
                        i4 |= 4;
                    }
                }
                i3 = i4;
                re1Var = re1Var2;
                str = str2;
                num = num2;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new qe1(i3, re1Var, str, num);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f157279b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            qe1 value = (qe1) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f157279b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            qe1.m140042a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qe1$b */
    public static final class C22315b {
        private C22315b() {
        }

        public /* synthetic */ C22315b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<qe1> serializer() {
            return C22314a.f157278a;
        }
    }

    @Deprecated
    public /* synthetic */ qe1(int i3, @SerialName re1 re1Var, @SerialName String str, @SerialName Integer num) {
        if (7 != (i3 & 7)) {
            PluginExceptionsKt.m160228a(i3, 7, C22314a.f157278a.getDescriptor());
        }
        this.f157275a = re1Var;
        this.f157276b = str;
        this.f157277c = num;
    }

    public qe1(@NotNull re1 status, @Nullable String str, @Nullable Integer num) {
        Intrinsics.m151744j(status, "status");
        this.f157275a = status;
        this.f157276b = str;
        this.f157277c = num;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m140042a(qe1 qe1Var, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 0, f157274d[0], qe1Var.f157275a);
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 1, StringSerializer.f182747a, qe1Var.f157276b);
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 2, IntSerializer.f182680a, qe1Var.f157277c);
    }
}
