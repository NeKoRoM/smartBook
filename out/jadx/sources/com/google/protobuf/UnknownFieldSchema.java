package com.google.protobuf;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
abstract class UnknownFieldSchema<T, B> {

    /* JADX INFO: renamed from: a */
    private static volatile int f93995a = 100;

    UnknownFieldSchema() {
    }

    /* JADX INFO: renamed from: l */
    private final void m88678l(Object obj, Reader reader, int i3) {
        while (reader.getFieldNumber() != Integer.MAX_VALUE && m88690m(obj, reader, i3)) {
        }
    }

    /* JADX INFO: renamed from: a */
    abstract void mo88679a(Object obj, int i3, int i4);

    /* JADX INFO: renamed from: b */
    abstract void mo88680b(Object obj, int i3, long j3);

    /* JADX INFO: renamed from: c */
    abstract void mo88681c(Object obj, int i3, Object obj2);

    /* JADX INFO: renamed from: d */
    abstract void mo88682d(Object obj, int i3, ByteString byteString);

    /* JADX INFO: renamed from: e */
    abstract void mo88683e(Object obj, int i3, long j3);

    /* JADX INFO: renamed from: f */
    abstract Object mo88684f(Object obj);

    /* JADX INFO: renamed from: g */
    abstract Object mo88685g(Object obj);

    /* JADX INFO: renamed from: h */
    abstract int mo88686h(Object obj);

    /* JADX INFO: renamed from: i */
    abstract int mo88687i(Object obj);

    /* JADX INFO: renamed from: j */
    abstract void mo88688j(Object obj);

    /* JADX INFO: renamed from: k */
    abstract Object mo88689k(Object obj, Object obj2);

    /* JADX INFO: renamed from: m */
    final boolean m88690m(Object obj, Reader reader, int i3) throws InvalidProtocolBufferException {
        int tag = reader.getTag();
        int tagFieldNumber = WireFormat.getTagFieldNumber(tag);
        int tagWireType = WireFormat.getTagWireType(tag);
        if (tagWireType == 0) {
            mo88683e(obj, tagFieldNumber, reader.readInt64());
            return true;
        }
        if (tagWireType == 1) {
            mo88680b(obj, tagFieldNumber, reader.readFixed64());
            return true;
        }
        if (tagWireType == 2) {
            mo88682d(obj, tagFieldNumber, reader.readBytes());
            return true;
        }
        if (tagWireType != 3) {
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            mo88679a(obj, tagFieldNumber, reader.readFixed32());
            return true;
        }
        Object objMo88691n = mo88691n();
        int iMakeTag = WireFormat.makeTag(tagFieldNumber, 4);
        int i4 = i3 + 1;
        if (i4 >= f93995a) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        m88678l(objMo88691n, reader, i4);
        if (iMakeTag != reader.getTag()) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        mo88681c(obj, tagFieldNumber, mo88695r(objMo88691n));
        return true;
    }

    /* JADX INFO: renamed from: n */
    abstract Object mo88691n();

    /* JADX INFO: renamed from: o */
    abstract void mo88692o(Object obj, Object obj2);

    /* JADX INFO: renamed from: p */
    abstract void mo88693p(Object obj, Object obj2);

    /* JADX INFO: renamed from: q */
    abstract boolean mo88694q(Reader reader);

    /* JADX INFO: renamed from: r */
    abstract Object mo88695r(Object obj);

    /* JADX INFO: renamed from: s */
    abstract void mo88696s(Object obj, Writer writer);

    /* JADX INFO: renamed from: t */
    abstract void mo88697t(Object obj, Writer writer);
}
