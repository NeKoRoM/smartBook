package androidx.media3.extractor.metadata;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class SimpleMetadataDecoder implements MetadataDecoder {
    @Override // androidx.media3.extractor.metadata.MetadataDecoder
    /* JADX INFO: renamed from: a */
    public final Metadata mo37466a(MetadataInputBuffer metadataInputBuffer) {
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.m32644e(metadataInputBuffer.f40325f);
        Assertions.m32640a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return mo37467b(metadataInputBuffer, byteBuffer);
    }

    /* JADX INFO: renamed from: b */
    protected abstract Metadata mo37467b(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer);
}
