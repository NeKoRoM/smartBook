package nl.siegmann.epublib.domain;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes7.dex */
public class MediaType implements Serializable {

    /* JADX INFO: renamed from: b */
    private String f184003b;

    /* JADX INFO: renamed from: c */
    private String f184004c;

    /* JADX INFO: renamed from: d */
    private Collection f184005d;

    public MediaType(String str, String str2) {
        this(str, str2, new String[]{str2});
    }

    public MediaType(String str, String str2, Collection collection) {
        this.f184003b = str;
        this.f184004c = str2;
        this.f184005d = collection;
    }

    public MediaType(String str, String str2, String[] strArr) {
        this(str, str2, Arrays.asList(strArr));
    }

    /* JADX INFO: renamed from: a */
    public String m161772a() {
        return this.f184004c;
    }

    /* JADX INFO: renamed from: b */
    public Collection m161773b() {
        return this.f184005d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof MediaType) {
            return this.f184003b.equals(((MediaType) obj).getName());
        }
        return false;
    }

    public String getName() {
        return this.f184003b;
    }

    public int hashCode() {
        String str = this.f184003b;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return this.f184003b;
    }
}
