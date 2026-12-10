package com.dynatrace.android.agent;

import com.dynatrace.android.agent.util.Utility;
import com.kursx.smartbook.p211db.model.Word;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class CalloutTable {

    /* JADX INFO: renamed from: d */
    private static final String f68366d = Global.f68522a + "CalloutTable";

    /* JADX INFO: renamed from: a */
    private long f68367a;

    /* JADX INFO: renamed from: c */
    private List f68369c = new ArrayList();

    /* JADX INFO: renamed from: b */
    private long f68368b = 0;

    private class CTElement {

        /* JADX INFO: renamed from: a */
        private String f68370a;

        /* JADX INFO: renamed from: b */
        private long f68371b;

        public CTElement(CustomSegment customSegment, long j3) {
            this.f68370a = customSegment.m60978k() + customSegment.hashCode();
            this.f68371b = j3;
        }

        /* JADX INFO: renamed from: b */
        static /* synthetic */ long m60890b(CTElement cTElement) {
            long j3 = cTElement.f68371b - 1;
            cTElement.f68371b = j3;
            return j3;
        }

        /* JADX INFO: renamed from: c */
        static /* synthetic */ long m60891c(CTElement cTElement, long j3) {
            long j4 = cTElement.f68371b + j3;
            cTElement.f68371b = j4;
            return j4;
        }

        /* JADX INFO: renamed from: d */
        static /* synthetic */ long m60892d(CTElement cTElement, long j3) {
            long j4 = cTElement.f68371b - j3;
            cTElement.f68371b = j4;
            return j4;
        }
    }

    public CalloutTable(int i3) {
        this.f68367a = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m60883a(CustomSegment customSegment) {
        if (customSegment == null) {
            return;
        }
        if (Global.f68523b) {
            Utility.m61509r(f68366d, String.format("Add segment %s (id=%d pid=%d) currTimeout=%s", customSegment.m60978k() + customSegment.hashCode(), Long.valueOf(customSegment.m60985r()), Long.valueOf(customSegment.m60980m()), Long.valueOf(this.f68368b)));
        }
        synchronized (this.f68369c) {
            try {
                long j3 = this.f68367a - this.f68368b;
                for (int i3 = 0; i3 < this.f68369c.size(); i3++) {
                    if (((CTElement) this.f68369c.get(i3)).f68371b >= j3) {
                        CTElement.m60892d((CTElement) this.f68369c.get(i3), j3);
                        this.f68369c.add(i3, new CTElement(customSegment, j3));
                        return;
                    }
                    j3 -= ((CTElement) this.f68369c.get(i3)).f68371b;
                }
                this.f68369c.add(new CTElement(customSegment, j3));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m60884b() {
        synchronized (this.f68369c) {
            try {
                if (this.f68369c.size() > 0) {
                    return;
                }
                if (this.f68368b == 0) {
                    this.f68368b = this.f68367a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m60885c(long j3) {
        synchronized (this.f68369c) {
            try {
                if (j3 == this.f68367a) {
                    return;
                }
                this.f68367a = j3;
                if (this.f68368b > j3) {
                    if (this.f68369c.size() > 0) {
                        CTElement.m60891c((CTElement) this.f68369c.get(0), this.f68368b - j3);
                    }
                    this.f68368b = j3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m60886d() {
        synchronized (this.f68369c) {
            try {
                long j3 = this.f68368b;
                boolean z2 = true;
                if (j3 > 0) {
                    long j4 = j3 - 1;
                    this.f68368b = j4;
                    if (j4 != 0) {
                        z2 = false;
                    }
                    return z2;
                }
                if (this.f68369c.size() <= 0 || CTElement.m60890b((CTElement) this.f68369c.get(0)) != 0) {
                    return false;
                }
                do {
                    this.f68369c.remove(0);
                    if (this.f68369c.size() <= 0) {
                        break;
                    }
                } while (((CTElement) this.f68369c.get(0)).f68371b == 0);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m60887e() {
        synchronized (this.f68369c) {
            this.f68369c.clear();
            this.f68368b = 0L;
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m60888f(CustomSegment customSegment) {
        if (customSegment == null) {
            return false;
        }
        String str = customSegment.m60978k() + customSegment.hashCode();
        synchronized (this.f68369c) {
            for (int i3 = 0; i3 < this.f68369c.size(); i3++) {
                try {
                    if (((CTElement) this.f68369c.get(i3)).f68370a.equals(str)) {
                        int i4 = i3 + 1;
                        if (i4 < this.f68369c.size()) {
                            CTElement.m60891c((CTElement) this.f68369c.get(i4), ((CTElement) this.f68369c.get(i3)).f68371b);
                        } else if (this.f68368b == 0) {
                            this.f68368b = ((CTElement) this.f68369c.get(i3)).f68371b;
                        }
                        return this.f68369c.remove(i3) != null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return false;
        }
    }

    public String toString() {
        String str = this.f68368b + Word.TAGS_SPLITTER;
        for (int i3 = 0; i3 < this.f68369c.size(); i3++) {
            str = str + ((CTElement) this.f68369c.get(i3)).f68371b + Word.TAGS_SPLITTER;
        }
        return str;
    }
}
