package com.google.api;

import com.google.protobuf.Internal;

/* JADX INFO: loaded from: classes.dex */
public enum LaunchStage implements Internal.EnumLite {
    LAUNCH_STAGE_UNSPECIFIED(0),
    EARLY_ACCESS(1),
    ALPHA(2),
    BETA(3),
    GA(4),
    DEPRECATED(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: k */
    private static final Internal.EnumLiteMap f85834k = new Internal.EnumLiteMap<LaunchStage>() { // from class: com.google.api.LaunchStage.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LaunchStage findValueByNumber(int i3) {
            return LaunchStage.m79113a(i3);
        }
    };

    /* JADX INFO: renamed from: b */
    private final int f85836b;

    /* JADX INFO: loaded from: classes5.dex */
    private static final class LaunchStageVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a */
        static final Internal.EnumVerifier f85837a = new LaunchStageVerifier();

        private LaunchStageVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i3) {
            return LaunchStage.m79113a(i3) != null;
        }
    }

    LaunchStage(int i3) {
        this.f85836b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static LaunchStage m79113a(int i3) {
        if (i3 == 0) {
            return LAUNCH_STAGE_UNSPECIFIED;
        }
        if (i3 == 1) {
            return EARLY_ACCESS;
        }
        if (i3 == 2) {
            return ALPHA;
        }
        if (i3 == 3) {
            return BETA;
        }
        if (i3 == 4) {
            return GA;
        }
        if (i3 != 5) {
            return null;
        }
        return DEPRECATED;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f85836b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
