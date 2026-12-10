package org.jsoup.nodes;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes9.dex */
public class Range {

    /* JADX INFO: renamed from: c */
    private static final Position f186622c;

    /* JADX INFO: renamed from: d */
    static final Range f186623d;

    /* JADX INFO: renamed from: a */
    private final Position f186624a;

    /* JADX INFO: renamed from: b */
    private final Position f186625b;

    /* JADX INFO: loaded from: classes7.dex */
    public static class AttributeRange {

        /* JADX INFO: renamed from: c */
        static final AttributeRange f186626c;

        /* JADX INFO: renamed from: a */
        private final Range f186627a;

        /* JADX INFO: renamed from: b */
        private final Range f186628b;

        static {
            Range range = Range.f186623d;
            f186626c = new AttributeRange(range, range);
        }

        public AttributeRange(Range range, Range range2) {
            this.f186627a = range;
            this.f186628b = range2;
        }

        /* JADX INFO: renamed from: a */
        public Range m164373a() {
            return this.f186627a;
        }

        /* JADX INFO: renamed from: b */
        public Range m164374b() {
            return this.f186628b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            AttributeRange attributeRange = (AttributeRange) obj;
            if (this.f186627a.equals(attributeRange.f186627a)) {
                return this.f186628b.equals(attributeRange.f186628b);
            }
            return false;
        }

        public int hashCode() {
            return (this.f186627a.hashCode() * 31) + this.f186628b.hashCode();
        }

        public String toString() {
            return m164373a().toString() + C14170v8.i.f104242b + m164374b().toString();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class Position {

        /* JADX INFO: renamed from: a */
        private final int f186629a;

        /* JADX INFO: renamed from: b */
        private final int f186630b;

        /* JADX INFO: renamed from: c */
        private final int f186631c;

        public Position(int i3, int i4, int i5) {
            this.f186629a = i3;
            this.f186630b = i4;
            this.f186631c = i5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Position position = (Position) obj;
            return this.f186629a == position.f186629a && this.f186630b == position.f186630b && this.f186631c == position.f186631c;
        }

        public int hashCode() {
            return (((this.f186629a * 31) + this.f186630b) * 31) + this.f186631c;
        }

        public String toString() {
            return this.f186630b + StringUtils.COMMA + this.f186631c + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f186629a;
        }
    }

    static {
        Position position = new Position(-1, -1, -1);
        f186622c = position;
        f186623d = new Range(position, position);
    }

    public Range(Position position, Position position2) {
        this.f186624a = position;
        this.f186625b = position2;
    }

    /* JADX INFO: renamed from: b */
    static Range m164371b(Node node, boolean z2) {
        Object objM164164M;
        String str = z2 ? "jsoup.start" : "jsoup.end";
        if (node.mo164298v() && (objM164164M = node.mo164269e().m164164M(str)) != null) {
            return (Range) objM164164M;
        }
        return f186623d;
    }

    /* JADX INFO: renamed from: a */
    public boolean m164372a() {
        return this != f186623d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Range range = (Range) obj;
        if (this.f186624a.equals(range.f186624a)) {
            return this.f186625b.equals(range.f186625b);
        }
        return false;
    }

    public int hashCode() {
        return (this.f186624a.hashCode() * 31) + this.f186625b.hashCode();
    }

    public String toString() {
        return this.f186624a + "-" + this.f186625b;
    }
}
