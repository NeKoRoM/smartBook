package com.google.protobuf;

/* JADX INFO: loaded from: classes12.dex */
@CheckReturnValue
final class RawMessageInfo implements MessageInfo {

    /* JADX INFO: renamed from: a */
    private final MessageLite f93932a;

    /* JADX INFO: renamed from: b */
    private final String f93933b;

    /* JADX INFO: renamed from: c */
    private final Object[] f93934c;

    /* JADX INFO: renamed from: d */
    private final int f93935d;

    RawMessageInfo(MessageLite messageLite, String str, Object[] objArr) {
        this.f93932a = messageLite;
        this.f93933b = str;
        this.f93934c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f93935d = cCharAt;
            return;
        }
        int i3 = cCharAt & 8191;
        int i4 = 13;
        int i5 = 1;
        while (true) {
            int i6 = i5 + 1;
            char cCharAt2 = str.charAt(i5);
            if (cCharAt2 < 55296) {
                this.f93935d = i3 | (cCharAt2 << i4);
                return;
            } else {
                i3 |= (cCharAt2 & 8191) << i4;
                i4 += 13;
                i5 = i6;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    Object[] m88563a() {
        return this.f93934c;
    }

    /* JADX INFO: renamed from: b */
    String m88564b() {
        return this.f93933b;
    }

    @Override // com.google.protobuf.MessageInfo
    public MessageLite getDefaultInstance() {
        return this.f93932a;
    }

    @Override // com.google.protobuf.MessageInfo
    public ProtoSyntax getSyntax() {
        int i3 = this.f93935d;
        if ((i3 & 1) != 0) {
            return ProtoSyntax.PROTO2;
        }
        return (i3 & 4) == 4 ? ProtoSyntax.EDITIONS : ProtoSyntax.PROTO3;
    }

    @Override // com.google.protobuf.MessageInfo
    public boolean isMessageSetWireFormat() {
        return (this.f93935d & 2) == 2;
    }
}
