package androidx.media3.extractor.metadata.scte35;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.SimpleMetadataDecoder;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class SpliceInfoDecoder extends SimpleMetadataDecoder {

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f44371a = new ParsableByteArray();

    /* JADX INFO: renamed from: b */
    private final ParsableBitArray f44372b = new ParsableBitArray();

    /* JADX INFO: renamed from: c */
    private TimestampAdjuster f44373c;

    @Override // androidx.media3.extractor.metadata.SimpleMetadataDecoder
    /* JADX INFO: renamed from: b */
    protected Metadata mo37467b(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        Metadata.Entry spliceNullCommand;
        TimestampAdjuster timestampAdjuster = this.f44373c;
        if (timestampAdjuster == null || metadataInputBuffer.f44277l != timestampAdjuster.m32910f()) {
            TimestampAdjuster timestampAdjuster2 = new TimestampAdjuster(metadataInputBuffer.f40327h);
            this.f44373c = timestampAdjuster2;
            timestampAdjuster2.m32905a(metadataInputBuffer.f40327h - metadataInputBuffer.f44277l);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f44371a.m32850S(bArrArray, iLimit);
        this.f44372b.m32823o(bArrArray, iLimit);
        this.f44372b.m32826r(39);
        long jM32816h = (((long) this.f44372b.m32816h(1)) << 32) | ((long) this.f44372b.m32816h(32));
        this.f44372b.m32826r(20);
        int iM32816h = this.f44372b.m32816h(12);
        int iM32816h2 = this.f44372b.m32816h(8);
        this.f44371a.m32853V(14);
        if (iM32816h2 == 0) {
            spliceNullCommand = new SpliceNullCommand();
        } else if (iM32816h2 == 255) {
            spliceNullCommand = PrivateCommand.m37551a(this.f44371a, iM32816h, jM32816h);
        } else if (iM32816h2 == 4) {
            spliceNullCommand = SpliceScheduleCommand.m37561a(this.f44371a);
        } else if (iM32816h2 != 5) {
            spliceNullCommand = iM32816h2 != 6 ? null : TimeSignalCommand.m37574a(this.f44371a, jM32816h, this.f44373c);
        } else {
            spliceNullCommand = SpliceInsertCommand.m37554a(this.f44371a, jM32816h, this.f44373c);
        }
        return spliceNullCommand == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(spliceNullCommand);
    }
}
