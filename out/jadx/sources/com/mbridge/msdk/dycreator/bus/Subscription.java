package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: classes7.dex */
final class Subscription {

    /* JADX INFO: renamed from: a */
    final Object f122570a;

    /* JADX INFO: renamed from: b */
    final SubscriberMethod f122571b;

    Subscription(Object obj, SubscriberMethod subscriberMethod) {
        this.f122570a = obj;
        this.f122571b = subscriberMethod;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Subscription)) {
            return false;
        }
        Subscription subscription = (Subscription) obj;
        return this.f122570a == subscription.f122570a && this.f122571b.equals(subscription.f122571b);
    }

    public final int hashCode() {
        return this.f122570a.hashCode() + this.f122571b.f122567d.hashCode();
    }
}
