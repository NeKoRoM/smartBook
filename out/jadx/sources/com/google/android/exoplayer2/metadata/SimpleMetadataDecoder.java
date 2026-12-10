package com.google.android.exoplayer2.metadata;

import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class SimpleMetadataDecoder implements MetadataDecoder {
    @Override // com.google.android.exoplayer2.metadata.MetadataDecoder
    /* JADX INFO: renamed from: a */
    public final Metadata mo70275a(MetadataInputBuffer metadataInputBuffer) {
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.m73586e(metadataInputBuffer.f75032f);
        Assertions.m73582a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (metadataInputBuffer.m69047g()) {
            return null;
        }
        return mo70284b(metadataInputBuffer, byteBuffer);
    }

    /* JADX INFO: renamed from: b */
    protected abstract Metadata mo70284b(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer);
}
