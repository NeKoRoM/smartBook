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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes11.dex */
@Serializable
public final class uw0 {

    @NotNull
    public static final C22589b Companion = new C22589b(0);

    /* JADX INFO: renamed from: a */
    private final long f159624a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f159625b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f159626c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final String f159627d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uw0$a */
    /* JADX INFO: loaded from: classes4.dex */
    @Deprecated
    public static final class C22588a implements GeneratedSerializer<uw0> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C22588a f159628a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f159629b;

        static {
            C22588a c22588a = new C22588a();
            f159628a = c22588a;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.monetization.ads.utils.logger.model.MobileAdsSdkLog", c22588a, 4);
            pluginGeneratedSerialDescriptor.m160241o("timestamp", false);
            pluginGeneratedSerialDescriptor.m160241o("type", false);
            pluginGeneratedSerialDescriptor.m160241o("tag", false);
            pluginGeneratedSerialDescriptor.m160241o("text", false);
            f159629b = pluginGeneratedSerialDescriptor;
        }

        private C22588a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            StringSerializer stringSerializer = StringSerializer.f182747a;
            return new KSerializer[]{LongSerializer.f182693a, stringSerializer, stringSerializer, stringSerializer};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            String str;
            String strMo159966i;
            String str2;
            int i3;
            long j3;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f159629b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            if (compositeDecoderMo159961b.mo159968k()) {
                long jMo159963e = compositeDecoderMo159961b.mo159963e(pluginGeneratedSerialDescriptor, 0);
                String strMo159966i2 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 1);
                String strMo159966i3 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 2);
                str = strMo159966i2;
                strMo159966i = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 3);
                str2 = strMo159966i3;
                j3 = jMo159963e;
                i3 = 15;
            } else {
                String strMo159966i4 = null;
                long jMo159963e2 = 0;
                int i4 = 0;
                boolean z2 = true;
                String strMo159966i5 = null;
                String strMo159966i6 = null;
                while (z2) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z2 = false;
                    } else if (iMo39144w == 0) {
                        jMo159963e2 = compositeDecoderMo159961b.mo159963e(pluginGeneratedSerialDescriptor, 0);
                        i4 |= 1;
                    } else if (iMo39144w == 1) {
                        strMo159966i4 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 1);
                        i4 |= 2;
                    } else if (iMo39144w == 2) {
                        strMo159966i6 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 2);
                        i4 |= 4;
                    } else {
                        if (iMo39144w != 3) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        strMo159966i5 = compositeDecoderMo159961b.mo159966i(pluginGeneratedSerialDescriptor, 3);
                        i4 |= 8;
                    }
                }
                str = strMo159966i4;
                strMo159966i = strMo159966i5;
                str2 = strMo159966i6;
                i3 = i4;
                j3 = jMo159963e2;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new uw0(i3, j3, str, str2, strMo159966i);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f159629b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            uw0 value = (uw0) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f159629b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            uw0.m141793a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uw0$b */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C22589b {
        private C22589b() {
        }

        public /* synthetic */ C22589b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<uw0> serializer() {
            return C22588a.f159628a;
        }
    }

    @Deprecated
    public /* synthetic */ uw0(int i3, @SerialName long j3, @SerialName String str, @SerialName String str2, @SerialName String str3) {
        if (15 != (i3 & 15)) {
            PluginExceptionsKt.m160228a(i3, 15, C22588a.f159628a.getDescriptor());
        }
        this.f159624a = j3;
        this.f159625b = str;
        this.f159626c = str2;
        this.f159627d = str3;
    }

    public uw0(long j3, @NotNull String type, @NotNull String tag, @NotNull String text) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(text, "text");
        this.f159624a = j3;
        this.f159625b = type;
        this.f159626c = tag;
        this.f159627d = text;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m141793a(uw0 uw0Var, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        compositeEncoder.mo160005u(pluginGeneratedSerialDescriptor, 0, uw0Var.f159624a);
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 1, uw0Var.f159625b);
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 2, uw0Var.f159626c);
        compositeEncoder.mo160001p(pluginGeneratedSerialDescriptor, 3, uw0Var.f159627d);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uw0)) {
            return false;
        }
        uw0 uw0Var = (uw0) obj;
        return this.f159624a == uw0Var.f159624a && Intrinsics.m151739e(this.f159625b, uw0Var.f159625b) && Intrinsics.m151739e(this.f159626c, uw0Var.f159626c) && Intrinsics.m151739e(this.f159627d, uw0Var.f159627d);
    }

    public final int hashCode() {
        return this.f159627d.hashCode() + C22159o3.m139341a(this.f159626c, C22159o3.m139341a(this.f159625b, AbstractC3742q.m42684a(this.f159624a) * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        return "MobileAdsSdkLog(timestamp=" + this.f159624a + ", type=" + this.f159625b + ", tag=" + this.f159626c + ", text=" + this.f159627d + ")";
    }
}
