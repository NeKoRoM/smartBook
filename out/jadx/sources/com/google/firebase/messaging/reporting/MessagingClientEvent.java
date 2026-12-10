package com.google.firebase.messaging.reporting;

import com.google.firebase.encoders.proto.ProtoEnum;

/* JADX INFO: loaded from: classes.dex */
public final class MessagingClientEvent {

    /* JADX INFO: renamed from: p */
    private static final MessagingClientEvent f91310p = new Builder().m85567a();

    /* JADX INFO: renamed from: a */
    private final long f91311a;

    /* JADX INFO: renamed from: b */
    private final String f91312b;

    /* JADX INFO: renamed from: c */
    private final String f91313c;

    /* JADX INFO: renamed from: d */
    private final MessageType f91314d;

    /* JADX INFO: renamed from: e */
    private final SDKPlatform f91315e;

    /* JADX INFO: renamed from: f */
    private final String f91316f;

    /* JADX INFO: renamed from: g */
    private final String f91317g;

    /* JADX INFO: renamed from: h */
    private final int f91318h;

    /* JADX INFO: renamed from: i */
    private final int f91319i;

    /* JADX INFO: renamed from: j */
    private final String f91320j;

    /* JADX INFO: renamed from: k */
    private final long f91321k;

    /* JADX INFO: renamed from: l */
    private final Event f91322l;

    /* JADX INFO: renamed from: m */
    private final String f91323m;

    /* JADX INFO: renamed from: n */
    private final long f91324n;

    /* JADX INFO: renamed from: o */
    private final String f91325o;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private long f91326a = 0;

        /* JADX INFO: renamed from: b */
        private String f91327b = "";

        /* JADX INFO: renamed from: c */
        private String f91328c = "";

        /* JADX INFO: renamed from: d */
        private MessageType f91329d = MessageType.UNKNOWN;

        /* JADX INFO: renamed from: e */
        private SDKPlatform f91330e = SDKPlatform.UNKNOWN_OS;

        /* JADX INFO: renamed from: f */
        private String f91331f = "";

        /* JADX INFO: renamed from: g */
        private String f91332g = "";

        /* JADX INFO: renamed from: h */
        private int f91333h = 0;

        /* JADX INFO: renamed from: i */
        private int f91334i = 0;

        /* JADX INFO: renamed from: j */
        private String f91335j = "";

        /* JADX INFO: renamed from: k */
        private long f91336k = 0;

        /* JADX INFO: renamed from: l */
        private Event f91337l = Event.UNKNOWN_EVENT;

        /* JADX INFO: renamed from: m */
        private String f91338m = "";

        /* JADX INFO: renamed from: n */
        private long f91339n = 0;

        /* JADX INFO: renamed from: o */
        private String f91340o = "";

        Builder() {
        }

        /* JADX INFO: renamed from: a */
        public MessagingClientEvent m85567a() {
            return new MessagingClientEvent(this.f91326a, this.f91327b, this.f91328c, this.f91329d, this.f91330e, this.f91331f, this.f91332g, this.f91333h, this.f91334i, this.f91335j, this.f91336k, this.f91337l, this.f91338m, this.f91339n, this.f91340o);
        }

        /* JADX INFO: renamed from: b */
        public Builder m85568b(String str) {
            this.f91338m = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m85569c(String str) {
            this.f91332g = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m85570d(String str) {
            this.f91340o = str;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m85571e(Event event) {
            this.f91337l = event;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m85572f(String str) {
            this.f91328c = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m85573g(String str) {
            this.f91327b = str;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m85574h(MessageType messageType) {
            this.f91329d = messageType;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public Builder m85575i(String str) {
            this.f91331f = str;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public Builder m85576j(int i3) {
            this.f91333h = i3;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public Builder m85577k(long j3) {
            this.f91326a = j3;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public Builder m85578l(SDKPlatform sDKPlatform) {
            this.f91330e = sDKPlatform;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public Builder m85579m(String str) {
            this.f91335j = str;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public Builder m85580n(int i3) {
            this.f91334i = i3;
            return this;
        }
    }

    public enum Event implements ProtoEnum {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);


        /* JADX INFO: renamed from: b */
        private final int f91345b;

        Event(int i3) {
            this.f91345b = i3;
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.f91345b;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public enum MessageType implements ProtoEnum {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);


        /* JADX INFO: renamed from: b */
        private final int f91351b;

        MessageType(int i3) {
            this.f91351b = i3;
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.f91351b;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public enum SDKPlatform implements ProtoEnum {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);


        /* JADX INFO: renamed from: b */
        private final int f91357b;

        SDKPlatform(int i3) {
            this.f91357b = i3;
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.f91357b;
        }
    }

    MessagingClientEvent(long j3, String str, String str2, MessageType messageType, SDKPlatform sDKPlatform, String str3, String str4, int i3, int i4, String str5, long j4, Event event, String str6, long j5, String str7) {
        this.f91311a = j3;
        this.f91312b = str;
        this.f91313c = str2;
        this.f91314d = messageType;
        this.f91315e = sDKPlatform;
        this.f91316f = str3;
        this.f91317g = str4;
        this.f91318h = i3;
        this.f91319i = i4;
        this.f91320j = str5;
        this.f91321k = j4;
        this.f91322l = event;
        this.f91323m = str6;
        this.f91324n = j5;
        this.f91325o = str7;
    }

    /* JADX INFO: renamed from: p */
    public static Builder m85551p() {
        return new Builder();
    }

    /* JADX INFO: renamed from: a */
    public String m85552a() {
        return this.f91323m;
    }

    /* JADX INFO: renamed from: b */
    public long m85553b() {
        return this.f91321k;
    }

    /* JADX INFO: renamed from: c */
    public long m85554c() {
        return this.f91324n;
    }

    /* JADX INFO: renamed from: d */
    public String m85555d() {
        return this.f91317g;
    }

    /* JADX INFO: renamed from: e */
    public String m85556e() {
        return this.f91325o;
    }

    /* JADX INFO: renamed from: f */
    public Event m85557f() {
        return this.f91322l;
    }

    /* JADX INFO: renamed from: g */
    public String m85558g() {
        return this.f91313c;
    }

    /* JADX INFO: renamed from: h */
    public String m85559h() {
        return this.f91312b;
    }

    /* JADX INFO: renamed from: i */
    public MessageType m85560i() {
        return this.f91314d;
    }

    /* JADX INFO: renamed from: j */
    public String m85561j() {
        return this.f91316f;
    }

    /* JADX INFO: renamed from: k */
    public int m85562k() {
        return this.f91318h;
    }

    /* JADX INFO: renamed from: l */
    public long m85563l() {
        return this.f91311a;
    }

    /* JADX INFO: renamed from: m */
    public SDKPlatform m85564m() {
        return this.f91315e;
    }

    /* JADX INFO: renamed from: n */
    public String m85565n() {
        return this.f91320j;
    }

    /* JADX INFO: renamed from: o */
    public int m85566o() {
        return this.f91319i;
    }
}
