package androidx.compose.p005ui.text.input;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0012¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/ui/text/input/DeleteSurroundingTextInCodePointsCommand;", "Landroidx/compose/ui/text/input/EditCommand;", "", "lengthBeforeCursor", "lengthAfterCursor", "<init>", "(II)V", "Landroidx/compose/ui/text/input/EditingBuffer;", "buffer", "", "a", "(Landroidx/compose/ui/text/input/EditingBuffer;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "I", "getLengthBeforeCursor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getLengthAfterCursor", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DeleteSurroundingTextInCodePointsCommand implements EditCommand {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final int lengthBeforeCursor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int lengthAfterCursor;

    public DeleteSurroundingTextInCodePointsCommand(int i3, int i4) {
        this.lengthBeforeCursor = i3;
        this.lengthAfterCursor = i4;
        if (i3 < 0 || i4 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i3 + " and " + i4 + " respectively.").toString());
        }
    }

    @Override // androidx.compose.p005ui.text.input.EditCommand
    /* JADX INFO: renamed from: a */
    public void mo7758a(EditingBuffer buffer) {
        int i3 = this.lengthBeforeCursor;
        int selectionStart = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = selectionStart + 1;
            if (buffer.getSelectionStart() <= i5) {
                selectionStart = buffer.getSelectionStart();
                break;
            }
            selectionStart = EditCommandKt.m22958b(buffer.m22970c((buffer.getSelectionStart() - i5) + (-1)), buffer.m22970c(buffer.getSelectionStart() - i5)) ? selectionStart + 2 : i5;
        }
        int i6 = this.lengthAfterCursor;
        int iM22975h = 0;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = iM22975h + 1;
            if (buffer.getSelectionEnd() + i8 >= buffer.m22975h()) {
                iM22975h = buffer.m22975h() - buffer.getSelectionEnd();
                break;
            }
            iM22975h = EditCommandKt.m22958b(buffer.m22970c((buffer.getSelectionEnd() + i8) + (-1)), buffer.m22970c(buffer.getSelectionEnd() + i8)) ? iM22975h + 2 : i8;
        }
        buffer.m22969b(buffer.getSelectionEnd(), buffer.getSelectionEnd() + iM22975h);
        buffer.m22969b(buffer.getSelectionStart() - selectionStart, buffer.getSelectionStart());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteSurroundingTextInCodePointsCommand)) {
            return false;
        }
        DeleteSurroundingTextInCodePointsCommand deleteSurroundingTextInCodePointsCommand = (DeleteSurroundingTextInCodePointsCommand) other;
        return this.lengthBeforeCursor == deleteSurroundingTextInCodePointsCommand.lengthBeforeCursor && this.lengthAfterCursor == deleteSurroundingTextInCodePointsCommand.lengthAfterCursor;
    }

    public int hashCode() {
        return (this.lengthBeforeCursor * 31) + this.lengthAfterCursor;
    }

    public String toString() {
        return "DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=" + this.lengthBeforeCursor + ", lengthAfterCursor=" + this.lengthAfterCursor + ')';
    }
}
