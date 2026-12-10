package com.arkivanov.essenty.statekeeper;

import com.arkivanov.essenty.statekeeper.base64.DecoderKt;
import com.arkivanov.essenty.statekeeper.base64.EncoderKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0003\u0017\u0018\u0019B\u0013\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J'\u0010\n\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u000f\u001a\u00020\u000e\"\b\b\u0000\u0010\u0007*\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00018\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, m150671d2 = {"Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "", "", "data", "<init>", "([B)V", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/serialization/DeserializationStrategy;", "strategy", "c", "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "value", "Lkotlinx/serialization/SerializationStrategy;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;)V", "a", "[B", "Lcom/arkivanov/essenty/statekeeper/SerializableContainer$Holder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/essenty/statekeeper/SerializableContainer$Holder;", "holder", "Companion", "Holder", "Serializer", "state-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@Serializable(with = Serializer.class)
public final class SerializableContainer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private byte[] data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Holder holder;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, m150671d2 = {"Lcom/arkivanov/essenty/statekeeper/SerializableContainer$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "state-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<SerializableContainer> serializer() {
            return Serializer.f61833a;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/arkivanov/essenty/statekeeper/SerializableContainer$Holder;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "value", "Lkotlinx/serialization/SerializationStrategy;", "strategy", "<init>", "(Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;)V", "a", "Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Object;", "Lkotlinx/serialization/SerializationStrategy;", "()Lkotlinx/serialization/SerializationStrategy;", "state-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    private static final class Holder<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Object value;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final SerializationStrategy strategy;

        public Holder(Object obj, SerializationStrategy strategy) {
            Intrinsics.m151744j(strategy, "strategy");
            this.value = obj;
            this.strategy = strategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SerializationStrategy getStrategy() {
            return this.strategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Object getValue() {
            return this.value;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\t\u001a\u0004\u0018\u00010\b\"\b\b\u0000\u0010\u0006*\u00020\u0005*\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lcom/arkivanov/essenty/statekeeper/SerializableContainer$Serializer;", "Lkotlinx/serialization/KSerializer;", "Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "<init>", "()V", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/essenty/statekeeper/SerializableContainer$Holder;", "", "c", "(Lcom/arkivanov/essenty/statekeeper/SerializableContainer$Holder;)[B", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/encoding/Encoder;Lcom/arkivanov/essenty/statekeeper/SerializableContainer;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "a", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "state-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Serializer implements KSerializer<SerializableContainer> {

        /* JADX INFO: renamed from: a */
        public static final Serializer f61833a = new Serializer();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final SerialDescriptor descriptor = SerialDescriptorsKt.m159949b("SerializableContainer", PrimitiveKind.STRING.f182589a);

        private Serializer() {
        }

        /* JADX INFO: renamed from: c */
        private final byte[] m55182c(Holder holder) {
            Object value = holder.getValue();
            if (value != null) {
                return Utils_javaKt.m55192b(value, holder.getStrategy());
            }
            return null;
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SerializableContainer deserialize(Decoder decoder) {
            Intrinsics.m151744j(decoder, "decoder");
            String strMo159974q = decoder.mo159974q();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (Intrinsics.m151739e(strMo159974q, ".")) {
                strMo159974q = null;
            }
            return new SerializableContainer(strMo159974q != null ? DecoderKt.m55197a(strMo159974q) : null, defaultConstructorMarker);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void serialize(Encoder encoder, SerializableContainer value) {
            byte[] bArrM55182c;
            String strM55202b;
            Intrinsics.m151744j(encoder, "encoder");
            Intrinsics.m151744j(value, "value");
            Holder holder = value.holder;
            if (holder == null || (bArrM55182c = m55182c(holder)) == null) {
                bArrM55182c = value.data;
            }
            if (bArrM55182c == null || (strM55202b = EncoderKt.m55202b(bArrM55182c)) == null) {
                strM55202b = ".";
            }
            encoder.mo160006v(strM55202b);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        public SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public SerializableContainer() {
        this(null);
    }

    private SerializableContainer(byte[] bArr) {
        this.data = bArr;
    }

    public /* synthetic */ SerializableContainer(byte[] bArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr);
    }

    /* JADX INFO: renamed from: c */
    public final Object m55178c(DeserializationStrategy strategy) {
        Object objM55191a;
        Intrinsics.m151744j(strategy, "strategy");
        Holder holder = this.holder;
        if (holder == null || (objM55191a = holder.getValue()) == null) {
            byte[] bArr = this.data;
            objM55191a = bArr != null ? Utils_javaKt.m55191a(bArr, strategy) : null;
        }
        this.holder = null;
        this.data = null;
        return objM55191a;
    }

    /* JADX INFO: renamed from: d */
    public final void m55179d(Object value, SerializationStrategy strategy) {
        Intrinsics.m151744j(strategy, "strategy");
        this.holder = new Holder(value, strategy);
        this.data = null;
    }
}
