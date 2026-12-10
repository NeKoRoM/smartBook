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

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ev */
/* JADX INFO: loaded from: classes7.dex */
@Serializable
public final class C21570ev {

    @NotNull
    public static final b Companion = new b(0);

    /* JADX INFO: renamed from: g */
    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f152138g = {null, null, new ArrayListSerializer(tu0.C22523a.f158947a), null, new ArrayListSerializer(uw0.C22588a.f159628a), new ArrayListSerializer(mw0.C22094a.f155729a)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21885ju f152139a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21956kv f152140b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<tu0> f152141c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22091mu f152142d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final List<uw0> f152143e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final List<mw0> f152144f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ev$a */
    /* JADX INFO: loaded from: classes4.dex */
    @Deprecated
    public static final class a implements GeneratedSerializer<C21570ev> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f152145a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f152146b;

        static {
            a aVar = new a();
            f152145a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.yandex.mobile.ads.features.debugpanel.data.model.DebugPanelReportData", aVar, 6);
            pluginGeneratedSerialDescriptor.m160241o("app_data", false);
            pluginGeneratedSerialDescriptor.m160241o("sdk_data", false);
            pluginGeneratedSerialDescriptor.m160241o("adapters_data", false);
            pluginGeneratedSerialDescriptor.m160241o("consents_data", false);
            pluginGeneratedSerialDescriptor.m160241o("sdk_logs", false);
            pluginGeneratedSerialDescriptor.m160241o("network_logs", false);
            f152146b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = C21570ev.f152138g;
            return new KSerializer[]{C21885ju.a.f154307a, C21956kv.a.f154799a, kSerializerArr[2], C22091mu.a.f155712a, kSerializerArr[4], kSerializerArr[5]};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            C21885ju c21885ju;
            C21956kv c21956kv;
            List list;
            C22091mu c22091mu;
            List list2;
            List list3;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f152146b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            KSerializer[] kSerializerArr = C21570ev.f152138g;
            int i4 = 3;
            C21885ju c21885ju2 = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                C21885ju c21885ju3 = (C21885ju) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 0, C21885ju.a.f154307a, null);
                C21956kv c21956kv2 = (C21956kv) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 1, C21956kv.a.f154799a, null);
                List list4 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], null);
                C22091mu c22091mu2 = (C22091mu) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 3, C22091mu.a.f155712a, null);
                List list5 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 4, kSerializerArr[4], null);
                list3 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], null);
                c21885ju = c21885ju3;
                c22091mu = c22091mu2;
                list2 = list5;
                list = list4;
                c21956kv = c21956kv2;
                i3 = 63;
            } else {
                C21956kv c21956kv3 = null;
                List list6 = null;
                C22091mu c22091mu3 = null;
                List list7 = null;
                List list8 = null;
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
                            c21885ju2 = (C21885ju) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 0, C21885ju.a.f154307a, c21885ju2);
                            i5 |= 1;
                            i4 = 3;
                            break;
                        case 1:
                            c21956kv3 = (C21956kv) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 1, C21956kv.a.f154799a, c21956kv3);
                            i5 |= 2;
                            break;
                        case 2:
                            list6 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], list6);
                            i5 |= 4;
                            break;
                        case 3:
                            c22091mu3 = (C22091mu) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, i4, C22091mu.a.f155712a, c22091mu3);
                            i5 |= 8;
                            break;
                        case 4:
                            list7 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 4, kSerializerArr[4], list7);
                            i5 |= 16;
                            break;
                        case 5:
                            list8 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], list8);
                            i5 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iMo39144w);
                    }
                }
                i3 = i5;
                c21885ju = c21885ju2;
                c21956kv = c21956kv3;
                list = list6;
                c22091mu = c22091mu3;
                list2 = list7;
                list3 = list8;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new C21570ev(i3, c21885ju, c21956kv, list, c22091mu, list2, list3);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f152146b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            C21570ev value = (C21570ev) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f152146b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            C21570ev.m135991a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ev$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<C21570ev> serializer() {
            return a.f152145a;
        }
    }

    @Deprecated
    public /* synthetic */ C21570ev(int i3, @SerialName C21885ju c21885ju, @SerialName C21956kv c21956kv, @SerialName List list, @SerialName C22091mu c22091mu, @SerialName List list2, @SerialName List list3) {
        if (63 != (i3 & 63)) {
            PluginExceptionsKt.m160228a(i3, 63, a.f152145a.getDescriptor());
        }
        this.f152139a = c21885ju;
        this.f152140b = c21956kv;
        this.f152141c = list;
        this.f152142d = c22091mu;
        this.f152143e = list2;
        this.f152144f = list3;
    }

    public C21570ev(@NotNull C21885ju appData, @NotNull C21956kv sdkData, @NotNull List<tu0> networksData, @NotNull C22091mu consentsData, @NotNull List<uw0> sdkLogs, @NotNull List<mw0> networkLogs) {
        Intrinsics.m151744j(appData, "appData");
        Intrinsics.m151744j(sdkData, "sdkData");
        Intrinsics.m151744j(networksData, "networksData");
        Intrinsics.m151744j(consentsData, "consentsData");
        Intrinsics.m151744j(sdkLogs, "sdkLogs");
        Intrinsics.m151744j(networkLogs, "networkLogs");
        this.f152139a = appData;
        this.f152140b = sdkData;
        this.f152141c = networksData;
        this.f152142d = consentsData;
        this.f152143e = sdkLogs;
        this.f152144f = networkLogs;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m135991a(C21570ev c21570ev, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        KSerializer<Object>[] kSerializerArr = f152138g;
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 0, C21885ju.a.f154307a, c21570ev.f152139a);
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 1, C21956kv.a.f154799a, c21570ev.f152140b);
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], c21570ev.f152141c);
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 3, C22091mu.a.f155712a, c21570ev.f152142d);
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 4, kSerializerArr[4], c21570ev.f152143e);
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], c21570ev.f152144f);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21570ev)) {
            return false;
        }
        C21570ev c21570ev = (C21570ev) obj;
        return Intrinsics.m151739e(this.f152139a, c21570ev.f152139a) && Intrinsics.m151739e(this.f152140b, c21570ev.f152140b) && Intrinsics.m151739e(this.f152141c, c21570ev.f152141c) && Intrinsics.m151739e(this.f152142d, c21570ev.f152142d) && Intrinsics.m151739e(this.f152143e, c21570ev.f152143e) && Intrinsics.m151739e(this.f152144f, c21570ev.f152144f);
    }

    public final int hashCode() {
        return this.f152144f.hashCode() + C22677w8.m142350a(this.f152143e, (this.f152142d.hashCode() + C22677w8.m142350a(this.f152141c, (this.f152140b.hashCode() + (this.f152139a.hashCode() * 31)) * 31, 31)) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelReportData(appData=" + this.f152139a + ", sdkData=" + this.f152140b + ", networksData=" + this.f152141c + ", consentsData=" + this.f152142d + ", sdkLogs=" + this.f152143e + ", networkLogs=" + this.f152144f + ")";
    }
}
