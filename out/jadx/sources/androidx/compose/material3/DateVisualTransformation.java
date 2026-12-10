package androidx.compose.material3;

import androidx.compose.material3.internal.DateInputFormat;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.input.OffsetMapping;
import androidx.compose.p005ui.text.input.TransformedText;
import androidx.compose.p005ui.text.input.VisualTransformation;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\b\u0005*\u0001\u0015\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/material3/DateVisualTransformation;", "Landroidx/compose/ui/text/input/VisualTransformation;", "Landroidx/compose/material3/internal/DateInputFormat;", "dateInputFormat", "<init>", "(Landroidx/compose/material3/internal/DateInputFormat;)V", "Landroidx/compose/ui/text/AnnotatedString;", "text", "Landroidx/compose/ui/text/input/TransformedText;", "a", "(Landroidx/compose/ui/text/AnnotatedString;)Landroidx/compose/ui/text/input/TransformedText;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/material3/internal/DateInputFormat;", "", "c", "I", "firstDelimiterOffset", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "secondDelimiterOffset", "e", "dateFormatLength", "androidx/compose/material3/DateVisualTransformation$dateOffsetTranslator$1", "f", "Landroidx/compose/material3/DateVisualTransformation$dateOffsetTranslator$1;", "dateOffsetTranslator", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class DateVisualTransformation implements VisualTransformation {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DateInputFormat dateInputFormat;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int firstDelimiterOffset;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int secondDelimiterOffset;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int dateFormatLength;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final DateVisualTransformation$dateOffsetTranslator$1 dateOffsetTranslator = new OffsetMapping() { // from class: androidx.compose.material3.DateVisualTransformation$dateOffsetTranslator$1
        @Override // androidx.compose.p005ui.text.input.OffsetMapping
        /* JADX INFO: renamed from: a */
        public int mo7406a(int offset) {
            if (offset <= this.f17743b.firstDelimiterOffset - 1) {
                return offset;
            }
            if (offset <= this.f17743b.secondDelimiterOffset - 1) {
                return offset - 1;
            }
            return offset <= this.f17743b.dateFormatLength + 1 ? offset - 2 : this.f17743b.dateFormatLength;
        }

        @Override // androidx.compose.p005ui.text.input.OffsetMapping
        /* JADX INFO: renamed from: b */
        public int mo7407b(int offset) {
            if (offset < this.f17743b.firstDelimiterOffset) {
                return offset;
            }
            if (offset < this.f17743b.secondDelimiterOffset) {
                return offset + 1;
            }
            if (offset > this.f17743b.dateFormatLength) {
                offset = this.f17743b.dateFormatLength;
            }
            return offset + 2;
        }
    };

    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.material3.DateVisualTransformation$dateOffsetTranslator$1] */
    public DateVisualTransformation(DateInputFormat dateInputFormat) {
        this.dateInputFormat = dateInputFormat;
        this.firstDelimiterOffset = StringsKt.m158033j0(dateInputFormat.getPatternWithDelimiters(), dateInputFormat.getDelimiter(), 0, false, 6, null);
        this.secondDelimiterOffset = StringsKt.m158049r0(dateInputFormat.getPatternWithDelimiters(), dateInputFormat.getDelimiter(), 0, false, 6, null);
        this.dateFormatLength = dateInputFormat.getPatternWithoutDelimiters().length();
    }

    @Override // androidx.compose.p005ui.text.input.VisualTransformation
    /* JADX INFO: renamed from: a */
    public TransformedText mo11610a(AnnotatedString text) {
        int i3 = 0;
        String strW0 = text.getText().length() > this.dateFormatLength ? StringsKt.m158008W0(text.getText(), RangesKt.m151920u(0, this.dateFormatLength)) : text.getText();
        String str = "";
        int i4 = 0;
        while (i3 < strW0.length()) {
            int i5 = i4 + 1;
            String str2 = str + strW0.charAt(i3);
            if (i5 == this.firstDelimiterOffset || i4 + 2 == this.secondDelimiterOffset) {
                str = str2 + this.dateInputFormat.getDelimiter();
            } else {
                str = str2;
            }
            i3++;
            i4 = i5;
        }
        return new TransformedText(new AnnotatedString(str, null, null, 6, null), this.dateOffsetTranslator);
    }
}
