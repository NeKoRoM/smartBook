package com.json;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.json.mediationsdk.C13784p;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.IronSourceSegment;
import com.json.mediationsdk.events.ISErrorListener;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.m7 */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC13734m7 implements InterfaceC13513ge {

    /* JADX INFO: renamed from: A */
    private int[] f101251A;

    /* JADX INFO: renamed from: B */
    private int[] f101252B;

    /* JADX INFO: renamed from: C */
    private int[] f101253C;

    /* JADX INFO: renamed from: G */
    int f101257G;

    /* JADX INFO: renamed from: H */
    String f101258H;

    /* JADX INFO: renamed from: I */
    String f101259I;

    /* JADX INFO: renamed from: J */
    Set<Integer> f101260J;

    /* JADX INFO: renamed from: K */
    private HandlerThreadC13738mb f101261K;

    /* JADX INFO: renamed from: L */
    private IronSourceSegment f101262L;

    /* JADX INFO: renamed from: M */
    private C13408dr f101263M;

    /* JADX INFO: renamed from: N */
    private ISErrorListener f101264N;

    /* JADX INFO: renamed from: l */
    private boolean f101277l;

    /* JADX INFO: renamed from: p */
    private C13941q9 f101281p;

    /* JADX INFO: renamed from: q */
    private AbstractC13417e f101282q;

    /* JADX INFO: renamed from: r */
    private ArrayList<C13657kb> f101283r;

    /* JADX INFO: renamed from: t */
    private int f101285t;

    /* JADX INFO: renamed from: u */
    private InterfaceC13625jg f101286u;

    /* JADX INFO: renamed from: v */
    private Context f101287v;

    /* JADX INFO: renamed from: z */
    private int[] f101291z;

    /* JADX INFO: renamed from: a */
    final int f101266a = 1;

    /* JADX INFO: renamed from: b */
    final int f101267b = 100;

    /* JADX INFO: renamed from: c */
    final int f101268c = 5000;

    /* JADX INFO: renamed from: d */
    final int f101269d = 90000;

    /* JADX INFO: renamed from: e */
    final int f101270e = 1024;

    /* JADX INFO: renamed from: f */
    final int f101271f = 5;

    /* JADX INFO: renamed from: g */
    final String f101272g = "supersonic_sdk.db";

    /* JADX INFO: renamed from: h */
    final String f101273h = IronSourceConstants.EVENTS_PROVIDER;

    /* JADX INFO: renamed from: i */
    final String f101274i = "placement";

    /* JADX INFO: renamed from: j */
    private final String f101275j = C12918ad.f95494x0;

    /* JADX INFO: renamed from: k */
    private final String f101276k = C12918ad.f95402I0;

    /* JADX INFO: renamed from: m */
    private boolean f101278m = false;

    /* JADX INFO: renamed from: n */
    private boolean f101279n = false;

    /* JADX INFO: renamed from: o */
    private int f101280o = -1;

    /* JADX INFO: renamed from: s */
    private boolean f101284s = true;

    /* JADX INFO: renamed from: w */
    private int f101288w = 100;

    /* JADX INFO: renamed from: x */
    private int f101289x = 5000;

    /* JADX INFO: renamed from: y */
    private int f101290y = 1;

    /* JADX INFO: renamed from: D */
    private Map<String, String> f101254D = new HashMap();

    /* JADX INFO: renamed from: E */
    private Map<String, String> f101255E = new HashMap();

    /* JADX INFO: renamed from: F */
    private String f101256F = "";

    /* JADX INFO: renamed from: O */
    private final Object f101265O = new Object();

    /* JADX INFO: renamed from: com.ironsource.m7$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC13734m7.this.m96052a();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m7$b */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13657kb f101293a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ IronSource.AD_UNIT f101294b;

        b(C13657kb c13657kb, IronSource.AD_UNIT ad_unit) {
            this.f101293a = c13657kb;
            this.f101294b = ad_unit;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f101293a.m95695a("eventSessionId", AbstractC13734m7.this.f101286u.mo95501b());
            this.f101293a.m95695a("essn", Integer.valueOf(AbstractC13734m7.this.f101286u.mo95502c()));
            String connectionType = IronSourceUtils.getConnectionType(AbstractC13734m7.this.f101287v);
            if (AbstractC13734m7.this.mo96103g(this.f101293a)) {
                this.f101293a.m95695a(C14170v8.i.f104277t, connectionType);
            }
            if (AbstractC13734m7.this.m96064a(connectionType, this.f101293a)) {
                C13657kb c13657kb = this.f101293a;
                c13657kb.m95693a(AbstractC13734m7.this.m96066b(c13657kb));
            }
            String strM97839d = C14014s8.m97839d(AbstractC13734m7.this.f101287v);
            if (strM97839d != null) {
                this.f101293a.m95695a(C14170v8.i.f104278u, strM97839d);
            }
            int iM96046a = AbstractC13734m7.this.m96046a(this.f101293a.m95697c(), this.f101294b);
            if (iM96046a != e.NOT_SUPPORTED.m96109a()) {
                this.f101293a.m95695a("adUnit", Integer.valueOf(iM96046a));
            }
            AbstractC13734m7.this.m96053a(this.f101293a, "reason");
            AbstractC13734m7.this.m96053a(this.f101293a, IronSourceConstants.EVENTS_EXT1);
            if (!AbstractC13734m7.this.f101255E.isEmpty()) {
                for (Map.Entry entry : AbstractC13734m7.this.f101255E.entrySet()) {
                    if (!this.f101293a.m95696b().has((String) entry.getKey()) && entry.getKey() != "eventId" && entry.getKey() != "timestamp") {
                        this.f101293a.m95695a((String) entry.getKey(), entry.getValue());
                    }
                }
            }
            if (AbstractC13734m7.this.m96082i(this.f101293a)) {
                if (AbstractC13734m7.this.mo96105h(this.f101293a) && !AbstractC13734m7.this.m96074e(this.f101293a)) {
                    this.f101293a.m95695a("sessionDepth", Integer.valueOf(AbstractC13734m7.this.mo95519c(this.f101293a)));
                }
                if (AbstractC13734m7.this.mo95524j(this.f101293a)) {
                    AbstractC13734m7.this.mo95523f(this.f101293a);
                }
                long jMo95500a = AbstractC13734m7.this.f101286u.mo95500a();
                if (jMo95500a > 0) {
                    this.f101293a.m95695a("firstSessionTimestamp", Long.valueOf(jMo95500a));
                }
                IronLog.EVENT.verbose(this.f101293a.toString());
                AbstractC13734m7.this.f101283r.add(this.f101293a);
                AbstractC13734m7.m96073d(AbstractC13734m7.this);
            }
            AbstractC13734m7 abstractC13734m7 = AbstractC13734m7.this;
            boolean zM96058a = abstractC13734m7.m96065a(abstractC13734m7.f101252B) ? AbstractC13734m7.this.m96058a(this.f101293a.m95697c(), AbstractC13734m7.this.f101252B) : AbstractC13734m7.this.mo95521d(this.f101293a);
            if (!AbstractC13734m7.this.f101278m && zM96058a) {
                AbstractC13734m7.this.f101278m = true;
            }
            if (AbstractC13734m7.this.f101281p != null) {
                if (AbstractC13734m7.this.m96079g()) {
                    AbstractC13734m7.this.m96076f();
                    return;
                }
                AbstractC13734m7 abstractC13734m8 = AbstractC13734m7.this;
                if (abstractC13734m8.m96070b((ArrayList<C13657kb>) abstractC13734m8.f101283r) || zM96058a) {
                    AbstractC13734m7.this.m96052a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m7$c */
    /* JADX INFO: loaded from: classes3.dex */
    class c implements InterfaceC13550he {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m96107b(InterfaceC13550he.a aVar) {
            try {
                if (aVar.m95159c()) {
                    ArrayList<C13657kb> arrayListMo95357a = AbstractC13734m7.this.f101281p.mo95357a(AbstractC13734m7.this.f101259I);
                    AbstractC13734m7.this.f101285t = arrayListMo95357a.size() + AbstractC13734m7.this.f101283r.size();
                } else {
                    IronLog.INTERNAL.error("Failed to send events. Saving them back to storage.");
                    AbstractC13734m7.this.mo96094a(AbstractC13734m7.this.m96051a(aVar.m95158b(), aVar.m95157a()));
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                if (AbstractC13734m7.this.f101264N != null) {
                    AbstractC13734m7.this.f101264N.onError(new IllegalStateException("Error on sending data ", e3));
                }
            }
            m96108a(aVar.m95158b());
        }

        @Override // com.json.InterfaceC13550he
        /* JADX INFO: renamed from: a */
        public synchronized void mo95153a(final InterfaceC13550he.a aVar) {
            AbstractC13734m7.this.f101261K.m96166a(new Runnable() { // from class: com.ironsource.yx
                @Override // java.lang.Runnable
                public final void run() {
                    this.f104791b.m96107b(aVar);
                }
            });
        }

        /* JADX INFO: renamed from: a */
        public void m96108a(ArrayList<C13657kb> arrayList) {
            if (arrayList != null) {
                try {
                    arrayList.clear();
                } catch (Exception e3) {
                    C13582i9.m95343d().m95345a(e3);
                    IronLog.INTERNAL.error("clearData exception: " + e3.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m7$d */
    /* JADX INFO: loaded from: classes12.dex */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC13734m7.this.m96076f();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m7$e */
    /* JADX INFO: loaded from: classes2.dex */
    public enum e {
        NOT_SUPPORTED(-1),
        INTERSTITIAL(2),
        REWARDED_VIDEO(3),
        NATIVE_AD(4),
        BANNER(8);


        /* JADX INFO: renamed from: a */
        private int f101304a;

        e(int i3) {
            this.f101304a = i3;
        }

        /* JADX INFO: renamed from: a */
        public int m96109a() {
            return this.f101304a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m96046a(int i3, @Nullable IronSource.AD_UNIT ad_unit) {
        e eVar;
        int iM96109a = e.NOT_SUPPORTED.m96109a();
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO || ((i3 >= 1000 && i3 < 2000) || (i3 >= 91000 && i3 < 92000))) {
            eVar = e.REWARDED_VIDEO;
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL || ((i3 >= 2000 && i3 < 3000) || (i3 >= 92000 && i3 < 93000))) {
            eVar = e.INTERSTITIAL;
        } else if (ad_unit == IronSource.AD_UNIT.BANNER || ((i3 >= 3000 && i3 < 4000) || (i3 >= 93000 && i3 < 94000))) {
            eVar = e.BANNER;
        } else {
            if (ad_unit != IronSource.AD_UNIT.NATIVE_AD && ((i3 < 4000 || i3 >= 5000) && (i3 < 94000 || i3 >= 95000))) {
                return iM96109a;
            }
            eVar = e.NATIVE_AD;
        }
        return eVar.m96109a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public ArrayList<C13657kb> m96051a(ArrayList<C13657kb> arrayList, String str) {
        String strM96087a = m96087a(str, 1024);
        Iterator<C13657kb> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m95694a(strM96087a);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96052a() {
        synchronized (this.f101265O) {
            this.f101281p.mo95358a(this.f101283r, this.f101259I);
            this.f101283r.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96053a(C13657kb c13657kb, String str) {
        m96054a(c13657kb, str, 1024);
    }

    /* JADX INFO: renamed from: a */
    private void m96054a(C13657kb c13657kb, String str, int i3) {
        JSONObject jSONObjectM95696b = c13657kb.m95696b();
        if (jSONObjectM95696b == null || !jSONObjectM95696b.has(str)) {
            return;
        }
        try {
            c13657kb.m95695a(str, m96087a(jSONObjectM95696b.optString(str, null), i3));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m96057a(JSONObject jSONObject) {
        try {
            IronSourceSegment ironSourceSegment = this.f101262L;
            if (ironSourceSegment != null) {
                if (ironSourceSegment.getAge() > 0) {
                    jSONObject.put(IronSourceSegment.AGE, this.f101262L.getAge());
                }
                if (!TextUtils.isEmpty(this.f101262L.getGender())) {
                    jSONObject.put(IronSourceSegment.GENDER, this.f101262L.getGender());
                }
                if (this.f101262L.getLevel() > 0) {
                    jSONObject.put(IronSourceSegment.LEVEL, this.f101262L.getLevel());
                }
                if (this.f101262L.getIsPaying() != null) {
                    jSONObject.put(IronSourceSegment.PAYING, this.f101262L.getIsPaying().get());
                }
                if (this.f101262L.getIapt() > 0.0d) {
                    jSONObject.put(IronSourceSegment.IAPT, this.f101262L.getIapt());
                }
                if (this.f101262L.getUcd() > 0) {
                    jSONObject.put(IronSourceSegment.USER_CREATION_DATE, this.f101262L.getUcd());
                }
            }
            C13408dr c13408dr = this.f101263M;
            if (c13408dr != null) {
                String strM94326b = c13408dr.m94326b();
                if (!TextUtils.isEmpty(strM94326b)) {
                    jSONObject.put("segmentId", strM94326b);
                }
                JSONObject jSONObjectM94325a = this.f101263M.m94325a();
                Iterator<String> itKeys = jSONObjectM94325a.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectM94325a.get(next));
                }
            }
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m96058a(int i3, int[] iArr) {
        if (!m96065a(iArr)) {
            return false;
        }
        for (int i4 : iArr) {
            if (i3 == i4) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized boolean m96064a(String str, C13657kb c13657kb) {
        try {
            if (str.equalsIgnoreCase("none")) {
                return m96065a(this.f101253C) ? m96058a(c13657kb.m95697c(), this.f101253C) : this.f101260J.contains(Integer.valueOf(c13657kb.m95697c()));
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m96065a(int[] iArr) {
        return iArr != null && iArr.length > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public synchronized int m96066b(C13657kb c13657kb) {
        return c13657kb.m95697c() + 90000;
    }

    /* JADX INFO: renamed from: b */
    private void m96068b(String str) {
        AbstractC13417e abstractC13417e = this.f101282q;
        if (abstractC13417e == null || !abstractC13417e.mo94346c().equals(str)) {
            this.f101282q = C13980rb.m97711a(str, this.f101257G);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m96070b(ArrayList<C13657kb> arrayList) {
        return arrayList != null && arrayList.size() >= this.f101290y;
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ int m96073d(AbstractC13734m7 abstractC13734m7) {
        int i3 = abstractC13734m7.f101285t;
        abstractC13734m7.f101285t = i3 + 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public boolean m96074e(C13657kb c13657kb) {
        JSONObject jSONObjectM95696b = c13657kb.m95696b();
        if (jSONObjectM95696b == null) {
            return false;
        }
        return jSONObjectM95696b.has("sessionDepth");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: f */
    public void m96076f() {
        ArrayList<C13657kb> arrayListMo95357a;
        try {
            this.f101278m = false;
            ArrayList<C13657kb> arrayList = new ArrayList<>();
            try {
                synchronized (this.f101265O) {
                    arrayListMo95357a = this.f101281p.mo95357a(this.f101259I);
                    this.f101281p.mo95359b(this.f101259I);
                }
                InterfaceC13869ob.c cVar = new InterfaceC13869ob.c(new InterfaceC13869ob.a(arrayListMo95357a, this.f101283r), this.f101289x);
                this.f101281p.mo95358a(cVar.m97216a(), this.f101259I);
                arrayList.addAll(cVar.m97217b());
            } catch (Throwable th) {
                C13582i9.m95343d().m95345a(th);
                IronLog.INTERNAL.error("CombinedEventList exception: " + th.getMessage());
                ISErrorListener iSErrorListener = this.f101264N;
                if (iSErrorListener != null) {
                    iSErrorListener.onError(new IllegalStateException("Combined event exception: ", th));
                }
                arrayList.clear();
                arrayList.addAll(this.f101283r);
            }
            if (arrayList.size() > 0) {
                this.f101283r.clear();
                this.f101285t = 0;
                JSONObject jSONObjectM98937b = C14248xc.m98933a().m98937b();
                try {
                    m96057a(jSONObjectM98937b);
                    String strM96097b = m96097b();
                    if (!TextUtils.isEmpty(strM96097b)) {
                        jSONObjectM98937b.put(C12918ad.f95494x0, strM96097b);
                    }
                    String strM96659q = C13784p.m96581m().m96659q();
                    if (!TextUtils.isEmpty(strM96659q)) {
                        jSONObjectM98937b.put(C12918ad.f95402I0, strM96659q);
                    }
                    Map<String, String> mapM96099c = m96099c();
                    if (!mapM96099c.isEmpty()) {
                        for (Map.Entry<String, String> entry : mapM96099c.entrySet()) {
                            if (!jSONObjectM98937b.has(entry.getKey())) {
                                jSONObjectM98937b.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    JSONObject jSONObjectM98378a = new C14099tb().m98378a();
                    Iterator<String> itKeys = jSONObjectM98378a.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObjectM98937b.put(next, jSONObjectM98378a.get(next));
                    }
                } catch (Throwable th2) {
                    C13582i9.m95343d().m95345a(th2);
                    IronLog.INTERNAL.error("Exception while building the event general properties: " + th2.getMessage());
                }
                String strMo94341a = this.f101282q.mo94341a(arrayList, jSONObjectM98937b);
                if (TextUtils.isEmpty(strMo94341a)) {
                    IronLog.INTERNAL.error("Failed to parse events.");
                    ISErrorListener iSErrorListener2 = this.f101264N;
                    if (iSErrorListener2 != null) {
                        iSErrorListener2.onError(new IllegalStateException("Event parse failed"));
                        return;
                    }
                    return;
                }
                if (this.f101279n) {
                    try {
                        strMo94341a = Base64.encodeToString(C14069si.m98238a(strMo94341a, this.f101280o), 0);
                    } catch (Exception e3) {
                        C13582i9.m95343d().m95345a(e3);
                        ISErrorListener iSErrorListener3 = this.f101264N;
                        if (iSErrorListener3 != null) {
                            iSErrorListener3.onError(new IllegalStateException("Error on compression: ", e3));
                        }
                    }
                }
                C13718ls.f101153a.m95970a(new RunnableC14136ub(new c(), strMo94341a, this.f101282q.m94345b(), arrayList));
            }
        } catch (Throwable th3) {
            C13582i9.m95343d().m95345a(th3);
            IronLog.INTERNAL.error("Send event exception: " + th3.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public boolean m96079g() {
        return (this.f101285t >= this.f101288w || this.f101278m) && this.f101277l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public boolean m96082i(C13657kb c13657kb) {
        if (c13657kb == null) {
            return false;
        }
        if (m96065a(this.f101291z)) {
            return true ^ m96058a(c13657kb.m95697c(), this.f101291z);
        }
        if (m96065a(this.f101251A)) {
            return m96058a(c13657kb.m95697c(), this.f101251A);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    String m96087a(String str, int i3) {
        return (TextUtils.isEmpty(str) || str.length() <= i3) ? str : str.substring(0, i3);
    }

    @Override // com.json.InterfaceC13513ge
    /* JADX INFO: renamed from: a */
    public void mo94817a(int i3) {
        if (i3 > 0) {
            this.f101289x = i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m96088a(Context context, IronSourceSegment ironSourceSegment) {
        String defaultEventsFormatterType = IronSourceUtils.getDefaultEventsFormatterType(context, this.f101259I, this.f101258H);
        this.f101258H = defaultEventsFormatterType;
        m96068b(defaultEventsFormatterType);
        this.f101282q.m94344a(IronSourceUtils.getDefaultEventsURL(context, this.f101259I, null));
        this.f101281p = C13941q9.m97593a(context, "supersonic_sdk.db", 5);
        this.f101261K.m96166a(new a());
        this.f101291z = IronSourceUtils.getDefaultOptOutEvents(context, this.f101259I);
        this.f101251A = IronSourceUtils.getDefaultOptInEvents(context, this.f101259I);
        this.f101252B = IronSourceUtils.getDefaultTriggerEvents(context, this.f101259I);
        this.f101253C = IronSourceUtils.getDefaultNonConnectivityEvents(context, this.f101259I);
        this.f101262L = ironSourceSegment;
        this.f101287v = context;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m96089a(C13408dr c13408dr) {
        this.f101263M = c13408dr;
    }

    @Override // com.json.InterfaceC13513ge
    /* JADX INFO: renamed from: a */
    public synchronized void mo94818a(C13657kb c13657kb) {
        m96090a(c13657kb, (IronSource.AD_UNIT) null);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m96090a(C13657kb c13657kb, @Nullable IronSource.AD_UNIT ad_unit) {
        if (c13657kb != null) {
            if (this.f101284s) {
                this.f101261K.m96166a(new b(c13657kb, ad_unit));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96091a(IronSourceSegment ironSourceSegment) {
        this.f101262L = ironSourceSegment;
    }

    /* JADX INFO: renamed from: a */
    public void m96092a(ISErrorListener iSErrorListener) {
        this.f101264N = iSErrorListener;
    }

    /* JADX INFO: renamed from: a */
    public void m96093a(String str) {
        this.f101256F = str;
    }

    @Override // com.json.InterfaceC13513ge
    /* JADX INFO: renamed from: a */
    public void mo94819a(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f101258H = str;
        IronSourceUtils.saveDefaultEventsFormatterType(context, this.f101259I, str);
        m96068b(str);
    }

    /* JADX INFO: renamed from: a */
    protected void mo96094a(ArrayList<C13657kb> arrayList) {
        if (arrayList != null) {
            synchronized (this.f101265O) {
                this.f101281p.mo95358a(arrayList, this.f101259I);
                this.f101285t = this.f101281p.mo95357a(this.f101259I).size() + this.f101283r.size();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96095a(Map<String, String> map) {
        this.f101254D.putAll(map);
    }

    /* JADX INFO: renamed from: a */
    public void m96096a(Map<String, Object> map, int i3, String str) {
        map.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(i3));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        map.put(IronSourceConstants.AUCTION_FALLBACK, str);
    }

    @Override // com.json.InterfaceC13513ge
    /* JADX INFO: renamed from: a */
    public void mo94820a(boolean z2) {
        this.f101279n = z2;
    }

    @Override // com.json.InterfaceC13513ge
    /* JADX INFO: renamed from: a */
    public void mo94821a(int[] iArr, Context context) {
        this.f101251A = iArr;
        IronSourceUtils.saveDefaultOptInEvents(context, this.f101259I, iArr);
    }

    /* JADX INFO: renamed from: b */
    public String m96097b() {
        return this.f101256F;
    }

    @Override // com.json.InterfaceC13513ge
    /* JADX INFO: renamed from: b */
    public void mo94822b(int i3) {
        if (i3 > 0) {
            this.f101288w = i3;
        }
    }

    @Override // com.json.InterfaceC13513ge
    /* JADX INFO: renamed from: b */
    public void mo94823b(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AbstractC13417e abstractC13417e = this.f101282q;
        if (abstractC13417e != null) {
            abstractC13417e.m94344a(str);
        }
        IronSourceUtils.saveDefaultEventsURL(context, this.f101259I, str);
    }

    /* JADX INFO: renamed from: b */
    public void m96098b(Map<String, String> map) {
        this.f101255E.putAll(map);
    }

    @Override // com.json.InterfaceC13513ge
    /* JADX INFO: renamed from: b */
    public void mo94824b(boolean z2) {
        this.f101284s = z2;
    }

    @Override // com.json.InterfaceC13513ge
    /* JADX INFO: renamed from: b */
    public void mo94825b(int[] iArr, Context context) {
        this.f101252B = iArr;
        IronSourceUtils.saveDefaultTriggerEvents(context, this.f101259I, iArr);
    }

    /* JADX INFO: renamed from: c */
    protected abstract int mo95519c(C13657kb c13657kb);

    /* JADX INFO: renamed from: c */
    public Map<String, String> m96099c() {
        return this.f101254D;
    }

    @Override // com.json.InterfaceC13513ge
    /* JADX INFO: renamed from: c */
    public void mo94826c(int i3) {
        if (i3 > 0) {
            this.f101290y = i3;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m96100c(boolean z2) {
        this.f101277l = z2;
    }

    @Override // com.json.InterfaceC13513ge
    /* JADX INFO: renamed from: c */
    public void mo94827c(int[] iArr, Context context) {
        this.f101291z = iArr;
        IronSourceUtils.saveDefaultOptOutEvents(context, this.f101259I, iArr);
    }

    /* JADX INFO: renamed from: d */
    abstract void mo95520d();

    @Override // com.json.InterfaceC13513ge
    /* JADX INFO: renamed from: d */
    public void mo94828d(int i3) {
        this.f101280o = i3;
    }

    @Override // com.json.InterfaceC13513ge
    /* JADX INFO: renamed from: d */
    public void mo94829d(int[] iArr, Context context) {
        this.f101253C = iArr;
        IronSourceUtils.saveDefaultNonConnectivityEvents(context, this.f101259I, iArr);
    }

    /* JADX INFO: renamed from: d */
    protected abstract boolean mo95521d(C13657kb c13657kb);

    /* JADX INFO: renamed from: e */
    protected abstract String mo95522e(int i3);

    /* JADX INFO: renamed from: e */
    void m96101e() {
        this.f101283r = new ArrayList<>();
        this.f101285t = 0;
        this.f101282q = C13980rb.m97711a(this.f101258H, this.f101257G);
        HandlerThreadC13738mb handlerThreadC13738mb = new HandlerThreadC13738mb(this.f101259I + "EventThread");
        this.f101261K = handlerThreadC13738mb;
        handlerThreadC13738mb.start();
        this.f101261K.m96165a();
        this.f101286u = C13439el.m94407N().mo94424h();
        this.f101260J = new HashSet();
        mo95520d();
    }

    /* JADX INFO: renamed from: f */
    protected int m96102f(int i3) {
        return m96046a(i3, (IronSource.AD_UNIT) null);
    }

    /* JADX INFO: renamed from: f */
    protected abstract void mo95523f(C13657kb c13657kb);

    /* JADX INFO: renamed from: g */
    protected boolean mo96103g(C13657kb c13657kb) {
        return (c13657kb.m95697c() == 40 || c13657kb.m95697c() == 41 || c13657kb.m95697c() == 50 || c13657kb.m95697c() == 51 || c13657kb.m95697c() == 52) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public void m96104h() {
        this.f101261K.m96166a(new d());
    }

    /* JADX INFO: renamed from: h */
    protected boolean mo96105h(C13657kb c13657kb) {
        return (c13657kb.m95697c() == 14 || c13657kb.m95697c() == 114 || c13657kb.m95697c() == 514 || c13657kb.m95697c() == 515 || c13657kb.m95697c() == 516 || c13657kb.m95697c() == 140 || c13657kb.m95697c() == 40 || c13657kb.m95697c() == 41 || c13657kb.m95697c() == 50 || c13657kb.m95697c() == 51 || c13657kb.m95697c() == 52) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    protected abstract boolean mo95524j(C13657kb c13657kb);
}
