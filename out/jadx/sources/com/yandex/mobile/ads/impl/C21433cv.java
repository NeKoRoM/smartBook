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

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cv */
/* JADX INFO: loaded from: classes11.dex */
@Serializable
public final class C21433cv {

    @NotNull
    public static final b Companion = new b(0);

    /* JADX INFO: renamed from: f */
    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f151146f = {null, null, null, new ArrayListSerializer(StringSerializer.f182747a), null};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f151147a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f151148b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f151149c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final List<String> f151150d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final String f151151e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cv$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Deprecated
    public static final class a implements GeneratedSerializer<C21433cv> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f151152a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f151153b;

        static {
            a aVar = new a();
            f151152a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.yandex.mobile.ads.features.debugpanel.data.remote.model.DebugPanelMediationNetwork", aVar, 5);
            pluginGeneratedSerialDescriptor.m160241o("name", false);
            pluginGeneratedSerialDescriptor.m160241o("logo_url", true);
            pluginGeneratedSerialDescriptor.m160241o("adapter_status", true);
            pluginGeneratedSerialDescriptor.m160241o("adapters", false);
            pluginGeneratedSerialDescriptor.m160241o("latest_adapter_version", true);
            f151153b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = C21433cv.f151146f;
            StringSerializer stringSerializer = StringSerializer.f182747a;
            return new KSerializer[]{stringSerializer, BuiltinSerializersKt.m159916u(stringSerializer), BuiltinSerializersKt.m159916u(stringSerializer), kSerializerArr[3], BuiltinSerializersKt.m159916u(stringSerializer)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            String str;
            String str2;
            String str3;
            List list;
            String str4;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f151153b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            KSerializer[] kSerializerArr = C21433cv.f151146f;
            String strMo159966i = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                String strMo159966i2 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                StringSerializer stringSerializer = StringSerializer.f182747a;
                String str5 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, stringSerializer, null);
                String str6 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 2, stringSerializer, null);
                list = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 3, kSerializerArr[3], null);
                str = strMo159966i2;
                str4 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 4, stringSerializer, null);
                str3 = str6;
                str2 = str5;
                i3 = 31;
            } else {
                String str7 = null;
                String str8 = null;
                List list2 = null;
                String str9 = null;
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
                        str7 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, StringSerializer.f182747a, str7);
                        i4 |= 2;
                    } else if (iMo39144w == 2) {
                        str8 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 2, StringSerializer.f182747a, str8);
                        i4 |= 4;
                    } else if (iMo39144w == 3) {
                        list2 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 3, kSerializerArr[3], list2);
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
                str = strMo159966i;
                str2 = str7;
                str3 = str8;
                list = list2;
                str4 = str9;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new C21433cv(i3, str, str2, str3, str4, list);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f151153b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            C21433cv value = (C21433cv) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f151153b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            C21433cv.m135078a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cv$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<C21433cv> serializer() {
            return a.f151152a;
        }
    }

    @Deprecated
    public /* synthetic */ C21433cv(int i3, @SerialName String str, @SerialName String str2, @SerialName String str3, @SerialName String str4, @SerialName List list) {
        if (9 != (i3 & 9)) {
            PluginExceptionsKt.m160228a(i3, 9, a.f151152a.getDescriptor());
        }
        this.f151147a = str;
        if ((i3 & 2) == 0) {
            this.f151148b = null;
        } else {
            this.f151148b = str2;
        }
        if ((i3 & 4) == 0) {
            this.f151149c = null;
        } else {
            this.f151149c = str3;
        }
        this.f151150d = list;
        if ((i3 & 16) == 0) {
            this.f151151e = null;
        } else {
            this.f151151e = str4;
        }
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m135078a(C21433cv c21433cv, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        KSerializer<Object>[] kSerializerArr = f151146f;
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 0, c21433cv.f151147a);
        if (compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 1) || c21433cv.f151148b != null) {
            compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 1, StringSerializer.f182747a, c21433cv.f151148b);
        }
        if (compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 2) || c21433cv.f151149c != null) {
            compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 2, StringSerializer.f182747a, c21433cv.f151149c);
        }
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 3, kSerializerArr[3], c21433cv.f151150d);
        if (!compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 4) && c21433cv.f151151e == null) {
            return;
        }
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 4, StringSerializer.f182747a, c21433cv.f151151e);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<String> m135080b() {
        return this.f151150d;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m135081c() {
        return this.f151151e;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m135082d() {
        return this.f151148b;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m135083e() {
        return this.f151147a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21433cv)) {
            return false;
        }
        C21433cv c21433cv = (C21433cv) obj;
        return Intrinsics.m151739e(this.f151147a, c21433cv.f151147a) && Intrinsics.m151739e(this.f151148b, c21433cv.f151148b) && Intrinsics.m151739e(this.f151149c, c21433cv.f151149c) && Intrinsics.m151739e(this.f151150d, c21433cv.f151150d) && Intrinsics.m151739e(this.f151151e, c21433cv.f151151e);
    }

    public final int hashCode() {
        int iHashCode = this.f151147a.hashCode() * 31;
        String str = this.f151148b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f151149c;
        int iM142350a = C22677w8.m142350a(this.f151150d, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.f151151e;
        return iM142350a + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelMediationNetwork(name=" + this.f151147a + ", logoUrl=" + this.f151148b + ", adapterStatus=" + this.f151149c + ", adapters=" + this.f151150d + ", latestAdapterVersion=" + this.f151151e + ")";
    }
}
