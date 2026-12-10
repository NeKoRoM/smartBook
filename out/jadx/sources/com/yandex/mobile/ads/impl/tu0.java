package com.yandex.mobile.ads.impl;

import androidx.compose.animation.AbstractC0536a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class tu0 {

    @NotNull
    public static final C22524b Companion = new C22524b(0);

    /* JADX INFO: renamed from: d */
    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f158943d = {null, null, new ArrayListSerializer(C22525c.a.f158952a)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f158944a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f158945b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<C22525c> f158946c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tu0$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Deprecated
    public static final class C22523a implements GeneratedSerializer<tu0> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C22523a f158947a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f158948b;

        static {
            C22523a c22523a = new C22523a();
            f158947a = c22523a;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.monetization.ads.core.initializer.validation.adapters.MediationNetworkData", c22523a, 3);
            pluginGeneratedSerialDescriptor.m160241o("name", false);
            pluginGeneratedSerialDescriptor.m160241o("version", false);
            pluginGeneratedSerialDescriptor.m160241o("adapters", false);
            f158948b = pluginGeneratedSerialDescriptor;
        }

        private C22523a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = tu0.f158943d;
            StringSerializer stringSerializer = StringSerializer.f182747a;
            return new KSerializer[]{stringSerializer, BuiltinSerializersKt.m159916u(stringSerializer), kSerializerArr[2]};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i3;
            String strMo159966i;
            String str;
            List list;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f158948b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            KSerializer[] kSerializerArr = tu0.f158943d;
            String strMo159966i2 = null;
            if (compositeDecoderMo159961b.mo159968k()) {
                strMo159966i = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                str = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, StringSerializer.f182747a, null);
                list = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], null);
                i3 = 7;
            } else {
                String str2 = null;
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
                    } else if (iMo39144w == 1) {
                        str2 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, StringSerializer.f182747a, str2);
                        i4 |= 2;
                    } else {
                        if (iMo39144w != 2) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        list2 = (List) compositeDecoderMo159961b.mo159973p(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], list2);
                        i4 |= 4;
                    }
                }
                i3 = i4;
                strMo159966i = strMo159966i2;
                str = str2;
                list = list2;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new tu0(i3, strMo159966i, str, list);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f158948b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            tu0 value = (tu0) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f158948b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            tu0.m141181a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tu0$b */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C22524b {
        private C22524b() {
        }

        public /* synthetic */ C22524b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<tu0> serializer() {
            return C22523a.f158947a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tu0$c */
    /* JADX INFO: loaded from: classes14.dex */
    @Serializable
    public static final class C22525c {

        @NotNull
        public static final b Companion = new b(0);

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f158949a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private final String f158950b;

        /* JADX INFO: renamed from: c */
        private final boolean f158951c;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tu0$c$a */
        /* JADX INFO: loaded from: classes3.dex */
        @Deprecated
        public static final class a implements GeneratedSerializer<C22525c> {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f158952a;

            /* JADX INFO: renamed from: b */
            private static final /* synthetic */ PluginGeneratedSerialDescriptor f158953b;

            static {
                a aVar = new a();
                f158952a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.monetization.ads.core.initializer.validation.adapters.MediationNetworkData.MediationAdapterData", aVar, 3);
                pluginGeneratedSerialDescriptor.m160241o("format", false);
                pluginGeneratedSerialDescriptor.m160241o("version", false);
                pluginGeneratedSerialDescriptor.m160241o("isIntegrated", false);
                f158953b = pluginGeneratedSerialDescriptor;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer
            @NotNull
            public final KSerializer<?>[] childSerializers() {
                StringSerializer stringSerializer = StringSerializer.f182747a;
                return new KSerializer[]{stringSerializer, BuiltinSerializersKt.m159916u(stringSerializer), BooleanSerializer.f182624a};
            }

            @Override // kotlinx.serialization.DeserializationStrategy
            public final Object deserialize(Decoder decoder) {
                boolean zMo159956C;
                int i3;
                String strMo159966i;
                String str;
                Intrinsics.m151744j(decoder, "decoder");
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f158953b;
                CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
                if (compositeDecoderMo159961b.mo159968k()) {
                    strMo159966i = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                    str = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, StringSerializer.f182747a, null);
                    zMo159956C = compositeDecoderMo159961b.mo159956C(pluginGeneratedSerialDescriptor, 2);
                    i3 = 7;
                } else {
                    String strMo159966i2 = null;
                    String str2 = null;
                    boolean zMo159956C2 = false;
                    int i4 = 0;
                    boolean z2 = true;
                    while (z2) {
                        int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                        if (iMo39144w == -1) {
                            z2 = false;
                        } else if (iMo39144w == 0) {
                            strMo159966i2 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 0);
                            i4 |= 1;
                        } else if (iMo39144w == 1) {
                            str2 = (String) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, StringSerializer.f182747a, str2);
                            i4 |= 2;
                        } else {
                            if (iMo39144w != 2) {
                                throw new UnknownFieldException(iMo39144w);
                            }
                            zMo159956C2 = compositeDecoderMo159961b.mo159956C(pluginGeneratedSerialDescriptor, 2);
                            i4 |= 4;
                        }
                    }
                    zMo159956C = zMo159956C2;
                    i3 = i4;
                    strMo159966i = strMo159966i2;
                    str = str2;
                }
                compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
                return new C22525c(i3, strMo159966i, str, zMo159956C);
            }

            @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
            @NotNull
            public final SerialDescriptor getDescriptor() {
                return f158953b;
            }

            @Override // kotlinx.serialization.SerializationStrategy
            public final void serialize(Encoder encoder, Object obj) {
                C22525c value = (C22525c) obj;
                Intrinsics.m151744j(encoder, "encoder");
                Intrinsics.m151744j(value, "value");
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f158953b;
                CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
                C22525c.m141186a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
                compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer
            @NotNull
            public final KSerializer<?>[] typeParametersSerializers() {
                return GeneratedSerializer.DefaultImpls.m160118a(this);
            }
        }

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tu0$c$b */
        /* JADX INFO: loaded from: classes2.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(int i3) {
                this();
            }

            @NotNull
            public final KSerializer<C22525c> serializer() {
                return a.f158952a;
            }
        }

        @Deprecated
        public /* synthetic */ C22525c(int i3, String str, String str2, boolean z2) {
            if (7 != (i3 & 7)) {
                PluginExceptionsKt.m160228a(i3, 7, a.f158952a.getDescriptor());
            }
            this.f158949a = str;
            this.f158950b = str2;
            this.f158951c = z2;
        }

        public C22525c(@NotNull String format, @Nullable String str, boolean z2) {
            Intrinsics.m151744j(format, "format");
            this.f158949a = format;
            this.f158950b = str;
            this.f158951c = z2;
        }

        @JvmStatic
        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ void m141186a(C22525c c22525c, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
            compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 0, c22525c.f158949a);
            compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 1, StringSerializer.f182747a, c22525c.f158950b);
            compositeEncoder.mo160000o(pluginGeneratedSerialDescriptor, 2, c22525c.f158951c);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m141187a() {
            return this.f158949a;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final String m141188b() {
            return this.f158950b;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m141189c() {
            return this.f158951c;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C22525c)) {
                return false;
            }
            C22525c c22525c = (C22525c) obj;
            return Intrinsics.m151739e(this.f158949a, c22525c.f158949a) && Intrinsics.m151739e(this.f158950b, c22525c.f158950b) && this.f158951c == c22525c.f158951c;
        }

        public final int hashCode() {
            int iHashCode = this.f158949a.hashCode() * 31;
            String str = this.f158950b;
            return AbstractC0536a.m3176a(this.f158951c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
        }

        @NotNull
        public final String toString() {
            return "MediationAdapterData(format=" + this.f158949a + ", version=" + this.f158950b + ", isIntegrated=" + this.f158951c + ")";
        }
    }

    @Deprecated
    public /* synthetic */ tu0(int i3, String str, String str2, List list) {
        if (7 != (i3 & 7)) {
            PluginExceptionsKt.m160228a(i3, 7, C22523a.f158947a.getDescriptor());
        }
        this.f158944a = str;
        this.f158945b = str2;
        this.f158946c = list;
    }

    public tu0(@NotNull String name, @Nullable String str, @NotNull ArrayList adapters) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(adapters, "adapters");
        this.f158944a = name;
        this.f158945b = str;
        this.f158946c = adapters;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m141181a(tu0 tu0Var, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        KSerializer<Object>[] kSerializerArr = f158943d;
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 0, tu0Var.f158944a);
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 1, StringSerializer.f182747a, tu0Var.f158945b);
        compositeEncoder.mo159986F(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], tu0Var.f158946c);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<C22525c> m141183b() {
        return this.f158946c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m141184c() {
        return this.f158944a;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m141185d() {
        return this.f158945b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tu0)) {
            return false;
        }
        tu0 tu0Var = (tu0) obj;
        return Intrinsics.m151739e(this.f158944a, tu0Var.f158944a) && Intrinsics.m151739e(this.f158945b, tu0Var.f158945b) && Intrinsics.m151739e(this.f158946c, tu0Var.f158946c);
    }

    public final int hashCode() {
        int iHashCode = this.f158944a.hashCode() * 31;
        String str = this.f158945b;
        return this.f158946c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    @NotNull
    public final String toString() {
        return "MediationNetworkData(name=" + this.f158944a + ", version=" + this.f158945b + ", adapters=" + this.f158946c + ")";
    }
}
