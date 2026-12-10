package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public enum NullValue implements Internal.EnumLite {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: f */
    private static final Internal.EnumLiteMap f37004f = new Internal.EnumLiteMap<NullValue>() { // from class: androidx.datastore.preferences.protobuf.NullValue.1
        @Override // androidx.datastore.preferences.protobuf.Internal.EnumLiteMap
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NullValue findValueByNumber(int i3) {
            return NullValue.m29932a(i3);
        }
    };

    /* JADX INFO: renamed from: b */
    private final int f37006b;

    /* JADX INFO: loaded from: classes8.dex */
    private static final class NullValueVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a */
        static final Internal.EnumVerifier f37007a = new NullValueVerifier();

        private NullValueVerifier() {
        }

        @Override // androidx.datastore.preferences.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i3) {
            return NullValue.m29932a(i3) != null;
        }
    }

    NullValue(int i3) {
        this.f37006b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static NullValue m29932a(int i3) {
        if (i3 != 0) {
            return null;
        }
        return NULL_VALUE;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f37006b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
