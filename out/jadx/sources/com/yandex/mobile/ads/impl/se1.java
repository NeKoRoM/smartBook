package com.yandex.mobile.ads.impl;

import androidx.compose.animation.core.AbstractC0556b;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Serializable
public final class se1 {

    @NotNull
    public static final C22442b Companion = new C22442b(0);

    /* JADX INFO: renamed from: a */
    private final double f158329a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.se1$a */
    /* JADX INFO: loaded from: classes4.dex */
    @Deprecated
    public static final class C22441a implements GeneratedSerializer<se1> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C22441a f158330a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f158331b;

        static {
            C22441a c22441a = new C22441a();
            f158330a = c22441a;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.monetization.ads.base.model.mediation.prefetch.PrefetchedMediationRevenue", c22441a, 1);
            pluginGeneratedSerialDescriptor.m160241o("value", false);
            f158331b = pluginGeneratedSerialDescriptor;
        }

        private C22441a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{DoubleSerializer.f182653a};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            double dMo159958F;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f158331b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            int i3 = 1;
            if (compositeDecoderMo159961b.mo159968k()) {
                dMo159958F = compositeDecoderMo159961b.mo159958F(pluginGeneratedSerialDescriptor, 0);
            } else {
                double dMo159958F2 = 0.0d;
                boolean z2 = true;
                int i4 = 0;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z2 = false;
                    } else {
                        if (iMo39144w != 0) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        dMo159958F2 = compositeDecoderMo159961b.mo159958F(pluginGeneratedSerialDescriptor, 0);
                        i4 = 1;
                    }
                }
                dMo159958F = dMo159958F2;
                i3 = i4;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new se1(i3, dMo159958F);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f158331b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            se1 value = (se1) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f158331b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            se1.m140707a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.se1$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C22442b {
        private C22442b() {
        }

        public /* synthetic */ C22442b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<se1> serializer() {
            return C22441a.f158330a;
        }
    }

    public se1(double d3) {
        this.f158329a = d3;
    }

    @Deprecated
    public /* synthetic */ se1(int i3, @SerialName double d3) {
        if (1 != (i3 & 1)) {
            PluginExceptionsKt.m160228a(i3, 1, C22441a.f158330a.getDescriptor());
        }
        this.f158329a = d3;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m140707a(se1 se1Var, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        compositeEncoder.mo159987G(pluginGeneratedSerialDescriptor, 0, se1Var.f158329a);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof se1) && Double.compare(this.f158329a, ((se1) obj).f158329a) == 0;
    }

    public final int hashCode() {
        return AbstractC0556b.m3754a(this.f158329a);
    }

    @NotNull
    public final String toString() {
        return "PrefetchedMediationRevenue(value=" + this.f158329a + ")";
    }
}
