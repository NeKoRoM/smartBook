package com.google.firebase.messaging;

import androidx.core.app.NotificationCompat;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.encoders.proto.AtProtobuf;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: loaded from: classes10.dex */
public final class AutoProtoEncoderDoNotUseEncoder implements Configurator {

    /* JADX INFO: renamed from: a */
    public static final Configurator f91126a = new AutoProtoEncoderDoNotUseEncoder();

    /* JADX INFO: loaded from: classes.dex */
    private static final class MessagingClientEventEncoder implements ObjectEncoder<MessagingClientEvent> {

        /* JADX INFO: renamed from: a */
        static final MessagingClientEventEncoder f91127a = new MessagingClientEventEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f91128b = FieldDescriptor.m84954a("projectNumber").m84959b(AtProtobuf.m84994b().m84996c(1).m84995a()).m84958a();

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f91129c = FieldDescriptor.m84954a("messageId").m84959b(AtProtobuf.m84994b().m84996c(2).m84995a()).m84958a();

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f91130d = FieldDescriptor.m84954a("instanceId").m84959b(AtProtobuf.m84994b().m84996c(3).m84995a()).m84958a();

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f91131e = FieldDescriptor.m84954a("messageType").m84959b(AtProtobuf.m84994b().m84996c(4).m84995a()).m84958a();

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f91132f = FieldDescriptor.m84954a("sdkPlatform").m84959b(AtProtobuf.m84994b().m84996c(5).m84995a()).m84958a();

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f91133g = FieldDescriptor.m84954a(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME).m84959b(AtProtobuf.m84994b().m84996c(6).m84995a()).m84958a();

        /* JADX INFO: renamed from: h */
        private static final FieldDescriptor f91134h = FieldDescriptor.m84954a("collapseKey").m84959b(AtProtobuf.m84994b().m84996c(7).m84995a()).m84958a();

        /* JADX INFO: renamed from: i */
        private static final FieldDescriptor f91135i = FieldDescriptor.m84954a(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY).m84959b(AtProtobuf.m84994b().m84996c(8).m84995a()).m84958a();

        /* JADX INFO: renamed from: j */
        private static final FieldDescriptor f91136j = FieldDescriptor.m84954a("ttl").m84959b(AtProtobuf.m84994b().m84996c(9).m84995a()).m84958a();

        /* JADX INFO: renamed from: k */
        private static final FieldDescriptor f91137k = FieldDescriptor.m84954a("topic").m84959b(AtProtobuf.m84994b().m84996c(10).m84995a()).m84958a();

        /* JADX INFO: renamed from: l */
        private static final FieldDescriptor f91138l = FieldDescriptor.m84954a("bulkId").m84959b(AtProtobuf.m84994b().m84996c(11).m84995a()).m84958a();

        /* JADX INFO: renamed from: m */
        private static final FieldDescriptor f91139m = FieldDescriptor.m84954a(NotificationCompat.CATEGORY_EVENT).m84959b(AtProtobuf.m84994b().m84996c(12).m84995a()).m84958a();

        /* JADX INFO: renamed from: n */
        private static final FieldDescriptor f91140n = FieldDescriptor.m84954a("analyticsLabel").m84959b(AtProtobuf.m84994b().m84996c(13).m84995a()).m84958a();

        /* JADX INFO: renamed from: o */
        private static final FieldDescriptor f91141o = FieldDescriptor.m84954a("campaignId").m84959b(AtProtobuf.m84994b().m84996c(14).m84995a()).m84958a();

        /* JADX INFO: renamed from: p */
        private static final FieldDescriptor f91142p = FieldDescriptor.m84954a("composerLabel").m84959b(AtProtobuf.m84994b().m84996c(15).m84995a()).m84958a();

        private MessagingClientEventEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(MessagingClientEvent messagingClientEvent, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f91128b, messagingClientEvent.m85563l());
            objectEncoderContext.add(f91129c, messagingClientEvent.m85559h());
            objectEncoderContext.add(f91130d, messagingClientEvent.m85558g());
            objectEncoderContext.add(f91131e, messagingClientEvent.m85560i());
            objectEncoderContext.add(f91132f, messagingClientEvent.m85564m());
            objectEncoderContext.add(f91133g, messagingClientEvent.m85561j());
            objectEncoderContext.add(f91134h, messagingClientEvent.m85555d());
            objectEncoderContext.add(f91135i, messagingClientEvent.m85562k());
            objectEncoderContext.add(f91136j, messagingClientEvent.m85566o());
            objectEncoderContext.add(f91137k, messagingClientEvent.m85565n());
            objectEncoderContext.add(f91138l, messagingClientEvent.m85553b());
            objectEncoderContext.add(f91139m, messagingClientEvent.m85557f());
            objectEncoderContext.add(f91140n, messagingClientEvent.m85552a());
            objectEncoderContext.add(f91141o, messagingClientEvent.m85554c());
            objectEncoderContext.add(f91142p, messagingClientEvent.m85556e());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class MessagingClientEventExtensionEncoder implements ObjectEncoder<MessagingClientEventExtension> {

        /* JADX INFO: renamed from: a */
        static final MessagingClientEventExtensionEncoder f91143a = new MessagingClientEventExtensionEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f91144b = FieldDescriptor.m84954a("messagingClientEvent").m84959b(AtProtobuf.m84994b().m84996c(1).m84995a()).m84958a();

        private MessagingClientEventExtensionEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(MessagingClientEventExtension messagingClientEventExtension, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f91144b, messagingClientEventExtension.m85585a());
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class ProtoEncoderDoNotUseEncoder implements ObjectEncoder<ProtoEncoderDoNotUse> {

        /* JADX INFO: renamed from: a */
        static final ProtoEncoderDoNotUseEncoder f91145a = new ProtoEncoderDoNotUseEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f91146b = FieldDescriptor.m84955d("messagingClientEventExtension");

        private ProtoEncoderDoNotUseEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoEncoderDoNotUse protoEncoderDoNotUse, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f91146b, protoEncoderDoNotUse.m85436b());
        }
    }

    private AutoProtoEncoderDoNotUseEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        encoderConfig.registerEncoder(ProtoEncoderDoNotUse.class, ProtoEncoderDoNotUseEncoder.f91145a);
        encoderConfig.registerEncoder(MessagingClientEventExtension.class, MessagingClientEventExtensionEncoder.f91143a);
        encoderConfig.registerEncoder(MessagingClientEvent.class, MessagingClientEventEncoder.f91127a);
    }
}
