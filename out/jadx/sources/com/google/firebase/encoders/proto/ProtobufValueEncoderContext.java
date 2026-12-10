package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ValueEncoderContext;

/* JADX INFO: loaded from: classes7.dex */
class ProtobufValueEncoderContext implements ValueEncoderContext {

    /* JADX INFO: renamed from: a */
    private boolean f90965a = false;

    /* JADX INFO: renamed from: b */
    private boolean f90966b = false;

    /* JADX INFO: renamed from: c */
    private FieldDescriptor f90967c;

    /* JADX INFO: renamed from: d */
    private final ProtobufDataEncoderContext f90968d;

    ProtobufValueEncoderContext(ProtobufDataEncoderContext protobufDataEncoderContext) {
        this.f90968d = protobufDataEncoderContext;
    }

    /* JADX INFO: renamed from: a */
    private void m85026a() {
        if (this.f90965a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f90965a = true;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public ValueEncoderContext add(String str) {
        m85026a();
        this.f90968d.m85010d(this.f90967c, str, this.f90966b);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public ValueEncoderContext add(boolean z2) {
        m85026a();
        this.f90968d.m85016j(this.f90967c, z2, this.f90966b);
        return this;
    }

    /* JADX INFO: renamed from: b */
    void m85027b(FieldDescriptor fieldDescriptor, boolean z2) {
        this.f90965a = false;
        this.f90967c = fieldDescriptor;
        this.f90966b = z2;
    }
}
