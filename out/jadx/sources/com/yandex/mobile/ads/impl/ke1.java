package com.yandex.mobile.ads.impl;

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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class ke1 {

    @NotNull
    public static final C21927b Companion = new C21927b(0);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f154619a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f154620b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ke1$a */
    /* JADX INFO: loaded from: classes11.dex */
    @Deprecated
    public static final class C21926a implements GeneratedSerializer<ke1> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C21926a f154621a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f154622b;

        static {
            C21926a c21926a = new C21926a();
            f154621a = c21926a;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.monetization.ads.base.model.mediation.prefetch.PrefetchedMediationNetworkWinner", c21926a, 2);
            pluginGeneratedSerialDescriptor.m160241o("name", false);
            pluginGeneratedSerialDescriptor.m160241o("network_ad_unit", false);
            f154622b = pluginGeneratedSerialDescriptor;
        }

        private C21926a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            StringSerializer stringSerializer = StringSerializer.f182747a;
            return new KSerializer[]{stringSerializer, stringSerializer};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            String strMo159966i;
            String strMo159966i2;
            int i3;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f154622b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            if (compositeDecoderMo159961b.mo159968k()) {
                strMo159966i = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                strMo159966i2 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 1);
                i3 = 3;
            } else {
                strMo159966i = null;
                String strMo159966i3 = null;
                int i4 = 0;
                boolean z2 = true;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z2 = false;
                    } else if (iMo39144w == 0) {
                        strMo159966i = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                        i4 |= 1;
                    } else {
                        if (iMo39144w != 1) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        strMo159966i3 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 1);
                        i4 |= 2;
                    }
                }
                strMo159966i2 = strMo159966i3;
                i3 = i4;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new ke1(i3, strMo159966i, strMo159966i2);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f154622b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            ke1 value = (ke1) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f154622b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            ke1.m138176a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ke1$b */
    public static final class C21927b {
        private C21927b() {
        }

        public /* synthetic */ C21927b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<ke1> serializer() {
            return C21926a.f154621a;
        }
    }

    @Deprecated
    public /* synthetic */ ke1(int i3, @SerialName String str, @SerialName String str2) {
        if (3 != (i3 & 3)) {
            PluginExceptionsKt.m160228a(i3, 3, C21926a.f154621a.getDescriptor());
        }
        this.f154619a = str;
        this.f154620b = str2;
    }

    public ke1(@NotNull String networkName, @NotNull String networkAdUnit) {
        Intrinsics.m151744j(networkName, "networkName");
        Intrinsics.m151744j(networkAdUnit, "networkAdUnit");
        this.f154619a = networkName;
        this.f154620b = networkAdUnit;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m138176a(ke1 ke1Var, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 0, ke1Var.f154619a);
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 1, ke1Var.f154620b);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ke1)) {
            return false;
        }
        ke1 ke1Var = (ke1) obj;
        return Intrinsics.m151739e(this.f154619a, ke1Var.f154619a) && Intrinsics.m151739e(this.f154620b, ke1Var.f154620b);
    }

    public final int hashCode() {
        return this.f154620b.hashCode() + (this.f154619a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "PrefetchedMediationNetworkWinner(networkName=" + this.f154619a + ", networkAdUnit=" + this.f154620b + ")";
    }
}
