package org.apache.commons.p422io.output;

import java.util.Objects;
import org.apache.commons.p422io.function.IOFunction;
import org.apache.commons.p422io.function.IOTriFunction;
import org.apache.commons.p422io.function.Uncheck;

/* JADX INFO: loaded from: classes6.dex */
final class UncheckedAppendableImpl implements UncheckedAppendable {

    /* JADX INFO: renamed from: b */
    private final Appendable f185218b;

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public UncheckedAppendable append(char c3) {
        final Appendable appendable = this.f185218b;
        Objects.requireNonNull(appendable);
        Uncheck.m162552c(new IOFunction() { // from class: org.apache.commons.io.output.u
            @Override // org.apache.commons.p422io.function.IOFunction
            public final Object apply(Object obj) {
                return appendable.append(((Character) obj).charValue());
            }
        }, Character.valueOf(c3));
        return this;
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UncheckedAppendable append(CharSequence charSequence) {
        final Appendable appendable = this.f185218b;
        Objects.requireNonNull(appendable);
        Uncheck.m162552c(new IOFunction() { // from class: org.apache.commons.io.output.w
            @Override // org.apache.commons.p422io.function.IOFunction
            public final Object apply(Object obj) {
                return appendable.append((CharSequence) obj);
            }
        }, charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public UncheckedAppendable append(CharSequence charSequence, int i3, int i4) {
        final Appendable appendable = this.f185218b;
        Objects.requireNonNull(appendable);
        Uncheck.m162553d(new IOTriFunction() { // from class: org.apache.commons.io.output.v
            @Override // org.apache.commons.p422io.function.IOTriFunction
            /* JADX INFO: renamed from: a */
            public final Object mo162549a(Object obj, Object obj2, Object obj3) {
                return appendable.append((CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        }, charSequence, Integer.valueOf(i3), Integer.valueOf(i4));
        return this;
    }

    public String toString() {
        return this.f185218b.toString();
    }
}
