package com.afollestad.materialdialogs.message;

import android.text.Html;
import android.widget.TextView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.R;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\u00142\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/afollestad/materialdialogs/message/DialogMessageSettings;", "", "Lcom/afollestad/materialdialogs/MaterialDialog;", "dialog", "Landroid/widget/TextView;", "messageTextView", "<init>", "(Lcom/afollestad/materialdialogs/MaterialDialog;Landroid/widget/TextView;)V", "", "", "isHtml", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/CharSequence;Z)Ljava/lang/CharSequence;", "", "multiplier", "a", "(F)Lcom/afollestad/materialdialogs/message/DialogMessageSettings;", "", "res", "text", "", "c", "(Ljava/lang/Integer;Ljava/lang/CharSequence;)V", "Z", "didSetLineSpacing", "Lcom/afollestad/materialdialogs/MaterialDialog;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/widget/TextView;", "getMessageTextView", "()Landroid/widget/TextView;", "core"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class DialogMessageSettings {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean isHtml;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean didSetLineSpacing;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MaterialDialog dialog;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final TextView messageTextView;

    public DialogMessageSettings(MaterialDialog dialog, TextView messageTextView) {
        Intrinsics.m151745k(dialog, "dialog");
        Intrinsics.m151745k(messageTextView, "messageTextView");
        this.dialog = dialog;
        this.messageTextView = messageTextView;
    }

    /* JADX INFO: renamed from: b */
    private final CharSequence m43516b(CharSequence charSequence, boolean z2) {
        if (charSequence == null) {
            return null;
        }
        return z2 ? Html.fromHtml(charSequence.toString()) : charSequence;
    }

    /* JADX INFO: renamed from: a */
    public final DialogMessageSettings m43517a(float multiplier) {
        this.didSetLineSpacing = true;
        this.messageTextView.setLineSpacing(0.0f, multiplier);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final void m43518c(Integer res, CharSequence text) {
        if (!this.didSetLineSpacing) {
            m43517a(MDUtil.f50860a.m43552q(this.dialog.getWindowContext(), R.attr.f50565s, 1.1f));
        }
        TextView textView = this.messageTextView;
        CharSequence charSequenceM43516b = m43516b(text, this.isHtml);
        if (charSequenceM43516b == null) {
            charSequenceM43516b = MDUtil.m43538u(MDUtil.f50860a, this.dialog, res, null, this.isHtml, 4, null);
        }
        textView.setText(charSequenceM43516b);
    }
}
