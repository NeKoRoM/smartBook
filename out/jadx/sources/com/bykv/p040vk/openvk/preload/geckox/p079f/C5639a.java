package com.bykv.p040vk.openvk.preload.geckox.p079f;

import com.bykv.p040vk.openvk.preload.geckox.p079f.p080a.AbstractC5640a;
import com.bykv.p040vk.openvk.preload.geckox.p079f.p080a.C5641b;
import com.bykv.p040vk.openvk.preload.geckox.p079f.p080a.C5642c;
import com.bykv.p040vk.openvk.preload.geckox.p081g.C5645b;
import com.bykv.p040vk.openvk.preload.geckox.p081g.C5646c;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5666j;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.f.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5639a {

    /* JADX INFO: renamed from: a */
    public String f62795a;

    /* JADX INFO: renamed from: b */
    public String f62796b;

    /* JADX INFO: renamed from: c */
    public volatile File f62797c;

    /* JADX INFO: renamed from: d */
    volatile Long f62798d;

    /* JADX INFO: renamed from: e */
    public AtomicBoolean f62799e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    private volatile AbstractC5640a f62800f;

    C5639a(String str, String str2) {
        this.f62795a = str;
        this.f62796b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static String m56061a(String str, String str2) {
        return str2.substring(str.length() + 1);
    }

    /* JADX INFO: renamed from: c */
    private synchronized File m56062c(String str) throws Exception {
        if (this.f62797c != null) {
            return this.f62797c;
        }
        if (this.f62798d != null && this.f62798d.longValue() == -1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f62795a);
        String str2 = File.separator;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        sb.append("select.lock");
        C5645b c5645bM56073a = C5645b.m56073a(sb.toString());
        try {
            if (this.f62798d == null) {
                this.f62798d = C5666j.m56132a(new File(this.f62795a, str));
            }
            if (this.f62798d == null) {
                this.f62798d = -1L;
                c5645bM56073a.m56074a();
                return null;
            }
            File file = new File(this.f62795a, str2 + str + str2 + this.f62798d + str2 + "using.lock");
            this.f62797c = file.getParentFile();
            C5646c.m56075a(file.getAbsolutePath());
            File file2 = this.f62797c;
            c5645bM56073a.m56074a();
            return file2;
        } catch (Throwable th) {
            c5645bM56073a.m56074a();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized AbstractC5640a m56063a(String str) throws Exception {
        if (this.f62800f != null) {
            return this.f62800f;
        }
        File fileM56062c = m56062c(str);
        if (fileM56062c == null) {
            throw new FileNotFoundException("channel no exist，channel:".concat(String.valueOf(str)));
        }
        File file = new File(fileM56062c, "res.macv");
        File file2 = new File(fileM56062c, "res");
        if (file2.exists() && file2.isDirectory()) {
            this.f62800f = new C5642c(fileM56062c);
        } else {
            if (!file.exists() || !file.isFile()) {
                throw new RuntimeException("can not find res, dir:" + fileM56062c.getAbsolutePath());
            }
            this.f62800f = new C5641b(fileM56062c);
        }
        return this.f62800f;
    }

    /* JADX INFO: renamed from: b */
    public final int m56064b(String str) {
        int length;
        try {
            File file = new File(m56062c(str), "res");
            if (file.exists() && file.isDirectory() && (length = file.listFiles().length) > 0) {
                return length - 1;
            }
            return 0;
        } catch (Exception e3) {
            e3.printStackTrace();
            return 0;
        }
    }
}
