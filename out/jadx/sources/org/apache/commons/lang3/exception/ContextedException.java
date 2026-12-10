package org.apache.commons.lang3.exception;

/* JADX INFO: loaded from: classes13.dex */
public class ContextedException extends Exception implements ExceptionContext {

    /* JADX INFO: renamed from: b */
    private final ExceptionContext f185639b = new DefaultExceptionContext();

    @Override // org.apache.commons.lang3.exception.ExceptionContext
    /* JADX INFO: renamed from: a */
    public String mo163317a(String str) {
        return this.f185639b.mo163317a(str);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return mo163317a(super.getMessage());
    }
}
