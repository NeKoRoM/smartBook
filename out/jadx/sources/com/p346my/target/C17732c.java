package com.p346my.target;

import com.p346my.target.common.models.ImageData;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.c */
/* JADX INFO: loaded from: classes14.dex */
public class C17732c {

    /* JADX INFO: renamed from: a */
    public final ImageData f127913a;

    /* JADX INFO: renamed from: b */
    public final String f127914b;

    /* JADX INFO: renamed from: c */
    public List f127915c;

    /* JADX INFO: renamed from: com.my.target.c$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final String f127916a;

        /* JADX INFO: renamed from: b */
        public final String f127917b;

        /* JADX INFO: renamed from: c */
        public final String f127918c;

        /* JADX INFO: renamed from: d */
        public final String f127919d;

        /* JADX INFO: renamed from: e */
        public final String f127920e;

        /* JADX INFO: renamed from: f */
        public final boolean f127921f;

        public a(String str, String str2, String str3, String str4, String str5, boolean z2) {
            this.f127916a = str;
            this.f127917b = str2;
            this.f127918c = str3;
            this.f127919d = str4;
            this.f127920e = str5;
            this.f127921f = z2;
        }

        /* JADX INFO: renamed from: a */
        public static a m116545a(String str, String str2, String str3, String str4, String str5, boolean z2) {
            return new a(str, str2, str3, str4, str5, z2);
        }
    }

    public C17732c(ImageData imageData, String str) {
        this.f127913a = imageData;
        this.f127914b = str;
    }

    /* JADX INFO: renamed from: a */
    public static C17732c m116540a(ImageData imageData, String str) {
        return new C17732c(imageData, str);
    }

    /* JADX INFO: renamed from: a */
    public List m116541a() {
        return this.f127915c;
    }

    /* JADX INFO: renamed from: a */
    public void m116542a(List list) {
        this.f127915c = list;
    }

    /* JADX INFO: renamed from: b */
    public String m116543b() {
        return this.f127914b;
    }

    /* JADX INFO: renamed from: c */
    public ImageData m116544c() {
        return this.f127913a;
    }
}
