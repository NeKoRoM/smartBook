package org.apache.commons.p422io.serialization;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes14.dex */
final class RegexpClassNameMatcher implements ClassNameMatcher {

    /* JADX INFO: renamed from: a */
    private final Pattern f185266a;

    @Override // org.apache.commons.p422io.serialization.ClassNameMatcher
    /* JADX INFO: renamed from: a */
    public boolean mo162990a(String str) {
        return this.f185266a.matcher(str).matches();
    }
}
