package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes9.dex */
public class TypeParser implements Serializable {

    /* JADX INFO: renamed from: b */
    protected final TypeFactory f71488b;

    /* JADX INFO: loaded from: classes14.dex */
    static final class MyTokenizer extends StringTokenizer {

        /* JADX INFO: renamed from: a */
        protected final String f71489a;

        /* JADX INFO: renamed from: b */
        protected int f71490b;

        /* JADX INFO: renamed from: c */
        protected String f71491c;

        public MyTokenizer(String str) {
            super(str, "<,>", true);
            this.f71489a = str;
        }

        /* JADX INFO: renamed from: a */
        public String m65457a() {
            return this.f71489a;
        }

        /* JADX INFO: renamed from: b */
        public String m65458b() {
            return this.f71489a.substring(this.f71490b);
        }

        /* JADX INFO: renamed from: c */
        public void m65459c(String str) {
            this.f71491c = str;
        }

        @Override // java.util.StringTokenizer
        public boolean hasMoreTokens() {
            return this.f71491c != null || super.hasMoreTokens();
        }

        @Override // java.util.StringTokenizer
        public String nextToken() {
            String str = this.f71491c;
            if (str != null) {
                this.f71491c = null;
                return str;
            }
            String strNextToken = super.nextToken();
            this.f71490b += strNextToken.length();
            return strNextToken.trim();
        }
    }

    public TypeParser(TypeFactory typeFactory) {
        this.f71488b = typeFactory;
    }

    /* JADX INFO: renamed from: a */
    protected IllegalArgumentException m65452a(MyTokenizer myTokenizer, String str) {
        return new IllegalArgumentException(String.format("Failed to parse type '%s' (remaining: '%s'): %s", myTokenizer.m65457a(), myTokenizer.m65458b(), str));
    }

    /* JADX INFO: renamed from: b */
    protected Class m65453b(String str, MyTokenizer myTokenizer) {
        try {
            return this.f71488b.m65428M(str);
        } catch (Exception e3) {
            ClassUtil.m65527j0(e3);
            throw m65452a(myTokenizer, "Cannot locate class '" + str + "', problem: " + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public JavaType m65454c(String str) {
        MyTokenizer myTokenizer = new MyTokenizer(str.trim());
        JavaType javaTypeM65455d = m65455d(myTokenizer);
        if (myTokenizer.hasMoreTokens()) {
            throw m65452a(myTokenizer, "Unexpected tokens after complete type");
        }
        return javaTypeM65455d;
    }

    /* JADX INFO: renamed from: d */
    protected JavaType m65455d(MyTokenizer myTokenizer) {
        if (!myTokenizer.hasMoreTokens()) {
            throw m65452a(myTokenizer, "Unexpected end-of-string");
        }
        Class clsM65453b = m65453b(myTokenizer.nextToken(), myTokenizer);
        if (myTokenizer.hasMoreTokens()) {
            String strNextToken = myTokenizer.nextToken();
            if ("<".equals(strNextToken)) {
                return this.f71488b.m65439j(null, clsM65453b, TypeBindings.m65392d(clsM65453b, m65456e(myTokenizer)));
            }
            myTokenizer.m65459c(strNextToken);
        }
        return this.f71488b.m65439j(null, clsM65453b, TypeBindings.m65397j());
    }

    /* JADX INFO: renamed from: e */
    protected List m65456e(MyTokenizer myTokenizer) {
        ArrayList arrayList = new ArrayList();
        while (myTokenizer.hasMoreTokens()) {
            arrayList.add(m65455d(myTokenizer));
            if (!myTokenizer.hasMoreTokens()) {
                break;
            }
            String strNextToken = myTokenizer.nextToken();
            if (">".equals(strNextToken)) {
                return arrayList;
            }
            if (!StringUtils.COMMA.equals(strNextToken)) {
                throw m65452a(myTokenizer, "Unexpected token '" + strNextToken + "', expected ',' or '>')");
            }
        }
        throw m65452a(myTokenizer, "Unexpected end-of-string");
    }
}
