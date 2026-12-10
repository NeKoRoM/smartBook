package com.google.thirdparty.publicsuffix;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes7.dex */
@Beta
@GwtCompatible
public enum PublicSuffixType {
    PRIVATE(':', ','),
    REGISTRY('!', '?');


    /* JADX INFO: renamed from: b */
    private final char f94077b;

    /* JADX INFO: renamed from: c */
    private final char f94078c;

    PublicSuffixType(char c3, char c4) {
        this.f94077b = c3;
        this.f94078c = c4;
    }

    /* JADX INFO: renamed from: b */
    static PublicSuffixType m88893b(char c3) {
        for (PublicSuffixType publicSuffixType : values()) {
            if (publicSuffixType.m88894c() == c3 || publicSuffixType.m88895d() == c3) {
                return publicSuffixType;
            }
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("No enum corresponding to given code: ");
        sb.append(c3);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: c */
    char m88894c() {
        return this.f94077b;
    }

    /* JADX INFO: renamed from: d */
    char m88895d() {
        return this.f94078c;
    }
}
