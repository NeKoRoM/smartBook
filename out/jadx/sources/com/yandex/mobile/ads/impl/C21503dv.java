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

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dv */
/* JADX INFO: loaded from: classes8.dex */
@Serializable
public final class C21503dv {

    @NotNull
    public static final b Companion = new b(0);

    /* JADX INFO: renamed from: h */
    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f151675h = {null, null, null, null, new ArrayListSerializer(C21694gu.a.f152955a), new ArrayListSerializer(C22521tt.a.f158929a), new ArrayListSerializer(C21433cv.a.f151152a)};

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f151676a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f151677b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f151678c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f151679d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final List<C21694gu> f151680e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final List<C22521tt> f151681f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final List<C21433cv> f151682g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dv$a */
    /* JADX INFO: loaded from: classes3.dex */
    @Deprecated
    public static final class a implements GeneratedSerializer<C21503dv> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f151683a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f151684b;

        static {
            a aVar = new a();
            f151683a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.yandex.mobile.ads.features.debugpanel.data.remote.model.DebugPanelRemoteData", aVar, 7);
            pluginGeneratedSerialDescriptor.m160241o("page_id", true);
            pluginGeneratedSerialDescriptor.m160241o("latest_sdk_version", true);
            pluginGeneratedSerialDescriptor.m160241o("app_ads_txt_url", true);
            pluginGeneratedSerialDescriptor.m160241o("app_status", true);
            pluginGeneratedSerialDescriptor.m160241o("alerts", true);
            pluginGeneratedSerialDescriptor.m160241o("ad_units", true);
            pluginGeneratedSerialDescriptor.m160241o("mediation_networks", false);
            f151684b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = C21503dv.f151675h;
            StringSerializer stringSerializer = StringSerializer.f182747a;
            return new KSerializer[]{BuiltinSerializersKt.m159916u(stringSerializer), BuiltinSerializersKt.m159916u(stringSerializer), BuiltinSerializersKt.m159916u(stringSerializer), BuiltinSerializersKt.m159916u(stringSerializer), BuiltinSerializersKt.m159916u(kSerializerArr[4]), BuiltinSerializersKt.m159916u(kSerializerArr[5]), kSerializerArr[6]};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            List list;
            List list2;
            String str;
            String str2;
            String str3;
            String str4;
            List list3;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f151684b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            KSerializer[] kSerializerArr = C21503dv.f151675h;
            int i4 = 3;
            String str5 = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                StringSerializer stringSerializer = StringSerializer.f182747a;
                String str6 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 0, stringSerializer, null);
                String str7 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, stringSerializer, null);
                String str8 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 2, stringSerializer, null);
                String str9 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 3, stringSerializer, null);
                List list4 = (List) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 4, kSerializerArr[4], null);
                List list5 = (List) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], null);
                list = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 6, kSerializerArr[6], null);
                str4 = str9;
                list3 = list4;
                str3 = str8;
                list2 = list5;
                str2 = str7;
                str = str6;
                i3 = 127;
            } else {
                List list6 = null;
                List list7 = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                List list8 = null;
                int i5 = 0;
                boolean z2 = true;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    switch (iMo39144w) {
                        case -1:
                            i4 = 3;
                            z2 = false;
                            break;
                        case 0:
                            str5 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 0, StringSerializer.f182747a, str5);
                            i5 |= 1;
                            i4 = 3;
                            break;
                        case 1:
                            str10 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, StringSerializer.f182747a, str10);
                            i5 |= 2;
                            i4 = 3;
                            break;
                        case 2:
                            str11 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 2, StringSerializer.f182747a, str11);
                            i5 |= 4;
                            i4 = 3;
                            break;
                        case 3:
                            str12 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, i4, StringSerializer.f182747a, str12);
                            i5 |= 8;
                            break;
                        case 4:
                            list8 = (List) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 4, kSerializerArr[4], list8);
                            i5 |= 16;
                            break;
                        case 5:
                            list7 = (List) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], list7);
                            i5 |= 32;
                            break;
                        case 6:
                            list6 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 6, kSerializerArr[6], list6);
                            i5 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iMo39144w);
                    }
                }
                i3 = i5;
                list = list6;
                list2 = list7;
                str = str5;
                str2 = str10;
                str3 = str11;
                str4 = str12;
                list3 = list8;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new C21503dv(i3, str, str2, str3, str4, list3, list2, list);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f151684b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            C21503dv value = (C21503dv) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f151684b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            C21503dv.m135575a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dv$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<C21503dv> serializer() {
            return a.f151683a;
        }
    }

    @Deprecated
    public /* synthetic */ C21503dv(int i3, @SerialName String str, @SerialName String str2, @SerialName String str3, @SerialName String str4, @SerialName List list, @SerialName List list2, @SerialName List list3) {
        if (64 != (i3 & 64)) {
            PluginExceptionsKt.m160228a(i3, 64, a.f151683a.getDescriptor());
        }
        if ((i3 & 1) == 0) {
            this.f151676a = null;
        } else {
            this.f151676a = str;
        }
        if ((i3 & 2) == 0) {
            this.f151677b = null;
        } else {
            this.f151677b = str2;
        }
        if ((i3 & 4) == 0) {
            this.f151678c = null;
        } else {
            this.f151678c = str3;
        }
        if ((i3 & 8) == 0) {
            this.f151679d = null;
        } else {
            this.f151679d = str4;
        }
        if ((i3 & 16) == 0) {
            this.f151680e = null;
        } else {
            this.f151680e = list;
        }
        if ((i3 & 32) == 0) {
            this.f151681f = null;
        } else {
            this.f151681f = list2;
        }
        this.f151682g = list3;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m135575a(C21503dv c21503dv, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        KSerializer<Object>[] kSerializerArr = f151675h;
        if (compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 0) || c21503dv.f151676a != null) {
            compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 0, StringSerializer.f182747a, c21503dv.f151676a);
        }
        if (compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 1) || c21503dv.f151677b != null) {
            compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 1, StringSerializer.f182747a, c21503dv.f151677b);
        }
        if (compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 2) || c21503dv.f151678c != null) {
            compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 2, StringSerializer.f182747a, c21503dv.f151678c);
        }
        if (compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 3) || c21503dv.f151679d != null) {
            compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 3, StringSerializer.f182747a, c21503dv.f151679d);
        }
        if (compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 4) || c21503dv.f151680e != null) {
            compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 4, kSerializerArr[4], c21503dv.f151680e);
        }
        if (compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 5) || c21503dv.f151681f != null) {
            compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], c21503dv.f151681f);
        }
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 6, kSerializerArr[6], c21503dv.f151682g);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final List<C22521tt> m135577b() {
        return this.f151681f;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final List<C21694gu> m135578c() {
        return this.f151680e;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m135579d() {
        return this.f151678c;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final String m135580e() {
        return this.f151679d;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21503dv)) {
            return false;
        }
        C21503dv c21503dv = (C21503dv) obj;
        return Intrinsics.m151739e(this.f151676a, c21503dv.f151676a) && Intrinsics.m151739e(this.f151677b, c21503dv.f151677b) && Intrinsics.m151739e(this.f151678c, c21503dv.f151678c) && Intrinsics.m151739e(this.f151679d, c21503dv.f151679d) && Intrinsics.m151739e(this.f151680e, c21503dv.f151680e) && Intrinsics.m151739e(this.f151681f, c21503dv.f151681f) && Intrinsics.m151739e(this.f151682g, c21503dv.f151682g);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final List<C21433cv> m135581f() {
        return this.f151682g;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final String m135582g() {
        return this.f151676a;
    }

    public final int hashCode() {
        String str = this.f151676a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f151677b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f151678c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f151679d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<C21694gu> list = this.f151680e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<C22521tt> list2 = this.f151681f;
        return this.f151682g.hashCode() + ((iHashCode5 + (list2 != null ? list2.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelRemoteData(pageId=" + this.f151676a + ", latestSdkVersion=" + this.f151677b + ", appAdsTxtUrl=" + this.f151678c + ", appStatus=" + this.f151679d + ", alerts=" + this.f151680e + ", adUnits=" + this.f151681f + ", mediationNetworks=" + this.f151682g + ")";
    }
}
