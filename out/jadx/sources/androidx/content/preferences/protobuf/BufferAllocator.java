package androidx.content.preferences.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
abstract class BufferAllocator {

    /* JADX INFO: renamed from: a */
    private static final BufferAllocator f36621a = new BufferAllocator() { // from class: androidx.datastore.preferences.protobuf.BufferAllocator.1
        @Override // androidx.content.preferences.protobuf.BufferAllocator
        /* JADX INFO: renamed from: a */
        public AllocatedBuffer mo29334a(int i3) {
            return AllocatedBuffer.m29133i(ByteBuffer.allocateDirect(i3));
        }

        @Override // androidx.content.preferences.protobuf.BufferAllocator
        /* JADX INFO: renamed from: b */
        public AllocatedBuffer mo29335b(int i3) {
            return AllocatedBuffer.m29134j(new byte[i3]);
        }
    };

    BufferAllocator() {
    }

    /* JADX INFO: renamed from: a */
    public abstract AllocatedBuffer mo29334a(int i3);

    /* JADX INFO: renamed from: b */
    public abstract AllocatedBuffer mo29335b(int i3);
}
