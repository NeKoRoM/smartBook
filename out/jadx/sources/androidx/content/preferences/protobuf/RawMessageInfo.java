package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes5.dex */
final class RawMessageInfo implements MessageInfo {

    /* JADX INFO: renamed from: a */
    private final MessageLite f37020a;

    /* JADX INFO: renamed from: b */
    private final String f37021b;

    /* JADX INFO: renamed from: c */
    private final Object[] f37022c;

    /* JADX INFO: renamed from: d */
    private final int f37023d;

    RawMessageInfo(MessageLite messageLite, String str, Object[] objArr) {
        this.f37020a = messageLite;
        this.f37021b = str;
        this.f37022c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f37023d = cCharAt;
            return;
        }
        int i3 = cCharAt & 8191;
        int i4 = 13;
        int i5 = 1;
        while (true) {
            int i6 = i5 + 1;
            char cCharAt2 = str.charAt(i5);
            if (cCharAt2 < 55296) {
                this.f37023d = i3 | (cCharAt2 << i4);
                return;
            } else {
                i3 |= (cCharAt2 & 8191) << i4;
                i4 += 13;
                i5 = i6;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    Object[] m29948a() {
        return this.f37022c;
    }

    /* JADX INFO: renamed from: b */
    String m29949b() {
        return this.f37021b;
    }

    @Override // androidx.content.preferences.protobuf.MessageInfo
    public MessageLite getDefaultInstance() {
        return this.f37020a;
    }

    @Override // androidx.content.preferences.protobuf.MessageInfo
    public ProtoSyntax getSyntax() {
        return (this.f37023d & 1) == 1 ? ProtoSyntax.PROTO2 : ProtoSyntax.PROTO3;
    }

    @Override // androidx.content.preferences.protobuf.MessageInfo
    public boolean isMessageSetWireFormat() {
        return (this.f37023d & 2) == 2;
    }
}
