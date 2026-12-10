package com.mbridge.msdk.mbsignalcommon.webEnvCheck;

import android.content.Context;
import com.json.C13832nb;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.p229c.p231b.C16175b;

/* JADX INFO: loaded from: classes14.dex */
public class WebEnvCheckEntry {
    public void check(Context context) {
        new WindVaneWebView(context).loadDataWithBaseURL(null, "<html><script>" + C16175b.m111411a().m111418b() + "</script></html>", "text/html", C13832nb.f102272N, null);
    }
}
