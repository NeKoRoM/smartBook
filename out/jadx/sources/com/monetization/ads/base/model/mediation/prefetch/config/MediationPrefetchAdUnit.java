package com.monetization.ads.base.model.mediation.prefetch.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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

/* JADX INFO: loaded from: classes11.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/monetization/ads/base/model/mediation/prefetch/config/MediationPrefetchAdUnit;", "Landroid/os/Parcelable;", "Companion", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
@Serializable
public final /* data */ class MediationPrefetchAdUnit implements Parcelable {

    /* JADX INFO: renamed from: b, reason: from toString */
    @NotNull
    private final String adUnitId;

    /* JADX INFO: renamed from: c, reason: from toString */
    @NotNull
    private final List<MediationPrefetchNetwork> networks;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<MediationPrefetchAdUnit> CREATOR = new C17548c();

    /* JADX INFO: renamed from: d */
    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f127313d = {null, new ArrayListSerializer(MediationPrefetchNetwork.C17549a.f127321a)};

    /* JADX INFO: renamed from: com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchAdUnit$a */
    /* JADX INFO: loaded from: classes3.dex */
    @Deprecated
    public static final class C17546a implements GeneratedSerializer<MediationPrefetchAdUnit> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C17546a f127316a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f127317b;

        static {
            C17546a c17546a = new C17546a();
            f127316a = c17546a;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchAdUnit", c17546a, 2);
            pluginGeneratedSerialDescriptor.m160241o("ad_unit_id", false);
            pluginGeneratedSerialDescriptor.m160241o("networks", false);
            f127317b = pluginGeneratedSerialDescriptor;
        }

        private C17546a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{StringSerializer.f182747a, MediationPrefetchAdUnit.f127313d[1]};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            String strMo159966i;
            List list;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f127317b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            KSerializer[] kSerializerArr = MediationPrefetchAdUnit.f127313d;
            String strMo159966i2 = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                strMo159966i = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                list = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], null);
                i3 = 3;
            } else {
                List list2 = null;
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
                        list2 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], list2);
                        i4 |= 2;
                    }
                }
                i3 = i4;
                strMo159966i = strMo159966i2;
                list = list2;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new MediationPrefetchAdUnit(i3, strMo159966i, list);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f127317b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            MediationPrefetchAdUnit value = (MediationPrefetchAdUnit) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f127317b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            MediationPrefetchAdUnit.m116056a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchAdUnit$b, reason: from kotlin metadata */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<MediationPrefetchAdUnit> serializer() {
            return C17546a.f127316a;
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchAdUnit$c */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C17548c implements Parcelable.Creator<MediationPrefetchAdUnit> {
        @Override // android.os.Parcelable.Creator
        public final MediationPrefetchAdUnit createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            String string = parcel.readString();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(MediationPrefetchNetwork.CREATOR.createFromParcel(parcel));
            }
            return new MediationPrefetchAdUnit(string, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final MediationPrefetchAdUnit[] newArray(int i3) {
            return new MediationPrefetchAdUnit[i3];
        }
    }

    @Deprecated
    public /* synthetic */ MediationPrefetchAdUnit(int i3, @SerialName String str, @SerialName List list) {
        if (3 != (i3 & 3)) {
            PluginExceptionsKt.m160228a(i3, 3, C17546a.f127316a.getDescriptor());
        }
        this.adUnitId = str;
        this.networks = list;
    }

    public MediationPrefetchAdUnit(@NotNull String adUnitId, @NotNull ArrayList networks) {
        Intrinsics.m151744j(adUnitId, "adUnitId");
        Intrinsics.m151744j(networks, "networks");
        this.adUnitId = adUnitId;
        this.networks = networks;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m116056a(MediationPrefetchAdUnit mediationPrefetchAdUnit, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        KSerializer<Object>[] kSerializerArr = f127313d;
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 0, mediationPrefetchAdUnit.adUnitId);
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], mediationPrefetchAdUnit.networks);
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final List<MediationPrefetchNetwork> m116059e() {
        return this.networks;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediationPrefetchAdUnit)) {
            return false;
        }
        MediationPrefetchAdUnit mediationPrefetchAdUnit = (MediationPrefetchAdUnit) obj;
        return Intrinsics.m151739e(this.adUnitId, mediationPrefetchAdUnit.adUnitId) && Intrinsics.m151739e(this.networks, mediationPrefetchAdUnit.networks);
    }

    public final int hashCode() {
        return this.networks.hashCode() + (this.adUnitId.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "MediationPrefetchAdUnit(adUnitId=" + this.adUnitId + ", networks=" + this.networks + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.adUnitId);
        List<MediationPrefetchNetwork> list = this.networks;
        out.writeInt(list.size());
        Iterator<MediationPrefetchNetwork> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(out, i3);
        }
    }
}
