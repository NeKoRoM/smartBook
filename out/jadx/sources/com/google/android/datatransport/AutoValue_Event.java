package com.google.android.datatransport;

/* JADX INFO: loaded from: classes12.dex */
final class AutoValue_Event<T> extends Event<T> {

    /* JADX INFO: renamed from: a */
    private final Integer f72728a;

    /* JADX INFO: renamed from: b */
    private final Object f72729b;

    /* JADX INFO: renamed from: c */
    private final Priority f72730c;

    /* JADX INFO: renamed from: d */
    private final ProductData f72731d;

    /* JADX INFO: renamed from: e */
    private final EventContext f72732e;

    AutoValue_Event(Integer num, Object obj, Priority priority, ProductData productData, EventContext eventContext) {
        this.f72728a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f72729b = obj;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        this.f72730c = priority;
        this.f72731d = productData;
        this.f72732e = eventContext;
    }

    @Override // com.google.android.datatransport.Event
    /* JADX INFO: renamed from: a */
    public Integer mo66576a() {
        return this.f72728a;
    }

    @Override // com.google.android.datatransport.Event
    /* JADX INFO: renamed from: b */
    public EventContext mo66577b() {
        return this.f72732e;
    }

    @Override // com.google.android.datatransport.Event
    /* JADX INFO: renamed from: c */
    public Object mo66578c() {
        return this.f72729b;
    }

    @Override // com.google.android.datatransport.Event
    /* JADX INFO: renamed from: d */
    public Priority mo66579d() {
        return this.f72730c;
    }

    @Override // com.google.android.datatransport.Event
    /* JADX INFO: renamed from: e */
    public ProductData mo66580e() {
        return this.f72731d;
    }

    public boolean equals(Object obj) {
        ProductData productData;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Event)) {
            return false;
        }
        Event event = (Event) obj;
        Integer num = this.f72728a;
        if (num != null ? num.equals(event.mo66576a()) : event.mo66576a() == null) {
            if (this.f72729b.equals(event.mo66578c()) && this.f72730c.equals(event.mo66579d()) && ((productData = this.f72731d) != null ? productData.equals(event.mo66580e()) : event.mo66580e() == null)) {
                EventContext eventContext = this.f72732e;
                if (eventContext == null) {
                    if (event.mo66577b() == null) {
                        return true;
                    }
                } else if (eventContext.equals(event.mo66577b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f72728a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f72729b.hashCode()) * 1000003) ^ this.f72730c.hashCode()) * 1000003;
        ProductData productData = this.f72731d;
        int iHashCode2 = (iHashCode ^ (productData == null ? 0 : productData.hashCode())) * 1000003;
        EventContext eventContext = this.f72732e;
        return iHashCode2 ^ (eventContext != null ? eventContext.hashCode() : 0);
    }

    public String toString() {
        return "Event{code=" + this.f72728a + ", payload=" + this.f72729b + ", priority=" + this.f72730c + ", productData=" + this.f72731d + ", eventContext=" + this.f72732e + "}";
    }
}
