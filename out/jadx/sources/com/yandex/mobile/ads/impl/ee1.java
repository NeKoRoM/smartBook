package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.JvmField;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Serializable
public final class ee1 {

    @NotNull
    public static final C21542b Companion = new C21542b(0);

    /* JADX INFO: renamed from: b */
    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f151922b = {new ArrayListSerializer(ge1.C21668a.f152769a)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<ge1> f151923a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ee1$a */
    /* JADX INFO: loaded from: classes11.dex */
    @Deprecated
    public static final class C21541a implements GeneratedSerializer<ee1> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C21541a f151924a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f151925b;

        static {
            C21541a c21541a = new C21541a();
            f151924a = c21541a;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.monetization.ads.base.model.mediation.prefetch.PrefetchedMediationData", c21541a, 1);
            pluginGeneratedSerialDescriptor.m160241o("prefetched_mediation_data", false);
            f151925b = pluginGeneratedSerialDescriptor;
        }

        private C21541a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{ee1.f151922b[0]};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            List list;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f151925b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            KSerializer[] kSerializerArr = ee1.f151922b;
            int i3 = 1;
            List list2 = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                list = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 0, kSerializerArr[0], null);
            } else {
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
                        list2 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 0, kSerializerArr[0], list2);
                        i4 = 1;
                    }
                }
                list = list2;
                i3 = i4;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new ee1(i3, list);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f151925b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            ee1 value = (ee1) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f151925b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            ee1.m135782a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ee1$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C21542b {
        private C21542b() {
        }

        public /* synthetic */ C21542b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<ee1> serializer() {
            return C21541a.f151924a;
        }
    }

    @Deprecated
    public /* synthetic */ ee1(int i3, @SerialName List list) {
        if (1 != (i3 & 1)) {
            PluginExceptionsKt.m160228a(i3, 1, C21541a.f151924a.getDescriptor());
        }
        this.f151923a = list;
    }

    public ee1(@NotNull List<ge1> mediationPrefetchAdapters) {
        Intrinsics.m151744j(mediationPrefetchAdapters, "mediationPrefetchAdapters");
        this.f151923a = mediationPrefetchAdapters;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m135782a(ee1 ee1Var, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 0, f151922b[0], ee1Var.f151923a);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ee1) && Intrinsics.m151739e(this.f151923a, ((ee1) obj).f151923a);
    }

    public final int hashCode() {
        return this.f151923a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "PrefetchedMediationData(mediationPrefetchAdapters=" + this.f151923a + ")";
    }
}
