package com.bytedance.adsdk.p085Sg.AlY;

import com.bytedance.component.sdk.annotation.RestrictTo;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.AlY.Sg */
/* JADX INFO: loaded from: classes13.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class C5669Sg implements InterfaceC5671vc {
    @Override // com.bytedance.adsdk.p085Sg.AlY.InterfaceC5671vc
    public AlY YFl(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        httpURLConnection.setRequestMethod(C13293am.f99294a);
        httpURLConnection.connect();
        return new YFl(httpURLConnection);
    }
}
