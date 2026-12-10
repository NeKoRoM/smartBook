package com.yandex.mobile.ads.impl;

import kotlin.Deprecated;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ju */
/* JADX INFO: loaded from: classes7.dex */
@Serializable
public final class C21885ju {

    @NotNull
    public static final b Companion = new b(0);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f154303a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f154304b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f154305c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final String f154306d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ju$a */
    /* JADX INFO: loaded from: classes3.dex */
    @Deprecated
    public static final class a implements GeneratedSerializer<C21885ju> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f154307a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f154308b;

        static {
            a aVar = new a();
            f154307a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.yandex.mobile.ads.features.debugpanel.data.local.model.DebugPanelAppData", aVar, 4);
            pluginGeneratedSerialDescriptor.m160241o("app_id", false);
            pluginGeneratedSerialDescriptor.m160241o("app_version", false);
            pluginGeneratedSerialDescriptor.m160241o("system", false);
            pluginGeneratedSerialDescriptor.m160241o("api_level", false);
            f154308b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            StringSerializer stringSerializer = StringSerializer.f182747a;
            return new KSerializer[]{stringSerializer, stringSerializer, stringSerializer, stringSerializer};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            String str;
            String strMo159966i;
            String str2;
            String str3;
            int i3;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f154308b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            if (compositeDecoderMo159961b.mo159968k()) {
                String strMo159966i2 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                String strMo159966i3 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 1);
                String strMo159966i4 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 2);
                str = strMo159966i2;
                strMo159966i = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 3);
                str2 = strMo159966i4;
                str3 = strMo159966i3;
                i3 = 15;
            } else {
                String strMo159966i5 = null;
                String strMo159966i6 = null;
                String strMo159966i7 = null;
                String strMo159966i8 = null;
                int i4 = 0;
                boolean z2 = true;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z2 = false;
                    } else if (iMo39144w == 0) {
                        strMo159966i5 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                        i4 |= 1;
                    } else if (iMo39144w == 1) {
                        strMo159966i8 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 1);
                        i4 |= 2;
                    } else if (iMo39144w == 2) {
                        strMo159966i7 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 2);
                        i4 |= 4;
                    } else {
                        if (iMo39144w != 3) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        strMo159966i6 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 3);
                        i4 |= 8;
                    }
                }
                str = strMo159966i5;
                strMo159966i = strMo159966i6;
                str2 = strMo159966i7;
                str3 = strMo159966i8;
                i3 = i4;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new C21885ju(i3, str, str3, str2, strMo159966i);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f154308b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            C21885ju value = (C21885ju) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f154308b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            C21885ju.m137848a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ju$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<C21885ju> serializer() {
            return a.f154307a;
        }
    }

    @Deprecated
    public /* synthetic */ C21885ju(int i3, @SerialName String str, @SerialName String str2, @SerialName String str3, @SerialName String str4) {
        if (15 != (i3 & 15)) {
            PluginExceptionsKt.m160228a(i3, 15, a.f154307a.getDescriptor());
        }
        this.f154303a = str;
        this.f154304b = str2;
        this.f154305c = str3;
        this.f154306d = str4;
    }

    public C21885ju(@NotNull String appId, @NotNull String appVersion, @NotNull String system, @NotNull String androidApiLevel) {
        Intrinsics.m151744j(appId, "appId");
        Intrinsics.m151744j(appVersion, "appVersion");
        Intrinsics.m151744j(system, "system");
        Intrinsics.m151744j(androidApiLevel, "androidApiLevel");
        this.f154303a = appId;
        this.f154304b = appVersion;
        this.f154305c = system;
        this.f154306d = androidApiLevel;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m137848a(C21885ju c21885ju, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 0, c21885ju.f154303a);
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 1, c21885ju.f154304b);
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 2, c21885ju.f154305c);
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 3, c21885ju.f154306d);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m137849a() {
        return this.f154306d;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m137850b() {
        return this.f154303a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m137851c() {
        return this.f154304b;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m137852d() {
        return this.f154305c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21885ju)) {
            return false;
        }
        C21885ju c21885ju = (C21885ju) obj;
        return Intrinsics.m151739e(this.f154303a, c21885ju.f154303a) && Intrinsics.m151739e(this.f154304b, c21885ju.f154304b) && Intrinsics.m151739e(this.f154305c, c21885ju.f154305c) && Intrinsics.m151739e(this.f154306d, c21885ju.f154306d);
    }

    public final int hashCode() {
        return this.f154306d.hashCode() + C22159o3.m139341a(this.f154305c, C22159o3.m139341a(this.f154304b, this.f154303a.hashCode() * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelAppData(appId=" + this.f154303a + ", appVersion=" + this.f154304b + ", system=" + this.f154305c + ", androidApiLevel=" + this.f154306d + ")";
    }
}
