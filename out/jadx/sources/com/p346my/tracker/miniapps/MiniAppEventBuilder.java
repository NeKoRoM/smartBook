package com.p346my.tracker.miniapps;

import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes13.dex */
public abstract class MiniAppEventBuilder {

    /* JADX INFO: renamed from: a */
    final int f129702a;

    /* JADX INFO: renamed from: b */
    final String f129703b;

    /* JADX INFO: renamed from: c */
    final String f129704c;

    /* JADX INFO: renamed from: d */
    String f129705d;

    /* JADX INFO: renamed from: e */
    String f129706e;

    /* JADX INFO: renamed from: f */
    String f129707f;

    /* JADX INFO: renamed from: g */
    Map<String, String> f129708g;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class CloseEventBuilder extends MiniAppEventBuilder {
        CloseEventBuilder(String str, String str2) {
            super(21, str, str2);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class CustomEventBuilder extends MiniAppEventBuilder {
        CustomEventBuilder(String str, String str2, String str3) {
            super(24, str, str2);
            this.f129707f = str3;
        }

        public CustomEventBuilder withCustomUserId(String str) {
            this.f129706e = str;
            return this;
        }

        public CustomEventBuilder withEventParams(Map<String, String> map) {
            this.f129708g = map;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class EventBuilder {

        /* JADX INFO: renamed from: a */
        final String f129709a;

        /* JADX INFO: renamed from: b */
        final String f129710b;

        EventBuilder(String str, String str2) {
            this.f129709a = str;
            this.f129710b = str2;
        }

        public CloseEventBuilder closeEvent() {
            return new CloseEventBuilder(this.f129709a, this.f129710b);
        }

        public CustomEventBuilder customEvent(String str) {
            return new CustomEventBuilder(this.f129709a, this.f129710b, str);
        }

        public UserEventBuilder loginEvent() {
            return new UserEventBuilder(22, this.f129709a, this.f129710b);
        }

        public OpenEventBuilder openEvent(String str) {
            return new OpenEventBuilder(this.f129709a, this.f129710b, str);
        }

        public UserEventBuilder registrationEvent() {
            return new UserEventBuilder(23, this.f129709a, this.f129710b);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class OpenEventBuilder extends MiniAppEventBuilder {
        OpenEventBuilder(String str, String str2, String str3) {
            super(20, str, str2);
            this.f129705d = str3;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class UserEventBuilder extends MiniAppEventBuilder {
        UserEventBuilder(int i3, String str, String str2) {
            super(i3, str, str2);
        }

        public UserEventBuilder withCustomUserId(String str) {
            this.f129706e = str;
            return this;
        }
    }

    MiniAppEventBuilder(int i3, String str, String str2) {
        this.f129702a = i3;
        this.f129703b = str;
        this.f129704c = str2;
    }

    public static EventBuilder newEventBuilder(String str, String str2) {
        return new EventBuilder(str, str2);
    }

    public final MiniAppEvent build() {
        return new MiniAppEvent(this.f129702a, this.f129703b, this.f129704c, this.f129705d, this.f129706e, this.f129707f, this.f129708g == null ? null : new TreeMap(this.f129708g));
    }
}
