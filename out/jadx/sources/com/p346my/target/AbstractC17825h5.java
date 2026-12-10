package com.p346my.target;

import android.content.Context;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.my.target.h5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC17825h5 {

    /* JADX INFO: renamed from: com.my.target.h5$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final boolean f128194a;

        /* JADX INFO: renamed from: b */
        public static final boolean f128195b;

        static {
            boolean z2;
            try {
                Class.forName(C17970p1.class.getName());
                z2 = true;
            } catch (Throwable unused) {
                AbstractC17864ja.m117087a("ExoPlayer doesn't exist, add ExoPlayer dependency to play video");
                z2 = false;
            }
            f128194a = z2;
            f128195b = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC18083w m116917a(boolean z2, Context context) {
        if (z2) {
            try {
                if (m116918a()) {
                    return C17970p1.m117566a(context);
                }
            } catch (Throwable th) {
                AbstractC17864ja.m117088b("MediaUtils error: exception occurred while creating ExoVideoPlayer: " + th.getMessage());
            }
        }
        return TextureViewSurfaceTextureListenerC17838i1.m116955k();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m116918a() {
        return a.f128194a;
    }

    /* JADX INFO: renamed from: a */
    public static float[] m116919a(float f3, float[] fArr) {
        float[] fArr2 = new float[fArr.length];
        for (int i3 = 0; i3 < fArr.length; i3++) {
            fArr2[i3] = (f3 / 100.0f) * fArr[i3];
        }
        return fArr2;
    }

    /* JADX INFO: renamed from: a */
    public static float[] m116920a(C17808g5 c17808g5, float f3) {
        float fM117864y;
        TreeSet treeSet = new TreeSet();
        for (C17757d5 c17757d5 : c17808g5.m116843d()) {
            float point = c17757d5.getPoint();
            float pointP = c17757d5.getPointP();
            if (pointP >= 0.0f && pointP <= 100.0f) {
                point = f3 * (pointP / 100.0f);
            } else if (point < 0.0f || point > f3) {
                if (point == -1.0f && pointP == -1.0f) {
                    point = f3 * 0.5f;
                } else {
                    AbstractC17864ja.m117087a("MediaUtils: Midroll banner " + c17757d5.getId() + " excluded, had point=" + point + ", pointP=" + pointP + ", content duration=" + f3);
                }
            }
            float fRound = Math.round(point * 10.0f) / 10.0f;
            c17757d5.setPoint(fRound);
            treeSet.add(Float.valueOf(fRound));
        }
        for (C18018s c18018s : c17808g5.m116846g()) {
            float fM117864y2 = c18018s.m117864y();
            float fM117865z = c18018s.m117865z();
            if (fM117865z >= 0.0f && fM117865z <= 100.0f) {
                fM117864y = (fM117865z / 100.0f) * f3;
            } else if (fM117864y2 < 0.0f || fM117864y2 > f3) {
                AbstractC17864ja.m117087a("MediaUtils: Midroll service " + c18018s.m117858s() + " excluded, had point=" + fM117864y2 + ", pointP=" + fM117865z + ", content duration=" + f3);
            } else {
                fM117864y = c18018s.m117864y();
            }
            float fRound2 = Math.round(fM117864y * 10.0f) / 10.0f;
            c18018s.m117816b(fRound2);
            treeSet.add(Float.valueOf(fRound2));
        }
        float[] fArr = new float[treeSet.size()];
        Iterator it = treeSet.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            fArr[i3] = ((Float) it.next()).floatValue();
            i3++;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: a */
    public static float[] m116921a(C17808g5 c17808g5, float[] fArr, float f3) {
        return (fArr == null || fArr.length == 0) ? m116920a(c17808g5, f3) : m116925b(c17808g5, fArr, f3);
    }

    /* JADX INFO: renamed from: a */
    public static float[] m116922a(C17857j3 c17857j3, float f3) {
        float fM117864y;
        TreeSet treeSet = new TreeSet();
        for (AbstractC17786f0 abstractC17786f0 : c17857j3.m117043d()) {
            float point = abstractC17786f0.getPoint();
            float pointP = abstractC17786f0.getPointP();
            if (pointP >= 0.0f && pointP <= 100.0f) {
                point = f3 * (pointP / 100.0f);
            } else if (point < 0.0f || point > f3) {
                AbstractC17864ja.m117087a("MediaUtils: Midroll banner " + abstractC17786f0.getId() + " excluded, had point=" + point + ", pointP=" + pointP + ", content duration=" + f3);
            }
            float fRound = Math.round(point * 10.0f) / 10.0f;
            abstractC17786f0.setPoint(fRound);
            treeSet.add(Float.valueOf(fRound));
        }
        for (C18018s c18018s : c17857j3.m117046g()) {
            float fM117864y2 = c18018s.m117864y();
            float fM117865z = c18018s.m117865z();
            if (fM117865z >= 0.0f && fM117865z <= 100.0f) {
                fM117864y = (fM117865z / 100.0f) * f3;
            } else if (fM117864y2 < 0.0f || fM117864y2 > f3) {
                AbstractC17864ja.m117087a("MediaUtils: Midroll service " + c18018s.m117858s() + " excluded, had point=" + fM117864y2 + ", pointP=" + fM117865z + ", content duration=" + f3);
            } else {
                fM117864y = c18018s.m117864y();
            }
            float fRound2 = Math.round(fM117864y * 10.0f) / 10.0f;
            c18018s.m117816b(fRound2);
            treeSet.add(Float.valueOf(fRound2));
        }
        float[] fArr = new float[treeSet.size()];
        Iterator it = treeSet.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            fArr[i3] = ((Float) it.next()).floatValue();
            i3++;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: a */
    public static float[] m116923a(C17857j3 c17857j3, float[] fArr, float f3) {
        return (fArr == null || fArr.length == 0) ? m116922a(c17857j3, f3) : m116926b(c17857j3, fArr, f3);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m116924b() {
        return a.f128195b;
    }

    /* JADX INFO: renamed from: b */
    public static float[] m116925b(C17808g5 c17808g5, float[] fArr, float f3) {
        String str;
        String str2;
        Arrays.sort(fArr);
        TreeSet treeSet = new TreeSet();
        int i3 = 0;
        int i4 = 0;
        for (C17757d5 c17757d5 : c17808g5.m116843d()) {
            if (i4 >= fArr.length) {
                str2 = "MediaUtils: Midroll mediabanner missing - not enough user midPoints";
            } else {
                float f4 = fArr[i4];
                if (f4 > f3) {
                    str2 = "MediaUtils: Cannot set midPoint " + f4 + " - out of duration";
                } else {
                    c17757d5.setPoint(f4);
                    treeSet.add(Float.valueOf(f4));
                    if (!"statistics".equals(c17757d5.getType())) {
                        i4++;
                    }
                }
            }
            AbstractC17864ja.m117087a(str2);
            c17757d5.setPoint(-1.0f);
        }
        for (C18018s c18018s : c17808g5.m116846g()) {
            if (i4 >= fArr.length) {
                str = "MediaUtils: Midroll service missing - not enough user midPoints";
            } else {
                float f5 = fArr[i4];
                if (f5 > f3) {
                    str = "MediaUtils: Cannot set midPoint " + f5 + " - out of duration";
                } else {
                    c18018s.m117816b(f5);
                    treeSet.add(Float.valueOf(f5));
                    i4++;
                }
            }
            AbstractC17864ja.m117087a(str);
            c18018s.m117816b(-1.0f);
        }
        float[] fArr2 = new float[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            fArr2[i3] = ((Float) it.next()).floatValue();
            i3++;
        }
        return fArr2;
    }

    /* JADX INFO: renamed from: b */
    public static float[] m116926b(C17857j3 c17857j3, float[] fArr, float f3) {
        String str;
        String str2;
        Arrays.sort(fArr);
        TreeSet treeSet = new TreeSet();
        int i3 = 0;
        int i4 = 0;
        for (AbstractC17786f0 abstractC17786f0 : c17857j3.m117043d()) {
            if (i4 >= fArr.length) {
                str2 = "MediaUtils: Midroll mediabanner missing - not enough user midPoints";
            } else {
                float f4 = fArr[i4];
                if (f4 > f3) {
                    str2 = "MediaUtils: Cannot set midPoint " + f4 + " - out of duration";
                } else {
                    abstractC17786f0.setPoint(f4);
                    treeSet.add(Float.valueOf(f4));
                    if (!"statistics".equals(abstractC17786f0.getType())) {
                        i4++;
                    }
                }
            }
            AbstractC17864ja.m117087a(str2);
            abstractC17786f0.setPoint(-1.0f);
        }
        for (C18018s c18018s : c17857j3.m117046g()) {
            if (i4 >= fArr.length) {
                str = "MediaUtils: Midroll service missing - not enough user midPoints";
            } else {
                float f5 = fArr[i4];
                if (f5 > f3) {
                    str = "MediaUtils: Cannot set midPoint " + f5 + " - out of duration";
                } else {
                    c18018s.m117816b(f5);
                    treeSet.add(Float.valueOf(f5));
                    i4++;
                }
            }
            AbstractC17864ja.m117087a(str);
            c18018s.m117816b(-1.0f);
        }
        float[] fArr2 = new float[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            fArr2[i3] = ((Float) it.next()).floatValue();
            i3++;
        }
        return fArr2;
    }
}
