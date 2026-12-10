package nl.siegmann.epublib.domain;

import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Serializable;
import java.util.UUID;
import nl.siegmann.epublib.util.StringUtil;

/* JADX INFO: loaded from: classes.dex */
public class Identifier implements Serializable {

    /* JADX INFO: renamed from: b */
    private boolean f183984b;

    /* JADX INFO: renamed from: c */
    private String f183985c;

    /* JADX INFO: renamed from: d */
    private String f183986d;

    public interface Scheme {
    }

    public Identifier() {
        this(IronSourceConstants.TYPE_UUID, UUID.randomUUID().toString());
    }

    public Identifier(String str, String str2) {
        this.f183984b = false;
        this.f183985c = str;
        this.f183986d = str2;
    }

    /* JADX INFO: renamed from: a */
    public void m161767a(boolean z2) {
        this.f183984b = z2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Identifier)) {
            return false;
        }
        Identifier identifier = (Identifier) obj;
        return StringUtil.m161900e(this.f183985c, identifier.f183985c) && StringUtil.m161900e(this.f183986d, identifier.f183986d);
    }

    public int hashCode() {
        return StringUtil.m161897b(this.f183985c).hashCode() ^ StringUtil.m161897b(this.f183986d).hashCode();
    }

    public String toString() {
        if (StringUtil.m161902g(this.f183985c)) {
            return "" + this.f183986d;
        }
        return "" + this.f183985c + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f183986d;
    }
}
