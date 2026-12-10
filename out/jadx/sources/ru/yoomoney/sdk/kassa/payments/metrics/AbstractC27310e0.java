package ru.yoomoney.sdk.kassa.payments.metrics;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.metrics.e0 */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC27310e0 {
    public AbstractC27310e0() {
    }

    public /* synthetic */ AbstractC27310e0(int i3) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo167024a();

    /* JADX INFO: renamed from: b */
    public abstract String mo167023b();

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AbstractC27310e0) {
                AbstractC27310e0 abstractC27310e0 = (AbstractC27310e0) obj;
                if (Intrinsics.m151739e(mo167024a(), abstractC27310e0.mo167024a()) && Intrinsics.m151739e(mo167023b(), abstractC27310e0.mo167023b())) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return mo167023b().hashCode() + (mo167024a().hashCode() * 31);
    }

    public final String toString() {
        return getClass().getSimpleName() + "[name=" + mo167024a() + ";value=" + mo167023b() + ']';
    }
}
