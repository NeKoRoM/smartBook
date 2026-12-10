package org.apache.commons.lang3.exception;

/* JADX INFO: loaded from: classes6.dex */
public class ContextedRuntimeException extends RuntimeException implements ExceptionContext {

    /* JADX INFO: renamed from: b */
    private final ExceptionContext f185640b = new DefaultExceptionContext();

    @Override // org.apache.commons.lang3.exception.ExceptionContext
    /* JADX INFO: renamed from: a */
    public String mo163317a(String str) {
        return this.f185640b.mo163317a(str);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return mo163317a(super.getMessage());
    }
}
