package com.google.protobuf;

/* JADX INFO: loaded from: classes6.dex */
public enum NullValue implements Internal.EnumLite {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);

    public static final int NULL_VALUE_VALUE = 0;
    private static final Internal.EnumLiteMap<NullValue> internalValueMap = new Internal.EnumLiteMap<NullValue>() { // from class: com.google.protobuf.NullValue.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NullValue findValueByNumber(int i3) {
            return NullValue.forNumber(i3);
        }
    };
    private final int value;

    /* JADX INFO: loaded from: classes12.dex */
    private static final class NullValueVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a */
        static final Internal.EnumVerifier f93922a = new NullValueVerifier();

        private NullValueVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i3) {
            return NullValue.forNumber(i3) != null;
        }
    }

    NullValue(int i3) {
        this.value = i3;
    }

    public static NullValue forNumber(int i3) {
        if (i3 != 0) {
            return null;
        }
        return NULL_VALUE;
    }

    public static Internal.EnumLiteMap<NullValue> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return NullValueVerifier.f93922a;
    }

    @Deprecated
    public static NullValue valueOf(int i3) {
        return forNumber(i3);
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
