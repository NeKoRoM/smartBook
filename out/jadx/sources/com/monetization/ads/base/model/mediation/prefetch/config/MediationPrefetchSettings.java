package com.monetization.ads.base.model.mediation.prefetch.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes8.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/monetization/ads/base/model/mediation/prefetch/config/MediationPrefetchSettings;", "Landroid/os/Parcelable;", "Companion", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
@Serializable
public final /* data */ class MediationPrefetchSettings implements Parcelable {

    /* JADX INFO: renamed from: b, reason: from toString */
    private final long loadTimeoutMillis;

    /* JADX INFO: renamed from: c, reason: from toString */
    @NotNull
    private final List<MediationPrefetchAdUnit> mediationPrefetchAdUnits;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<MediationPrefetchSettings> CREATOR = new C17554c();

    /* JADX INFO: renamed from: d */
    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f127323d = {null, new ArrayListSerializer(MediationPrefetchAdUnit.C17546a.f127316a)};

    /* JADX INFO: renamed from: com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchSettings$a */
    /* JADX INFO: loaded from: classes3.dex */
    @Deprecated
    public static final class C17552a implements GeneratedSerializer<MediationPrefetchSettings> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C17552a f127326a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f127327b;

        static {
            C17552a c17552a = new C17552a();
            f127326a = c17552a;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchSettings", c17552a, 2);
            pluginGeneratedSerialDescriptor.m160241o("load_timeout_millis", true);
            pluginGeneratedSerialDescriptor.m160241o("mediation_prefetch_ad_units", true);
            f127327b = pluginGeneratedSerialDescriptor;
        }

        private C17552a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{LongSerializer.f182693a, MediationPrefetchSettings.f127323d[1]};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            long jMo159963e;
            int i3;
            List list;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f127327b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            KSerializer[] kSerializerArr = MediationPrefetchSettings.f127323d;
            List list2 = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                jMo159963e = compositeDecoderMo159961b.mo159963e(pluginGeneratedSerialDescriptor, 0);
                list = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], null);
                i3 = 3;
            } else {
                jMo159963e = 0;
                i3 = 0;
                boolean z2 = true;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z2 = false;
                    } else if (iMo39144w == 0) {
                        jMo159963e = compositeDecoderMo159961b.mo159963e(pluginGeneratedSerialDescriptor, 0);
                        i3 |= 1;
                    } else {
                        if (iMo39144w != 1) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        list2 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], list2);
                        i3 |= 2;
                    }
                }
                list = list2;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new MediationPrefetchSettings(i3, jMo159963e, list);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f127327b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            MediationPrefetchSettings value = (MediationPrefetchSettings) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f127327b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            MediationPrefetchSettings.m116064a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchSettings$b, reason: from kotlin metadata */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<MediationPrefetchSettings> serializer() {
            return C17552a.f127326a;
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchSettings$c */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C17554c implements Parcelable.Creator<MediationPrefetchSettings> {
        @Override // android.os.Parcelable.Creator
        public final MediationPrefetchSettings createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            long j3 = parcel.readLong();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(MediationPrefetchAdUnit.CREATOR.createFromParcel(parcel));
            }
            return new MediationPrefetchSettings(j3, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final MediationPrefetchSettings[] newArray(int i3) {
            return new MediationPrefetchSettings[i3];
        }
    }

    public MediationPrefetchSettings() {
        this(0);
    }

    public /* synthetic */ MediationPrefetchSettings(int i3) {
        this(30000L, CollectionsKt.m151042n());
    }

    @Deprecated
    public /* synthetic */ MediationPrefetchSettings(int i3, @SerialName long j3, @SerialName List list) {
        this.loadTimeoutMillis = (i3 & 1) == 0 ? 30000L : j3;
        if ((i3 & 2) == 0) {
            this.mediationPrefetchAdUnits = CollectionsKt.m151042n();
        } else {
            this.mediationPrefetchAdUnits = list;
        }
    }

    public MediationPrefetchSettings(long j3, @NotNull List<MediationPrefetchAdUnit> mediationPrefetchAdUnits) {
        Intrinsics.m151744j(mediationPrefetchAdUnits, "mediationPrefetchAdUnits");
        this.loadTimeoutMillis = j3;
        this.mediationPrefetchAdUnits = mediationPrefetchAdUnits;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m116064a(MediationPrefetchSettings mediationPrefetchSettings, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        KSerializer<Object>[] kSerializerArr = f127323d;
        if (compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 0) || mediationPrefetchSettings.loadTimeoutMillis != 30000) {
            compositeEncoder.mo160005u(pluginGeneratedSerialDescriptor, 0, mediationPrefetchSettings.loadTimeoutMillis);
        }
        if (!compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 1) && Intrinsics.m151739e(mediationPrefetchSettings.mediationPrefetchAdUnits, CollectionsKt.m151042n())) {
            return;
        }
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], mediationPrefetchSettings.mediationPrefetchAdUnits);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getLoadTimeoutMillis() {
        return this.loadTimeoutMillis;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final List<MediationPrefetchAdUnit> m116067e() {
        return this.mediationPrefetchAdUnits;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediationPrefetchSettings)) {
            return false;
        }
        MediationPrefetchSettings mediationPrefetchSettings = (MediationPrefetchSettings) obj;
        return this.loadTimeoutMillis == mediationPrefetchSettings.loadTimeoutMillis && Intrinsics.m151739e(this.mediationPrefetchAdUnits, mediationPrefetchSettings.mediationPrefetchAdUnits);
    }

    public final int hashCode() {
        return this.mediationPrefetchAdUnits.hashCode() + (AbstractC3742q.m42684a(this.loadTimeoutMillis) * 31);
    }

    @NotNull
    public final String toString() {
        return "MediationPrefetchSettings(loadTimeoutMillis=" + this.loadTimeoutMillis + ", mediationPrefetchAdUnits=" + this.mediationPrefetchAdUnits + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeLong(this.loadTimeoutMillis);
        List<MediationPrefetchAdUnit> list = this.mediationPrefetchAdUnits;
        out.writeInt(list.size());
        Iterator<MediationPrefetchAdUnit> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(out, i3);
        }
    }
}
