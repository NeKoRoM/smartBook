package com.kursx.smartbook.reader.pager;

import android.content.Context;
import android.widget.EditText;
import android.widget.TextView;
import com.json.C14170v8;
import com.kursx.smartbook.reader.pager.ReaderPages;
import com.kursx.smartbook.shared.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0017\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\fR\u0016\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\"\u0010\u001f\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u0018\u0010\u001e¨\u0006 "}, m150671d2 = {"Lcom/kursx/smartbook/reader/pager/ReaderPages;", "", "Landroid/widget/TextView;", "page", "Landroid/widget/EditText;", "pageEdit", "<init>", "(Landroid/widget/TextView;Landroid/widget/EditText;)V", "", C14170v8.h.f104147L, "", "c", "(I)V", "f", "()V", "a", "Landroid/widget/TextView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/widget/EditText;", "I", "getSize", "()I", "e", "size", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "currentPosition", "", "Z", "getPageSelectionMode", "()Z", "(Z)V", "pageSelectionMode", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ReaderPages {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TextView page;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final EditText pageEdit;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int currentPosition;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean pageSelectionMode;

    public ReaderPages(TextView textView, EditText editText) {
        this.page = textView;
        this.pageEdit = editText;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m105632g(ReaderPages readerPages) {
        readerPages.pageEdit.setSelection(String.valueOf(readerPages.currentPosition + 1).length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m105633h(ReaderPages readerPages) {
        TextView textView = readerPages.page;
        textView.setText(textView.getContext().getString(R.string.f117815n0, String.valueOf(readerPages.currentPosition + 1), String.valueOf(readerPages.size)));
    }

    /* JADX INFO: renamed from: c */
    public final void m105634c(int position) {
        if (position == this.currentPosition) {
            return;
        }
        int i3 = this.size;
        if (position == i3) {
            position = i3 - 1;
        }
        this.currentPosition = position;
        m105637f();
    }

    /* JADX INFO: renamed from: d */
    public final void m105635d(boolean z2) {
        this.pageSelectionMode = z2;
    }

    /* JADX INFO: renamed from: e */
    public final void m105636e(int i3) {
        this.size = i3;
    }

    /* JADX INFO: renamed from: f */
    public final void m105637f() {
        Context context;
        if (!this.pageSelectionMode) {
            TextView textView = this.page;
            if (textView != null) {
                textView.post(new Runnable() { // from class: p0.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        ReaderPages.m105633h(this.f187582b);
                    }
                });
                return;
            }
            return;
        }
        EditText editText = this.pageEdit;
        if (editText != null) {
            editText.setText(String.valueOf(this.currentPosition + 1));
        }
        EditText editText2 = this.pageEdit;
        if (editText2 != null) {
            editText2.post(new Runnable() { // from class: p0.a
                @Override // java.lang.Runnable
                public final void run() {
                    ReaderPages.m105632g(this.f187581b);
                }
            });
        }
        TextView textView2 = this.page;
        if (textView2 != null) {
            textView2.setText((textView2 == null || (context = textView2.getContext()) == null) ? null : context.getString(R.string.f117815n0, "", String.valueOf(this.size)));
        }
    }
}
