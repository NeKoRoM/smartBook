package com.yandex.mobile.ads.impl;

import com.json.mediationsdk.C13748d;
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

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xt */
/* JADX INFO: loaded from: classes5.dex */
@Serializable
public final class C22780xt {

    @NotNull
    public static final b Companion = new b(0);

    /* JADX INFO: renamed from: c */
    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f161047c = {new ArrayListSerializer(C21295au.a.f150079a), new ArrayListSerializer(C22581ut.a.f159575a)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C21295au> f161048a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<C22581ut> f161049b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xt$a */
    /* JADX INFO: loaded from: classes3.dex */
    @Deprecated
    public static final class a implements GeneratedSerializer<C22780xt> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f161050a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f161051b;

        static {
            a aVar = new a();
            f161050a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.yandex.mobile.ads.features.debugpanel.data.remote.model.DebugPanelAdUnitMediation", aVar, 2);
            pluginGeneratedSerialDescriptor.m160241o(C13748d.f101434g, false);
            pluginGeneratedSerialDescriptor.m160241o("bidding", false);
            f161051b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = C22780xt.f161047c;
            return new KSerializer[]{kSerializerArr[0], kSerializerArr[1]};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            List list;
            List list2;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f161051b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            KSerializer[] kSerializerArr = C22780xt.f161047c;
            List list3 = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                list = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 0, kSerializerArr[0], null);
                list2 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], null);
                i3 = 3;
            } else {
                List list4 = null;
                int i4 = 0;
                boolean z2 = true;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z2 = false;
                    } else if (iMo39144w == 0) {
                        list3 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 0, kSerializerArr[0], list3);
                        i4 |= 1;
                    } else {
                        if (iMo39144w != 1) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        list4 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], list4);
                        i4 |= 2;
                    }
                }
                i3 = i4;
                list = list3;
                list2 = list4;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new C22780xt(i3, list, list2);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f161051b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            C22780xt value = (C22780xt) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f161051b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            C22780xt.m142822a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xt$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<C22780xt> serializer() {
            return a.f161050a;
        }
    }

    @Deprecated
    public /* synthetic */ C22780xt(int i3, @SerialName List list, @SerialName List list2) {
        if (3 != (i3 & 3)) {
            PluginExceptionsKt.m160228a(i3, 3, a.f161050a.getDescriptor());
        }
        this.f161048a = list;
        this.f161049b = list2;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m142822a(C22780xt c22780xt, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        KSerializer<Object>[] kSerializerArr = f161047c;
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 0, kSerializerArr[0], c22780xt.f161048a);
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], c22780xt.f161049b);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<C22581ut> m142824b() {
        return this.f161049b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<C21295au> m142825c() {
        return this.f161048a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22780xt)) {
            return false;
        }
        C22780xt c22780xt = (C22780xt) obj;
        return Intrinsics.m151739e(this.f161048a, c22780xt.f161048a) && Intrinsics.m151739e(this.f161049b, c22780xt.f161049b);
    }

    public final int hashCode() {
        return this.f161049b.hashCode() + (this.f161048a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelAdUnitMediation(waterfall=" + this.f161048a + ", bidding=" + this.f161049b + ")";
    }
}
