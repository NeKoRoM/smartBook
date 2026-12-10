package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Function;
import com.google.common.collect.Ordering;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes10.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
final class FuturesGetChecked {

    /* JADX INFO: renamed from: a */
    private static final Ordering f88496a = Ordering.m80903f().m80908k(new Function<Constructor<?>, Boolean>() { // from class: com.google.common.util.concurrent.FuturesGetChecked.1
        @Override // com.google.common.base.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Constructor constructor) {
            return Boolean.valueOf(Arrays.asList(constructor.getParameterTypes()).contains(String.class));
        }
    }).mo79730m();

    /* JADX INFO: loaded from: classes5.dex */
    @VisibleForTesting
    interface GetCheckedTypeValidator {
    }

    /* JADX INFO: loaded from: classes9.dex */
    @VisibleForTesting
    static class GetCheckedTypeValidatorHolder {

        /* JADX INFO: renamed from: a */
        static final GetCheckedTypeValidator f88497a = m82142a();

        /* JADX INFO: loaded from: classes5.dex */
        enum WeakSetValidator implements GetCheckedTypeValidator {
            INSTANCE;


            /* JADX INFO: renamed from: c */
            private static final Set f88499c = new CopyOnWriteArraySet();
        }

        /* JADX INFO: renamed from: a */
        static GetCheckedTypeValidator m82142a() {
            return FuturesGetChecked.m82140a();
        }
    }

    /* JADX INFO: renamed from: a */
    static GetCheckedTypeValidator m82140a() {
        return GetCheckedTypeValidatorHolder.WeakSetValidator.INSTANCE;
    }
}
