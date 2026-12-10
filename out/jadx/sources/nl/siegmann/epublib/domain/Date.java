package nl.siegmann.epublib.domain;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Date implements Serializable {

    /* JADX INFO: renamed from: b */
    private Event f183964b;

    /* JADX INFO: renamed from: c */
    private String f183965c;

    /* JADX INFO: loaded from: classes13.dex */
    public enum Event {
        PUBLICATION("publication"),
        MODIFICATION("modification"),
        CREATION("creation");


        /* JADX INFO: renamed from: b */
        private final String f183970b;

        Event(String str) {
            this.f183970b = str;
        }

        /* JADX INFO: renamed from: b */
        public static Event m161741b(String str) {
            for (Event event : values()) {
                if (event.f183970b.equals(str)) {
                    return event;
                }
            }
            return null;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f183970b;
        }
    }

    public Date(String str, String str2) {
        this(m161739a(str), Event.m161741b(str2));
        this.f183965c = str;
    }

    public Date(String str, Event event) {
        this.f183965c = str;
        this.f183964b = event;
    }

    /* JADX INFO: renamed from: a */
    private static String m161739a(String str) {
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("Cannot create a date from a blank string");
    }

    public String toString() {
        if (this.f183964b == null) {
            return this.f183965c;
        }
        return "" + this.f183964b + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f183965c;
    }
}
