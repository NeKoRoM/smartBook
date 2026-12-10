package androidx.constraintlayout.core.dsl;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public abstract class Chain extends Helper {

    /* JADX INFO: renamed from: f */
    protected static final Map f31922f;

    /* JADX INFO: loaded from: classes.dex */
    public class Anchor {

        /* JADX INFO: renamed from: a */
        Constraint.Anchor f31923a;

        /* JADX INFO: renamed from: b */
        int f31924b;

        /* JADX INFO: renamed from: c */
        int f31925c;

        public String toString() {
            StringBuilder sb = new StringBuilder(C14170v8.i.f104246d);
            if (this.f31923a != null) {
                sb.append("'");
                sb.append(this.f31923a.m24471b());
                sb.append("',");
                sb.append("'");
                sb.append(this.f31923a.f31968a.toString().toLowerCase());
                sb.append("'");
            }
            if (this.f31924b != 0) {
                sb.append(StringUtils.COMMA);
                sb.append(this.f31924b);
            }
            if (this.f31925c != Integer.MIN_VALUE) {
                if (this.f31924b == 0) {
                    sb.append(",0,");
                    sb.append(this.f31925c);
                } else {
                    sb.append(StringUtils.COMMA);
                    sb.append(this.f31925c);
                }
            }
            sb.append(C14170v8.i.f104248e);
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public enum Style {
        PACKED,
        SPREAD,
        SPREAD_INSIDE
    }

    static {
        HashMap map = new HashMap();
        f31922f = map;
        map.put(Style.SPREAD, "'spread'");
        map.put(Style.SPREAD_INSIDE, "'spread_inside'");
        map.put(Style.PACKED, "'packed'");
    }
}
