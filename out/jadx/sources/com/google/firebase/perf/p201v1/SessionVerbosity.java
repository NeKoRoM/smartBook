package com.google.firebase.perf.p201v1;

import com.google.protobuf.Internal;

/* JADX INFO: loaded from: classes14.dex */
public enum SessionVerbosity implements Internal.EnumLite {
    SESSION_VERBOSITY_NONE(0),
    GAUGES_AND_SYSTEM_EVENTS(1);


    /* JADX INFO: renamed from: f */
    private static final Internal.EnumLiteMap f91816f = new Internal.EnumLiteMap<SessionVerbosity>() { // from class: com.google.firebase.perf.v1.SessionVerbosity.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SessionVerbosity findValueByNumber(int i3) {
            return SessionVerbosity.m86314b(i3);
        }
    };

    /* JADX INFO: renamed from: b */
    private final int f91818b;

    /* JADX INFO: loaded from: classes.dex */
    private static final class SessionVerbosityVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a */
        static final Internal.EnumVerifier f91819a = new SessionVerbosityVerifier();

        private SessionVerbosityVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i3) {
            return SessionVerbosity.m86314b(i3) != null;
        }
    }

    SessionVerbosity(int i3) {
        this.f91818b = i3;
    }

    /* JADX INFO: renamed from: b */
    public static SessionVerbosity m86314b(int i3) {
        if (i3 == 0) {
            return SESSION_VERBOSITY_NONE;
        }
        if (i3 != 1) {
            return null;
        }
        return GAUGES_AND_SYSTEM_EVENTS;
    }

    /* JADX INFO: renamed from: c */
    public static Internal.EnumVerifier m86315c() {
        return SessionVerbosityVerifier.f91819a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.f91818b;
    }
}
