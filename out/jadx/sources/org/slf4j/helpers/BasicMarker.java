package org.slf4j.helpers;

import java.util.Iterator;
import java.util.List;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes4.dex */
public class BasicMarker implements Marker {

    /* JADX INFO: renamed from: d */
    private static String f187543d = "[ ";

    /* JADX INFO: renamed from: f */
    private static String f187544f = " ]";

    /* JADX INFO: renamed from: g */
    private static String f187545g = ", ";

    /* JADX INFO: renamed from: b */
    private final String f187546b;

    /* JADX INFO: renamed from: c */
    private List f187547c;

    /* JADX INFO: renamed from: a */
    public boolean m165296a() {
        return this.f187547c.size() > 0;
    }

    /* JADX INFO: renamed from: b */
    public Iterator m165297b() {
        return this.f187547c.iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof Marker)) {
            return this.f187546b.equals(((Marker) obj).getName());
        }
        return false;
    }

    @Override // org.slf4j.Marker
    public String getName() {
        return this.f187546b;
    }

    public int hashCode() {
        return this.f187546b.hashCode();
    }

    public String toString() {
        if (!m165296a()) {
            return getName();
        }
        Iterator itM165297b = m165297b();
        StringBuilder sb = new StringBuilder(getName());
        sb.append(' ');
        sb.append(f187543d);
        while (itM165297b.hasNext()) {
            sb.append(((Marker) itM165297b.next()).getName());
            if (itM165297b.hasNext()) {
                sb.append(f187545g);
            }
        }
        sb.append(f187544f);
        return sb.toString();
    }
}
