package androidx.compose.foundation.text;

import androidx.compose.p005ui.text.input.OffsetMapping;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/foundation/text/ValidatingOffsetMapping;", "Landroidx/compose/ui/text/input/OffsetMapping;", "delegate", "", "originalLength", "transformedLength", "<init>", "(Landroidx/compose/ui/text/input/OffsetMapping;II)V", "offset", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", "a", "Landroidx/compose/ui/text/input/OffsetMapping;", "c", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class ValidatingOffsetMapping implements OffsetMapping {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final OffsetMapping delegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int originalLength;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int transformedLength;

    public ValidatingOffsetMapping(OffsetMapping offsetMapping, int i3, int i4) {
        this.delegate = offsetMapping;
        this.originalLength = i3;
        this.transformedLength = i4;
    }

    @Override // androidx.compose.p005ui.text.input.OffsetMapping
    /* JADX INFO: renamed from: a */
    public int mo7406a(int offset) {
        int iMo7406a = this.delegate.mo7406a(offset);
        if (offset >= 0 && offset <= this.transformedLength) {
            ValidatingOffsetMappingKt.m7415h(iMo7406a, this.originalLength, offset);
        }
        return iMo7406a;
    }

    @Override // androidx.compose.p005ui.text.input.OffsetMapping
    /* JADX INFO: renamed from: b */
    public int mo7407b(int offset) {
        int iMo7407b = this.delegate.mo7407b(offset);
        if (offset >= 0 && offset <= this.originalLength) {
            ValidatingOffsetMappingKt.m7414g(iMo7407b, this.transformedLength, offset);
        }
        return iMo7407b;
    }
}
