package com.google.android.gms.internal.ads;

import com.json.C14170v8;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
final class zzhak {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    static String zza(zzhai zzhaiVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        zzd(zzhaiVar, sb, 0);
        return sb.toString();
    }

    static void zzb(StringBuilder sb, int i3, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zzb(sb, i3, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                zzb(sb, i3, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        zzc(i3, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i4 = 1; i4 < str.length(); i4++) {
                char cCharAt = str.charAt(i4);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(zzhbl.zza(zzgxp.zzw((String) obj)));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzgxp) {
            sb.append(": \"");
            sb.append(zzhbl.zza((zzgxp) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzgyx) {
            sb.append(" {");
            zzd((zzgyx) obj, sb, i3 + 2);
            sb.append("\n");
            zzc(i3, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i5 = i3 + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        zzb(sb, i5, C14170v8.h.f104159W, entry.getKey());
        zzb(sb, i5, "value", entry.getValue());
        sb.append("\n");
        zzc(i3, sb);
        sb.append("}");
    }

    private static void zzc(int i3, StringBuilder sb) {
        while (i3 > 0) {
            int i4 = 80;
            if (i3 <= 80) {
                i4 = i3;
            }
            sb.append(zza, 0, i4);
            i3 -= i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    private static void zzd(zzhai zzhaiVar, StringBuilder sb, int i3) {
        int i4;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzhaiVar.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i5 = 0;
        while (true) {
            i4 = 3;
            if (i5 >= length) {
                break;
            }
            Method method3 = declaredMethods[i5];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i5++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i4);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                zzb(sb, i3, strSubstring.substring(0, strSubstring.length() - 4), zzgyx.zzbR(method2, zzhaiVar, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                zzb(sb, i3, strSubstring.substring(0, strSubstring.length() - 3), zzgyx.zzbR(method, zzhaiVar, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objZzbR = zzgyx.zzbR(method4, zzhaiVar, new Object[0]);
                    if (method5 == null) {
                        if (objZzbR instanceof Boolean) {
                            if (((Boolean) objZzbR).booleanValue()) {
                                zzb(sb, i3, strSubstring, objZzbR);
                            }
                        } else if (objZzbR instanceof Integer) {
                            if (((Integer) objZzbR).intValue() != 0) {
                                zzb(sb, i3, strSubstring, objZzbR);
                            }
                        } else if (objZzbR instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objZzbR).floatValue()) != 0) {
                                zzb(sb, i3, strSubstring, objZzbR);
                            }
                        } else if (!(objZzbR instanceof Double)) {
                            if (objZzbR instanceof String) {
                                zEquals = objZzbR.equals("");
                            } else if (objZzbR instanceof zzgxp) {
                                zEquals = objZzbR.equals(zzgxp.zzb);
                            } else if (objZzbR instanceof zzhai) {
                                if (objZzbR != ((zzhai) objZzbR).zzbt()) {
                                    zzb(sb, i3, strSubstring, objZzbR);
                                }
                            } else if (!(objZzbR instanceof Enum) || ((Enum) objZzbR).ordinal() != 0) {
                                zzb(sb, i3, strSubstring, objZzbR);
                            }
                            if (!zEquals) {
                                zzb(sb, i3, strSubstring, objZzbR);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objZzbR).doubleValue()) != 0) {
                            zzb(sb, i3, strSubstring, objZzbR);
                        }
                    } else if (((Boolean) zzgyx.zzbR(method5, zzhaiVar, new Object[0])).booleanValue()) {
                        zzb(sb, i3, strSubstring, objZzbR);
                    }
                }
            }
            i4 = 3;
        }
        if (zzhaiVar instanceof zzgyt) {
            Iterator itZzf = ((zzgyt) zzhaiVar).zza.zzf();
            while (itZzf.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itZzf.next();
                zzb(sb, i3, C14170v8.i.f104246d + ((zzgyu) entry2.getKey()).zza + C14170v8.i.f104248e, entry2.getValue());
            }
        }
        zzhbo zzhboVar = ((zzgyx) zzhaiVar).zzt;
        if (zzhboVar != null) {
            zzhboVar.zzi(sb, i3);
        }
    }
}
