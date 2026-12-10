package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class JdkPattern extends CommonPattern implements Serializable {

    /* JADX INFO: renamed from: b */
    private final Pattern f86013b;

    /* JADX INFO: loaded from: classes10.dex */
    private static final class JdkMatcher extends CommonMatcher {

        /* JADX INFO: renamed from: a */
        final Matcher f86014a;

        JdkMatcher(Matcher matcher) {
            this.f86014a = (Matcher) Preconditions.m79303q(matcher);
        }

        @Override // com.google.common.base.CommonMatcher
        /* JADX INFO: renamed from: a */
        public int mo79209a() {
            return this.f86014a.end();
        }

        @Override // com.google.common.base.CommonMatcher
        /* JADX INFO: renamed from: b */
        public boolean mo79210b() {
            return this.f86014a.find();
        }

        @Override // com.google.common.base.CommonMatcher
        /* JADX INFO: renamed from: c */
        public boolean mo79211c(int i3) {
            return this.f86014a.find(i3);
        }

        @Override // com.google.common.base.CommonMatcher
        /* JADX INFO: renamed from: d */
        public boolean mo79212d() {
            return this.f86014a.matches();
        }

        @Override // com.google.common.base.CommonMatcher
        /* JADX INFO: renamed from: e */
        public int mo79213e() {
            return this.f86014a.start();
        }
    }

    JdkPattern(Pattern pattern) {
        this.f86013b = (Pattern) Preconditions.m79303q(pattern);
    }

    @Override // com.google.common.base.CommonPattern
    /* JADX INFO: renamed from: a */
    public int mo79214a() {
        return this.f86013b.flags();
    }

    @Override // com.google.common.base.CommonPattern
    /* JADX INFO: renamed from: b */
    public CommonMatcher mo79215b(CharSequence charSequence) {
        return new JdkMatcher(this.f86013b.matcher(charSequence));
    }

    @Override // com.google.common.base.CommonPattern
    /* JADX INFO: renamed from: c */
    public String mo79216c() {
        return this.f86013b.pattern();
    }

    public String toString() {
        return this.f86013b.toString();
    }
}
