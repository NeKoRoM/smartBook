package com.bytedance.sdk.component.adexpress.YFl.p117Sg;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl;
import com.bytedance.sdk.component.utils.C6126YI;
import com.bytedance.sdk.component.utils.C6136wN;
import com.bytedance.sdk.component.utils.YoT;
import com.json.C13832nb;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.YFl.Sg.tN */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC5992tN {
    /* JADX INFO: renamed from: Sg */
    public static void m57031Sg(File file, YFl yFl, String str) {
        if (yFl == null || file == null) {
            return;
        }
        try {
            new File(file, str).delete();
        } catch (Throwable unused) {
        }
        if (yFl.m57075vc() != null) {
            Iterator<YFl.C28277YFl> it = yFl.m57075vc().iterator();
            while (it.hasNext()) {
                try {
                    new File(file, C6136wN.YFl(it.next().YFl())).delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public static void YFl(File file, YFl yFl, String str) {
        if (yFl == null) {
            return;
        }
        String strNjR = yFl.NjR();
        if (TextUtils.isEmpty(strNjR)) {
            return;
        }
        File file2 = new File(file, str);
        File file3 = new File(file2 + ".tmp");
        if (file3.exists()) {
            file3.delete();
        }
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
            try {
                fileOutputStream2.write(strNjR.getBytes(C13832nb.f102272N));
                if (file2.exists()) {
                    file2.delete();
                }
                file3.renameTo(file2);
                try {
                    fileOutputStream2.close();
                } catch (IOException unused) {
                }
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                try {
                    YoT.YFl("PlayComponentEngineCacheManager", "version save error3", th);
                } finally {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Deprecated
    public static boolean YFl(YFl yFl, String str) {
        if (yFl == null) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(yFl.m57073tN())) {
                return true;
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return YFl(yFl.m57073tN(), str);
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean YFl(String str, String str2) {
        String[] strArrSplit = str2.split("\\.");
        String[] strArrSplit2 = str.split("\\.");
        int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
        for (int i3 = 0; i3 < iMin; i3++) {
            int length = strArrSplit[i3].length() - strArrSplit2[i3].length();
            if (length == 0) {
                int iCompareTo = strArrSplit[i3].compareTo(strArrSplit2[i3]);
                if (iCompareTo > 0) {
                    return true;
                }
                if (iCompareTo < 0) {
                    return false;
                }
                if (i3 == iMin - 1) {
                    return strArrSplit.length > strArrSplit2.length;
                }
            } else if (length > 0) {
                return true;
            }
        }
        return false;
    }

    private boolean YFl(List<YFl.C28277YFl> list, List<YFl.C28277YFl> list2) {
        for (YFl.C28277YFl c28277YFl : list) {
            String strYFl = c28277YFl.YFl();
            String strYFl2 = C6136wN.YFl(strYFl);
            File file = new File(YFl(), strYFl2);
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
            com.bytedance.sdk.component.DSW.p111Sg.YFl yFlMo57057vc = com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57048tN().mo57057vc();
            yFlMo57057vc.m56729Sg(strYFl);
            yFlMo57057vc.YFl(YFl().getAbsolutePath(), strYFl2);
            C5913Sg c5913SgYFl = yFlMo57057vc.YFl();
            list2.add(c28277YFl);
            if (c5913SgYFl == null || !c5913SgYFl.m56721vc() || c5913SgYFl.m56722wN() == null || !c5913SgYFl.m56722wN().exists()) {
                m57035tN(list2);
                return false;
            }
        }
        return true;
    }

    private static boolean YFl(Map<String, YFl> map, Map<String, YFl> map2) {
        if (map.size() != map2.size()) {
            return true;
        }
        for (String str : map2.keySet()) {
            YFl yFl = map.get(str);
            if (yFl == null) {
                return true;
            }
            YFl yFl2 = map2.get(str);
            if (yFl2 == null) {
                return false;
            }
            if (YFl(yFl.m57073tN(), yFl2.m57073tN())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m57032tN(YFl yFl, YFl yFl2) {
        if (yFl != null) {
            try {
                if (!TextUtils.isEmpty(yFl.m57073tN())) {
                    if (yFl2 == null) {
                        return false;
                    }
                    if (YFl(yFl.m57073tN(), yFl2.m57073tN())) {
                        return true;
                    }
                    Map<String, YFl> mapYFl = yFl.YFl();
                    Map<String, YFl> mapYFl2 = yFl2.YFl();
                    if (mapYFl.isEmpty()) {
                        return !mapYFl2.isEmpty();
                    }
                    if (mapYFl2.isEmpty()) {
                        return false;
                    }
                    return YFl(mapYFl, mapYFl2);
                }
            } catch (Throwable th) {
                th.getMessage();
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Sg */
    public List<YFl.C28277YFl> m57033Sg(YFl yFl, YFl yFl2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (yFl2 == null || yFl2.m57075vc().isEmpty()) {
            arrayList2.addAll(yFl.m57075vc());
        } else if (yFl.m57075vc().isEmpty()) {
            arrayList.addAll(yFl2.m57075vc());
        } else {
            for (YFl.C28277YFl c28277YFl : yFl.m57075vc()) {
                if (!yFl2.m57075vc().contains(c28277YFl) && c28277YFl != null && c28277YFl.YFl() != null && c28277YFl.m57080Sg() != null) {
                    arrayList2.add(c28277YFl);
                }
            }
            for (YFl.C28277YFl c28277YFl2 : yFl2.m57075vc()) {
                if (!yFl.m57075vc().contains(c28277YFl2)) {
                    arrayList.add(c28277YFl2);
                }
            }
        }
        if (YFl(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57034Sg(List<YFl.C28277YFl> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<YFl.C28277YFl> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(YFl(), C6136wN.YFl(it.next().YFl()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public abstract File YFl();

    public List<YFl.C28277YFl> YFl(YFl yFl, YFl yFl2) {
        Map<String, YFl> mapYFl = yFl.YFl();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (mapYFl.size() == 0) {
            if (yFl2 != null && yFl2.YFl().size() != 0) {
                Map<String, YFl> mapYFl2 = yFl2.YFl();
                Iterator<String> it = mapYFl2.keySet().iterator();
                while (it.hasNext()) {
                    YFl yFl3 = mapYFl2.get(it.next());
                    if (yFl3 != null) {
                        arrayList.addAll(yFl3.m57075vc());
                    }
                }
            }
        } else if (yFl2 != null && yFl2.YFl().size() != 0) {
            Map<String, YFl> mapYFl3 = yFl2.YFl();
            for (String str : mapYFl.keySet()) {
                YFl yFl4 = mapYFl.get(str);
                YFl yFl5 = mapYFl3.get(str);
                if (yFl5 == null && yFl4 != null) {
                    arrayList2.addAll(yFl4.m57075vc());
                } else if (yFl4 == null && yFl5 != null) {
                    arrayList.addAll(yFl5.m57075vc());
                } else if (yFl4 != null) {
                    for (YFl.C28277YFl c28277YFl : yFl4.m57075vc()) {
                        if (c28277YFl != null && !yFl5.m57075vc().contains(c28277YFl) && c28277YFl.m57080Sg() != null && c28277YFl.YFl() != null) {
                            arrayList2.add(c28277YFl);
                        }
                    }
                    for (YFl.C28277YFl c28277YFl2 : yFl5.m57075vc()) {
                        if (c28277YFl2 != null && !yFl4.m57075vc().contains(c28277YFl2)) {
                            arrayList.add(c28277YFl2);
                        }
                    }
                }
            }
        } else if (mapYFl.size() != 0) {
            Iterator<String> it2 = mapYFl.keySet().iterator();
            while (it2.hasNext()) {
                YFl yFl6 = mapYFl.get(it2.next());
                if (yFl6 != null) {
                    arrayList2.addAll(yFl6.m57075vc());
                }
            }
        }
        if (YFl(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    public void YFl(int i3) {
        if (com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().AlY() != null) {
            com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().AlY().YFl(i3);
        }
    }

    protected boolean YFl(YFl.C5999Sg c5999Sg) {
        if (c5999Sg == null || YFl() == null) {
            return false;
        }
        List<Pair<String, String>> listM57078Sg = c5999Sg.m57078Sg();
        if (listM57078Sg == null || listM57078Sg.size() <= 0) {
            return true;
        }
        Iterator<Pair<String, String>> it = listM57078Sg.iterator();
        while (it.hasNext()) {
            File file = new File(YFl(), (String) it.next().first);
            if (!file.exists() || !file.isFile()) {
                return false;
            }
        }
        return true;
    }

    public boolean YFl(String str) {
        String strYFl = C6136wN.YFl(str);
        File file = new File(YFl().getAbsoluteFile(), strYFl + ".zip");
        com.bytedance.sdk.component.DSW.p111Sg.YFl yFlMo57057vc = com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57048tN().mo57057vc();
        yFlMo57057vc.m56729Sg(str);
        yFlMo57057vc.YFl(file.getParent(), file.getName());
        C5913Sg c5913SgYFl = yFlMo57057vc.YFl();
        if (c5913SgYFl.m56721vc() && c5913SgYFl.m56722wN() != null && c5913SgYFl.m56722wN().exists()) {
            File fileM56722wN = c5913SgYFl.m56722wN();
            try {
                C6126YI.YFl(fileM56722wN.getAbsolutePath(), file.getParent());
                if (!fileM56722wN.exists()) {
                    return true;
                }
                fileM56722wN.delete();
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    protected boolean YFl(List<YFl.C28277YFl> list) {
        if (list == null || list.size() <= 0 || YFl() == null) {
            return false;
        }
        for (YFl.C28277YFl c28277YFl : list) {
            String strYFl = C6136wN.YFl(c28277YFl.YFl());
            if (TextUtils.isEmpty(strYFl)) {
                return false;
            }
            File file = new File(YFl(), strYFl);
            String strYFl2 = C6136wN.YFl(file);
            if (!file.exists() || !file.isFile() || c28277YFl.m57080Sg() == null || !c28277YFl.m57080Sg().equals(strYFl2)) {
                return false;
            }
        }
        return true;
    }

    protected boolean YFl(Map<String, YFl> map) {
        if (map == null || map.size() == 0) {
            return false;
        }
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            YFl yFl = map.get(it.next());
            if (yFl != null && !YFl(yFl.m57075vc())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: tN */
    public void m57035tN(List<YFl.C28277YFl> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<YFl.C28277YFl> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(YFl(), C6136wN.YFl(it.next().YFl()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }
}
