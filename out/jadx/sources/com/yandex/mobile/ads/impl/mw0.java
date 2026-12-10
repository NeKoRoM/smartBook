package com.yandex.mobile.ads.impl;

import com.json.C13371cr;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Serializable
public final class mw0 {

    @NotNull
    public static final C22095b Companion = new C22095b(0);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ow0 f155727a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final pw0 f155728b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mw0$a */
    /* JADX INFO: loaded from: classes4.dex */
    @Deprecated
    public static final class C22094a implements GeneratedSerializer<mw0> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C22094a f155729a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f155730b;

        static {
            C22094a c22094a = new C22094a();
            f155729a = c22094a;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.monetization.ads.utils.logger.model.MobileAdsNetworkLog", c22094a, 2);
            pluginGeneratedSerialDescriptor.m160241o("request", false);
            pluginGeneratedSerialDescriptor.m160241o(C13371cr.f99728n, false);
            f155730b = pluginGeneratedSerialDescriptor;
        }

        private C22094a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{ow0.C22213a.f156505a, BuiltinSerializersKt.m159916u(pw0.C22277a.f156993a)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            ow0 ow0Var;
            pw0 pw0Var;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f155730b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            ow0 ow0Var2 = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                ow0Var = (ow0) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 0, ow0.C22213a.f156505a, null);
                pw0Var = (pw0) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, pw0.C22277a.f156993a, null);
                i3 = 3;
            } else {
                pw0 pw0Var2 = null;
                int i4 = 0;
                boolean z2 = true;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z2 = false;
                    } else if (iMo39144w == 0) {
                        ow0Var2 = (ow0) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 0, ow0.C22213a.f156505a, ow0Var2);
                        i4 |= 1;
                    } else {
                        if (iMo39144w != 1) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        pw0Var2 = (pw0) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, pw0.C22277a.f156993a, pw0Var2);
                        i4 |= 2;
                    }
                }
                i3 = i4;
                ow0Var = ow0Var2;
                pw0Var = pw0Var2;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new mw0(i3, ow0Var, pw0Var);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f155730b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            mw0 value = (mw0) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f155730b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            mw0.m138997a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mw0$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C22095b {
        private C22095b() {
        }

        public /* synthetic */ C22095b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<mw0> serializer() {
            return C22094a.f155729a;
        }
    }

    @Deprecated
    public /* synthetic */ mw0(int i3, @SerialName ow0 ow0Var, @SerialName pw0 pw0Var) {
        if (3 != (i3 & 3)) {
            PluginExceptionsKt.m160228a(i3, 3, C22094a.f155729a.getDescriptor());
        }
        this.f155727a = ow0Var;
        this.f155728b = pw0Var;
    }

    public mw0(@NotNull ow0 request, @Nullable pw0 pw0Var) {
        Intrinsics.m151744j(request, "request");
        this.f155727a = request;
        this.f155728b = pw0Var;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m138997a(mw0 mw0Var, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 0, ow0.C22213a.f156505a, mw0Var.f155727a);
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 1, pw0.C22277a.f156993a, mw0Var.f155728b);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mw0)) {
            return false;
        }
        mw0 mw0Var = (mw0) obj;
        return Intrinsics.m151739e(this.f155727a, mw0Var.f155727a) && Intrinsics.m151739e(this.f155728b, mw0Var.f155728b);
    }

    public final int hashCode() {
        int iHashCode = this.f155727a.hashCode() * 31;
        pw0 pw0Var = this.f155728b;
        return iHashCode + (pw0Var == null ? 0 : pw0Var.hashCode());
    }

    @NotNull
    public final String toString() {
        return "MobileAdsNetworkLog(request=" + this.f155727a + ", response=" + this.f155728b + ")";
    }
}
