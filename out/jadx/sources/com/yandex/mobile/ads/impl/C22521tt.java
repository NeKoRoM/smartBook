package com.yandex.mobile.ads.impl;

import kotlin.Deprecated;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tt */
/* JADX INFO: loaded from: classes5.dex */
@Serializable
public final class C22521tt {

    @NotNull
    public static final b Companion = new b(0);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f158925a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f158926b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f158927c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final C22780xt f158928d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tt$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Deprecated
    public static final class a implements GeneratedSerializer<C22521tt> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f158929a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f158930b;

        static {
            a aVar = new a();
            f158929a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.yandex.mobile.ads.features.debugpanel.data.remote.model.DebugPanelAdUnit", aVar, 4);
            pluginGeneratedSerialDescriptor.m160241o("name", false);
            pluginGeneratedSerialDescriptor.m160241o("ad_type", false);
            pluginGeneratedSerialDescriptor.m160241o("ad_unit_id", false);
            pluginGeneratedSerialDescriptor.m160241o("mediation", true);
            f158930b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializerM159916u = BuiltinSerializersKt.m159916u(C22780xt.a.f161050a);
            StringSerializer stringSerializer = StringSerializer.f182747a;
            return new KSerializer[]{stringSerializer, stringSerializer, stringSerializer, kSerializerM159916u};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            String str;
            String str2;
            String str3;
            C22780xt c22780xt;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f158930b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            String strMo159966i = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                String strMo159966i2 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                String strMo159966i3 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 1);
                String strMo159966i4 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 2);
                str = strMo159966i2;
                c22780xt = (C22780xt) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 3, C22780xt.a.f161050a, null);
                str3 = strMo159966i4;
                str2 = strMo159966i3;
                i3 = 15;
            } else {
                String strMo159966i5 = null;
                String strMo159966i6 = null;
                C22780xt c22780xt2 = null;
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
                        strMo159966i5 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 1);
                        i4 |= 2;
                    } else if (iMo39144w == 2) {
                        strMo159966i6 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 2);
                        i4 |= 4;
                    } else {
                        if (iMo39144w != 3) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        c22780xt2 = (C22780xt) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 3, C22780xt.a.f161050a, c22780xt2);
                        i4 |= 8;
                    }
                }
                i3 = i4;
                str = strMo159966i;
                str2 = strMo159966i5;
                str3 = strMo159966i6;
                c22780xt = c22780xt2;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new C22521tt(i3, str, str2, str3, c22780xt);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f158930b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            C22521tt value = (C22521tt) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f158930b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            C22521tt.m141171a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tt$b */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<C22521tt> serializer() {
            return a.f158929a;
        }
    }

    @Deprecated
    public /* synthetic */ C22521tt(int i3, @SerialName String str, @SerialName String str2, @SerialName String str3, @SerialName C22780xt c22780xt) {
        if (7 != (i3 & 7)) {
            PluginExceptionsKt.m160228a(i3, 7, a.f158929a.getDescriptor());
        }
        this.f158925a = str;
        this.f158926b = str2;
        this.f158927c = str3;
        if ((i3 & 8) == 0) {
            this.f158928d = null;
        } else {
            this.f158928d = c22780xt;
        }
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m141171a(C22521tt c22521tt, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 0, c22521tt.f158925a);
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 1, c22521tt.f158926b);
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 2, c22521tt.f158927c);
        if (!compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 3) && c22521tt.f158928d == null) {
            return;
        }
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 3, C22780xt.a.f161050a, c22521tt.f158928d);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m141172a() {
        return this.f158927c;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m141173b() {
        return this.f158926b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final C22780xt m141174c() {
        return this.f158928d;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m141175d() {
        return this.f158925a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22521tt)) {
            return false;
        }
        C22521tt c22521tt = (C22521tt) obj;
        return Intrinsics.m151739e(this.f158925a, c22521tt.f158925a) && Intrinsics.m151739e(this.f158926b, c22521tt.f158926b) && Intrinsics.m151739e(this.f158927c, c22521tt.f158927c) && Intrinsics.m151739e(this.f158928d, c22521tt.f158928d);
    }

    public final int hashCode() {
        int iM139341a = C22159o3.m139341a(this.f158927c, C22159o3.m139341a(this.f158926b, this.f158925a.hashCode() * 31, 31), 31);
        C22780xt c22780xt = this.f158928d;
        return iM139341a + (c22780xt == null ? 0 : c22780xt.hashCode());
    }

    @NotNull
    public final String toString() {
        return "DebugPanelAdUnit(name=" + this.f158925a + ", format=" + this.f158926b + ", adUnitId=" + this.f158927c + ", mediation=" + this.f158928d + ")";
    }
}
