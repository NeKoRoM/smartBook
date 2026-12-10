package com.google.common.net;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.CharMatcher;
import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes12.dex */
@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class InternetDomainName {

    /* JADX INFO: renamed from: b */
    private static final CharMatcher f87918b = CharMatcher.m79186d(".。．｡");

    /* JADX INFO: renamed from: c */
    private static final Splitter f87919c = Splitter.m79335f('.');

    /* JADX INFO: renamed from: d */
    private static final Joiner f87920d = Joiner.m79243h('.');

    /* JADX INFO: renamed from: e */
    private static final CharMatcher f87921e;

    /* JADX INFO: renamed from: f */
    private static final CharMatcher f87922f;

    /* JADX INFO: renamed from: g */
    private static final CharMatcher f87923g;

    /* JADX INFO: renamed from: h */
    private static final CharMatcher f87924h;

    /* JADX INFO: renamed from: a */
    private final String f87925a;

    static {
        CharMatcher charMatcherM79186d = CharMatcher.m79186d("-_");
        f87921e = charMatcherM79186d;
        CharMatcher charMatcherM79188h = CharMatcher.m79188h('0', '9');
        f87922f = charMatcherM79188h;
        CharMatcher charMatcherMo79206u = CharMatcher.m79188h('a', 'z').mo79206u(CharMatcher.m79188h('A', 'Z'));
        f87923g = charMatcherMo79206u;
        f87924h = charMatcherM79188h.mo79206u(charMatcherMo79206u).mo79206u(charMatcherM79186d);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InternetDomainName) {
            return this.f87925a.equals(((InternetDomainName) obj).f87925a);
        }
        return false;
    }

    public int hashCode() {
        return this.f87925a.hashCode();
    }

    public String toString() {
        return this.f87925a;
    }
}
