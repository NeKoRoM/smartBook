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

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yv */
/* JADX INFO: loaded from: classes.dex */
@Serializable
public final class C22860yv {

    @NotNull
    public static final b Companion = new b(0);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f161574a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f161575b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yv$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Deprecated
    public static final class a implements GeneratedSerializer<C22860yv> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f161576a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f161577b;

        static {
            a aVar = new a();
            f161576a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.yandex.mobile.ads.features.debugpanel.data.remote.model.DebugPanelWaterfallParameter", aVar, 2);
            pluginGeneratedSerialDescriptor.m160241o("name", false);
            pluginGeneratedSerialDescriptor.m160241o("value", false);
            f161577b = pluginGeneratedSerialDescriptor;
        }

        private a() {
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
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f161577b;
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
            return new C22860yv(i3, strMo159966i, strMo159966i2);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f161577b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            C22860yv value = (C22860yv) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f161577b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            C22860yv.m143348a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yv$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<C22860yv> serializer() {
            return a.f161576a;
        }
    }

    @Deprecated
    public /* synthetic */ C22860yv(int i3, @SerialName String str, @SerialName String str2) {
        if (3 != (i3 & 3)) {
            PluginExceptionsKt.m160228a(i3, 3, a.f161576a.getDescriptor());
        }
        this.f161574a = str;
        this.f161575b = str2;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m143348a(C22860yv c22860yv, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 0, c22860yv.f161574a);
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 1, c22860yv.f161575b);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m143349a() {
        return this.f161574a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m143350b() {
        return this.f161575b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22860yv)) {
            return false;
        }
        C22860yv c22860yv = (C22860yv) obj;
        return Intrinsics.m151739e(this.f161574a, c22860yv.f161574a) && Intrinsics.m151739e(this.f161575b, c22860yv.f161575b);
    }

    public final int hashCode() {
        return this.f161575b.hashCode() + (this.f161574a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelWaterfallParameter(name=" + this.f161574a + ", value=" + this.f161575b + ")";
    }
}
