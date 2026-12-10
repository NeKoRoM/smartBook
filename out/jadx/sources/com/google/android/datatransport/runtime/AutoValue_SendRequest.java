package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;

/* JADX INFO: loaded from: classes7.dex */
final class AutoValue_SendRequest extends SendRequest {

    /* JADX INFO: renamed from: a */
    private final TransportContext f72998a;

    /* JADX INFO: renamed from: b */
    private final String f72999b;

    /* JADX INFO: renamed from: c */
    private final Event f73000c;

    /* JADX INFO: renamed from: d */
    private final Transformer f73001d;

    /* JADX INFO: renamed from: e */
    private final Encoding f73002e;

    /* JADX INFO: loaded from: classes3.dex */
    static final class Builder extends SendRequest.Builder {

        /* JADX INFO: renamed from: a */
        private TransportContext f73003a;

        /* JADX INFO: renamed from: b */
        private String f73004b;

        /* JADX INFO: renamed from: c */
        private Event f73005c;

        /* JADX INFO: renamed from: d */
        private Transformer f73006d;

        /* JADX INFO: renamed from: e */
        private Encoding f73007e;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        /* JADX INFO: renamed from: a */
        public SendRequest mo66771a() {
            String str = "";
            if (this.f73003a == null) {
                str = " transportContext";
            }
            if (this.f73004b == null) {
                str = str + " transportName";
            }
            if (this.f73005c == null) {
                str = str + " event";
            }
            if (this.f73006d == null) {
                str = str + " transformer";
            }
            if (this.f73007e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new AutoValue_SendRequest(this.f73003a, this.f73004b, this.f73005c, this.f73006d, this.f73007e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        /* JADX INFO: renamed from: b */
        SendRequest.Builder mo66772b(Encoding encoding) {
            if (encoding == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f73007e = encoding;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        /* JADX INFO: renamed from: c */
        SendRequest.Builder mo66773c(Event event) {
            if (event == null) {
                throw new NullPointerException("Null event");
            }
            this.f73005c = event;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        /* JADX INFO: renamed from: d */
        SendRequest.Builder mo66774d(Transformer transformer) {
            if (transformer == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f73006d = transformer;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        /* JADX INFO: renamed from: e */
        public SendRequest.Builder mo66775e(TransportContext transportContext) {
            if (transportContext == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f73003a = transportContext;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        /* JADX INFO: renamed from: f */
        public SendRequest.Builder mo66776f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f73004b = str;
            return this;
        }
    }

    private AutoValue_SendRequest(TransportContext transportContext, String str, Event event, Transformer transformer, Encoding encoding) {
        this.f72998a = transportContext;
        this.f72999b = str;
        this.f73000c = event;
        this.f73001d = transformer;
        this.f73002e = encoding;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    /* JADX INFO: renamed from: b */
    public Encoding mo66766b() {
        return this.f73002e;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    /* JADX INFO: renamed from: c */
    Event mo66767c() {
        return this.f73000c;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    /* JADX INFO: renamed from: e */
    Transformer mo66768e() {
        return this.f73001d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendRequest)) {
            return false;
        }
        SendRequest sendRequest = (SendRequest) obj;
        return this.f72998a.equals(sendRequest.mo66769f()) && this.f72999b.equals(sendRequest.mo66770g()) && this.f73000c.equals(sendRequest.mo66767c()) && this.f73001d.equals(sendRequest.mo66768e()) && this.f73002e.equals(sendRequest.mo66766b());
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    /* JADX INFO: renamed from: f */
    public TransportContext mo66769f() {
        return this.f72998a;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    /* JADX INFO: renamed from: g */
    public String mo66770g() {
        return this.f72999b;
    }

    public int hashCode() {
        return ((((((((this.f72998a.hashCode() ^ 1000003) * 1000003) ^ this.f72999b.hashCode()) * 1000003) ^ this.f73000c.hashCode()) * 1000003) ^ this.f73001d.hashCode()) * 1000003) ^ this.f73002e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f72998a + ", transportName=" + this.f72999b + ", event=" + this.f73000c + ", transformer=" + this.f73001d + ", encoding=" + this.f73002e + "}";
    }
}
