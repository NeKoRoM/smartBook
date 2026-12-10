package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class MetaDataStore {

    /* JADX INFO: renamed from: b */
    private static final Charset f89349b = Charset.forName(C16907C.UTF8_NAME);

    /* JADX INFO: renamed from: a */
    private final FileStore f89350a;

    public MetaDataStore(FileStore fileStore) {
        this.f89350a = fileStore;
    }

    /* JADX INFO: renamed from: e */
    private static Map m83058e(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, m83065o(jSONObject, next));
        }
        return map;
    }

    /* JADX INFO: renamed from: f */
    private static List m83059f(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            String string = jSONArray.getString(i3);
            try {
                arrayList.add(RolloutAssignment.m83107a(string));
            } catch (Exception e3) {
                Logger.m82701f().m82711l("Failed de-serializing rollouts state. " + string, e3);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    private String m83060g(String str) {
        return m83065o(new JSONObject(str), "userId");
    }

    /* JADX INFO: renamed from: h */
    private static String m83061h(Map map) {
        return new JSONObject(map).toString();
    }

    /* JADX INFO: renamed from: l */
    private static String m83062l(List list) {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i3 = 0; i3 < list.size(); i3++) {
            try {
                jSONArray.put(new JSONObject(RolloutAssignment.f89377a.mo84952a(list.get(i3))));
            } catch (JSONException e3) {
                Logger.m82701f().m82711l("Exception parsing rollout assignment!", e3);
            }
        }
        map.put("rolloutsState", jSONArray);
        return new JSONObject(map).toString();
    }

    /* JADX INFO: renamed from: m */
    private static void m83063m(File file) {
        if (file.exists() && file.delete()) {
            Logger.m82701f().m82706g("Deleted corrupt file: " + file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: n */
    private static String m83064n(String str) {
        return new JSONObject(str) { // from class: com.google.firebase.crashlytics.internal.metadata.MetaDataStore.1

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f89351a;

            {
                this.f89351a = str;
                put("userId", str);
            }
        }.toString();
    }

    /* JADX INFO: renamed from: o */
    private static String m83065o(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }

    /* JADX INFO: renamed from: a */
    public File m83066a(String str) {
        return this.f89350a.m83602q(str, "internal-keys");
    }

    /* JADX INFO: renamed from: b */
    public File m83067b(String str) {
        return this.f89350a.m83602q(str, "keys");
    }

    /* JADX INFO: renamed from: c */
    public File m83068c(String str) {
        return this.f89350a.m83602q(str, "rollouts-state");
    }

    /* JADX INFO: renamed from: d */
    public File m83069d(String str) {
        return this.f89350a.m83602q(str, "user-data");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [long] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX INFO: renamed from: i */
    Map m83070i(String str, boolean z2) throws Throwable {
        FileInputStream fileInputStream;
        Exception e3;
        File fileM83066a = z2 ? m83066a(str) : m83067b(str);
        if (fileM83066a.exists()) {
            ?? length = fileM83066a.length();
            if (length != 0) {
                ?? r8 = 0;
                try {
                    try {
                        fileInputStream = new FileInputStream(fileM83066a);
                        try {
                            Map mapM83058e = m83058e(CommonUtils.m82751A(fileInputStream));
                            CommonUtils.m82757f(fileInputStream, "Failed to close user metadata file.");
                            return mapM83058e;
                        } catch (Exception e4) {
                            e3 = e4;
                            Logger.m82701f().m82711l("Error deserializing user metadata.", e3);
                            m83063m(fileM83066a);
                            CommonUtils.m82757f(fileInputStream, "Failed to close user metadata file.");
                            return Collections.emptyMap();
                        }
                    } catch (Throwable th) {
                        th = th;
                        r8 = length;
                        CommonUtils.m82757f(r8, "Failed to close user metadata file.");
                        throw th;
                    }
                } catch (Exception e5) {
                    fileInputStream = null;
                    e3 = e5;
                } catch (Throwable th2) {
                    th = th2;
                    CommonUtils.m82757f(r8, "Failed to close user metadata file.");
                    throw th;
                }
            }
        }
        m83063m(fileM83066a);
        return Collections.emptyMap();
    }

    /* JADX INFO: renamed from: j */
    public List m83071j(String str) throws Throwable {
        File fileM83068c = m83068c(str);
        if (!fileM83068c.exists() || fileM83068c.length() == 0) {
            m83063m(fileM83068c);
            return Collections.emptyList();
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileM83068c);
                try {
                    List listM83059f = m83059f(CommonUtils.m82751A(fileInputStream2));
                    Logger.m82701f().m82702b("Loaded rollouts state:\n" + listM83059f + "\nfor session " + str);
                    CommonUtils.m82757f(fileInputStream2, "Failed to close rollouts state file.");
                    return listM83059f;
                } catch (Exception e3) {
                    e = e3;
                    fileInputStream = fileInputStream2;
                    Logger.m82701f().m82711l("Error deserializing rollouts state.", e);
                    m83063m(fileM83068c);
                    CommonUtils.m82757f(fileInputStream, "Failed to close rollouts state file.");
                    return Collections.emptyList();
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    CommonUtils.m82757f(fileInputStream, "Failed to close rollouts state file.");
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public String m83072k(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileM83069d = m83069d(str);
        FileInputStream fileInputStream2 = null;
        if (!fileM83069d.exists() || fileM83069d.length() == 0) {
            Logger.m82701f().m82702b("No userId set for session " + str);
            m83063m(fileM83069d);
            return null;
        }
        try {
            fileInputStream = new FileInputStream(fileM83069d);
            try {
                try {
                    String strM83060g = m83060g(CommonUtils.m82751A(fileInputStream));
                    Logger.m82701f().m82702b("Loaded userId " + strM83060g + " for session " + str);
                    CommonUtils.m82757f(fileInputStream, "Failed to close user metadata file.");
                    return strM83060g;
                } catch (Exception e3) {
                    e = e3;
                    Logger.m82701f().m82711l("Error deserializing user metadata.", e);
                    m83063m(fileM83069d);
                    CommonUtils.m82757f(fileInputStream, "Failed to close user metadata file.");
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                CommonUtils.m82757f(fileInputStream2, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            CommonUtils.m82757f(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    public void m83073p(String str, Map map) throws Throwable {
        m83074q(str, map, false);
    }

    /* JADX INFO: renamed from: q */
    public void m83074q(String str, Map map, boolean z2) throws Throwable {
        File fileM83066a = z2 ? m83066a(str) : m83067b(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strM83061h = m83061h(map);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM83066a), f89349b));
                try {
                    bufferedWriter2.write(strM83061h);
                    bufferedWriter2.flush();
                    CommonUtils.m82757f(bufferedWriter2, "Failed to close key/value metadata file.");
                } catch (Exception e3) {
                    e = e3;
                    bufferedWriter = bufferedWriter2;
                    Logger.m82701f().m82711l("Error serializing key/value metadata.", e);
                    m83063m(fileM83066a);
                    CommonUtils.m82757f(bufferedWriter, "Failed to close key/value metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    CommonUtils.m82757f(bufferedWriter, "Failed to close key/value metadata file.");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: r */
    public void m83075r(String str, List list) throws Throwable {
        File fileM83068c = m83068c(str);
        if (list.isEmpty()) {
            m83063m(fileM83068c);
            return;
        }
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strM83062l = m83062l(list);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM83068c), f89349b));
                try {
                    bufferedWriter2.write(strM83062l);
                    bufferedWriter2.flush();
                    CommonUtils.m82757f(bufferedWriter2, "Failed to close rollouts state file.");
                } catch (Exception e3) {
                    e = e3;
                    bufferedWriter = bufferedWriter2;
                    Logger.m82701f().m82711l("Error serializing rollouts state.", e);
                    m83063m(fileM83068c);
                    CommonUtils.m82757f(bufferedWriter, "Failed to close rollouts state file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    CommonUtils.m82757f(bufferedWriter, "Failed to close rollouts state file.");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: s */
    public void m83076s(String str, String str2) throws Throwable {
        File fileM83069d = m83069d(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strM83064n = m83064n(str2);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM83069d), f89349b));
                try {
                    bufferedWriter2.write(strM83064n);
                    bufferedWriter2.flush();
                    CommonUtils.m82757f(bufferedWriter2, "Failed to close user metadata file.");
                } catch (Exception e3) {
                    e = e3;
                    bufferedWriter = bufferedWriter2;
                    Logger.m82701f().m82711l("Error serializing user metadata.", e);
                    CommonUtils.m82757f(bufferedWriter, "Failed to close user metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    CommonUtils.m82757f(bufferedWriter, "Failed to close user metadata file.");
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
