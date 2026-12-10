package com.yandex.mobile.ads.impl;

import androidx.compose.animation.AbstractC0536a;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mu */
/* JADX INFO: loaded from: classes9.dex */
@Serializable
public final class C22091mu {

    @NotNull
    public static final b Companion = new b(0);

    /* JADX INFO: renamed from: a */
    private final boolean f155708a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final Boolean f155709b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final Boolean f155710c;

    /* JADX INFO: renamed from: d */
    private final boolean f155711d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mu$a */
    /* JADX INFO: loaded from: classes3.dex */
    @Deprecated
    public static final class a implements GeneratedSerializer<C22091mu> {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f155712a;

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f155713b;

        static {
            a aVar = new a();
            f155712a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.yandex.mobile.ads.features.debugpanel.data.local.model.DebugPanelConsentsData", aVar, 4);
            pluginGeneratedSerialDescriptor.m160241o("has_location_consent", false);
            pluginGeneratedSerialDescriptor.m160241o("age_restricted_user", false);
            pluginGeneratedSerialDescriptor.m160241o("has_user_consent", false);
            pluginGeneratedSerialDescriptor.m160241o("has_cmp_value", false);
            f155713b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] childSerializers() {
            BooleanSerializer booleanSerializer = BooleanSerializer.f182624a;
            return new KSerializer[]{booleanSerializer, BuiltinSerializersKt.m159916u(booleanSerializer), BuiltinSerializersKt.m159916u(booleanSerializer), booleanSerializer};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            boolean z2;
            boolean zMo159956C;
            int i3;
            Boolean bool;
            Boolean bool2;
            Intrinsics.m151744j(decoder, "decoder");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f155713b;
            CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(pluginGeneratedSerialDescriptor);
            if (compositeDecoderMo159961b.mo159968k()) {
                boolean zMo159956C2 = compositeDecoderMo159961b.mo159956C(pluginGeneratedSerialDescriptor, 0);
                BooleanSerializer booleanSerializer = BooleanSerializer.f182624a;
                Boolean bool3 = (Boolean) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, booleanSerializer, null);
                Boolean bool4 = (Boolean) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 2, booleanSerializer, null);
                z2 = zMo159956C2;
                zMo159956C = compositeDecoderMo159961b.mo159956C(pluginGeneratedSerialDescriptor, 3);
                bool2 = bool4;
                bool = bool3;
                i3 = 15;
            } else {
                Boolean bool5 = null;
                Boolean bool6 = null;
                boolean zMo159956C3 = false;
                boolean zMo159956C4 = false;
                int i4 = 0;
                boolean z3 = true;
                while (z3) {
                    int iMo39144w = compositeDecoderMo159961b.mo39144w(pluginGeneratedSerialDescriptor);
                    if (iMo39144w == -1) {
                        z3 = false;
                    } else if (iMo39144w == 0) {
                        zMo159956C3 = compositeDecoderMo159961b.mo159956C(pluginGeneratedSerialDescriptor, 0);
                        i4 |= 1;
                    } else if (iMo39144w == 1) {
                        bool5 = (Boolean) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 1, BooleanSerializer.f182624a, bool5);
                        i4 |= 2;
                    } else if (iMo39144w == 2) {
                        bool6 = (Boolean) compositeDecoderMo159961b.mo159967j(pluginGeneratedSerialDescriptor, 2, BooleanSerializer.f182624a, bool6);
                        i4 |= 4;
                    } else {
                        if (iMo39144w != 3) {
                            throw new UnknownFieldException(iMo39144w);
                        }
                        zMo159956C4 = compositeDecoderMo159961b.mo159956C(pluginGeneratedSerialDescriptor, 3);
                        i4 |= 8;
                    }
                }
                z2 = zMo159956C3;
                zMo159956C = zMo159956C4;
                i3 = i4;
                bool = bool5;
                bool2 = bool6;
            }
            compositeDecoderMo159961b.mo159962c(pluginGeneratedSerialDescriptor);
            return new C22091mu(i3, z2, bool, bool2, zMo159956C);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return f155713b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            C22091mu value = (C22091mu) obj;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = f155713b;
            CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(pluginGeneratedSerialDescriptor);
            C22091mu.m138984a(value, compositeEncoderMo159989b, pluginGeneratedSerialDescriptor);
            compositeEncoderMo159989b.mo159990c(pluginGeneratedSerialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.m160118a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mu$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(int i3) {
            this();
        }

        @NotNull
        public final KSerializer<C22091mu> serializer() {
            return a.f155712a;
        }
    }

    @Deprecated
    public /* synthetic */ C22091mu(int i3, @SerialName boolean z2, @SerialName Boolean bool, @SerialName Boolean bool2, @SerialName boolean z3) {
        if (15 != (i3 & 15)) {
            PluginExceptionsKt.m160228a(i3, 15, a.f155712a.getDescriptor());
        }
        this.f155708a = z2;
        this.f155709b = bool;
        this.f155710c = bool2;
        this.f155711d = z3;
    }

    public C22091mu(boolean z2, @Nullable Boolean bool, @Nullable Boolean bool2, boolean z3) {
        this.f155708a = z2;
        this.f155709b = bool;
        this.f155710c = bool2;
        this.f155711d = z3;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m138984a(C22091mu c22091mu, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        compositeEncoder.mo160000o(pluginGeneratedSerialDescriptor, 0, c22091mu.f155708a);
        BooleanSerializer booleanSerializer = BooleanSerializer.f182624a;
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 1, booleanSerializer, c22091mu.f155709b);
        compositeEncoder.mo160009y(pluginGeneratedSerialDescriptor, 2, booleanSerializer, c22091mu.f155710c);
        compositeEncoder.mo160000o(pluginGeneratedSerialDescriptor, 3, c22091mu.f155711d);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Boolean m138985a() {
        return this.f155709b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m138986b() {
        return this.f155711d;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m138987c() {
        return this.f155708a;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final Boolean m138988d() {
        return this.f155710c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22091mu)) {
            return false;
        }
        C22091mu c22091mu = (C22091mu) obj;
        return this.f155708a == c22091mu.f155708a && Intrinsics.m151739e(this.f155709b, c22091mu.f155709b) && Intrinsics.m151739e(this.f155710c, c22091mu.f155710c) && this.f155711d == c22091mu.f155711d;
    }

    public final int hashCode() {
        int iM3176a = AbstractC0536a.m3176a(this.f155708a) * 31;
        Boolean bool = this.f155709b;
        int iHashCode = (iM3176a + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f155710c;
        return AbstractC0536a.m3176a(this.f155711d) + ((iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelConsentsData(hasLocationConsent=" + this.f155708a + ", ageRestrictedUser=" + this.f155709b + ", hasUserConsent=" + this.f155710c + ", hasCmpValue=" + this.f155711d + ")";
    }
}
