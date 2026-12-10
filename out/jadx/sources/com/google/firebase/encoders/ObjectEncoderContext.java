package com.google.firebase.encoders;

/* JADX INFO: loaded from: classes11.dex */
public interface ObjectEncoderContext {
    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, double d3);

    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, int i3);

    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, long j3);

    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, Object obj);

    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, boolean z2);
}
