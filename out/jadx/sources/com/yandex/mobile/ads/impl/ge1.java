package com.yandex.mobile.ads.impl;

import com.json.mediationsdk.impressionData.ImpressionData;
import kotlin.Deprecated;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Serializable
public final class ge1 {

    @NotNull
    public static final C21669b Companion = new C21669b(0);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f152764a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final ke1 f152765b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final se1 f152766c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final qe1 f152767d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final String f152768e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ge1$a */
    /* JADX INFO: loaded from: classes3.dex */
    @Deprecated
    public static final class C21668a implements GeneratedSerializer<ge1> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C21668a f152769a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f152770b;

        static {
            C21668a c21668a = new C21668a();
            f152769a = c21668a;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.monetization.ads.base.model.mediation.prefetch.PrefetchedMediationInfo", c21668a, 5);
            pluginGeneratedSerialDescriptor.m160241o("adapter", false);
            pluginGeneratedSerialDescriptor.m160241o("network_winner", false);
            pluginGeneratedSerialDescriptor.m160241o(ImpressionData.IMPRESSION_DATA_KEY_REVENUE, false);
            pluginGeneratedSerialDescriptor.m160241o("result", false);
            pluginGeneratedSerialDescriptor.m160241o("network_ad_info", false);
            f152770b = pluginGeneratedSerialDescriptor;
        }

        private C21668a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            StringSerializer stringSerializer = StringSerializer.f182747a;
            return new KSerializer[]{stringSerializer, BuiltinSerializersKt.m159916u(ke1.C21926a.f154621a), BuiltinSerializersKt.m159916u(se1.C22441a.f158330a), qe1.C22314a.f157278a, BuiltinSerializersKt.m159916u(stringSerializer)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            String str;
            ke1 ke1Var;
            se1 se1Var;
            qe1 qe1Var;
            String str2;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f152770b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            String strMo159966i = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                String strMo159966i2 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                ke1 ke1Var2 = (ke1) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, ke1.C21926a.f154621a, null);
                se1 se1Var2 = (se1) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 2, se1.C22441a.f158330a, null);
                str = strMo159966i2;
                qe1Var = (qe1) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 3, qe1.C22314a.f157278a, null);
                str2 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 4, StringSerializer.f182747a, null);
                se1Var = se1Var2;
                ke1Var = ke1Var2;
                i3 = 31;
            } else {
                ke1 ke1Var3 = null;
                se1 se1Var3 = null;
                qe1 qe1Var2 = null;
                String str3 = null;
                int i4 = 0;
                boolean z2 = true;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z2 = false;
                    } else if (iMo39144w == 0) {
                        strMo159966i = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                        i4 |= 1;
                    } else if (iMo39144w == 1) {
                        ke1Var3 = (ke1) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, ke1.C21926a.f154621a, ke1Var3);
                        i4 |= 2;
                    } else if (iMo39144w == 2) {
                        se1Var3 = (se1) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 2, se1.C22441a.f158330a, se1Var3);
                        i4 |= 4;
                    } else if (iMo39144w == 3) {
                        qe1Var2 = (qe1) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 3, qe1.C22314a.f157278a, qe1Var2);
                        i4 |= 8;
                    } else {
                        if (iMo39144w != 4) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        str3 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 4, StringSerializer.f182747a, str3);
                        i4 |= 16;
                    }
                }
                i3 = i4;
                str = strMo159966i;
                ke1Var = ke1Var3;
                se1Var = se1Var3;
                qe1Var = qe1Var2;
                str2 = str3;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new ge1(i3, str, ke1Var, se1Var, qe1Var, str2);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f152770b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            ge1 value = (ge1) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f152770b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            ge1.m136676a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ge1$b */
    public static final class C21669b {
        private C21669b() {
        }

        public /* synthetic */ C21669b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<ge1> serializer() {
            return C21668a.f152769a;
        }
    }

    @Deprecated
    public /* synthetic */ ge1(int i3, @SerialName String str, @SerialName ke1 ke1Var, @SerialName se1 se1Var, @SerialName qe1 qe1Var, @SerialName String str2) {
        if (31 != (i3 & 31)) {
            PluginExceptionsKt.m160228a(i3, 31, C21668a.f152769a.getDescriptor());
        }
        this.f152764a = str;
        this.f152765b = ke1Var;
        this.f152766c = se1Var;
        this.f152767d = qe1Var;
        this.f152768e = str2;
    }

    public ge1(@NotNull String adapter, @Nullable ke1 ke1Var, @Nullable se1 se1Var, @NotNull qe1 result, @Nullable String str) {
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(result, "result");
        this.f152764a = adapter;
        this.f152765b = ke1Var;
        this.f152766c = se1Var;
        this.f152767d = result;
        this.f152768e = str;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m136676a(ge1 ge1Var, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 0, ge1Var.f152764a);
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 1, ke1.C21926a.f154621a, ge1Var.f152765b);
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 2, se1.C22441a.f158330a, ge1Var.f152766c);
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 3, qe1.C22314a.f157278a, ge1Var.f152767d);
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 4, StringSerializer.f182747a, ge1Var.f152768e);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ge1)) {
            return false;
        }
        ge1 ge1Var = (ge1) obj;
        return Intrinsics.m151739e(this.f152764a, ge1Var.f152764a) && Intrinsics.m151739e(this.f152765b, ge1Var.f152765b) && Intrinsics.m151739e(this.f152766c, ge1Var.f152766c) && Intrinsics.m151739e(this.f152767d, ge1Var.f152767d) && Intrinsics.m151739e(this.f152768e, ge1Var.f152768e);
    }

    public final int hashCode() {
        int iHashCode = this.f152764a.hashCode() * 31;
        ke1 ke1Var = this.f152765b;
        int iHashCode2 = (iHashCode + (ke1Var == null ? 0 : ke1Var.hashCode())) * 31;
        se1 se1Var = this.f152766c;
        int iHashCode3 = (this.f152767d.hashCode() + ((iHashCode2 + (se1Var == null ? 0 : se1Var.hashCode())) * 31)) * 31;
        String str = this.f152768e;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "PrefetchedMediationInfo(adapter=" + this.f152764a + ", networkWinner=" + this.f152765b + ", revenue=" + this.f152766c + ", result=" + this.f152767d + ", networkAdInfo=" + this.f152768e + ")";
    }
}
