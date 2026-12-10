package com.google.android.datatransport;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_EventContext extends EventContext {

    /* JADX INFO: renamed from: a */
    private final String f72733a;

    /* JADX INFO: renamed from: b */
    private final byte[] f72734b;

    /* JADX INFO: renamed from: c */
    private final byte[] f72735c;

    static final class Builder extends EventContext.Builder {
    }

    @Override // com.google.android.datatransport.EventContext
    /* JADX INFO: renamed from: a */
    public byte[] mo66581a() {
        return this.f72734b;
    }

    @Override // com.google.android.datatransport.EventContext
    /* JADX INFO: renamed from: b */
    public byte[] mo66582b() {
        return this.f72735c;
    }

    @Override // com.google.android.datatransport.EventContext
    /* JADX INFO: renamed from: c */
    public String mo66583c() {
        return this.f72733a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EventContext)) {
            return false;
        }
        EventContext eventContext = (EventContext) obj;
        String str = this.f72733a;
        if (str != null ? str.equals(eventContext.mo66583c()) : eventContext.mo66583c() == null) {
            boolean z2 = eventContext instanceof AutoValue_EventContext;
            if (Arrays.equals(this.f72734b, z2 ? ((AutoValue_EventContext) eventContext).f72734b : eventContext.mo66581a())) {
                if (Arrays.equals(this.f72735c, z2 ? ((AutoValue_EventContext) eventContext).f72735c : eventContext.mo66582b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f72733a;
        return (((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f72734b)) * 1000003) ^ Arrays.hashCode(this.f72735c);
    }

    public String toString() {
        return "EventContext{pseudonymousId=" + this.f72733a + ", experimentIdsClear=" + Arrays.toString(this.f72734b) + ", experimentIdsEncrypted=" + Arrays.toString(this.f72735c) + "}";
    }
}
