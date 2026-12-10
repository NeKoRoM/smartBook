package com.apm.insight.nativecrash;

import com.apm.insight.C3915c;
import com.apm.insight.p034l.C3975j;
import com.apm.insight.p034l.C3979n;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.apm.insight.nativecrash.e */
/* JADX INFO: loaded from: classes13.dex */
public class C3995e {

    /* JADX INFO: renamed from: i */
    private static final Pattern f52301i = Pattern.compile("^pid:\\s(.*),\\stid:\\s(.*),\\sname:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");

    /* JADX INFO: renamed from: j */
    private static final Pattern f52302j = Pattern.compile("^signal\\s(.*),\\scode\\s(.*),\\sfault\\saddr\\s(.*)$");

    /* JADX INFO: renamed from: k */
    private static final Pattern f52303k = Pattern.compile("^Abort message: (.*)$");

    /* JADX INFO: renamed from: l */
    private static final Pattern f52304l = Pattern.compile("^Crash message: (.*)$");

    /* JADX INFO: renamed from: m */
    private static final Pattern f52305m = Pattern.compile("^    \\/(\\w*)\\/.*\\/(.*\\.so)\\s\\(BuildId: ([a-f0-9]*)\\)$");

    /* JADX INFO: renamed from: a */
    private String f52306a;

    /* JADX INFO: renamed from: b */
    private String f52307b;

    /* JADX INFO: renamed from: c */
    private String f52308c;

    /* JADX INFO: renamed from: d */
    private String f52309d;

    /* JADX INFO: renamed from: e */
    private String f52310e;

    /* JADX INFO: renamed from: f */
    private String f52311f;

    /* JADX INFO: renamed from: g */
    private String f52312g;

    /* JADX INFO: renamed from: h */
    private Map<String, String> f52313h = new HashMap();

    public C3995e(File file) {
        m45196c(C3979n.m45007b(file));
    }

    /* JADX INFO: renamed from: c */
    private void m45196c(File file) {
        String str;
        if (!file.exists() || file.length() == 0) {
            return;
        }
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            int i3 = 0;
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null || i3 >= 64) {
                        break;
                    }
                    if (this.f52306a == null && line.startsWith("pid: ")) {
                        Matcher matcher = f52301i.matcher(line);
                        if (matcher.find() && matcher.groupCount() == 4) {
                            this.f52306a = matcher.group(1);
                            this.f52307b = matcher.group(2);
                            this.f52309d = matcher.group(3);
                            this.f52308c = matcher.group(4);
                        }
                    } else if (this.f52310e == null && line.startsWith("signal ")) {
                        Matcher matcher2 = f52302j.matcher(line);
                        if (matcher2.find() && matcher2.groupCount() == 3) {
                            String strReplace = matcher2.group(1).replace(" ", "");
                            String strReplace2 = matcher2.group(2).replace(" ", "");
                            int iIndexOf = strReplace2.indexOf("frompid");
                            if (iIndexOf > 0) {
                                strReplace2 = strReplace2.substring(0, iIndexOf) + ")";
                            }
                            this.f52310e = "Signal " + strReplace + ", Code " + strReplace2 + "\n";
                        }
                    } else if (this.f52311f == null && line.startsWith("Abort ")) {
                        Matcher matcher3 = f52303k.matcher(line);
                        if (matcher3.find() && matcher3.groupCount() == 1) {
                            str = "abort message: " + matcher3.group(1) + "\n";
                            this.f52311f = str;
                        }
                    } else if (this.f52311f == null && line.startsWith("Crash ")) {
                        Matcher matcher4 = f52304l.matcher(line);
                        if (matcher4.find() && matcher4.groupCount() == 1) {
                            str = "crash message: " + matcher4.group(1) + "\n";
                            this.f52311f = str;
                        }
                    } else if (this.f52312g != null || !line.startsWith("backtrace:")) {
                        if (this.f52313h.isEmpty() && line.startsWith("build id:")) {
                            while (true) {
                                String line2 = bufferedReader2.readLine();
                                if (line2 == null || !line2.contains("BuildId:")) {
                                    break;
                                    break;
                                }
                                Matcher matcher5 = f52305m.matcher(line2);
                                if (matcher5.find()) {
                                    String strGroup = matcher5.group(1);
                                    String strGroup2 = matcher5.group(2);
                                    String strGroup3 = matcher5.group(3);
                                    if (strGroup.equals("data")) {
                                        this.f52313h.put(strGroup2, strGroup3);
                                    }
                                }
                            }
                        }
                    } else {
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line3 = bufferedReader2.readLine();
                            if (line3 == null || !line3.startsWith("    #")) {
                                break;
                            }
                            sb.append(line3.substring(4));
                            sb.append('\n');
                        }
                        i3++;
                        this.f52312g = sb.toString();
                    }
                    i3++;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    try {
                        C3915c.m44529a().m44537a("NPTH_CATCH", th);
                        return;
                    } finally {
                        C3975j.m44967a(bufferedReader);
                    }
                }
            }
            C3975j.m44967a(bufferedReader2);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m45197a() {
        return this.f52312g;
    }

    /* JADX INFO: renamed from: a */
    public void m45198a(File file) {
        File fileM45007b = C3979n.m45007b(file);
        if (fileM45007b.exists()) {
            fileM45007b.renameTo(new File(fileM45007b.getAbsoluteFile() + ".old"));
        }
        NativeImpl.m45114a(file);
        m45196c(C3979n.m45007b(file));
    }

    /* JADX INFO: renamed from: b */
    public Map<String, String> m45199b() {
        return this.f52313h;
    }

    /* JADX INFO: renamed from: b */
    public void m45200b(File file) {
        m45196c(C3979n.m45007b(file));
    }

    /* JADX INFO: renamed from: c */
    public String m45201c() {
        StringBuilder sb = new StringBuilder();
        String str = this.f52310e;
        if (str != null) {
            sb.append(str);
        }
        String str2 = this.f52311f;
        if (str2 != null) {
            sb.append(str2);
        }
        String str3 = this.f52312g;
        if (str3 != null) {
            sb.append(str3);
        }
        return sb.toString();
    }
}
