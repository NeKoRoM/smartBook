package com.monetization.ads.base.model.mediation.prefetch.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/monetization/ads/base/model/mediation/prefetch/config/MediationPrefetchNetwork;", "Landroid/os/Parcelable;", "Companion", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
@Serializable
public final /* data */ class MediationPrefetchNetwork implements Parcelable {

    /* JADX INFO: renamed from: d */
    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f127318d;

    /* JADX INFO: renamed from: b, reason: from toString */
    @NotNull
    private final String adapter;

    /* JADX INFO: renamed from: c, reason: from toString */
    @NotNull
    private final Map<String, String> networkData;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<MediationPrefetchNetwork> CREATOR = new C17551c();

    /* JADX INFO: renamed from: com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchNetwork$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Deprecated
    public static final class C17549a implements GeneratedSerializer<MediationPrefetchNetwork> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C17549a f127321a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f127322b;

        static {
            C17549a c17549a = new C17549a();
            f127321a = c17549a;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchNetwork", c17549a, 2);
            pluginGeneratedSerialDescriptor.m160241o("adapter", false);
            pluginGeneratedSerialDescriptor.m160241o("network_data", false);
            f127322b = pluginGeneratedSerialDescriptor;
        }

        private C17549a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{StringSerializer.f182747a, MediationPrefetchNetwork.f127318d[1]};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            String strMo159966i;
            Map map;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f127322b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            KSerializer[] kSerializerArr = MediationPrefetchNetwork.f127318d;
            String strMo159966i2 = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                strMo159966i = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                map = (Map) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], null);
                i3 = 3;
            } else {
                Map map2 = null;
                int i4 = 0;
                boolean z2 = true;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z2 = false;
                    } else if (iMo39144w == 0) {
                        strMo159966i2 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                        i4 |= 1;
                    } else {
                        if (iMo39144w != 1) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        map2 = (Map) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], map2);
                        i4 |= 2;
                    }
                }
                i3 = i4;
                strMo159966i = strMo159966i2;
                map = map2;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new MediationPrefetchNetwork(i3, strMo159966i, map);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f127322b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            MediationPrefetchNetwork value = (MediationPrefetchNetwork) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f127322b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            MediationPrefetchNetwork.m116060a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchNetwork$b, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<MediationPrefetchNetwork> serializer() {
            return C17549a.f127321a;
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchNetwork$c */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C17551c implements Parcelable.Creator<MediationPrefetchNetwork> {
        @Override // android.os.Parcelable.Creator
        public final MediationPrefetchNetwork createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            String string = parcel.readString();
            int i3 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            return new MediationPrefetchNetwork(string, linkedHashMap);
        }

        @Override // android.os.Parcelable.Creator
        public final MediationPrefetchNetwork[] newArray(int i3) {
            return new MediationPrefetchNetwork[i3];
        }
    }

    static {
        StringSerializer stringSerializer = StringSerializer.f182747a;
        f127318d = new KSerializer[]{null, new LinkedHashMapSerializer(stringSerializer, BuiltinSerializersKt.m159916u(stringSerializer))};
    }

    @Deprecated
    public /* synthetic */ MediationPrefetchNetwork(int i3, @SerialName String str, @SerialName Map map) {
        if (3 != (i3 & 3)) {
            PluginExceptionsKt.m160228a(i3, 3, C17549a.f127321a.getDescriptor());
        }
        this.adapter = str;
        this.networkData = map;
    }

    public MediationPrefetchNetwork(@NotNull String adapter, @NotNull LinkedHashMap networkData) {
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(networkData, "networkData");
        this.adapter = adapter;
        this.networkData = networkData;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m116060a(MediationPrefetchNetwork mediationPrefetchNetwork, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        KSerializer<Object>[] kSerializerArr = f127318d;
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 0, mediationPrefetchNetwork.adapter);
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], mediationPrefetchNetwork.networkData);
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getAdapter() {
        return this.adapter;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final Map<String, String> m116063e() {
        return this.networkData;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediationPrefetchNetwork)) {
            return false;
        }
        MediationPrefetchNetwork mediationPrefetchNetwork = (MediationPrefetchNetwork) obj;
        return Intrinsics.m151739e(this.adapter, mediationPrefetchNetwork.adapter) && Intrinsics.m151739e(this.networkData, mediationPrefetchNetwork.networkData);
    }

    public final int hashCode() {
        return this.networkData.hashCode() + (this.adapter.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "MediationPrefetchNetwork(adapter=" + this.adapter + ", networkData=" + this.networkData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.adapter);
        Map<String, String> map = this.networkData;
        out.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            out.writeString(entry.getKey());
            out.writeString(entry.getValue());
        }
    }
}
