package com.google.firebase.remoteconfig.interop.rollouts;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;

/* JADX INFO: loaded from: classes5.dex */
public final class AutoRolloutAssignmentEncoder implements Configurator {

    /* JADX INFO: renamed from: a */
    public static final Configurator f92054a = new AutoRolloutAssignmentEncoder();

    /* JADX INFO: loaded from: classes.dex */
    private static final class RolloutAssignmentEncoder implements ObjectEncoder<RolloutAssignment> {

        /* JADX INFO: renamed from: a */
        static final RolloutAssignmentEncoder f92055a = new RolloutAssignmentEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f92056b = FieldDescriptor.m84955d("rolloutId");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f92057c = FieldDescriptor.m84955d("variantId");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f92058d = FieldDescriptor.m84955d("parameterKey");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f92059e = FieldDescriptor.m84955d("parameterValue");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f92060f = FieldDescriptor.m84955d("templateVersion");

        private RolloutAssignmentEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(RolloutAssignment rolloutAssignment, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f92056b, rolloutAssignment.mo86647d());
            objectEncoderContext.add(f92057c, rolloutAssignment.mo86649f());
            objectEncoderContext.add(f92058d, rolloutAssignment.mo86645b());
            objectEncoderContext.add(f92059e, rolloutAssignment.mo86646c());
            objectEncoderContext.add(f92060f, rolloutAssignment.mo86648e());
        }
    }

    private AutoRolloutAssignmentEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        RolloutAssignmentEncoder rolloutAssignmentEncoder = RolloutAssignmentEncoder.f92055a;
        encoderConfig.registerEncoder(RolloutAssignment.class, rolloutAssignmentEncoder);
        encoderConfig.registerEncoder(AutoValue_RolloutAssignment.class, rolloutAssignmentEncoder);
    }
}
