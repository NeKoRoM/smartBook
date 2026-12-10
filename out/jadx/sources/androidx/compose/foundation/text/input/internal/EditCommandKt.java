package androidx.compose.foundation.text.input.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\n\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\u0007\u001a#\u0010\u000f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000f\u0010\u000b\u001a#\u0010\u0010\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\u000b\u001a\u0013\u0010\u0011\u001a\u00020\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u00020\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/EditingBuffer;", "", "text", "", "newCursorPosition", "", "a", "(Landroidx/compose/foundation/text/input/internal/EditingBuffer;Ljava/lang/String;I)V", "start", TtmlNode.END, "g", "(Landroidx/compose/foundation/text/input/internal/EditingBuffer;II)V", "h", "lengthBeforeCursor", "lengthAfterCursor", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "(Landroidx/compose/foundation/text/input/internal/EditingBuffer;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "high", "low", "", "f", "(CC)Z", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class EditCommandKt {
    /* JADX INFO: renamed from: a */
    public static final void m7643a(EditingBuffer editingBuffer, String str, int i3) {
        if (editingBuffer.m7668p()) {
            editingBuffer.m7669q(editingBuffer.getCompositionStart(), editingBuffer.getCompositionEnd(), str);
        } else {
            editingBuffer.m7669q(editingBuffer.getSelectionStart(), editingBuffer.getSelectionEnd(), str);
        }
        int iM7662j = editingBuffer.m7662j();
        editingBuffer.m7671s(RangesKt.m151912m(i3 > 0 ? (iM7662j + i3) - 1 : (iM7662j + i3) - str.length(), 0, editingBuffer.m7664l()));
    }

    /* JADX INFO: renamed from: b */
    public static final void m7644b(EditingBuffer editingBuffer) {
        editingBuffer.m7669q(0, editingBuffer.m7664l(), "");
    }

    /* JADX INFO: renamed from: c */
    public static final void m7645c(EditingBuffer editingBuffer, int i3, int i4) {
        if (i3 < 0 || i4 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i3 + " and " + i4 + " respectively.").toString());
        }
        int selectionEnd = editingBuffer.getSelectionEnd();
        int iM7664l = selectionEnd + i4;
        if (((i4 ^ iM7664l) & (selectionEnd ^ iM7664l)) < 0) {
            iM7664l = editingBuffer.m7664l();
        }
        editingBuffer.m7656d(editingBuffer.getSelectionEnd(), Math.min(iM7664l, editingBuffer.m7664l()));
        int selectionStart = editingBuffer.getSelectionStart();
        int i5 = selectionStart - i3;
        if (((i3 ^ selectionStart) & (selectionStart ^ i5)) < 0) {
            i5 = 0;
        }
        editingBuffer.m7656d(Math.max(0, i5), editingBuffer.getSelectionStart());
    }

    /* JADX INFO: renamed from: d */
    public static final void m7646d(EditingBuffer editingBuffer, int i3, int i4) {
        if (i3 < 0 || i4 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i3 + " and " + i4 + " respectively.").toString());
        }
        int selectionStart = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = selectionStart + 1;
            if (editingBuffer.getSelectionStart() <= i6) {
                selectionStart = editingBuffer.getSelectionStart();
                break;
            }
            selectionStart = m7648f(editingBuffer.m7657e((editingBuffer.getSelectionStart() - i6) + (-1)), editingBuffer.m7657e(editingBuffer.getSelectionStart() - i6)) ? selectionStart + 2 : i6;
        }
        int iM7664l = 0;
        for (int i7 = 0; i7 < i4; i7++) {
            int i8 = iM7664l + 1;
            if (editingBuffer.getSelectionEnd() + i8 >= editingBuffer.m7664l()) {
                iM7664l = editingBuffer.m7664l() - editingBuffer.getSelectionEnd();
                break;
            }
            iM7664l = m7648f(editingBuffer.m7657e((editingBuffer.getSelectionEnd() + i8) + (-1)), editingBuffer.m7657e(editingBuffer.getSelectionEnd() + i8)) ? iM7664l + 2 : i8;
        }
        editingBuffer.m7656d(editingBuffer.getSelectionEnd(), editingBuffer.getSelectionEnd() + iM7664l);
        editingBuffer.m7656d(editingBuffer.getSelectionStart() - selectionStart, editingBuffer.getSelectionStart());
    }

    /* JADX INFO: renamed from: e */
    public static final void m7647e(EditingBuffer editingBuffer) {
        editingBuffer.m7655c();
    }

    /* JADX INFO: renamed from: f */
    private static final boolean m7648f(char c3, char c4) {
        return Character.isHighSurrogate(c3) && Character.isLowSurrogate(c4);
    }

    /* JADX INFO: renamed from: g */
    public static final void m7649g(EditingBuffer editingBuffer, int i3, int i4) {
        if (editingBuffer.m7668p()) {
            editingBuffer.m7655c();
        }
        int iM = RangesKt.m151912m(i3, 0, editingBuffer.m7664l());
        int iM2 = RangesKt.m151912m(i4, 0, editingBuffer.m7664l());
        if (iM != iM2) {
            if (iM < iM2) {
                editingBuffer.m7670r(iM, iM2);
            } else {
                editingBuffer.m7670r(iM2, iM);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m7650h(EditingBuffer editingBuffer, String str, int i3) {
        if (editingBuffer.m7668p()) {
            int compositionStart = editingBuffer.getCompositionStart();
            editingBuffer.m7669q(compositionStart, editingBuffer.getCompositionEnd(), str);
            if (str.length() > 0) {
                editingBuffer.m7670r(compositionStart, str.length() + compositionStart);
            }
        } else {
            int selectionStart = editingBuffer.getSelectionStart();
            editingBuffer.m7669q(selectionStart, editingBuffer.getSelectionEnd(), str);
            if (str.length() > 0) {
                editingBuffer.m7670r(selectionStart, str.length() + selectionStart);
            }
        }
        int iM7662j = editingBuffer.m7662j();
        editingBuffer.m7671s(RangesKt.m151912m(i3 > 0 ? (iM7662j + i3) - 1 : (iM7662j + i3) - str.length(), 0, editingBuffer.m7664l()));
    }
}
