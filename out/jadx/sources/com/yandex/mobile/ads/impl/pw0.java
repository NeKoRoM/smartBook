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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes8.dex */
@Serializable
public final class pw0 {

    @NotNull
    public static final C22278b Companion = new C22278b(0);

    /* JADX INFO: renamed from: e */
    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f156988e;

    /* JADX INFO: renamed from: a */
    private final long f156989a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final Integer f156990b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final Map<String, String> f156991c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f156992d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pw0$a */
    /* JADX INFO: loaded from: classes3.dex */
    @Deprecated
    public static final class C22277a implements GeneratedSerializer<pw0> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C22277a f156993a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f156994b;

        static {
            C22277a c22277a = new C22277a();
            f156993a = c22277a;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.monetization.ads.utils.logger.model.MobileAdsNetworkResponseLog", c22277a, 4);
            pluginGeneratedSerialDescriptor.m160241o("timestamp", false);
            pluginGeneratedSerialDescriptor.m160241o("code", false);
            pluginGeneratedSerialDescriptor.m160241o("headers", false);
            pluginGeneratedSerialDescriptor.m160241o("body", false);
            f156994b = pluginGeneratedSerialDescriptor;
        }

        private C22277a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{LongSerializer.f182693a, BuiltinSerializersKt.m159916u(IntSerializer.f182680a), BuiltinSerializersKt.m159916u(pw0.f156988e[2]), BuiltinSerializersKt.m159916u(StringSerializer.f182747a)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            Integer num;
            Map map;
            String str;
            long j3;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f156994b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            KSerializer[] kSerializerArr = pw0.f156988e;
            Integer num2 = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                long jMo159963e = compositeDecoderMo159961b.mo159963e(pluginGeneratedSerialDescriptor, 0);
                Integer num3 = (Integer) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, IntSerializer.f182680a, null);
                map = (Map) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], null);
                num = num3;
                str = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 3, StringSerializer.f182747a, null);
                j3 = jMo159963e;
                i3 = 15;
            } else {
                long jMo159963e2 = 0;
                int i4 = 0;
                boolean z2 = true;
                Map map2 = null;
                String str2 = null;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z2 = false;
                    } else if (iMo39144w == 0) {
                        jMo159963e2 = compositeDecoderMo159961b.mo159963e(pluginGeneratedSerialDescriptor, 0);
                        i4 |= 1;
                    } else if (iMo39144w == 1) {
                        num2 = (Integer) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, IntSerializer.f182680a, num2);
                        i4 |= 2;
                    } else if (iMo39144w == 2) {
                        map2 = (Map) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], map2);
                        i4 |= 4;
                    } else {
                        if (iMo39144w != 3) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        str2 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 3, StringSerializer.f182747a, str2);
                        i4 |= 8;
                    }
                }
                i3 = i4;
                num = num2;
                map = map2;
                str = str2;
                j3 = jMo159963e2;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new pw0(i3, j3, num, map, str);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f156994b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            pw0 value = (pw0) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f156994b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            pw0.m139910a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pw0$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C22278b {
        private C22278b() {
        }

        public /* synthetic */ C22278b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<pw0> serializer() {
            return C22277a.f156993a;
        }
    }

    static {
        StringSerializer stringSerializer = StringSerializer.f182747a;
        f156988e = new KSerializer[]{null, null, new LinkedHashMapSerializer(stringSerializer, BuiltinSerializersKt.m159916u(stringSerializer)), null};
    }

    @Deprecated
    public /* synthetic */ pw0(int i3, @SerialName long j3, @SerialName Integer num, @SerialName Map map, @SerialName String str) {
        if (15 != (i3 & 15)) {
            PluginExceptionsKt.m160228a(i3, 15, C22277a.f156993a.getDescriptor());
        }
        this.f156989a = j3;
        this.f156990b = num;
        this.f156991c = map;
        this.f156992d = str;
    }

    public pw0(long j3, @Nullable Integer num, @Nullable Map<String, String> map, @Nullable String str) {
        this.f156989a = j3;
        this.f156990b = num;
        this.f156991c = map;
        this.f156992d = str;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m139910a(pw0 pw0Var, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        KSerializer<Object>[] kSerializerArr = f156988e;
        compositeEncoder.mo160005u(pluginGeneratedSerialDescriptor, 0, pw0Var.f156989a);
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 1, IntSerializer.f182680a, pw0Var.f156990b);
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], pw0Var.f156991c);
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 3, StringSerializer.f182747a, pw0Var.f156992d);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pw0)) {
            return false;
        }
        pw0 pw0Var = (pw0) obj;
        return this.f156989a == pw0Var.f156989a && Intrinsics.m151739e(this.f156990b, pw0Var.f156990b) && Intrinsics.m151739e(this.f156991c, pw0Var.f156991c) && Intrinsics.m151739e(this.f156992d, pw0Var.f156992d);
    }

    public final int hashCode() {
        int iM42684a = AbstractC3742q.m42684a(this.f156989a) * 31;
        Integer num = this.f156990b;
        int iHashCode = (iM42684a + (num == null ? 0 : num.hashCode())) * 31;
        Map<String, String> map = this.f156991c;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.f156992d;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "MobileAdsNetworkResponseLog(timestamp=" + this.f156989a + ", statusCode=" + this.f156990b + ", headers=" + this.f156991c + ", body=" + this.f156992d + ")";
    }
}
