package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
abstract class UnknownFieldSchema<T, B> {
    UnknownFieldSchema() {
    }

    abstract void addFixed32(B b3, int i3, int i4);

    abstract void addFixed64(B b3, int i3, long j3);

    abstract void addGroup(B b3, int i3, T t2);

    abstract void addLengthDelimited(B b3, int i3, ByteString byteString);

    abstract void addVarint(B b3, int i3, long j3);

    abstract B getBuilderFromMessage(Object obj);

    abstract T getFromMessage(Object obj);

    abstract int getSerializedSize(T t2);

    abstract int getSerializedSizeAsMessageSet(T t2);

    abstract void makeImmutable(Object obj);

    abstract T merge(T t2, T t3);

    final void mergeFrom(B b3, Reader reader) throws IOException {
        while (reader.getFieldNumber() != Integer.MAX_VALUE && mergeOneFieldFrom(b3, reader)) {
        }
    }

    final boolean mergeOneFieldFrom(B b3, Reader reader) throws IOException {
        int tag = reader.getTag();
        int tagFieldNumber = WireFormat.getTagFieldNumber(tag);
        int tagWireType = WireFormat.getTagWireType(tag);
        if (tagWireType == 0) {
            addVarint(b3, tagFieldNumber, reader.readInt64());
            return true;
        }
        if (tagWireType == 1) {
            addFixed64(b3, tagFieldNumber, reader.readFixed64());
            return true;
        }
        if (tagWireType == 2) {
            addLengthDelimited(b3, tagFieldNumber, reader.readBytes());
            return true;
        }
        if (tagWireType != 3) {
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            addFixed32(b3, tagFieldNumber, reader.readFixed32());
            return true;
        }
        B bNewBuilder = newBuilder();
        int iMakeTag = WireFormat.makeTag(tagFieldNumber, 4);
        mergeFrom(bNewBuilder, reader);
        if (iMakeTag != reader.getTag()) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        addGroup(b3, tagFieldNumber, toImmutable(bNewBuilder));
        return true;
    }

    abstract B newBuilder();

    abstract void setBuilderToMessage(Object obj, B b3);

    abstract void setToMessage(Object obj, T t2);

    abstract boolean shouldDiscardUnknownFields(Reader reader);

    abstract T toImmutable(B b3);

    abstract void writeAsMessageSetTo(T t2, Writer writer) throws IOException;

    abstract void writeTo(T t2, Writer writer) throws IOException;
}
