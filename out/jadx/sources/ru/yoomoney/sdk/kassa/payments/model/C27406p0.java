package ru.yoomoney.sdk.kassa.payments.model;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.p0 */
/* JADX INFO: loaded from: classes14.dex */
public final class C27406p0 extends C27404o0 {

    /* JADX INFO: renamed from: b */
    public final int f192794b;

    public C27406p0(int i3) {
        this.f192794b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C27406p0) && this.f192794b == ((C27406p0) obj).f192794b;
    }

    public final int hashCode() {
        return this.f192794b;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "SelectedOptionNotFoundException(optionId=" + this.f192794b + ')';
    }
}
