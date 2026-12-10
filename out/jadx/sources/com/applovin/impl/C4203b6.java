package com.applovin.impl;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.b6 */
/* JADX INFO: loaded from: classes.dex */
public final class C4203b6 implements InterfaceC4750n8 {

    /* JADX INFO: renamed from: n */
    private static final int[] f53240n = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};

    /* JADX INFO: renamed from: o */
    private static final Constructor f53241o;

    /* JADX INFO: renamed from: b */
    private boolean f53242b;

    /* JADX INFO: renamed from: c */
    private boolean f53243c;

    /* JADX INFO: renamed from: d */
    private int f53244d;

    /* JADX INFO: renamed from: e */
    private int f53245e;

    /* JADX INFO: renamed from: f */
    private int f53246f;

    /* JADX INFO: renamed from: g */
    private int f53247g;

    /* JADX INFO: renamed from: h */
    private int f53248h;

    /* JADX INFO: renamed from: i */
    private int f53249i;

    /* JADX INFO: renamed from: j */
    private int f53250j;

    /* JADX INFO: renamed from: l */
    private int f53252l;

    /* JADX INFO: renamed from: k */
    private int f53251k = 1;

    /* JADX INFO: renamed from: m */
    private int f53253m = 112800;

    static {
        Constructor constructor = null;
        try {
            if (Boolean.TRUE.equals(Class.forName("com.applovin.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                constructor = Class.forName("com.applovin.exoplayer2.ext.flac.FlacExtractor").asSubclass(InterfaceC4501j8.class).getConstructor(Integer.TYPE);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Exception e3) {
            throw new RuntimeException("Error instantiating FLAC extension", e3);
        }
        f53241o = constructor;
    }

    /* JADX INFO: renamed from: a */
    private void m46397a(int i3, List list) {
        switch (i3) {
            case 0:
                list.add(new C4456i());
                return;
            case 1:
                list.add(new C4566l());
                return;
            case 2:
                list.add(new C4493j0((this.f53243c ? 2 : 0) | ((this.f53244d | (this.f53242b ? 1 : 0)) == true ? 1 : 0)));
                return;
            case 3:
                list.add(new C4859q0((this.f53243c ? 2 : 0) | this.f53245e | (this.f53242b ? 1 : 0)));
                return;
            case 4:
                Constructor constructor = f53241o;
                if (constructor == null) {
                    list.add(new C5160u8(this.f53246f));
                    return;
                }
                try {
                    list.add((InterfaceC4501j8) constructor.newInstance(Integer.valueOf(this.f53246f)));
                    return;
                } catch (Exception e3) {
                    throw new IllegalStateException("Unexpected error creating FLAC extractor", e3);
                }
            case 5:
                list.add(new C4281d9());
                return;
            case 6:
                list.add(new C5275xc(this.f53247g));
                return;
            case 7:
                list.add(new C4757nf((this.f53243c ? 2 : 0) | this.f53250j | (this.f53242b ? 1 : 0)));
                return;
            case 8:
                list.add(new C4466i9(this.f53249i));
                list.add(new C4794of(this.f53248h));
                return;
            case 9:
                list.add(new C4399gg());
                return;
            case 10:
                list.add(new C4475ii());
                return;
            case 11:
                list.add(new C4260cp(this.f53251k, this.f53252l, this.f53253m));
                return;
            case 12:
                list.add(new C4594lr());
                return;
            case 13:
            default:
                return;
            case 14:
                list.add(new C5274xb());
                return;
        }
    }

    @Override // com.applovin.impl.InterfaceC4750n8
    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC4501j8[] mo46398a() {
        return mo46399a(Uri.EMPTY, new HashMap());
    }

    @Override // com.applovin.impl.InterfaceC4750n8
    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC4501j8[] mo46399a(Uri uri, Map map) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(14);
            int iM50645a = AbstractC4824p8.m50645a(map);
            if (iM50645a != -1) {
                m46397a(iM50645a, arrayList);
            }
            int iM50643a = AbstractC4824p8.m50643a(uri);
            if (iM50643a != -1 && iM50643a != iM50645a) {
                m46397a(iM50643a, arrayList);
            }
            for (int i3 : f53240n) {
                if (i3 != iM50645a && i3 != iM50643a) {
                    m46397a(i3, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (InterfaceC4501j8[]) arrayList.toArray(new InterfaceC4501j8[arrayList.size()]);
    }
}
