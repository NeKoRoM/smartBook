package com.json.adqualitysdk.sdk.p209i;

import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hu */
/* JADX INFO: loaded from: classes7.dex */
public final class C13206hu {

    /* JADX INFO: renamed from: ﻐ */
    private b f98475;

    /* JADX INFO: renamed from: ﾇ */
    private InterfaceC13202hq f98476;

    /* JADX INFO: renamed from: ﾒ */
    private InterfaceC13207hv f98477;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hu$b */
    /* JADX INFO: loaded from: classes3.dex */
    static class b {

        /* JADX INFO: renamed from: ﭸ */
        private Object f98479;

        /* JADX INFO: renamed from: ﻐ */
        private Class f98486;

        /* JADX INFO: renamed from: ﻛ */
        private List<String> f98487;

        /* JADX INFO: renamed from: ｋ */
        private Class f98488;

        /* JADX INFO: renamed from: ﾇ */
        private Class f98489;

        /* JADX INFO: renamed from: ﾒ */
        private int f98490;

        /* JADX INFO: renamed from: ﱡ */
        private int f98483 = -1;

        /* JADX INFO: renamed from: ﻏ */
        private int f98485 = -1;

        /* JADX INFO: renamed from: ﮐ */
        private int f98481 = -1;

        /* JADX INFO: renamed from: ﱟ */
        private int f98482 = -1;

        /* JADX INFO: renamed from: ﺙ */
        private int f98484 = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: ﮉ */
        private int f98480 = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: ﭴ */
        private boolean f98478 = true;

        b() {
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (this.f98490 != bVar.f98490 || this.f98483 != bVar.f98483 || this.f98485 != bVar.f98485 || this.f98481 != bVar.f98481 || this.f98482 != bVar.f98482 || this.f98484 != bVar.f98484 || this.f98480 != bVar.f98480 || this.f98478 != bVar.f98478) {
                    return false;
                }
                Class cls = this.f98488;
                if (cls == null ? bVar.f98488 != null : !cls.equals(bVar.f98488)) {
                    return false;
                }
                Class cls2 = this.f98486;
                if (cls2 == null ? bVar.f98486 != null : !cls2.equals(bVar.f98486)) {
                    return false;
                }
                Class cls3 = this.f98489;
                if (cls3 == null ? bVar.f98489 != null : !cls3.equals(bVar.f98489)) {
                    return false;
                }
                List<String> list = this.f98487;
                if (list == null ? bVar.f98487 != null : !list.equals(bVar.f98487)) {
                    return false;
                }
                Object obj2 = this.f98479;
                Object obj3 = bVar.f98479;
                if (obj2 != null) {
                    return obj2.equals(obj3);
                }
                if (obj3 == null) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Class cls = this.f98488;
            int iHashCode = (cls != null ? cls.hashCode() : 0) * 31;
            Class cls2 = this.f98486;
            int iHashCode2 = (iHashCode + (cls2 != null ? cls2.hashCode() : 0)) * 31;
            Class cls3 = this.f98489;
            int iHashCode3 = (iHashCode2 + (cls3 != null ? cls3.hashCode() : 0)) * 31;
            List<String> list = this.f98487;
            int iHashCode4 = (((((((((((((((((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.f98490) * 31) + this.f98483) * 31) + this.f98485) * 31) + this.f98481) * 31) + this.f98482) * 31) + this.f98484) * 31) + this.f98480) * 31) + (this.f98478 ? 1 : 0)) * 31;
            Object obj = this.f98479;
            return iHashCode4 + (obj != null ? obj.hashCode() : 0);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hu$d */
    /* JADX INFO: loaded from: classes6.dex */
    public static class d {

        /* JADX INFO: renamed from: ｋ */
        private C13206hu f98491 = new C13206hu(0);

        /* JADX INFO: renamed from: ﻏ */
        public final d m92808(int i3) {
            this.f98491.f98475.f98484 = i3;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ */
        public final d m92809(int i3) {
            this.f98491.f98475.f98485 = i3;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ */
        public final d m92810(boolean z2) {
            this.f98491.f98475.f98484 = z2 ? -1 : Integer.MAX_VALUE;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ */
        public final d m92811(int i3) {
            this.f98491.f98475.f98482 = i3;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ */
        public final d m92812(boolean z2) {
            this.f98491.f98475.f98478 = z2;
            return this;
        }

        /* JADX INFO: renamed from: ｋ */
        public final d m92813(int i3) {
            this.f98491.f98475.f98480 = i3;
            return this;
        }

        /* JADX INFO: renamed from: ｋ */
        public final d m92814(boolean z2) {
            this.f98491.f98475.f98480 = z2 ? -1 : Integer.MAX_VALUE;
            return this;
        }

        /* JADX INFO: renamed from: ｋ */
        public final C13206hu m92815(InterfaceC13207hv interfaceC13207hv, InterfaceC13202hq interfaceC13202hq, List<String> list, int i3) {
            this.f98491.f98477 = interfaceC13207hv;
            this.f98491.f98476 = interfaceC13202hq;
            this.f98491.f98475.f98487 = list;
            this.f98491.f98475.f98490 = i3;
            this.f98491.f98475.f98486 = interfaceC13207hv.getClass();
            this.f98491.f98475.f98489 = interfaceC13202hq != null ? interfaceC13202hq.getClass() : null;
            return this.f98491;
        }

        /* JADX INFO: renamed from: ﾇ */
        public final d m92816(int i3) {
            this.f98491.f98475.f98483 = i3;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ */
        public final d m92817(boolean z2) {
            this.f98491.f98475.f98482 = z2 ? -1 : Integer.MAX_VALUE;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ */
        public final d m92818(int i3) {
            this.f98491.f98475.f98481 = i3;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ */
        public final d m92819(Object obj) {
            this.f98491.f98475.f98479 = obj;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ */
        public final d m92820(boolean z2) {
            this.f98491.f98475.f98485 = z2 ? -1 : Integer.MAX_VALUE;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ */
        public final C13206hu m92821(InterfaceC13207hv interfaceC13207hv, List<String> list, int i3) {
            return m92815(interfaceC13207hv, null, list, i3);
        }
    }

    private C13206hu() {
        this.f98475 = new b();
    }

    /* synthetic */ C13206hu(byte b3) {
        this();
    }

    /* JADX INFO: renamed from: ﻐ */
    private static boolean m92771(int i3, int i4) {
        return i3 >= i4;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final List<String> m92775() {
        return this.f98475.f98487;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final boolean m92776(int i3) {
        return m92771(i3, this.f98475.f98482);
    }

    /* JADX INFO: renamed from: ﻛ */
    public final int m92777(int i3) {
        if (m92771(i3, this.f98475.f98485)) {
            return this.f98475.f98481;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final InterfaceC13207hv m92778() {
        return this.f98477;
    }

    /* JADX INFO: renamed from: ｋ */
    public final boolean m92779() {
        return this.f98475.f98478;
    }

    /* JADX INFO: renamed from: ｋ */
    public final boolean m92780(int i3) {
        return m92771(i3, this.f98475.f98480);
    }

    /* JADX INFO: renamed from: ﾇ */
    public final InterfaceC13202hq m92781() {
        return this.f98476;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final b m92782(Class cls) {
        this.f98475.f98488 = cls;
        return this.f98475;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final boolean m92783(int i3) {
        return m92771(i3, this.f98475.f98484);
    }

    /* JADX INFO: renamed from: ﾒ */
    public final int m92784() {
        return this.f98475.f98490;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final boolean m92785(int i3) {
        return m92771(i3, this.f98475.f98483);
    }
}
