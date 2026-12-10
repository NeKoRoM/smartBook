package com.yandex.div.core.downloader;

import android.net.Uri;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.DivViewFacade;
import com.yandex.div.core.images.LoadReference;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.internal.Assert;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAction;
import com.yandex.div2.DivDownloadCallbacks;
import com.yandex.div2.DivSightAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/yandex/div/core/downloader/DivDownloadActionHandler;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "Lcom/yandex/div/core/DivViewFacade;", "divViewFacade", "", "a", "(Landroid/net/Uri;Lcom/yandex/div/core/DivViewFacade;)Z", "Lcom/yandex/div2/DivAction;", "action", "Lcom/yandex/div/core/view2/Div2View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "c", "(Lcom/yandex/div2/DivAction;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "Lcom/yandex/div2/DivSightAction;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div2/DivSightAction;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "Lcom/yandex/div2/DivDownloadCallbacks;", "downloadCallbacks", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/net/Uri;Lcom/yandex/div2/DivDownloadCallbacks;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DivDownloadActionHandler {

    /* JADX INFO: renamed from: a */
    public static final DivDownloadActionHandler f131966a = new DivDownloadActionHandler();

    private DivDownloadActionHandler() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m120307a(Uri uri, DivViewFacade divViewFacade) {
        String authority;
        Intrinsics.m151744j(divViewFacade, "divViewFacade");
        if (uri == null || (authority = uri.getAuthority()) == null || !Intrinsics.m151739e("download", authority)) {
            return false;
        }
        if (uri.getQueryParameter("url") == null) {
            Assert.m123222k("url param is required!");
            return false;
        }
        if (divViewFacade instanceof Div2View) {
            return true;
        }
        Assert.m123222k("Div2View should be used!");
        return false;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m120308b(Uri uri, final DivDownloadCallbacks downloadCallbacks, final Div2View view, final ExpressionResolver resolver) {
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter == null) {
            return false;
        }
        LoadReference loadRef = view.getDiv2Component().mo120175h().mo120311a(view, queryParameter, new DivPatchDownloadCallback() { // from class: com.yandex.div.core.downloader.DivDownloadActionHandler$handleAction$callback$1
        });
        Intrinsics.m151743i(loadRef, "loadRef");
        view.m120986C(loadRef, view);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m120309c(DivAction action, Div2View view, ExpressionResolver resolver) {
        Uri uri;
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(resolver, "resolver");
        Expression expression = action.url;
        if (expression == null || (uri = (Uri) expression.mo124184c(resolver)) == null) {
            return false;
        }
        return f131966a.m120308b(uri, action.downloadCallbacks, view, resolver);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m120310d(DivSightAction action, Div2View view, ExpressionResolver resolver) {
        Uri uri;
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(resolver, "resolver");
        Expression url = action.getUrl();
        if (url == null || (uri = (Uri) url.mo124184c(resolver)) == null) {
            return false;
        }
        return f131966a.m120308b(uri, action.getDownloadCallbacks(), view, resolver);
    }
}
