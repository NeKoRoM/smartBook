package com.google.common.net;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes9.dex */
@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class HostAndPort implements Serializable {

    /* JADX INFO: renamed from: b */
    private final String f87911b;

    /* JADX INFO: renamed from: c */
    private final int f87912c;

    /* JADX INFO: renamed from: a */
    public boolean m81599a() {
        return this.f87912c >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HostAndPort)) {
            return false;
        }
        HostAndPort hostAndPort = (HostAndPort) obj;
        return Objects.m79272a(this.f87911b, hostAndPort.f87911b) && this.f87912c == hostAndPort.f87912c;
    }

    public int hashCode() {
        return Objects.m79273b(this.f87911b, Integer.valueOf(this.f87912c));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.f87911b.length() + 8);
        if (this.f87911b.indexOf(58) >= 0) {
            sb.append('[');
            sb.append(this.f87911b);
            sb.append(']');
        } else {
            sb.append(this.f87911b);
        }
        if (m81599a()) {
            sb.append(':');
            sb.append(this.f87912c);
        }
        return sb.toString();
    }
}
