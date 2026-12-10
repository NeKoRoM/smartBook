package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.p195io.ContentReference;
import java.io.Serializable;

/* JADX INFO: loaded from: classes11.dex */
public class JsonLocation implements Serializable {

    /* JADX INFO: renamed from: i */
    public static final JsonLocation f69421i = new JsonLocation(ContentReference.m62239s(), -1, -1, -1, -1);

    /* JADX INFO: renamed from: b */
    protected final long f69422b;

    /* JADX INFO: renamed from: c */
    protected final long f69423c;

    /* JADX INFO: renamed from: d */
    protected final int f69424d;

    /* JADX INFO: renamed from: f */
    protected final int f69425f;

    /* JADX INFO: renamed from: g */
    protected final ContentReference f69426g;

    /* JADX INFO: renamed from: h */
    protected transient String f69427h;

    public JsonLocation(ContentReference contentReference, long j3, int i3, int i4) {
        this(contentReference, -1L, j3, i3, i4);
    }

    public JsonLocation(ContentReference contentReference, long j3, long j4, int i3, int i4) {
        this.f69426g = contentReference == null ? ContentReference.m62239s() : contentReference;
        this.f69422b = j3;
        this.f69423c = j4;
        this.f69424d = i3;
        this.f69425f = i4;
    }

    /* JADX INFO: renamed from: a */
    public StringBuilder m61979a(StringBuilder sb) {
        if (this.f69426g.m62251o()) {
            sb.append("line: ");
            int i3 = this.f69424d;
            if (i3 >= 0) {
                sb.append(i3);
            } else {
                sb.append("UNKNOWN");
            }
            sb.append(", column: ");
            int i4 = this.f69425f;
            if (i4 >= 0) {
                sb.append(i4);
            } else {
                sb.append("UNKNOWN");
            }
        } else if (this.f69424d > 0) {
            sb.append("line: ");
            sb.append(this.f69424d);
            if (this.f69425f > 0) {
                sb.append(", column: ");
                sb.append(this.f69425f);
            }
        } else {
            sb.append("byte offset: #");
            long j3 = this.f69422b;
            if (j3 >= 0) {
                sb.append(j3);
            } else {
                sb.append("UNKNOWN");
            }
        }
        return sb;
    }

    /* JADX INFO: renamed from: b */
    public String m61980b() {
        if (this.f69427h == null) {
            this.f69427h = this.f69426g.m62247i();
        }
        return this.f69427h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof JsonLocation)) {
            return false;
        }
        JsonLocation jsonLocation = (JsonLocation) obj;
        ContentReference contentReference = this.f69426g;
        if (contentReference == null) {
            if (jsonLocation.f69426g != null) {
                return false;
            }
        } else if (!contentReference.equals(jsonLocation.f69426g)) {
            return false;
        }
        return this.f69424d == jsonLocation.f69424d && this.f69425f == jsonLocation.f69425f && this.f69423c == jsonLocation.f69423c && this.f69422b == jsonLocation.f69422b;
    }

    public int hashCode() {
        return ((((this.f69426g == null ? 1 : 2) ^ this.f69424d) + this.f69425f) ^ ((int) this.f69423c)) + ((int) this.f69422b);
    }

    public String toString() {
        String strM61980b = m61980b();
        StringBuilder sb = new StringBuilder(strM61980b.length() + 40);
        sb.append("[Source: ");
        sb.append(strM61980b);
        sb.append("; ");
        StringBuilder sbM61979a = m61979a(sb);
        sbM61979a.append(']');
        return sbM61979a.toString();
    }
}
