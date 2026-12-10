package com.google.android.exoplayer2.metadata.scte35;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class SpliceInfoDecoder extends SimpleMetadataDecoder {

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f76655a = new ParsableByteArray();

    /* JADX INFO: renamed from: b */
    private final ParsableBitArray f76656b = new ParsableBitArray();

    /* JADX INFO: renamed from: c */
    private TimestampAdjuster f76657c;

    @Override // com.google.android.exoplayer2.metadata.SimpleMetadataDecoder
    /* JADX INFO: renamed from: b */
    protected Metadata mo70284b(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        Metadata.Entry spliceNullCommand;
        TimestampAdjuster timestampAdjuster = this.f76657c;
        if (timestampAdjuster == null || metadataInputBuffer.f76546l != timestampAdjuster.m73944e()) {
            TimestampAdjuster timestampAdjuster2 = new TimestampAdjuster(metadataInputBuffer.f75034h);
            this.f76657c = timestampAdjuster2;
            timestampAdjuster2.m73940a(metadataInputBuffer.f75034h - metadataInputBuffer.f76546l);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f76655a.m73851S(bArrArray, iLimit);
        this.f76656b.m73824o(bArrArray, iLimit);
        this.f76656b.m73827r(39);
        long jM73817h = (((long) this.f76656b.m73817h(1)) << 32) | ((long) this.f76656b.m73817h(32));
        this.f76656b.m73827r(20);
        int iM73817h = this.f76656b.m73817h(12);
        int iM73817h2 = this.f76656b.m73817h(8);
        this.f76655a.m73854V(14);
        if (iM73817h2 == 0) {
            spliceNullCommand = new SpliceNullCommand();
        } else if (iM73817h2 == 255) {
            spliceNullCommand = PrivateCommand.m70373a(this.f76655a, iM73817h, jM73817h);
        } else if (iM73817h2 == 4) {
            spliceNullCommand = SpliceScheduleCommand.m70383a(this.f76655a);
        } else if (iM73817h2 != 5) {
            spliceNullCommand = iM73817h2 != 6 ? null : TimeSignalCommand.m70396a(this.f76655a, jM73817h, this.f76657c);
        } else {
            spliceNullCommand = SpliceInsertCommand.m70376a(this.f76655a, jM73817h, this.f76657c);
        }
        return spliceNullCommand == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(spliceNullCommand);
    }
}
