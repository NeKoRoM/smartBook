package com.google.api;

import com.google.protobuf.Internal;

/* JADX INFO: loaded from: classes14.dex */
public enum ChangeType implements Internal.EnumLite {
    CHANGE_TYPE_UNSPECIFIED(0),
    ADDED(1),
    REMOVED(2),
    MODIFIED(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: i */
    private static final Internal.EnumLiteMap f85766i = new Internal.EnumLiteMap<ChangeType>() { // from class: com.google.api.ChangeType.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChangeType findValueByNumber(int i3) {
            return ChangeType.m79085a(i3);
        }
    };

    /* JADX INFO: renamed from: b */
    private final int f85768b;

    /* JADX INFO: loaded from: classes12.dex */
    private static final class ChangeTypeVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a */
        static final Internal.EnumVerifier f85769a = new ChangeTypeVerifier();

        private ChangeTypeVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i3) {
            return ChangeType.m79085a(i3) != null;
        }
    }

    ChangeType(int i3) {
        this.f85768b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static ChangeType m79085a(int i3) {
        if (i3 == 0) {
            return CHANGE_TYPE_UNSPECIFIED;
        }
        if (i3 == 1) {
            return ADDED;
        }
        if (i3 == 2) {
            return REMOVED;
        }
        if (i3 != 3) {
            return null;
        }
        return MODIFIED;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f85768b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
