package com.google.android.gms.internal.play_billing;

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

/* JADX INFO: loaded from: classes.dex */
final class zzio {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    static String zza(zzim zzimVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        zzd(zzimVar, sb, 0);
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
            sb.append(zzjh.zza(new zzgi(((String) obj).getBytes(zzhp.zza))));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzgk) {
            sb.append(": \"");
            sb.append(zzjh.zza((zzgk) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzhk) {
            sb.append(" {");
            zzd((zzhk) obj, sb, i3 + 2);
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
    private static void zzd(zzim zzimVar, StringBuilder sb, int i3) {
        int i4;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzimVar.getClass().getDeclaredMethods();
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
                zzb(sb, i3, strSubstring.substring(0, strSubstring.length() - 4), zzhk.zzt(method2, zzimVar, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                zzb(sb, i3, strSubstring.substring(0, strSubstring.length() - 3), zzhk.zzt(method, zzimVar, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objZzt = zzhk.zzt(method4, zzimVar, new Object[0]);
                    if (method5 == null) {
                        if (objZzt instanceof Boolean) {
                            if (((Boolean) objZzt).booleanValue()) {
                                zzb(sb, i3, strSubstring, objZzt);
                            }
                        } else if (objZzt instanceof Integer) {
                            if (((Integer) objZzt).intValue() != 0) {
                                zzb(sb, i3, strSubstring, objZzt);
                            }
                        } else if (objZzt instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objZzt).floatValue()) != 0) {
                                zzb(sb, i3, strSubstring, objZzt);
                            }
                        } else if (!(objZzt instanceof Double)) {
                            if (objZzt instanceof String) {
                                zEquals = objZzt.equals("");
                            } else if (objZzt instanceof zzgk) {
                                zEquals = objZzt.equals(zzgk.zzb);
                            } else if (objZzt instanceof zzim) {
                                if (objZzt != ((zzim) objZzt).zzi()) {
                                    zzb(sb, i3, strSubstring, objZzt);
                                }
                            } else if (!(objZzt instanceof Enum) || ((Enum) objZzt).ordinal() != 0) {
                                zzb(sb, i3, strSubstring, objZzt);
                            }
                            if (!zEquals) {
                                zzb(sb, i3, strSubstring, objZzt);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objZzt).doubleValue()) != 0) {
                            zzb(sb, i3, strSubstring, objZzt);
                        }
                    } else if (((Boolean) zzhk.zzt(method5, zzimVar, new Object[0])).booleanValue()) {
                        zzb(sb, i3, strSubstring, objZzt);
                    }
                }
            }
            i4 = 3;
        }
        if (zzimVar instanceof zzhh) {
            Iterator itZze = ((zzhh) zzimVar).zzb.zze();
            if (itZze.hasNext()) {
                throw null;
            }
        }
        zzjk zzjkVar = ((zzhk) zzimVar).zzc;
        if (zzjkVar != null) {
            zzjkVar.zzi(sb, i3);
        }
    }
}
