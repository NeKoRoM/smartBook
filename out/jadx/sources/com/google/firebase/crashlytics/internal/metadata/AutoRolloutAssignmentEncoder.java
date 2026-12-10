package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;

/* JADX INFO: loaded from: classes6.dex */
public final class AutoRolloutAssignmentEncoder implements Configurator {

    /* JADX INFO: renamed from: a */
    public static final Configurator f89331a = new AutoRolloutAssignmentEncoder();

    /* JADX INFO: loaded from: classes11.dex */
    private static final class RolloutAssignmentEncoder implements ObjectEncoder<RolloutAssignment> {

        /* JADX INFO: renamed from: a */
        static final RolloutAssignmentEncoder f89332a = new RolloutAssignmentEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89333b = FieldDescriptor.m84955d("rolloutId");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89334c = FieldDescriptor.m84955d("parameterKey");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89335d = FieldDescriptor.m84955d("parameterValue");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89336e = FieldDescriptor.m84955d("variantId");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f89337f = FieldDescriptor.m84955d("templateVersion");

        private RolloutAssignmentEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(RolloutAssignment rolloutAssignment, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89333b, rolloutAssignment.mo83038e());
            objectEncoderContext.add(f89334c, rolloutAssignment.mo83036c());
            objectEncoderContext.add(f89335d, rolloutAssignment.mo83037d());
            objectEncoderContext.add(f89336e, rolloutAssignment.mo83040g());
            objectEncoderContext.add(f89337f, rolloutAssignment.mo83039f());
        }
    }

    private AutoRolloutAssignmentEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        RolloutAssignmentEncoder rolloutAssignmentEncoder = RolloutAssignmentEncoder.f89332a;
        encoderConfig.registerEncoder(RolloutAssignment.class, rolloutAssignmentEncoder);
        encoderConfig.registerEncoder(AutoValue_RolloutAssignment.class, rolloutAssignmentEncoder);
    }
}
