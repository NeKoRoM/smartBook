package com.p346my.target;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.my.target.m6 */
/* JADX INFO: loaded from: classes4.dex */
public class C17911m6 extends AbstractC17715b {

    @NonNull
    private final String source;

    private C17911m6(@NonNull String str) {
        this.source = str;
    }

    public static C17911m6 newContent(@NonNull C17843i6 c17843i6, @NonNull String str) {
        C17911m6 c17911m6 = new C17911m6(str);
        c17911m6.f127871id = c17843i6.f127871id;
        c17911m6.trackingLink = c17843i6.trackingLink;
        c17911m6.deeplink = c17843i6.deeplink;
        c17911m6.urlscheme = c17843i6.urlscheme;
        c17911m6.bundleId = c17843i6.bundleId;
        c17911m6.navigationType = c17843i6.navigationType;
        c17911m6.directLink = c17843i6.directLink;
        c17911m6.openInBrowser = c17843i6.openInBrowser;
        return c17911m6;
    }

    @NonNull
    public String getSource() {
        return this.source;
    }
}
