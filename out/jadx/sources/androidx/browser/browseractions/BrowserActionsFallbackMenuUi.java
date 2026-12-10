package androidx.browser.browseractions;

import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.browser.R;
import androidx.core.widget.TextViewCompat;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
class BrowserActionsFallbackMenuUi implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b */
    final Context f3664b;

    /* JADX INFO: renamed from: c */
    final Uri f3665c;

    /* JADX INFO: renamed from: d */
    private final List f3666d;

    /* JADX INFO: renamed from: f */
    BrowserActionsFallMenuUiListener f3667f;

    /* JADX INFO: renamed from: g */
    private BrowserActionsFallbackMenuDialog f3668g;

    /* JADX INFO: renamed from: androidx.browser.browseractions.BrowserActionsFallbackMenuUi$1 */
    /* JADX INFO: loaded from: classes9.dex */
    class RunnableC04821 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BrowserActionsFallbackMenuUi f3669b;

        @Override // java.lang.Runnable
        public void run() {
            ((ClipboardManager) this.f3669b.f3664b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("url", this.f3669b.f3665c.toString()));
            Toast.makeText(this.f3669b.f3664b, this.f3669b.f3664b.getString(R.string.f3646a), 0).show();
        }
    }

    /* JADX INFO: renamed from: androidx.browser.browseractions.BrowserActionsFallbackMenuUi$2 */
    class DialogInterfaceOnShowListenerC04832 implements DialogInterface.OnShowListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f3670a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BrowserActionsFallbackMenuUi f3671b;

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            BrowserActionsFallMenuUiListener browserActionsFallMenuUiListener = this.f3671b.f3667f;
            if (browserActionsFallMenuUiListener == null) {
                Log.e("BrowserActionskMenuUi", "Cannot trigger menu item listener, it is null");
            } else {
                browserActionsFallMenuUiListener.m1983a(this.f3670a);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.browser.browseractions.BrowserActionsFallbackMenuUi$3 */
    /* JADX INFO: loaded from: classes13.dex */
    class ViewOnClickListenerC04843 implements View.OnClickListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ TextView f3672b;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TextViewCompat.m28756d(this.f3672b) == Integer.MAX_VALUE) {
                this.f3672b.setMaxLines(1);
                this.f3672b.setEllipsize(TextUtils.TruncateAt.END);
            } else {
                this.f3672b.setMaxLines(Integer.MAX_VALUE);
                this.f3672b.setEllipsize(null);
            }
        }
    }

    @RestrictTo
    @VisibleForTesting
    interface BrowserActionsFallMenuUiListener {
        /* JADX INFO: renamed from: a */
        void m1983a(View view);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i3, long j3) {
        BrowserActionItem browserActionItem = (BrowserActionItem) this.f3666d.get(i3);
        if (browserActionItem.m1976a() != null) {
            try {
                browserActionItem.m1976a().send();
            } catch (PendingIntent.CanceledException e3) {
                Log.e("BrowserActionskMenuUi", "Failed to send custom item action", e3);
            }
        } else if (browserActionItem.m1979d() != null) {
            browserActionItem.m1979d().run();
        }
        BrowserActionsFallbackMenuDialog browserActionsFallbackMenuDialog = this.f3668g;
        if (browserActionsFallbackMenuDialog == null) {
            Log.e("BrowserActionskMenuUi", "Cannot dismiss dialog, it has already been dismissed.");
        } else {
            browserActionsFallbackMenuDialog.dismiss();
        }
    }
}
