package androidx.constraintlayout.core.dsl;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Constraint {

    /* JADX INFO: renamed from: J */
    public static final Constraint f31930J = new Constraint("parent");

    /* JADX INFO: renamed from: K */
    static int f31931K = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: L */
    static Map f31932L;

    /* JADX INFO: renamed from: A */
    private int f31933A;

    /* JADX INFO: renamed from: B */
    private int f31934B;

    /* JADX INFO: renamed from: C */
    private int f31935C;

    /* JADX INFO: renamed from: D */
    private int f31936D;

    /* JADX INFO: renamed from: E */
    private float f31937E;

    /* JADX INFO: renamed from: F */
    private float f31938F;

    /* JADX INFO: renamed from: G */
    private String[] f31939G;

    /* JADX INFO: renamed from: H */
    private boolean f31940H;

    /* JADX INFO: renamed from: I */
    private boolean f31941I;

    /* JADX INFO: renamed from: a */
    private final String f31942a;

    /* JADX INFO: renamed from: b */
    String f31943b = null;

    /* JADX INFO: renamed from: c */
    String f31944c = null;

    /* JADX INFO: renamed from: d */
    private HAnchor f31945d = new HAnchor(HSide.LEFT);

    /* JADX INFO: renamed from: e */
    private HAnchor f31946e = new HAnchor(HSide.RIGHT);

    /* JADX INFO: renamed from: f */
    private VAnchor f31947f = new VAnchor(VSide.TOP);

    /* JADX INFO: renamed from: g */
    private VAnchor f31948g = new VAnchor(VSide.BOTTOM);

    /* JADX INFO: renamed from: h */
    private HAnchor f31949h = new HAnchor(HSide.START);

    /* JADX INFO: renamed from: i */
    private HAnchor f31950i = new HAnchor(HSide.END);

    /* JADX INFO: renamed from: j */
    private VAnchor f31951j = new VAnchor(VSide.BASELINE);

    /* JADX INFO: renamed from: k */
    private int f31952k;

    /* JADX INFO: renamed from: l */
    private int f31953l;

    /* JADX INFO: renamed from: m */
    private float f31954m;

    /* JADX INFO: renamed from: n */
    private float f31955n;

    /* JADX INFO: renamed from: o */
    private String f31956o;

    /* JADX INFO: renamed from: p */
    private String f31957p;

    /* JADX INFO: renamed from: q */
    private int f31958q;

    /* JADX INFO: renamed from: r */
    private float f31959r;

    /* JADX INFO: renamed from: s */
    private int f31960s;

    /* JADX INFO: renamed from: t */
    private int f31961t;

    /* JADX INFO: renamed from: u */
    private float f31962u;

    /* JADX INFO: renamed from: v */
    private float f31963v;

    /* JADX INFO: renamed from: w */
    private ChainMode f31964w;

    /* JADX INFO: renamed from: x */
    private ChainMode f31965x;

    /* JADX INFO: renamed from: y */
    private Behaviour f31966y;

    /* JADX INFO: renamed from: z */
    private Behaviour f31967z;

    public class Anchor {

        /* JADX INFO: renamed from: a */
        final Side f31968a;

        /* JADX INFO: renamed from: c */
        int f31970c;

        /* JADX INFO: renamed from: b */
        Anchor f31969b = null;

        /* JADX INFO: renamed from: d */
        int f31971d = Integer.MIN_VALUE;

        Anchor(Side side) {
            this.f31968a = side;
        }

        /* JADX INFO: renamed from: a */
        public void m24470a(StringBuilder sb) {
            if (this.f31969b != null) {
                sb.append(this.f31968a.toString().toLowerCase());
                sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                sb.append(this);
                sb.append(",\n");
            }
        }

        /* JADX INFO: renamed from: b */
        public String m24471b() {
            return Constraint.this.f31942a;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(C14170v8.i.f104246d);
            if (this.f31969b != null) {
                sb.append("'");
                sb.append(this.f31969b.m24471b());
                sb.append("',");
                sb.append("'");
                sb.append(this.f31969b.f31968a.toString().toLowerCase());
                sb.append("'");
            }
            if (this.f31970c != 0) {
                sb.append(StringUtils.COMMA);
                sb.append(this.f31970c);
            }
            if (this.f31971d != Integer.MIN_VALUE) {
                if (this.f31970c == 0) {
                    sb.append(",0,");
                    sb.append(this.f31971d);
                } else {
                    sb.append(StringUtils.COMMA);
                    sb.append(this.f31971d);
                }
            }
            sb.append(C14170v8.i.f104248e);
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public enum Behaviour {
        SPREAD,
        WRAP,
        PERCENT,
        RATIO,
        RESOLVED
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum ChainMode {
        SPREAD,
        SPREAD_INSIDE,
        PACKED
    }

    public class HAnchor extends Anchor {
        HAnchor(HSide hSide) {
            super(Side.valueOf(hSide.name()));
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public enum HSide {
        LEFT,
        RIGHT,
        START,
        END
    }

    /* JADX INFO: loaded from: classes14.dex */
    public enum Side {
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        START,
        END,
        BASELINE
    }

    public class VAnchor extends Anchor {
        VAnchor(VSide vSide) {
            super(Side.valueOf(vSide.name()));
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public enum VSide {
        TOP,
        BOTTOM,
        BASELINE
    }

    static {
        HashMap map = new HashMap();
        f31932L = map;
        map.put(ChainMode.SPREAD, "spread");
        f31932L.put(ChainMode.SPREAD_INSIDE, "spread_inside");
        f31932L.put(ChainMode.PACKED, "packed");
    }

    public Constraint(String str) {
        int i3 = f31931K;
        this.f31952k = i3;
        this.f31953l = i3;
        this.f31954m = Float.NaN;
        this.f31955n = Float.NaN;
        this.f31956o = null;
        this.f31957p = null;
        this.f31958q = Integer.MIN_VALUE;
        this.f31959r = Float.NaN;
        this.f31960s = Integer.MIN_VALUE;
        this.f31961t = Integer.MIN_VALUE;
        this.f31962u = Float.NaN;
        this.f31963v = Float.NaN;
        this.f31964w = null;
        this.f31965x = null;
        this.f31966y = null;
        this.f31967z = null;
        this.f31933A = i3;
        this.f31934B = i3;
        this.f31935C = i3;
        this.f31936D = i3;
        this.f31937E = Float.NaN;
        this.f31938F = Float.NaN;
        this.f31939G = null;
        this.f31940H = false;
        this.f31941I = false;
        this.f31942a = str;
    }

    /* JADX INFO: renamed from: b */
    protected void m24468b(StringBuilder sb, String str, float f3) {
        if (Float.isNaN(f3)) {
            return;
        }
        sb.append(str);
        sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb.append(f3);
        sb.append(",\n");
    }

    /* JADX INFO: renamed from: c */
    public String m24469c(String[] strArr) {
        StringBuilder sb = new StringBuilder(C14170v8.i.f104246d);
        int i3 = 0;
        while (i3 < strArr.length) {
            sb.append(i3 == 0 ? "'" : ",'");
            sb.append(strArr[i3]);
            sb.append("'");
            i3++;
        }
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.f31942a + ":{\n");
        this.f31945d.m24470a(sb);
        this.f31946e.m24470a(sb);
        this.f31947f.m24470a(sb);
        this.f31948g.m24470a(sb);
        this.f31949h.m24470a(sb);
        this.f31950i.m24470a(sb);
        this.f31951j.m24470a(sb);
        if (this.f31952k != f31931K) {
            sb.append("width:");
            sb.append(this.f31952k);
            sb.append(",\n");
        }
        if (this.f31953l != f31931K) {
            sb.append("height:");
            sb.append(this.f31953l);
            sb.append(",\n");
        }
        m24468b(sb, "horizontalBias", this.f31954m);
        m24468b(sb, "verticalBias", this.f31955n);
        if (this.f31956o != null) {
            sb.append("dimensionRatio:'");
            sb.append(this.f31956o);
            sb.append("',\n");
        }
        if (this.f31957p != null && (!Float.isNaN(this.f31959r) || this.f31958q != Integer.MIN_VALUE)) {
            sb.append("circular:['");
            sb.append(this.f31957p);
            sb.append("'");
            if (!Float.isNaN(this.f31959r)) {
                sb.append(StringUtils.COMMA);
                sb.append(this.f31959r);
            }
            if (this.f31958q != Integer.MIN_VALUE) {
                if (Float.isNaN(this.f31959r)) {
                    sb.append(",0,");
                    sb.append(this.f31958q);
                } else {
                    sb.append(StringUtils.COMMA);
                    sb.append(this.f31958q);
                }
            }
            sb.append("],\n");
        }
        m24468b(sb, "verticalWeight", this.f31962u);
        m24468b(sb, "horizontalWeight", this.f31963v);
        if (this.f31964w != null) {
            sb.append("horizontalChainStyle:'");
            sb.append((String) f31932L.get(this.f31964w));
            sb.append("',\n");
        }
        if (this.f31965x != null) {
            sb.append("verticalChainStyle:'");
            sb.append((String) f31932L.get(this.f31965x));
            sb.append("',\n");
        }
        if (this.f31966y != null) {
            int i3 = this.f31933A;
            int i4 = f31931K;
            if (i3 == i4 && this.f31935C == i4) {
                sb.append("width:'");
                sb.append(this.f31966y.toString().toLowerCase());
                sb.append("',\n");
            } else {
                sb.append("width:{value:'");
                sb.append(this.f31966y.toString().toLowerCase());
                sb.append("'");
                if (this.f31933A != f31931K) {
                    sb.append(",max:");
                    sb.append(this.f31933A);
                }
                if (this.f31935C != f31931K) {
                    sb.append(",min:");
                    sb.append(this.f31935C);
                }
                sb.append("},\n");
            }
        }
        if (this.f31967z != null) {
            int i5 = this.f31934B;
            int i6 = f31931K;
            if (i5 == i6 && this.f31936D == i6) {
                sb.append("height:'");
                sb.append(this.f31967z.toString().toLowerCase());
                sb.append("',\n");
            } else {
                sb.append("height:{value:'");
                sb.append(this.f31967z.toString().toLowerCase());
                sb.append("'");
                if (this.f31934B != f31931K) {
                    sb.append(",max:");
                    sb.append(this.f31934B);
                }
                if (this.f31936D != f31931K) {
                    sb.append(",min:");
                    sb.append(this.f31936D);
                }
                sb.append("},\n");
            }
        }
        if (!Double.isNaN(this.f31937E)) {
            sb.append("width:'");
            sb.append((int) this.f31937E);
            sb.append("%',\n");
        }
        if (!Double.isNaN(this.f31938F)) {
            sb.append("height:'");
            sb.append((int) this.f31938F);
            sb.append("%',\n");
        }
        if (this.f31939G != null) {
            sb.append("referenceIds:");
            sb.append(m24469c(this.f31939G));
            sb.append(",\n");
        }
        if (this.f31940H) {
            sb.append("constrainedWidth:");
            sb.append(this.f31940H);
            sb.append(",\n");
        }
        if (this.f31941I) {
            sb.append("constrainedHeight:");
            sb.append(this.f31941I);
            sb.append(",\n");
        }
        sb.append("},\n");
        return sb.toString();
    }
}
