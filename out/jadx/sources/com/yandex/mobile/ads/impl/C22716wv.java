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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wv */
/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class C22716wv {

    @NotNull
    public static final b Companion = new b(0);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f160659a;

    /* JADX INFO: renamed from: b */
    private final double f160660b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wv$a */
    /* JADX INFO: loaded from: classes4.dex */
    @Deprecated
    public static final class a implements GeneratedSerializer<C22716wv> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f160661a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f160662b;

        static {
            a aVar = new a();
            f160661a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.yandex.mobile.ads.features.debugpanel.data.remote.model.DebugPanelWaterfallCpmFloor", aVar, 2);
            pluginGeneratedSerialDescriptor.m160241o("network_ad_unit_id", false);
            pluginGeneratedSerialDescriptor.m160241o("min_cpm", false);
            f160662b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{StringSerializer.f182747a, DoubleSerializer.f182653a};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            String strMo159966i;
            double dMo159958F;
            int i3;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f160662b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            if (compositeDecoderMo159961b.mo159968k()) {
                strMo159966i = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                dMo159958F = compositeDecoderMo159961b.mo159958F(pluginGeneratedSerialDescriptor, 1);
                i3 = 3;
            } else {
                strMo159966i = null;
                double dMo159958F2 = 0.0d;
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
                        dMo159958F2 = compositeDecoderMo159961b.mo159958F(pluginGeneratedSerialDescriptor, 1);
                        i4 |= 2;
                    }
                }
                dMo159958F = dMo159958F2;
                i3 = i4;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new C22716wv(i3, strMo159966i, dMo159958F);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f160662b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            C22716wv value = (C22716wv) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f160662b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            C22716wv.m142566a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wv$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<C22716wv> serializer() {
            return a.f160661a;
        }
    }

    @Deprecated
    public /* synthetic */ C22716wv(int i3, @SerialName String str, @SerialName double d3) {
        if (3 != (i3 & 3)) {
            PluginExceptionsKt.m160228a(i3, 3, a.f160661a.getDescriptor());
        }
        this.f160659a = str;
        this.f160660b = d3;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m142566a(C22716wv c22716wv, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 0, c22716wv.f160659a);
        compositeEncoder.mo159987G(pluginGeneratedSerialDescriptor, 1, c22716wv.f160660b);
    }

    /* JADX INFO: renamed from: a */
    public final double m142567a() {
        return this.f160660b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m142568b() {
        return this.f160659a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22716wv)) {
            return false;
        }
        C22716wv c22716wv = (C22716wv) obj;
        return Intrinsics.m151739e(this.f160659a, c22716wv.f160659a) && Double.compare(this.f160660b, c22716wv.f160660b) == 0;
    }

    public final int hashCode() {
        return AbstractC0556b.m3754a(this.f160660b) + (this.f160659a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelWaterfallCpmFloor(networkAdUnitId=" + this.f160659a + ", minCpm=" + this.f160660b + ")";
    }
}
