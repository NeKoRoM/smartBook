package com.yandex.mobile.ads.impl;

import java.util.Map;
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
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes12.dex */
@Serializable
public final class ow0 {

    @NotNull
    public static final C22214b Companion = new C22214b(0);

    /* JADX INFO: renamed from: f */
    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f156499f;

    /* JADX INFO: renamed from: a */
    private final long f156500a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f156501b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f156502c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final Map<String, String> f156503d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final String f156504e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ow0$a */
    /* JADX INFO: loaded from: classes3.dex */
    @Deprecated
    public static final class C22213a implements GeneratedSerializer<ow0> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C22213a f156505a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f156506b;

        static {
            C22213a c22213a = new C22213a();
            f156505a = c22213a;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.monetization.ads.utils.logger.model.MobileAdsNetworkRequestLog", c22213a, 5);
            pluginGeneratedSerialDescriptor.m160241o("timestamp", false);
            pluginGeneratedSerialDescriptor.m160241o("method", false);
            pluginGeneratedSerialDescriptor.m160241o("url", false);
            pluginGeneratedSerialDescriptor.m160241o("headers", false);
            pluginGeneratedSerialDescriptor.m160241o("body", false);
            f156506b = pluginGeneratedSerialDescriptor;
        }

        private C22213a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            KSerializer[] kSerializerArr = ow0.f156499f;
            StringSerializer stringSerializer = StringSerializer.f182747a;
            return new KSerializer[]{LongSerializer.f182693a, stringSerializer, stringSerializer, BuiltinSerializersKt.m159916u(kSerializerArr[3]), BuiltinSerializersKt.m159916u(stringSerializer)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            String str;
            String str2;
            Map map;
            String str3;
            long j3;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f156506b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            KSerializer[] kSerializerArr = ow0.f156499f;
            String strMo159966i = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                long jMo159963e = compositeDecoderMo159961b.mo159963e(pluginGeneratedSerialDescriptor, 0);
                String strMo159966i2 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 1);
                String strMo159966i3 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 2);
                map = (Map) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 3, kSerializerArr[3], null);
                str = strMo159966i2;
                str3 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 4, StringSerializer.f182747a, null);
                str2 = strMo159966i3;
                j3 = jMo159963e;
                i3 = 31;
            } else {
                String str4 = null;
                long jMo159963e2 = 0;
                int i4 = 0;
                boolean z2 = true;
                String strMo159966i4 = null;
                Map map2 = null;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z2 = false;
                    } else if (iMo39144w == 0) {
                        jMo159963e2 = compositeDecoderMo159961b.mo159963e(pluginGeneratedSerialDescriptor, 0);
                        i4 |= 1;
                    } else if (iMo39144w == 1) {
                        strMo159966i = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 1);
                        i4 |= 2;
                    } else if (iMo39144w == 2) {
                        strMo159966i4 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 2);
                        i4 |= 4;
                    } else if (iMo39144w == 3) {
                        map2 = (Map) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 3, kSerializerArr[3], map2);
                        i4 |= 8;
                    } else {
                        if (iMo39144w != 4) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        str4 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 4, StringSerializer.f182747a, str4);
                        i4 |= 16;
                    }
                }
                i3 = i4;
                str = strMo159966i;
                str2 = strMo159966i4;
                map = map2;
                str3 = str4;
                j3 = jMo159963e2;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new ow0(i3, j3, str, str2, map, str3);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f156506b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            ow0 value = (ow0) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f156506b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            ow0.m139713a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ow0$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C22214b {
        private C22214b() {
        }

        public /* synthetic */ C22214b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<ow0> serializer() {
            return C22213a.f156505a;
        }
    }

    static {
        StringSerializer stringSerializer = StringSerializer.f182747a;
        f156499f = new KSerializer[]{null, null, null, new LinkedHashMapSerializer(stringSerializer, BuiltinSerializersKt.m159916u(stringSerializer)), null};
    }

    @Deprecated
    public /* synthetic */ ow0(int i3, @SerialName long j3, @SerialName String str, @SerialName String str2, @SerialName Map map, @SerialName String str3) {
        if (31 != (i3 & 31)) {
            PluginExceptionsKt.m160228a(i3, 31, C22213a.f156505a.getDescriptor());
        }
        this.f156500a = j3;
        this.f156501b = str;
        this.f156502c = str2;
        this.f156503d = map;
        this.f156504e = str3;
    }

    public ow0(long j3, @NotNull String method, @NotNull String url, @Nullable Map<String, String> map, @Nullable String str) {
        Intrinsics.m151744j(method, "method");
        Intrinsics.m151744j(url, "url");
        this.f156500a = j3;
        this.f156501b = method;
        this.f156502c = url;
        this.f156503d = map;
        this.f156504e = str;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m139713a(ow0 ow0Var, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        KSerializer<Object>[] kSerializerArr = f156499f;
        compositeEncoder.mo160005u(pluginGeneratedSerialDescriptor, 0, ow0Var.f156500a);
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 1, ow0Var.f156501b);
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 2, ow0Var.f156502c);
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 3, kSerializerArr[3], ow0Var.f156503d);
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 4, StringSerializer.f182747a, ow0Var.f156504e);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ow0)) {
            return false;
        }
        ow0 ow0Var = (ow0) obj;
        return this.f156500a == ow0Var.f156500a && Intrinsics.m151739e(this.f156501b, ow0Var.f156501b) && Intrinsics.m151739e(this.f156502c, ow0Var.f156502c) && Intrinsics.m151739e(this.f156503d, ow0Var.f156503d) && Intrinsics.m151739e(this.f156504e, ow0Var.f156504e);
    }

    public final int hashCode() {
        int iM139341a = C22159o3.m139341a(this.f156502c, C22159o3.m139341a(this.f156501b, AbstractC3742q.m42684a(this.f156500a) * 31, 31), 31);
        Map<String, String> map = this.f156503d;
        int iHashCode = (iM139341a + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.f156504e;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "MobileAdsNetworkRequestLog(timestamp=" + this.f156500a + ", method=" + this.f156501b + ", url=" + this.f156502c + ", headers=" + this.f156503d + ", body=" + this.f156504e + ")";
    }
}
