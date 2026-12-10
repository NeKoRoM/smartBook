package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.JsonParser;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes14.dex */
public class TokenFilter {

    /* JADX INFO: renamed from: a */
    public static final TokenFilter f69598a = new TokenFilter();

    /* JADX INFO: loaded from: classes.dex */
    public enum Inclusion {
        ONLY_INCLUDE_ALL,
        INCLUDE_ALL_AND_PATH,
        INCLUDE_NON_NULL
    }

    protected TokenFilter() {
    }

    /* JADX INFO: renamed from: a */
    protected boolean mo62178a() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m62183b() {
    }

    /* JADX INFO: renamed from: c */
    public void m62184c() {
    }

    /* JADX INFO: renamed from: d */
    public TokenFilter mo62179d() {
        return this;
    }

    /* JADX INFO: renamed from: e */
    public TokenFilter mo62180e() {
        return this;
    }

    /* JADX INFO: renamed from: f */
    public boolean m62185f() {
        return mo62178a();
    }

    /* JADX INFO: renamed from: g */
    public boolean m62186g(boolean z2) {
        return mo62178a();
    }

    /* JADX INFO: renamed from: h */
    public TokenFilter mo62181h(int i3) {
        return this;
    }

    /* JADX INFO: renamed from: i */
    public boolean m62187i() {
        return mo62178a();
    }

    /* JADX INFO: renamed from: j */
    public boolean m62188j(double d3) {
        return mo62178a();
    }

    /* JADX INFO: renamed from: k */
    public boolean m62189k(float f3) {
        return mo62178a();
    }

    /* JADX INFO: renamed from: l */
    public boolean m62190l(int i3) {
        return mo62178a();
    }

    /* JADX INFO: renamed from: m */
    public boolean m62191m(long j3) {
        return mo62178a();
    }

    /* JADX INFO: renamed from: n */
    public boolean m62192n(BigDecimal bigDecimal) {
        return mo62178a();
    }

    /* JADX INFO: renamed from: o */
    public boolean m62193o(BigInteger bigInteger) {
        return mo62178a();
    }

    /* JADX INFO: renamed from: p */
    public TokenFilter mo62182p(String str) {
        return this;
    }

    /* JADX INFO: renamed from: q */
    public boolean m62194q() {
        return mo62178a();
    }

    /* JADX INFO: renamed from: r */
    public TokenFilter m62195r(int i3) {
        return this;
    }

    /* JADX INFO: renamed from: s */
    public boolean m62196s(String str) {
        return mo62178a();
    }

    /* JADX INFO: renamed from: t */
    public boolean m62197t(JsonParser jsonParser) {
        return mo62178a();
    }

    public String toString() {
        return this == f69598a ? "TokenFilter.INCLUDE_ALL" : super.toString();
    }
}
