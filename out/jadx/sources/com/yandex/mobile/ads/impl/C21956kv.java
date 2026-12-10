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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kv */
/* JADX INFO: loaded from: classes7.dex */
@Serializable
public final class C21956kv {

    @NotNull
    public static final b Companion = new b(0);

    /* JADX INFO: renamed from: d */
    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f154795d = {null, null, new ArrayListSerializer(StringSerializer.f182747a)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f154796a;

    /* JADX INFO: renamed from: b */
    private final boolean f154797b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<String> f154798c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kv$a */
    /* JADX INFO: loaded from: classes4.dex */
    @Deprecated
    public static final class a implements GeneratedSerializer<C21956kv> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f154799a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f154800b;

        static {
            a aVar = new a();
            f154799a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.yandex.mobile.ads.features.debugpanel.data.local.model.DebugPanelSdkData", aVar, 3);
            pluginGeneratedSerialDescriptor.m160241o("version", false);
            pluginGeneratedSerialDescriptor.m160241o("is_integrated", false);
            pluginGeneratedSerialDescriptor.m160241o("integration_messages", false);
            f154800b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{StringSerializer.f182747a, BooleanSerializer.f182624a, C21956kv.f154795d[2]};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            boolean zMo159956C;
            String strMo159966i;
            List list;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f154800b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            KSerializer[] kSerializerArr = C21956kv.f154795d;
            if (compositeDecoderMo159961b.mo159968k()) {
                strMo159966i = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                zMo159956C = compositeDecoderMo159961b.mo159956C(pluginGeneratedSerialDescriptor, 1);
                list = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], null);
                i3 = 7;
            } else {
                String strMo159966i2 = null;
                List list2 = null;
                int i4 = 0;
                boolean zMo159956C2 = false;
                boolean z2 = true;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z2 = false;
                    } else if (iMo39144w == 0) {
                        strMo159966i2 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                        i4 |= 1;
                    } else if (iMo39144w == 1) {
                        zMo159956C2 = compositeDecoderMo159961b.mo159956C(pluginGeneratedSerialDescriptor, 1);
                        i4 |= 2;
                    } else {
                        if (iMo39144w != 2) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        list2 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], list2);
                        i4 |= 4;
                    }
                }
                i3 = i4;
                zMo159956C = zMo159956C2;
                strMo159966i = strMo159966i2;
                list = list2;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new C21956kv(i3, strMo159966i, zMo159956C, list);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f154800b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            C21956kv value = (C21956kv) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f154800b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            C21956kv.m138317a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kv$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<C21956kv> serializer() {
            return a.f154799a;
        }
    }

    @Deprecated
    public /* synthetic */ C21956kv(int i3, @SerialName String str, @SerialName boolean z2, @SerialName List list) {
        if (7 != (i3 & 7)) {
            PluginExceptionsKt.m160228a(i3, 7, a.f154799a.getDescriptor());
        }
        this.f154796a = str;
        this.f154797b = z2;
        this.f154798c = list;
    }

    public C21956kv(boolean z2, @NotNull List integrationMessages) {
        Intrinsics.m151744j("7.6.0", "version");
        Intrinsics.m151744j(integrationMessages, "integrationMessages");
        this.f154796a = "7.6.0";
        this.f154797b = z2;
        this.f154798c = integrationMessages;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m138317a(C21956kv c21956kv, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        KSerializer<Object>[] kSerializerArr = f154795d;
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 0, c21956kv.f154796a);
        compositeEncoder.mo160000o(pluginGeneratedSerialDescriptor, 1, c21956kv.f154797b);
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], c21956kv.f154798c);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<String> m138319b() {
        return this.f154798c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m138320c() {
        return this.f154796a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m138321d() {
        return this.f154797b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21956kv)) {
            return false;
        }
        C21956kv c21956kv = (C21956kv) obj;
        return Intrinsics.m151739e(this.f154796a, c21956kv.f154796a) && this.f154797b == c21956kv.f154797b && Intrinsics.m151739e(this.f154798c, c21956kv.f154798c);
    }

    public final int hashCode() {
        return this.f154798c.hashCode() + C22357r6.m140254a(this.f154797b, this.f154796a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelSdkData(version=" + this.f154796a + ", isIntegratedSuccess=" + this.f154797b + ", integrationMessages=" + this.f154798c + ")";
    }
}
