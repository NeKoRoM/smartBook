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

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.au */
/* JADX INFO: loaded from: classes5.dex */
@Serializable
public final class C21295au {

    @NotNull
    public static final b Companion = new b(0);

    /* JADX INFO: renamed from: g */
    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f150072g = {null, null, new ArrayListSerializer(C22860yv.a.f161576a), null, null, new ArrayListSerializer(C22716wv.a.f160661a)};

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f150073a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f150074b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<C22860yv> f150075c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f150076d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final C22784xv f150077e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final List<C22716wv> f150078f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.au$a */
    /* JADX INFO: loaded from: classes3.dex */
    @Deprecated
    public static final class a implements GeneratedSerializer<C21295au> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f150079a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f150080b;

        static {
            a aVar = new a();
            f150079a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.yandex.mobile.ads.features.debugpanel.data.remote.model.DebugPanelAdUnitWaterfallMediation", aVar, 6);
            pluginGeneratedSerialDescriptor.m160241o("adapter", true);
            pluginGeneratedSerialDescriptor.m160241o("network_name", false);
            pluginGeneratedSerialDescriptor.m160241o("waterfall_parameters", false);
            pluginGeneratedSerialDescriptor.m160241o("network_ad_unit_id_name", true);
            pluginGeneratedSerialDescriptor.m160241o("currency", false);
            pluginGeneratedSerialDescriptor.m160241o("cpm_floors", false);
            f150080b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = C21295au.f150072g;
            StringSerializer stringSerializer = StringSerializer.f182747a;
            return new KSerializer[]{BuiltinSerializersKt.m159916u(stringSerializer), stringSerializer, kSerializerArr[2], BuiltinSerializersKt.m159916u(stringSerializer), BuiltinSerializersKt.m159916u(C22784xv.a.f161067a), kSerializerArr[5]};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            String str;
            String str2;
            List list;
            String str3;
            C22784xv c22784xv;
            List list2;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f150080b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            KSerializer[] kSerializerArr = C21295au.f150072g;
            int i4 = 3;
            String str4 = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                StringSerializer stringSerializer = StringSerializer.f182747a;
                String str5 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 0, stringSerializer, null);
                String strMo159966i = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 1);
                List list3 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], null);
                String str6 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 3, stringSerializer, null);
                C22784xv c22784xv2 = (C22784xv) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 4, C22784xv.a.f161067a, null);
                list2 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], null);
                str3 = str6;
                c22784xv = c22784xv2;
                list = list3;
                str2 = strMo159966i;
                str = str5;
                i3 = 63;
            } else {
                String strMo159966i2 = null;
                List list4 = null;
                String str7 = null;
                C22784xv c22784xv3 = null;
                List list5 = null;
                int i5 = 0;
                boolean z2 = true;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    switch (iMo39144w) {
                        case -1:
                            i4 = 3;
                            z2 = false;
                            continue;
                        case 0:
                            str4 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 0, StringSerializer.f182747a, str4);
                            i5 |= 1;
                            i4 = 3;
                            break;
                        case 1:
                            strMo159966i2 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 1);
                            i5 |= 2;
                            break;
                        case 2:
                            list4 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], list4);
                            i5 |= 4;
                            break;
                        case 3:
                            str7 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, i4, StringSerializer.f182747a, str7);
                            i5 |= 8;
                            break;
                        case 4:
                            c22784xv3 = (C22784xv) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 4, C22784xv.a.f161067a, c22784xv3);
                            i5 |= 16;
                            break;
                        case 5:
                            list5 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], list5);
                            i5 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iMo39144w);
                    }
                }
                i3 = i5;
                str = str4;
                str2 = strMo159966i2;
                list = list4;
                str3 = str7;
                c22784xv = c22784xv3;
                list2 = list5;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new C21295au(i3, str, str2, list, str3, c22784xv, list2);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f150080b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            C21295au value = (C21295au) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f150080b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            C21295au.m134091a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.au$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<C21295au> serializer() {
            return a.f150079a;
        }
    }

    @Deprecated
    public /* synthetic */ C21295au(int i3, @SerialName String str, @SerialName String str2, @SerialName List list, @SerialName String str3, @SerialName C22784xv c22784xv, @SerialName List list2) {
        if (54 != (i3 & 54)) {
            PluginExceptionsKt.m160228a(i3, 54, a.f150079a.getDescriptor());
        }
        if ((i3 & 1) == 0) {
            this.f150073a = null;
        } else {
            this.f150073a = str;
        }
        this.f150074b = str2;
        this.f150075c = list;
        if ((i3 & 8) == 0) {
            this.f150076d = null;
        } else {
            this.f150076d = str3;
        }
        this.f150077e = c22784xv;
        this.f150078f = list2;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m134091a(C21295au c21295au, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        KSerializer<Object>[] kSerializerArr = f150072g;
        if (compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 0) || c21295au.f150073a != null) {
            compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 0, StringSerializer.f182747a, c21295au.f150073a);
        }
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 1, c21295au.f150074b);
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], c21295au.f150075c);
        if (compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 3) || c21295au.f150076d != null) {
            compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 3, StringSerializer.f182747a, c21295au.f150076d);
        }
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 4, C22784xv.a.f161067a, c21295au.f150077e);
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], c21295au.f150078f);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<C22716wv> m134093b() {
        return this.f150078f;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final C22784xv m134094c() {
        return this.f150077e;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m134095d() {
        return this.f150076d;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m134096e() {
        return this.f150074b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21295au)) {
            return false;
        }
        C21295au c21295au = (C21295au) obj;
        return Intrinsics.m151739e(this.f150073a, c21295au.f150073a) && Intrinsics.m151739e(this.f150074b, c21295au.f150074b) && Intrinsics.m151739e(this.f150075c, c21295au.f150075c) && Intrinsics.m151739e(this.f150076d, c21295au.f150076d) && Intrinsics.m151739e(this.f150077e, c21295au.f150077e) && Intrinsics.m151739e(this.f150078f, c21295au.f150078f);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final List<C22860yv> m134097f() {
        return this.f150075c;
    }

    public final int hashCode() {
        String str = this.f150073a;
        int iM142350a = C22677w8.m142350a(this.f150075c, C22159o3.m139341a(this.f150074b, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        String str2 = this.f150076d;
        int iHashCode = (iM142350a + (str2 == null ? 0 : str2.hashCode())) * 31;
        C22784xv c22784xv = this.f150077e;
        return this.f150078f.hashCode() + ((iHashCode + (c22784xv != null ? c22784xv.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelAdUnitWaterfallMediation(adapter=" + this.f150073a + ", networkName=" + this.f150074b + ", waterfallParameters=" + this.f150075c + ", networkAdUnitIdName=" + this.f150076d + ", currency=" + this.f150077e + ", cpmFloors=" + this.f150078f + ")";
    }
}
