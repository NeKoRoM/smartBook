package sberid.sdk.auth.view.activity;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import android.widget.Toast;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import sberid.sdk.auth.R;
import sberid.sdk.auth.utils.SberIDBrowserUtilsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Landroid/net/Uri;", "uri", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/net/Uri;)V"}, m150672k = 3, m150673mv = {1, 4, 0})
final class WebViewActivity$onCreate$2$4 extends Lambda implements Function1<Uri, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ WebView f194691g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebViewActivity$onCreate$2$4(WebView webView) {
        super(1);
        this.f194691g = webView;
    }

    /* JADX INFO: renamed from: b */
    public final void m167457b(final Uri uri) {
        Intrinsics.m151744j(uri, "uri");
        Context context = this.f194691g.getContext();
        Intrinsics.m151743i(context, "context");
        if (SberIDBrowserUtilsKt.m167419e(context, uri)) {
            return;
        }
        String string = uri.toString();
        Intrinsics.m151743i(string, "uri.toString()");
        if (StringsKt.m158007W(string, ".pdf", false, 2, null)) {
            this.f194691g.post(new Runnable() { // from class: sberid.sdk.auth.view.activity.WebViewActivity$onCreate$2$4$$special$$inlined$run$lambda$1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f194692b.f194691g.loadUrl("https://docs.google.com/gview?embedded=true&url=" + uri);
                }
            });
        } else {
            Toast.makeText(this.f194691g.getContext(), this.f194691g.getContext().getText(R.string.f194414a), 0).show();
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m167457b((Uri) obj);
        return Unit.f175455a;
    }
}
