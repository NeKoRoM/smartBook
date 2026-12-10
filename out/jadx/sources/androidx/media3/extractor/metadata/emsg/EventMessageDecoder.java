package androidx.media3.extractor.metadata.emsg;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.SimpleMetadataDecoder;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class EventMessageDecoder extends SimpleMetadataDecoder {
    @Override // androidx.media3.extractor.metadata.SimpleMetadataDecoder
    /* JADX INFO: renamed from: b */
    protected Metadata mo37467b(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        return new Metadata(m37473c(new ParsableByteArray(byteBuffer.array(), byteBuffer.limit())));
    }

    /* JADX INFO: renamed from: c */
    public EventMessage m37473c(ParsableByteArray parsableByteArray) {
        return new EventMessage((String) Assertions.m32644e(parsableByteArray.m32833B()), (String) Assertions.m32644e(parsableByteArray.m32833B()), parsableByteArray.m32832A(), parsableByteArray.m32832A(), Arrays.copyOfRange(parsableByteArray.m32857e(), parsableByteArray.m32858f(), parsableByteArray.m32859g()));
    }
}
