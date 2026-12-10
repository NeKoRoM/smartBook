package com.yandex.mobile.ads.impl;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gu */
/* JADX INFO: loaded from: classes14.dex */
@Serializable
public final class C21694gu {

    @NotNull
    public static final b Companion = new b(0);

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f152952a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f152953b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f152954c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gu$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Deprecated
    public static final class a implements GeneratedSerializer<C21694gu> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f152955a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f152956b;

        static {
            a aVar = new a();
            f152955a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.yandex.mobile.ads.features.debugpanel.data.remote.model.DebugPanelAlert", aVar, 3);
            pluginGeneratedSerialDescriptor.m160241o("title", true);
            pluginGeneratedSerialDescriptor.m160241o(PglCryptUtils.KEY_MESSAGE, true);
            pluginGeneratedSerialDescriptor.m160241o("type", true);
            f152956b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            StringSerializer stringSerializer = StringSerializer.f182747a;
            return new KSerializer[]{BuiltinSerializersKt.m159916u(stringSerializer), BuiltinSerializersKt.m159916u(stringSerializer), BuiltinSerializersKt.m159916u(stringSerializer)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            String str;
            String str2;
            String str3;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f152956b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            String str4 = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                StringSerializer stringSerializer = StringSerializer.f182747a;
                str = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 0, stringSerializer, null);
                str2 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, stringSerializer, null);
                str3 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 2, stringSerializer, null);
                i3 = 7;
            } else {
                String str5 = null;
                String str6 = null;
                int i4 = 0;
                boolean z2 = true;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z2 = false;
                    } else if (iMo39144w == 0) {
                        str4 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 0, StringSerializer.f182747a, str4);
                        i4 |= 1;
                    } else if (iMo39144w == 1) {
                        str5 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, StringSerializer.f182747a, str5);
                        i4 |= 2;
                    } else {
                        if (iMo39144w != 2) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        str6 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 2, StringSerializer.f182747a, str6);
                        i4 |= 4;
                    }
                }
                i3 = i4;
                str = str4;
                str2 = str5;
                str3 = str6;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new C21694gu(i3, str, str2, str3);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f152956b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            C21694gu value = (C21694gu) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f152956b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            C21694gu.m136818a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gu$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<C21694gu> serializer() {
            return a.f152955a;
        }
    }

    public C21694gu() {
        this(0);
    }

    public /* synthetic */ C21694gu(int i3) {
        this(null, null, null);
    }

    @Deprecated
    public /* synthetic */ C21694gu(int i3, @SerialName String str, @SerialName String str2, @SerialName String str3) {
        if ((i3 & 1) == 0) {
            this.f152952a = null;
        } else {
            this.f152952a = str;
        }
        if ((i3 & 2) == 0) {
            this.f152953b = null;
        } else {
            this.f152953b = str2;
        }
        if ((i3 & 4) == 0) {
            this.f152954c = null;
        } else {
            this.f152954c = str3;
        }
    }

    public C21694gu(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.f152952a = str;
        this.f152953b = str2;
        this.f152954c = str3;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m136818a(C21694gu c21694gu, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        if (compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 0) || c21694gu.f152952a != null) {
            compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 0, StringSerializer.f182747a, c21694gu.f152952a);
        }
        if (compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 1) || c21694gu.f152953b != null) {
            compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 1, StringSerializer.f182747a, c21694gu.f152953b);
        }
        if (!compositeEncoder.mo160002q(pluginGeneratedSerialDescriptor, 2) && c21694gu.f152954c == null) {
            return;
        }
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 2, StringSerializer.f182747a, c21694gu.f152954c);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m136819a() {
        return this.f152953b;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m136820b() {
        return this.f152952a;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m136821c() {
        return this.f152954c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21694gu)) {
            return false;
        }
        C21694gu c21694gu = (C21694gu) obj;
        return Intrinsics.m151739e(this.f152952a, c21694gu.f152952a) && Intrinsics.m151739e(this.f152953b, c21694gu.f152953b) && Intrinsics.m151739e(this.f152954c, c21694gu.f152954c);
    }

    public final int hashCode() {
        String str = this.f152952a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f152953b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f152954c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelAlert(title=" + this.f152952a + ", message=" + this.f152953b + ", type=" + this.f152954c + ")";
    }
}
