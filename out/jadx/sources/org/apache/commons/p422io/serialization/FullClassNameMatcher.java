package org.apache.commons.p422io.serialization;

import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
final class FullClassNameMatcher implements ClassNameMatcher {

    /* JADX INFO: renamed from: a */
    private final Set f185265a;

    @Override // org.apache.commons.p422io.serialization.ClassNameMatcher
    /* JADX INFO: renamed from: a */
    public boolean mo162990a(String str) {
        return this.f185265a.contains(str);
    }
}
