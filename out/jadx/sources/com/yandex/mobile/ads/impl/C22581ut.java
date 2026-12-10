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
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ut */
/* JADX INFO: loaded from: classes12.dex */
@Serializable
public final class C22581ut {

    @NotNull
    public static final b Companion = new b(0);

    /* JADX INFO: renamed from: f */
    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f159569f = {null, null, new ArrayListSerializer(C21955ku.a.f154786a), null, null};

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f159570a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f159571b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<C21955ku> f159572c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f159573d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final String f159574e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ut$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Deprecated
    public static final class a implements GeneratedSerializer<C22581ut> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f159575a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f159576b;

        static {
            a aVar = new a();
            f159575a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.yandex.mobile.ads.features.debugpanel.data.remote.model.DebugPanelAdUnitBiddingMediation", aVar, 5);
            pluginGeneratedSerialDescriptor.m160241o("adapter", true);
            pluginGeneratedSerialDescriptor.m160241o("network_name", false);
            pluginGeneratedSerialDescriptor.m160241o("bidding_parameters", false);
            pluginGeneratedSerialDescriptor.m160241o("network_ad_unit_id", true);
            pluginGeneratedSerialDescriptor.m160241o("network_ad_unit_id_name", true);
            f159576b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = C22581ut.f159569f;
            StringSerializer stringSerializer = StringSerializer.f182747a;
            return new KSerializer[]{BuiltinSerializersKt.m159916u(stringSerializer), stringSerializer, kSerializerArr[2], BuiltinSerializersKt.m159916u(stringSerializer), BuiltinSerializersKt.m159916u(stringSerializer)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            String str;
            String str2;
            List list;
            String str3;
            String str4;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f159576b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            KSerializer[] kSerializerArr = C22581ut.f159569f;
            String str5 = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                StringSerializer stringSerializer = StringSerializer.f182747a;
                String str6 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 0, stringSerializer, null);
                String strMo159966i = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 1);
                List list2 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], null);
                String str7 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 3, stringSerializer, null);
                list = list2;
                str4 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 4, stringSerializer, null);
                str3 = str7;
                str2 = strMo159966i;
                str = str6;
                i3 = 31;
            } else {
                String strMo159966i2 = null;
                List list3 = null;
                String str8 = null;
                String str9 = null;
                int i4 = 0;
                boolean z2 = true;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z2 = false;
                    } else if (iMo39144w == 0) {
                        str5 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 0, StringSerializer.f182747a, str5);
                        i4 |= 1;
                    } else if (iMo39144w == 1) {
                        strMo159966i2 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 1);
                        i4 |= 2;
                    } else if (iMo39144w == 2) {
                        list3 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], list3);
                        i4 |= 4;
                    } else if (iMo39144w == 3) {
                        str8 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 3, StringSerializer.f182747a, str8);
                        i4 |= 8;
                    } else {
                        if (iMo39144w != 4) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        str9 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 4, StringSerializer.f182747a, str9);
                        i4 |= 16;
                    }
                }
                i3 = i4;
                str = str5;
                str2 = strMo159966i2;
                list = list3;
                str3 = str8;
                str4 = str9;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new C22581ut(i3, str, str2, str3, str4, list);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f159576b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            C22581ut value = (C22581ut) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f159576b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            C22581ut.m141762a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ut$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<C22581ut> serializer() {
            return a.f159575a;
        }
    }

    @Deprecated
    public /* synthetic */ C22581ut(int i3, @SerialName String str, @SerialName String str2, @SerialName String str3, @SerialName String str4, @SerialName List list) {
        if (6 != (i3 & 6)) {
            PluginExceptionsKt.m160228a(i3, 6, a.f159575a.getDescriptor());
        }
        if ((i3 & 1) == 0) {
            this.f159570a = null;
        } else {
            this.f159570a = str;
        }
        this.f159571b = str2;
        this.f159572c = list;
        if ((i3 & 8) == 0) {
            this.f159573d = null;
        } else {
            this.f159573d = str3;
        }
        if ((i3 & 16) == 0) {
            this.f159574e = null;
        } else {
            this.f159574e = str4;
        }
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m141762a(C22581ut c22581ut, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        KSerializer<Object>[] kSerializerArr = f159569f;
        if (compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 0) || c22581ut.f159570a != null) {
            compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 0, StringSerializer.f182747a, c22581ut.f159570a);
        }
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 1, c22581ut.f159571b);
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], c22581ut.f159572c);
        if (compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 3) || c22581ut.f159573d != null) {
            compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 3, StringSerializer.f182747a, c22581ut.f159573d);
        }
        if (!compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 4) && c22581ut.f159574e == null) {
            return;
        }
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 4, StringSerializer.f182747a, c22581ut.f159574e);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m141764b() {
        return this.f159573d;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<C21955ku> m141765c() {
        return this.f159572c;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m141766d() {
        return this.f159574e;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m141767e() {
        return this.f159571b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22581ut)) {
            return false;
        }
        C22581ut c22581ut = (C22581ut) obj;
        return Intrinsics.m151739e(this.f159570a, c22581ut.f159570a) && Intrinsics.m151739e(this.f159571b, c22581ut.f159571b) && Intrinsics.m151739e(this.f159572c, c22581ut.f159572c) && Intrinsics.m151739e(this.f159573d, c22581ut.f159573d) && Intrinsics.m151739e(this.f159574e, c22581ut.f159574e);
    }

    public final int hashCode() {
        String str = this.f159570a;
        int iM142350a = C22677w8.m142350a(this.f159572c, C22159o3.m139341a(this.f159571b, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        String str2 = this.f159573d;
        int iHashCode = (iM142350a + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f159574e;
        return iHashCode + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelAdUnitBiddingMediation(adapter=" + this.f159570a + ", networkName=" + this.f159571b + ", biddingParameters=" + this.f159572c + ", adUnitId=" + this.f159573d + ", networkAdUnitIdName=" + this.f159574e + ")";
    }
}
