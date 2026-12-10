package com.google.firebase.perf.p201v1;

import com.google.protobuf.Internal;

/* JADX INFO: loaded from: classes9.dex */
public enum ApplicationProcessState implements Internal.EnumLite {
    APPLICATION_PROCESS_STATE_UNKNOWN(0),
    FOREGROUND(1),
    BACKGROUND(2),
    FOREGROUND_BACKGROUND(3);


    /* JADX INFO: renamed from: h */
    private static final Internal.EnumLiteMap f91734h = new Internal.EnumLiteMap<ApplicationProcessState>() { // from class: com.google.firebase.perf.v1.ApplicationProcessState.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ApplicationProcessState findValueByNumber(int i3) {
            return ApplicationProcessState.m86148b(i3);
        }
    };

    /* JADX INFO: renamed from: b */
    private final int f91736b;

    /* JADX INFO: loaded from: classes5.dex */
    private static final class ApplicationProcessStateVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a */
        static final Internal.EnumVerifier f91737a = new ApplicationProcessStateVerifier();

        private ApplicationProcessStateVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i3) {
            return ApplicationProcessState.m86148b(i3) != null;
        }
    }

    ApplicationProcessState(int i3) {
        this.f91736b = i3;
    }

    /* JADX INFO: renamed from: b */
    public static ApplicationProcessState m86148b(int i3) {
        if (i3 == 0) {
            return APPLICATION_PROCESS_STATE_UNKNOWN;
        }
        if (i3 == 1) {
            return FOREGROUND;
        }
        if (i3 == 2) {
            return BACKGROUND;
        }
        if (i3 != 3) {
            return null;
        }
        return FOREGROUND_BACKGROUND;
    }

    /* JADX INFO: renamed from: c */
    public static Internal.EnumVerifier m86149c() {
        return ApplicationProcessStateVerifier.f91737a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.f91736b;
    }
}
