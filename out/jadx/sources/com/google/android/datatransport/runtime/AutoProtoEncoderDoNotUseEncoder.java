package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.firebase.transport.GlobalMetrics;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.firebase.transport.LogSourceMetrics;
import com.google.android.datatransport.runtime.firebase.transport.StorageMetrics;
import com.google.android.datatransport.runtime.firebase.transport.TimeWindow;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.encoders.proto.AtProtobuf;

/* JADX INFO: loaded from: classes2.dex */
public final class AutoProtoEncoderDoNotUseEncoder implements Configurator {

    /* JADX INFO: renamed from: a */
    public static final Configurator f72956a = new AutoProtoEncoderDoNotUseEncoder();

    /* JADX INFO: loaded from: classes9.dex */
    private static final class ClientMetricsEncoder implements ObjectEncoder<ClientMetrics> {

        /* JADX INFO: renamed from: a */
        static final ClientMetricsEncoder f72957a = new ClientMetricsEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72958b = FieldDescriptor.m84954a("window").m84959b(AtProtobuf.m84994b().m84996c(1).m84995a()).m84958a();

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f72959c = FieldDescriptor.m84954a("logSourceMetrics").m84959b(AtProtobuf.m84994b().m84996c(2).m84995a()).m84958a();

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f72960d = FieldDescriptor.m84954a("globalMetrics").m84959b(AtProtobuf.m84994b().m84996c(3).m84995a()).m84958a();

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f72961e = FieldDescriptor.m84954a("appNamespace").m84959b(AtProtobuf.m84994b().m84996c(4).m84995a()).m84958a();

        private ClientMetricsEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ClientMetrics clientMetrics, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72958b, clientMetrics.m66866d());
            objectEncoderContext.add(f72959c, clientMetrics.m66865c());
            objectEncoderContext.add(f72960d, clientMetrics.m66864b());
            objectEncoderContext.add(f72961e, clientMetrics.m66863a());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class GlobalMetricsEncoder implements ObjectEncoder<GlobalMetrics> {

        /* JADX INFO: renamed from: a */
        static final GlobalMetricsEncoder f72962a = new GlobalMetricsEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72963b = FieldDescriptor.m84954a("storageMetrics").m84959b(AtProtobuf.m84994b().m84996c(1).m84995a()).m84958a();

        private GlobalMetricsEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(GlobalMetrics globalMetrics, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72963b, globalMetrics.m66874a());
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class LogEventDroppedEncoder implements ObjectEncoder<LogEventDropped> {

        /* JADX INFO: renamed from: a */
        static final LogEventDroppedEncoder f72964a = new LogEventDroppedEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72965b = FieldDescriptor.m84954a("eventsDroppedCount").m84959b(AtProtobuf.m84994b().m84996c(1).m84995a()).m84958a();

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f72966c = FieldDescriptor.m84954a("reason").m84959b(AtProtobuf.m84994b().m84996c(3).m84995a()).m84958a();

        private LogEventDroppedEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(LogEventDropped logEventDropped, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72965b, logEventDropped.m66878a());
            objectEncoderContext.add(f72966c, logEventDropped.m66879b());
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class LogSourceMetricsEncoder implements ObjectEncoder<LogSourceMetrics> {

        /* JADX INFO: renamed from: a */
        static final LogSourceMetricsEncoder f72967a = new LogSourceMetricsEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72968b = FieldDescriptor.m84954a("logSource").m84959b(AtProtobuf.m84994b().m84996c(1).m84995a()).m84958a();

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f72969c = FieldDescriptor.m84954a("logEventDropped").m84959b(AtProtobuf.m84994b().m84996c(2).m84995a()).m84958a();

        private LogSourceMetricsEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(LogSourceMetrics logSourceMetrics, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72968b, logSourceMetrics.m66885b());
            objectEncoderContext.add(f72969c, logSourceMetrics.m66884a());
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class ProtoEncoderDoNotUseEncoder implements ObjectEncoder<ProtoEncoderDoNotUse> {

        /* JADX INFO: renamed from: a */
        static final ProtoEncoderDoNotUseEncoder f72970a = new ProtoEncoderDoNotUseEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72971b = FieldDescriptor.m84955d("clientMetrics");

        private ProtoEncoderDoNotUseEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoEncoderDoNotUse protoEncoderDoNotUse, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72971b, protoEncoderDoNotUse.m66808b());
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class StorageMetricsEncoder implements ObjectEncoder<StorageMetrics> {

        /* JADX INFO: renamed from: a */
        static final StorageMetricsEncoder f72972a = new StorageMetricsEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72973b = FieldDescriptor.m84954a("currentCacheSizeBytes").m84959b(AtProtobuf.m84994b().m84996c(1).m84995a()).m84958a();

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f72974c = FieldDescriptor.m84954a("maxCacheSizeBytes").m84959b(AtProtobuf.m84994b().m84996c(2).m84995a()).m84958a();

        private StorageMetricsEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(StorageMetrics storageMetrics, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72973b, storageMetrics.m66890a());
            objectEncoderContext.add(f72974c, storageMetrics.m66891b());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class TimeWindowEncoder implements ObjectEncoder<TimeWindow> {

        /* JADX INFO: renamed from: a */
        static final TimeWindowEncoder f72975a = new TimeWindowEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72976b = FieldDescriptor.m84954a("startMs").m84959b(AtProtobuf.m84994b().m84996c(1).m84995a()).m84958a();

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f72977c = FieldDescriptor.m84954a("endMs").m84959b(AtProtobuf.m84994b().m84996c(2).m84995a()).m84958a();

        private TimeWindowEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(TimeWindow timeWindow, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72976b, timeWindow.m66897b());
            objectEncoderContext.add(f72977c, timeWindow.m66896a());
        }
    }

    private AutoProtoEncoderDoNotUseEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        encoderConfig.registerEncoder(ProtoEncoderDoNotUse.class, ProtoEncoderDoNotUseEncoder.f72970a);
        encoderConfig.registerEncoder(ClientMetrics.class, ClientMetricsEncoder.f72957a);
        encoderConfig.registerEncoder(TimeWindow.class, TimeWindowEncoder.f72975a);
        encoderConfig.registerEncoder(LogSourceMetrics.class, LogSourceMetricsEncoder.f72967a);
        encoderConfig.registerEncoder(LogEventDropped.class, LogEventDroppedEncoder.f72964a);
        encoderConfig.registerEncoder(GlobalMetrics.class, GlobalMetricsEncoder.f72962a);
        encoderConfig.registerEncoder(StorageMetrics.class, StorageMetricsEncoder.f72972a);
    }
}
