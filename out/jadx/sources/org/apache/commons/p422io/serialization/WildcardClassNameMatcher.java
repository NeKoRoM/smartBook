package org.apache.commons.p422io.serialization;

import org.apache.commons.p422io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
final class WildcardClassNameMatcher implements ClassNameMatcher {

    /* JADX INFO: renamed from: a */
    private final String f185269a;

    @Override // org.apache.commons.p422io.serialization.ClassNameMatcher
    /* JADX INFO: renamed from: a */
    public boolean mo162990a(String str) {
        return FilenameUtils.m162230h(str, this.f185269a);
    }
}
