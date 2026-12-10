package com.google.android.exoplayer2.metadata.emsg;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class EventMessageDecoder extends SimpleMetadataDecoder {
    @Override // com.google.android.exoplayer2.metadata.SimpleMetadataDecoder
    /* JADX INFO: renamed from: b */
    protected Metadata mo70284b(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        return new Metadata(m70293c(new ParsableByteArray(byteBuffer.array(), byteBuffer.limit())));
    }

    /* JADX INFO: renamed from: c */
    public EventMessage m70293c(ParsableByteArray parsableByteArray) {
        return new EventMessage((String) Assertions.m73586e(parsableByteArray.m73834B()), (String) Assertions.m73586e(parsableByteArray.m73834B()), parsableByteArray.m73833A(), parsableByteArray.m73833A(), Arrays.copyOfRange(parsableByteArray.m73858e(), parsableByteArray.m73859f(), parsableByteArray.m73860g()));
    }
}
