package com.apm.insight.p034l;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.nativecrash.NativeImpl;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.l.u */
/* JADX INFO: loaded from: classes9.dex */
public final class C3986u {

    /* JADX INFO: renamed from: a */
    private static final StackTraceElement f52270a = new StackTraceElement("", "", "", 0);

    /* JADX INFO: renamed from: com.apm.insight.l.u$a */
    /* JADX INFO: loaded from: classes.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f52271a;

        /* JADX INFO: renamed from: b */
        public int f52272b;

        public a(int i3, int i4) {
            this.f52271a = i3;
            this.f52272b = i4;
        }

        /* JADX INFO: renamed from: a */
        public JSONObject m45097a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("start", this.f52271a);
                jSONObject.put(TtmlNode.END, this.f52272b);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m45073a(String str) {
        BufferedReader bufferedReader = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            int i4 = 0;
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    if (i4 <= 256) {
                        linkedList.add(line);
                        sb.append(line);
                        sb.append('\n');
                    } else {
                        linkedList2.add(line);
                        if (linkedList2.size() > 256) {
                            linkedList2.poll();
                            i3++;
                        }
                    }
                    i4++;
                } catch (Throwable unused) {
                    bufferedReader = bufferedReader2;
                    C3975j.m44967a(bufferedReader);
                }
            }
            C3975j.m44967a(bufferedReader2);
        } catch (Throwable unused2) {
        }
        if (!linkedList2.isEmpty()) {
            if (i3 != 0) {
                sb.append("\t... skip ");
                sb.append(i3);
                sb.append(" lines\n");
            }
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @NonNull
    /* JADX INFO: renamed from: a */
    public static String m45074a(@NonNull Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            m45085a(th, printWriter);
            String string = stringWriter.toString();
            printWriter.close();
            return string;
        } catch (Throwable unused) {
            printWriter.close();
            return "";
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static String m45075a(@NonNull Throwable th, Thread thread, PrintStream printStream, C3970e.a aVar) throws IOException {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance(SameMD5.TAG);
        } catch (Throwable unused) {
            messageDigest = null;
        }
        C3970e c3970e = new C3970e(printStream, messageDigest, aVar);
        try {
            m45085a(th, c3970e);
        } catch (Throwable unused2) {
        }
        c3970e.close();
        if (messageDigest != null) {
            return m45076a(messageDigest.digest());
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static String m45076a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return "";
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        int i3 = 0;
        for (byte b3 : bArr) {
            int i4 = i3 + 1;
            cArr2[i3] = cArr[(b3 >>> 4) & 15];
            i3 += 2;
            cArr2[i4] = cArr[b3 & Ascii.f52489SI];
        }
        return new String(cArr2);
    }

    /* JADX INFO: renamed from: a */
    public static String m45077a(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            m45078a(stackTraceElement, sb);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static StringBuilder m45078a(StackTraceElement stackTraceElement, StringBuilder sb) {
        String className = stackTraceElement.getClassName();
        sb.append("  at ");
        sb.append(className);
        sb.append(".");
        sb.append(stackTraceElement.getMethodName());
        sb.append("(");
        sb.append(stackTraceElement.getFileName());
        sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb.append(stackTraceElement.getLineNumber());
        sb.append(")\n");
        return sb;
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m45079a(StackTraceElement[] stackTraceElementArr, String[] strArr) {
        a aVar = new a(-1, -1);
        JSONArray jSONArray = new JSONArray();
        for (int i3 = 0; i3 < stackTraceElementArr.length; i3++) {
            if (aVar.f52271a == -1) {
                if (m45089a(stackTraceElementArr[i3].getClassName(), strArr)) {
                    aVar.f52271a = i3;
                    aVar.f52272b = i3;
                }
            } else if (!m45089a(stackTraceElementArr[i3].getClassName(), strArr)) {
                aVar.f52272b = i3;
                jSONArray.put(aVar.m45097a());
                aVar = new a(-1, -1);
            }
        }
        if (aVar.f52271a != -1) {
            aVar.f52272b = stackTraceElementArr.length;
            jSONArray.put(aVar.m45097a());
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m45080a(String[] strArr, String[] strArr2) {
        a aVar = new a(-1, -1);
        JSONArray jSONArray = new JSONArray();
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (aVar.f52271a == -1) {
                if (m45089a(strArr[i3], strArr2)) {
                    aVar.f52271a = i3;
                    aVar.f52272b = i3;
                }
            } else if (!m45089a(strArr[i3], strArr2)) {
                aVar.f52272b = i3;
                jSONArray.put(aVar.m45097a());
                aVar = new a(-1, -1);
            }
        }
        if (aVar.f52271a != -1) {
            aVar.f52272b = strArr.length;
            jSONArray.put(aVar.m45097a());
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: a */
    private static void m45081a(StackTraceElement stackTraceElement, int i3) {
        String str;
        String strValueOf;
        try {
            m45082a("\tat ", i3);
            m45082a(stackTraceElement.getClassName(), i3);
            m45082a(".", i3);
            m45082a(stackTraceElement.getMethodName(), i3);
            if (!stackTraceElement.isNativeMethod()) {
                if (stackTraceElement.getFileName() != null) {
                    if (stackTraceElement.getLineNumber() >= 0) {
                        m45082a("(", i3);
                        m45082a(stackTraceElement.getFileName(), i3);
                        m45082a(StringUtils.PROCESS_POSTFIX_DELIMITER, i3);
                        strValueOf = String.valueOf(stackTraceElement.getLineNumber());
                    } else {
                        m45082a("(", i3);
                        strValueOf = stackTraceElement.getFileName();
                    }
                } else if (stackTraceElement.getLineNumber() >= 0) {
                    m45082a("(Unknown Source:", i3);
                    strValueOf = String.valueOf(stackTraceElement.getLineNumber());
                } else {
                    str = "(Unknown Source)";
                }
                m45082a(strValueOf, i3);
                m45082a(")", i3);
                m45082a("\n", i3);
            }
            str = "(Native Method)";
            m45082a(str, i3);
            m45082a("\n", i3);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m45082a(String str, int i3) {
        NativeImpl.m45112a(i3, str);
    }

    /* JADX INFO: renamed from: a */
    public static void m45083a(@NonNull Throwable th, int i3) {
        try {
            m45093c(th, i3);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m45084a(Throwable th, int i3, String str, String str2) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        try {
            NativeImpl.m45112a(i3, str2);
            NativeImpl.m45112a(i3, str);
        } catch (Throwable unused) {
        }
        m45091b(th, i3);
        for (StackTraceElement stackTraceElement : stackTrace) {
            m45081a(stackTraceElement, i3);
        }
        for (Throwable th2 : th.getSuppressed()) {
            m45084a(th2, i3, "Suppressed: ", str2 + "\t");
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            m45084a(cause, i3, "Caused by: ", str2);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m45085a(Throwable th, PrintWriter printWriter) {
        if (th == null || printWriter == null) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.add(th);
        printWriter.println(th);
        StackTraceElement[] stackTrace = th.getStackTrace();
        boolean z2 = stackTrace.length > 384;
        int i3 = 0;
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (z2 && i3 > 256) {
                StringBuilder sb = new StringBuilder();
                sb.append("\t... skip ");
                sb.append((stackTrace.length - i3) - 128);
                sb.append(" lines");
                printWriter.println(sb.toString());
                break;
            }
            printWriter.println("\tat " + stackTraceElement);
            i3++;
        }
        if (z2) {
            for (int length = stackTrace.length - 128; length < stackTrace.length; length++) {
                printWriter.println("\tat " + stackTrace[length]);
            }
        }
        for (Throwable th2 : th.getSuppressed()) {
            m45086a(th2, printWriter, stackTrace, "Suppressed: ", "\t", (Set<Throwable>) setNewSetFromMap, 128);
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            m45086a(cause, printWriter, stackTrace, "Caused by: ", "", (Set<Throwable>) setNewSetFromMap, 128);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m45086a(Throwable th, PrintWriter printWriter, StackTraceElement[] stackTraceElementArr, String str, String str2, Set<Throwable> set, int i3) {
        if (set.contains(th)) {
            printWriter.println("\t[CIRCULAR REFERENCE:" + th + C14170v8.i.f104248e);
            return;
        }
        set.add(th);
        StackTraceElement[] stackTrace = th.getStackTrace();
        boolean z2 = stackTrace.length > i3;
        printWriter.println(str2 + str + th);
        int i4 = 0;
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (z2 && i4 > i3) {
                printWriter.println("\t... skip " + ((stackTrace.length - i4) - (i3 / 2)) + " lines");
                break;
            }
            printWriter.println("\tat " + stackTraceElement);
            i4++;
        }
        if (z2) {
            for (int length = stackTrace.length - (i3 / 2); length < stackTrace.length; length++) {
                printWriter.println("\tat " + stackTrace[length]);
            }
        }
        for (Throwable th2 : th.getSuppressed()) {
            int i5 = i3 / 2;
            m45086a(th2, printWriter, stackTrace, "Suppressed: ", str2 + "\t", set, i5 > 10 ? i5 : 10);
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            int i6 = i3 / 2;
            m45086a(cause, printWriter, stackTrace, "Caused by: ", str2, set, i6 > 10 ? i6 : 10);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m45087a(Throwable th, List<StackTraceElement> list) {
        if (th == null || list == null) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.add(th);
        list.add(f52270a);
        StackTraceElement[] stackTrace = th.getStackTrace();
        boolean z2 = stackTrace.length > 384;
        int i3 = 0;
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (z2 && i3 > 256) {
                list.add(f52270a);
                break;
            } else {
                list.add(stackTraceElement);
                i3++;
            }
        }
        if (z2) {
            for (int length = stackTrace.length - 128; length < stackTrace.length; length++) {
                list.add(stackTrace[length]);
            }
        }
        for (Throwable th2 : th.getSuppressed()) {
            m45088a(th2, list, stackTrace, "Suppressed: ", "\t", (Set<Throwable>) setNewSetFromMap, 128);
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            m45088a(cause, list, stackTrace, "Caused by: ", "", (Set<Throwable>) setNewSetFromMap, 128);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m45088a(Throwable th, List<StackTraceElement> list, StackTraceElement[] stackTraceElementArr, String str, String str2, Set<Throwable> set, int i3) {
        if (set.contains(th)) {
            list.add(f52270a);
            return;
        }
        set.add(th);
        StackTraceElement[] stackTrace = th.getStackTrace();
        boolean z2 = stackTrace.length > i3;
        list.add(f52270a);
        int i4 = 0;
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (z2 && i4 > i3) {
                list.add(f52270a);
                break;
            } else {
                list.add(stackTraceElement);
                i4++;
            }
        }
        if (z2) {
            for (int length = stackTrace.length - (i3 / 2); length < stackTrace.length; length++) {
                list.add(stackTrace[length]);
            }
        }
        for (Throwable th2 : th.getSuppressed()) {
            int i5 = i3 / 2;
            m45088a(th2, list, stackTrace, "Suppressed: ", str2 + "\t", set, i5 > 10 ? i5 : 10);
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            int i6 = i3 / 2;
            m45088a(cause, list, stackTrace, "Caused by: ", str2, set, i6 > 10 ? i6 : 10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m45089a(String str, String[] strArr) {
        if (strArr != null && !TextUtils.isEmpty(str)) {
            for (String str2 : strArr) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static JSONObject m45090b(String str) {
        try {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            JSONObject jSONObject = new JSONObject();
            if (allStackTraces == null) {
                return null;
            }
            jSONObject.put("thread_all_count", allStackTraces.size());
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
                JSONObject jSONObject2 = new JSONObject();
                Thread key = entry.getKey();
                String name = key.getName();
                if (!m45094c(name) && (str == null || (!str.equals(name) && !name.startsWith(str) && !name.endsWith(str)))) {
                    jSONObject2.put("thread_name", key.getName() + "(" + key.getId() + ")");
                    StackTraceElement[] value = entry.getValue();
                    if (value != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (StackTraceElement stackTraceElement : value) {
                            jSONArray2.put(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + "(" + stackTraceElement.getLineNumber() + ")");
                        }
                        jSONObject2.put("thread_stack", jSONArray2);
                        if (jSONArray2.length() > 0) {
                        }
                    }
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("thread_stacks", jSONArray);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m45091b(Throwable th, int i3) {
        th.getClass();
        String localizedMessage = th.getLocalizedMessage();
        try {
            m45082a(th.getClass().getName(), i3);
            if (localizedMessage != null) {
                m45082a(": ", i3);
                m45082a(localizedMessage, i3);
            }
            m45082a("\n", i3);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static StackTraceElement[] m45092b(@NonNull Throwable th) {
        ArrayList arrayList = new ArrayList();
        try {
            m45087a(th, arrayList);
        } catch (Throwable unused) {
        }
        return (StackTraceElement[]) arrayList.toArray(new StackTraceElement[arrayList.size()]);
    }

    /* JADX INFO: renamed from: c */
    private static void m45093c(Throwable th, int i3) {
        if (th == null || i3 <= 0) {
            return;
        }
        m45091b(th, i3);
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            m45081a(stackTraceElement, i3);
        }
        for (Throwable th2 : th.getSuppressed()) {
            m45084a(th2, i3, "Suppressed: ", "\t");
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            m45084a(cause, i3, "Caused by: ", "");
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m45094c(String str) {
        Set<String> setM44965a = C3974i.m44965a();
        if (setM44965a.contains(str)) {
            return true;
        }
        for (String str2 : setM44965a) {
            if (!TextUtils.isEmpty(str) && str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m45095c(Throwable th) {
        if (th == null) {
            return false;
        }
        int i3 = 0;
        while (th != null) {
            try {
                if (th instanceof OutOfMemoryError) {
                    return true;
                }
                if (i3 > 20) {
                    return false;
                }
                i3++;
                th = th.getCause();
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m45096d(Throwable th) {
        if (th == null) {
            return false;
        }
        int i3 = 0;
        while (th != null) {
            try {
                if ((th instanceof OutOfMemoryError) && (th.getMessage().contains("allocate") || th.getMessage().contains("thrown"))) {
                    return true;
                }
                if (i3 > 20) {
                    return false;
                }
                i3++;
                th = th.getCause();
            } catch (Throwable unused) {
                return true;
            }
        }
        return false;
    }
}
