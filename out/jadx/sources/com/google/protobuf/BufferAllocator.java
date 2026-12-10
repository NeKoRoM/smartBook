package com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
@CheckReturnValue
abstract class BufferAllocator {

    /* JADX INFO: renamed from: a */
    private static final BufferAllocator f93692a = new BufferAllocator() { // from class: com.google.protobuf.BufferAllocator.1
        @Override // com.google.protobuf.BufferAllocator
        /* JADX INFO: renamed from: a */
        public AllocatedBuffer mo88208a(int i3) {
            return AllocatedBuffer.m87981i(ByteBuffer.allocateDirect(i3));
        }

        @Override // com.google.protobuf.BufferAllocator
        /* JADX INFO: renamed from: b */
        public AllocatedBuffer mo88209b(int i3) {
            return AllocatedBuffer.m87982j(new byte[i3]);
        }
    };

    BufferAllocator() {
    }

    /* JADX INFO: renamed from: a */
    public abstract AllocatedBuffer mo88208a(int i3);

    /* JADX INFO: renamed from: b */
    public abstract AllocatedBuffer mo88209b(int i3);
}
