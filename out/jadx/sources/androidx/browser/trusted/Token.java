package androidx.browser.trusted;

import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
public final class Token {

    /* JADX INFO: renamed from: a */
    private final TokenContents f3798a;

    /* JADX INFO: renamed from: a */
    public boolean m2084a(String str, PackageManager packageManager) {
        return PackageIdentityUtils.m2080c(str, packageManager, this.f3798a);
    }
}
