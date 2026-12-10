package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.p195io.SerializedString;
import com.fasterxml.jackson.core.util.InternCache;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class PropertyName implements Serializable {

    /* JADX INFO: renamed from: f */
    public static final PropertyName f70171f = new PropertyName("", null);

    /* JADX INFO: renamed from: g */
    public static final PropertyName f70172g = new PropertyName(new String(""), null);

    /* JADX INFO: renamed from: b */
    protected final String f70173b;

    /* JADX INFO: renamed from: c */
    protected final String f70174c;

    /* JADX INFO: renamed from: d */
    protected SerializableString f70175d;

    public PropertyName(String str) {
        this(str, null);
    }

    public PropertyName(String str, String str2) {
        this.f70173b = ClassUtil.m65507Z(str);
        this.f70174c = str2;
    }

    /* JADX INFO: renamed from: a */
    public static PropertyName m63329a(String str) {
        return (str == null || str.isEmpty()) ? f70171f : new PropertyName(InternCache.f69942c.m62805a(str), null);
    }

    /* JADX INFO: renamed from: b */
    public static PropertyName m63330b(String str, String str2) {
        if (str == null) {
            str = "";
        }
        return (str2 == null && str.isEmpty()) ? f70171f : new PropertyName(InternCache.f69942c.m62805a(str), str2);
    }

    /* JADX INFO: renamed from: c */
    public String m63331c() {
        return this.f70173b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m63332d() {
        return this.f70174c != null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m63333e() {
        return !this.f70173b.isEmpty();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        PropertyName propertyName = (PropertyName) obj;
        String str = this.f70173b;
        if (str == null) {
            if (propertyName.f70173b != null) {
                return false;
            }
        } else if (!str.equals(propertyName.f70173b)) {
            return false;
        }
        String str2 = this.f70174c;
        if (str2 == null) {
            return propertyName.f70174c == null;
        }
        return str2.equals(propertyName.f70174c);
    }

    /* JADX INFO: renamed from: f */
    public boolean m63334f(String str) {
        return this.f70173b.equals(str);
    }

    /* JADX INFO: renamed from: g */
    public PropertyName m63335g() {
        String strM62805a;
        return (this.f70173b.isEmpty() || (strM62805a = InternCache.f69942c.m62805a(this.f70173b)) == this.f70173b) ? this : new PropertyName(strM62805a, this.f70174c);
    }

    public int hashCode() {
        String str = this.f70174c;
        return str == null ? this.f70173b.hashCode() : str.hashCode() ^ this.f70173b.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public boolean m63336i() {
        return this.f70174c == null && this.f70173b.isEmpty();
    }

    /* JADX INFO: renamed from: j */
    public SerializableString m63337j(MapperConfig mapperConfig) {
        SerializableString serializedString = this.f70175d;
        if (serializedString == null) {
            serializedString = mapperConfig == null ? new SerializedString(this.f70173b) : mapperConfig.m63505d(this.f70173b);
            this.f70175d = serializedString;
        }
        return serializedString;
    }

    /* JADX INFO: renamed from: k */
    public PropertyName m63338k(String str) {
        if (str == null) {
            str = "";
        }
        return str.equals(this.f70173b) ? this : new PropertyName(str, this.f70174c);
    }

    public String toString() {
        if (this.f70174c == null) {
            return this.f70173b;
        }
        return "{" + this.f70174c + "}" + this.f70173b;
    }
}
