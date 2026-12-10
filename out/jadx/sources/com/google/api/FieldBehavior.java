package com.google.api;

import com.google.protobuf.Internal;

/* JADX INFO: loaded from: classes7.dex */
public enum FieldBehavior implements Internal.EnumLite {
    FIELD_BEHAVIOR_UNSPECIFIED(0),
    OPTIONAL(1),
    REQUIRED(2),
    OUTPUT_ONLY(3),
    INPUT_ONLY(4),
    IMMUTABLE(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: k */
    private static final Internal.EnumLiteMap f85795k = new Internal.EnumLiteMap<FieldBehavior>() { // from class: com.google.api.FieldBehavior.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FieldBehavior findValueByNumber(int i3) {
            return FieldBehavior.m79102a(i3);
        }
    };

    /* JADX INFO: renamed from: b */
    private final int f85797b;

    /* JADX INFO: loaded from: classes.dex */
    private static final class FieldBehaviorVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a */
        static final Internal.EnumVerifier f85798a = new FieldBehaviorVerifier();

        private FieldBehaviorVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i3) {
            return FieldBehavior.m79102a(i3) != null;
        }
    }

    FieldBehavior(int i3) {
        this.f85797b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static FieldBehavior m79102a(int i3) {
        if (i3 == 0) {
            return FIELD_BEHAVIOR_UNSPECIFIED;
        }
        if (i3 == 1) {
            return OPTIONAL;
        }
        if (i3 == 2) {
            return REQUIRED;
        }
        if (i3 == 3) {
            return OUTPUT_ONLY;
        }
        if (i3 == 4) {
            return INPUT_ONLY;
        }
        if (i3 != 5) {
            return null;
        }
        return IMMUTABLE;
    }

    /* JADX INFO: renamed from: b */
    public static Internal.EnumLiteMap m79103b() {
        return f85795k;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f85797b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
